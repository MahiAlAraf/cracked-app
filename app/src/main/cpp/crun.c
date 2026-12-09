/*
 * crun.c - runs a C program on the phone using TinyCC.
 *
 * The program runs in a child process (fork) so that:
 *   - its stdin/stdout/stderr are pipes the app can read and write,
 *   - a crash or an infinite loop cannot take the app down (the app can kill the child).
 */
#include <jni.h>
#include <math.h>
#include <signal.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>
#include <fcntl.h>
#include <dlfcn.h>
#include <errno.h>
#include <sys/wait.h>
#include "tcc/libtcc.h"

/* ---------- helpers the user's program may call ---------- */

static void child_exit(int code)
{
    fflush(NULL);
    _exit(code);
}

static void child_abort(void)
{
    const char *msg = "\nAborted\n";
    write(2, msg, strlen(msg));
    _exit(134);
}

static int child_system(const char *command)
{
    /* "clear" and "cls" are common in student programs; the terminal has nothing to clear. */
    (void)command;
    return 0;
}

static void on_fatal_signal(int sig)
{
    const char *msg = "\nProgram crashed (segmentation fault or similar).\n";
    if (sig == SIGFPE) msg = "\nProgram crashed (division by zero).\n";
    write(2, msg, strlen(msg));
    _exit(128 + sig);
}

static void tcc_error_to_stderr(void *opaque, const char *msg)
{
    (void)opaque;
    fprintf(stderr, "%s\n", msg);
}

#define MATH1(name) tcc_add_symbol(s, #name, (void *)name)
#define MATH_F(name) tcc_add_symbol(s, #name, (void *)name)

static void add_symbols(TCCState *s)
{
    tcc_add_symbol(s, "exit", (void *)child_exit);
    tcc_add_symbol(s, "abort", (void *)child_abort);
    tcc_add_symbol(s, "system", (void *)child_system);
    tcc_add_symbol(s, "stdin", (void *)&stdin);
    tcc_add_symbol(s, "stdout", (void *)&stdout);
    tcc_add_symbol(s, "stderr", (void *)&stderr);

    MATH1(sin); MATH1(cos); MATH1(tan); MATH1(asin); MATH1(acos); MATH1(atan);
    MATH1(atan2); MATH1(sinh); MATH1(cosh); MATH1(tanh); MATH1(exp); MATH1(log);
    MATH1(log10); MATH1(log2); MATH1(sqrt); MATH1(cbrt); MATH1(pow); MATH1(fabs);
    MATH1(floor); MATH1(ceil); MATH1(round); MATH1(trunc); MATH1(fmod);
    MATH1(hypot);
    MATH_F(sinf); MATH_F(cosf); MATH_F(sqrtf); MATH_F(powf); MATH_F(fabsf);
    MATH_F(floorf); MATH_F(ceilf);
}

/* Compile and run the program. Never returns. */
static void child_run(const char *source, const char *libdir)
{
    struct sigaction sa;
    TCCState *s;
    int (*entry)(int, char **);
    int code;
    char *argv0[2];

    memset(&sa, 0, sizeof sa);
    sa.sa_handler = on_fatal_signal;
    sigaction(SIGSEGV, &sa, NULL);
    sigaction(SIGBUS, &sa, NULL);
    sigaction(SIGFPE, &sa, NULL);
    sigaction(SIGILL, &sa, NULL);
    sigaction(SIGABRT, &sa, NULL);

    setvbuf(stdout, NULL, _IONBF, 0);
    setvbuf(stderr, NULL, _IONBF, 0);

    s = tcc_new();
    if (!s) { fprintf(stderr, "could not start the C compiler\n"); _exit(2); }
    tcc_set_error_func(s, NULL, tcc_error_to_stderr);
    tcc_set_lib_path(s, libdir);
    tcc_set_options(s, "-nostdlib -nostdinc -w");
    {
        char inc[1024];
        snprintf(inc, sizeof inc, "%s/include", libdir);
        tcc_add_sysinclude_path(s, inc);
    }
    tcc_set_output_type(s, TCC_OUTPUT_MEMORY);
    add_symbols(s);

    if (tcc_compile_string(s, source) < 0) _exit(1);
    if (tcc_relocate(s) < 0) _exit(1);

    entry = (int (*)(int, char **))tcc_get_symbol(s, "main");
    if (!entry) {
        fprintf(stderr, "error: no main() function found\n");
        _exit(1);
    }
    argv0[0] = "main";
    argv0[1] = NULL;
    code = entry(1, argv0);
    child_exit(code);
}

/* ---------- JNI ---------- */

/* Returns {pid, stdinWriteFd, outputReadFd} or null. */
JNIEXPORT jlongArray JNICALL
Java_com_cracked_app_CNative_start(JNIEnv *env, jobject self, jstring jsource, jstring jlibdir)
{
    int in_pipe[2], out_pipe[2];
    const char *src = (*env)->GetStringUTFChars(env, jsource, NULL);
    const char *lib = (*env)->GetStringUTFChars(env, jlibdir, NULL);
    char *source = strdup(src);
    char *libdir = strdup(lib);
    pid_t pid;
    (*env)->ReleaseStringUTFChars(env, jsource, src);
    (*env)->ReleaseStringUTFChars(env, jlibdir, lib);

    if (pipe(in_pipe) != 0) return NULL;
    if (pipe(out_pipe) != 0) return NULL;

    pid = fork();
    if (pid < 0) return NULL;
    if (pid == 0) {
        dup2(in_pipe[0], 0);
        dup2(out_pipe[1], 1);
        dup2(out_pipe[1], 2);
        close(in_pipe[0]); close(in_pipe[1]);
        close(out_pipe[0]); close(out_pipe[1]);
        child_run(source, libdir);
        _exit(3);
    }
    close(in_pipe[0]);
    close(out_pipe[1]);
    free(source);
    free(libdir);

    {
        jlong vals[3];
        jlongArray arr = (*env)->NewLongArray(env, 3);
        vals[0] = pid; vals[1] = in_pipe[1]; vals[2] = out_pipe[0];
        (*env)->SetLongArrayRegion(env, arr, 0, 3, vals);
        return arr;
    }
}

JNIEXPORT jint JNICALL
Java_com_cracked_app_CNative_waitFor(JNIEnv *env, jobject self, jint pid)
{
    int status = 0;
    while (waitpid(pid, &status, 0) < 0) {
        if (errno == EINTR) continue;
        return -1;
    }
    if (WIFEXITED(status)) return WEXITSTATUS(status);
    if (WIFSIGNALED(status)) return 128 + WTERMSIG(status);
    return -1;
}

JNIEXPORT void JNICALL
Java_com_cracked_app_CNative_kill9(JNIEnv *env, jobject self, jint pid)
{
    kill(pid, SIGKILL);
}
