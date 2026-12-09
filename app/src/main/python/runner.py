import sys, builtins, traceback, ctypes, threading


class _Out:
    def __init__(self, sink):
        self.sink = sink

    def write(self, s):
        if s:
            self.sink.write(str(s))
        return len(s) if s else 0

    def flush(self):
        pass

    def isatty(self):
        return False


class _In:
    def __init__(self, io):
        self.io = io

    def readline(self):
        line = self.io.readLine()
        return "" if line is None else line + "\n"

    def read(self, n=-1):
        parts = []
        while True:
            l = self.readline()
            if not l:
                break
            parts.append(l)
        return "".join(parts)

    def __iter__(self):
        return self

    def __next__(self):
        l = self.readline()
        if not l:
            raise StopIteration
        return l


def run(code, io):
    """Run user code. io has write(String) and readLine() -> String or None."""
    out = _Out(io)
    sys.stdout = out
    sys.stderr = out
    sys.stdin = _In(io)

    def _input(prompt=""):
        if prompt:
            out.write(str(prompt))
        line = io.readLine()
        if line is None:
            raise EOFError("EOF when reading a line")
        return line

    builtins.input = _input
    g = {"__name__": "__main__", "__builtins__": builtins}
    try:
        exec(compile(code, "main.py", "exec"), g)
        return 0
    except SystemExit as e:
        c = e.code
        return c if isinstance(c, int) else (0 if c is None else 1)
    except KeyboardInterrupt:
        out.write("\nStopped.\n")
        return 130
    except BaseException:
        et, ev, tb = sys.exc_info()
        tb = tb.tb_next if tb else tb
        out.write("".join(traceback.format_exception(et, ev, tb)))
        return 1


def stop(thread_id):
    ctypes.pythonapi.PyThreadState_SetAsyncExc(
        ctypes.c_ulong(thread_id), ctypes.py_object(KeyboardInterrupt))


def thread_id():
    return threading.get_ident()
