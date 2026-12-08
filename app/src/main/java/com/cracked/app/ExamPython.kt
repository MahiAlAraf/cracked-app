package com.cracked.app

internal fun pythonExam(): List<Question> = listOf(
    ty("What does this print?", "[1, 2]", "The default list is created once and shared between calls.", """
        def f(x, acc=[]):
            acc.append(x)
            return acc

        f(1)
        print(f(2))
    """.trimIndent()),
    ty("What does this print?", "4", "b is another name for the same list, not a copy.", """
        a = [1, 2, 3]
        b = a
        b.append(4)
        print(len(a))
    """.trimIndent()),
    mc("What does print(0.1 + 0.2 == 0.3) print?", "False", "True", "0.3", "It raises an error",
        why = "Floating point numbers cannot store 0.1 and 0.2 exactly, so the sum is 0.30000000000000004."),
    ty("What does this print?", "cba", "[::-1] walks the string backwards.", """print("abc"[::-1])"""),
    ty("What does this print?", "10", "The assignment inside g creates a local x. The global x is untouched.", """
        x = 10
        def g():
            x = 5
        g()
        print(x)
    """.trimIndent()),
    mc("What does print(type(3 / 2)) show?", "<class 'float'>", "<class 'int'>", "<class 'double'>", "<class 'number'>",
        why = "/ always gives a float in Python 3. Use // for integer division."),
    ty("What does this print?", "[0, 3, 6, 9]", "The condition keeps multiples of 3.", "print([i for i in range(10) if i % 3 == 0])"),
    ty("What does this print?", "5", "Changing values while looping over keys is fine. a becomes 2 and b becomes 3.", """
        d = {"a": 1, "b": 2}
        for k in d:
            d[k] += 1
        print(sum(d.values()))
    """.trimIndent()),
    ty("What does this print?", "3", "sum consumes the generator: 1 + 2.", """
        def gen():
            yield 1
            yield 2

        print(sum(gen()))
    """.trimIndent()),
    ty("What does this print? (two words)", "False True", "An empty list is falsy, a list holding a 0 is still non-empty so it is truthy.", "print(bool([]), bool([0]))"),
    ty("What does this print?", "[2, 3]", "The starred name collects the rest as a list.", """
        t = (1, 2, 3)
        a, *b = t
        print(b)
    """.trimIndent()),
    ty("What does this print?", "3", "A set removes duplicates: b, a, n.", """print(len(set("banana")))"""),
    mc("What does *args collect inside a function definition?", "Extra positional arguments, as a tuple", "Extra keyword arguments, as a dict", "A pointer to the arguments", "All arguments, as a list",
        why = "**kwargs collects keyword arguments; *args collects positional ones as a tuple."),
    mc("What is the difference between == and is?", "== compares values, is compares identity", "They are identical", "is compares values, == compares identity", "is only works on numbers",
        why = "is checks whether two names point to the very same object.")
)
