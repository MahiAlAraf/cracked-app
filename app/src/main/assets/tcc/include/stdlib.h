#ifndef _CR_STDLIB_H
#define _CR_STDLIB_H
#include <stddef.h>
#define EXIT_SUCCESS 0
#define EXIT_FAILURE 1
#define RAND_MAX 2147483647
#ifndef NULL
#define NULL ((void *)0)
#endif
void *malloc(size_t);
void *calloc(size_t, size_t);
void *realloc(void *, size_t);
void free(void *);
int atoi(const char *);
long atol(const char *);
long long atoll(const char *);
double atof(const char *);
long strtol(const char *, char **, int);
unsigned long strtoul(const char *, char **, int);
long long strtoll(const char *, char **, int);
double strtod(const char *, char **);
int rand(void);
void srand(unsigned);
int abs(int);
long labs(long);
long long llabs(long long);
void exit(int);
void abort(void);
int system(const char *);
char *getenv(const char *);
void qsort(void *, size_t, size_t, int (*)(const void *, const void *));
void *bsearch(const void *, const void *, size_t, size_t, int (*)(const void *, const void *));
typedef struct { int quot, rem; } div_t;
div_t div(int, int);
#endif
