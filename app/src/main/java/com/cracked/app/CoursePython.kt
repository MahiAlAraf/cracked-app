package com.cracked.app

internal fun pythonCourse() = Course(
    id = "python",
    name = "Python",
    tagline = "Readable, friendly, everywhere",
    lessons = listOf(
        Lesson(
            "Variables & Print", 5,
            "A variable is a name that points to a value. Python works out the type by itself, so you never declare it.\n\nprint() sends text to the screen. Use commas to print several things on one line.\n\nNames may contain letters, digits and underscores, but cannot start with a digit or be a keyword.",
            """
            name = "Sam"
            age = 20
            print("Hi", name)
            print(age + 1)
            """.trimIndent(),
            listOf(
                ty("What does this print?", "7", "x + y is 5 + 2.", """
                    x = 5
                    y = 2
                    print(x + y)
                """.trimIndent()),
                mc("Which of these is a valid variable name?", "my_var", "2cool", "my-var", "class",
                    why = "Names cannot start with a digit, contain '-', or be a keyword like class.")
            ),
            simple = "A variable is like a labelled box. You write a label on the box, like age, and put a value inside. In code, name = value stores the value, and print() shows what is in the box on the screen.",
            quiz = listOf(
                ty("What does this print?", "3", "b copied the value 3 from a. Changing a afterwards does not change b.", """
                    a = 3
                    b = a
                    a = 10
                    print(b)
                """.trimIndent()),
                ty("What does this print?", "9", "x becomes 4 * 2 + 1 = 9.", """
                    x = 4
                    x = x * 2 + 1
                    print(x)
                """.trimIndent()),
                mc("What does print('Hi', 'Sam') show?", "Hi Sam", "HiSam", "Hi, Sam", "('Hi', 'Sam')",
                    why = "print puts a space between items separated by commas."),
                mc("What does print(type(3.0)) show?", "<class 'float'>", "<class 'int'>", "<class 'str'>", "<class 'double'>",
                    why = "A number with a decimal point is a float.")
            )
        ),
        Lesson(
            "Conditions & Loops", 5,
            "if / elif / else choose a path. A for loop walks through a sequence; a while loop repeats until its condition turns false.\n\nrange(n) counts from 0 to n-1. range(a, b) counts from a to b-1. Four spaces of indentation mark a block.",
            """
            for i in range(3):
                if i % 2 == 0:
                    print(i, "even")
                else:
                    print(i, "odd")
            """.trimIndent(),
            listOf(
                ty("What does this print?", "6", "0 + 1 + 2 + 3 = 6.", """
                    total = 0
                    for i in range(4):
                        total += i
                    print(total)
                """.trimIndent()),
                mc("What does range(1, 4) produce?", "1, 2, 3", "1, 2, 3, 4", "0, 1, 2, 3", "2, 3, 4",
                    why = "range stops just before the end value.")
            ),
            simple = "A loop is like walking down a row of mailboxes and checking each one. An if is a fork in the road where you pick a path. In code, for repeats a set number of times, while repeats until something changes, and if decides which lines run.",
            quiz = listOf(
                ty("What does this print?", "9", "Only odd numbers 1, 3 and 5 are added: 1 + 3 + 5.", """
                    n = 0
                    for i in range(1, 6):
                        if i % 2 == 1:
                            n += i
                    print(n)
                """.trimIndent()),
                ty("What does this print?", "5", "count stops at 5 because 5 * 5 = 25 is not less than 20.", """
                    count = 0
                    while count * count < 20:
                        count += 1
                    print(count)
                """.trimIndent()),
                mc("What does this print?", "0 1 2", "0 1 2 3", "0 1 2 4", "3",
                    why = "The loop stops at i == 3 before printing it.",
                    code = """
                    for i in range(5):
                        if i == 3:
                            break
                        print(i, end=" ")
                """.trimIndent()),
                mc("What does range(10, 0, -3) produce?", "10, 7, 4, 1", "10, 7, 4", "9, 6, 3", "10, 7, 4, 1, -2",
                    why = "It counts down by 3 and stops before reaching 0.")
            )
        ),
        Lesson(
            "Lists & Dictionaries", 10,
            "A list keeps ordered items: [10, 20, 30]. Indexes start at 0.\n\nA dictionary stores key-value pairs: {'a': 1}. Read with d['a']; add or change with d['b'] = 2.",
            """
            nums = [10, 20, 30]
            nums.append(40)
            print(nums[0], len(nums))
            ages = {"sam": 20}
            ages["lee"] = 22
            print(ages["lee"])
            """.trimIndent(),
            listOf(
                ty("What does this print?", "20", "Index 1 is the second item.", """
                    nums = [10, 20, 30]
                    print(nums[1])
                """.trimIndent()),
                mc("How do you read the value stored under key 'a' in dict d?", "d['a']", "d.a", "d(a)", "d->a",
                    why = "Dictionaries are read with square brackets.")
            ),
            simple = "A list is like a row of numbered lockers, and a dictionary is like a phone book where you look up a name to find a number. In code, a list is found by position and a dictionary is found by key.",
            quiz = listOf(
                ty("What does this print?", "15", "nums becomes [4, 2, 9], and 4 + 2 + 9 = 15.", """
                    nums = [4, 7, 9]
                    nums[1] = 2
                    print(sum(nums))
                """.trimIndent()),
                ty("What does this print?", "7", "d['b'] is 2, so d['a'] becomes 2 + 5.", """
                    d = {"a": 1, "b": 2}
                    d["a"] = d["b"] + 5
                    print(d["a"])
                """.trimIndent()),
                mc("What does print([10, 20, 30, 40][1:3]) show?", "[20, 30]", "[10, 20, 30]", "[20, 30, 40]", "[10, 20]",
                    why = "A slice starts at index 1 and stops before index 3."),
                mc("What does d.get('z', 0) return when 'z' is not a key?", "0", "None", "KeyError", "'z'",
                    why = "get returns the default value instead of raising an error.")
            )
        ),
        Lesson(
            "Functions", 10,
            "def creates a function. Parameters can have default values. return hands a value back; a function without return gives back None.",
            """
            def add(a, b=2):
                return a + b

            print(add(3))
            print(add(3, 10))
            """.trimIndent(),
            listOf(
                ty("What does this print?", "5", "b defaults to 2, so 3 + 2.", """
                    def add(a, b=2):
                        return a + b
                    print(add(3))
                """.trimIndent()),
                mc("What does a function return if it has no return statement?", "None", "0", "An empty string", "It raises an error",
                    why = "Falling off the end of a function returns None.")
            ),
            simple = "A function is like a recipe card. You hand it ingredients, it follows the steps, and it hands you back a dish. In code, def writes the recipe, the parameters are the ingredients, and return is the dish you get back.",
            quiz = listOf(
                ty("What does this print?", "8", "x becomes 4 inside the function, then 4 * 2 is returned.", """
                    def f(x):
                        x = x + 1
                        return x * 2
                    print(f(3))
                """.trimIndent()),
                ty("What does this print?", "4", "Keyword arguments can come in any order: a is 5 and b is 1.", """
                    def g(a, b=10):
                        return a - b
                    print(g(b=1, a=5))
                """.trimIndent()),
                mc("What does this print?", "hi, then None", "hi only", "None only", "An error",
                    why = "hi() prints hi but returns None, which is stored in r and printed.",
                    code = """
                    def hi():
                        print("hi")
                    r = hi()
                    print(r)
                """.trimIndent()),
                mc("What does print(add('x', 'y')) show when add returns a + b?", "xy", "x y", "TypeError", "None",
                    why = "The + operator joins two strings together.")
            )
        ),
        Lesson(
            "Classes & OOP", 15,
            "A class is a blueprint. __init__ runs when an object is created and sets up its data. self is the object itself.\n\nInheritance lets a class reuse another: class Puppy(Dog).",
            """
            class Dog:
                def __init__(self, name):
                    self.name = name

                def speak(self):
                    return self.name + " says woof"

            d = Dog("Rex")
            print(d.speak())
            """.trimIndent(),
            listOf(
                mc("What is the constructor method called in a Python class?", "__init__", "init", "constructor", "__start__",
                    why = "__init__ is called automatically when an object is created."),
                ty("What does this print? (two words)", "Rex woofs", "speak joins the name and ' woofs'.", """
                    class Dog:
                        def __init__(self, n):
                            self.n = n
                        def speak(self):
                            return self.n + " woofs"
                    print(Dog("Rex").speak())
                """.trimIndent())
            ),
            simple = "A class is like a cookie cutter and each object is a cookie made with it. Every cookie has its own icing but the same shape. In code, the class defines the shape and methods, and each object keeps its own data in self.",
            quiz = listOf(
                ty("What does this print?", "2", "inc runs twice on the same object, so n goes 0, 1, 2.", """
                    class Counter:
                        def __init__(self):
                            self.n = 0
                        def inc(self):
                            self.n += 1
                    c = Counter()
                    c.inc()
                    c.inc()
                    print(c.n)
                """.trimIndent()),
                ty("What does this print?", "B", "B overrides the hi method it inherited from A.", """
                    class A:
                        def hi(self):
                            return "A"
                    class B(A):
                        def hi(self):
                            return "B"
                    print(B().hi())
                """.trimIndent()),
                mc("What does this print?", "0", "1", "None", "An error",
                    why = "Each object has its own n. Only a was increased.",
                    code = """
                    class Counter:
                        def __init__(self):
                            self.n = 0
                        def inc(self):
                            self.n += 1
                    a = Counter()
                    b = Counter()
                    a.inc()
                    print(b.n)
                """.trimIndent()),
                mc("What is self inside a method?", "The object the method is called on", "The class itself", "A keyword that creates objects", "The module name",
                    why = "self refers to the particular object that received the call.")
            )
        ),
        Lesson(
            "Comprehensions & Exceptions", 15,
            "A list comprehension builds a list in one line.\n\ntry / except catches errors so your program keeps running. A finally block always runs, error or not.",
            """
            squares = [n * n for n in range(5)]
            print(squares)

            try:
                print(10 / 0)
            except ZeroDivisionError:
                print("cannot divide by zero")
            finally:
                print("done")
            """.trimIndent(),
            listOf(
                ty("What does this print?", "[0, 1, 4, 9]", "Squares of 0, 1, 2, 3.", "print([x * x for x in range(4)])"),
                mc("Which block always runs, whether or not an exception happened?", "finally", "else", "except", "try",
                    why = "finally is the cleanup block that always executes.")
            ),
            simple = "A comprehension is like filling a tray of cupcakes using one recipe line instead of making each by hand. try / except is a safety net under a trapeze artist. In code, comprehensions build lists fast, and except catches a fall so the show goes on.",
            quiz = listOf(
                ty("What does this print?", "[0, 3, 6, 9]", "Only numbers divisible by 3 are kept.", "print([x for x in range(10) if x % 3 == 0])"),
                ty("What does this print?", "12", "The list is [0, 2, 4, 6] and it sums to 12.", "print(sum([n * 2 for n in range(4)]))"),
                mc("What does this print?", "bad, then end", "end only", "bad only", "A ValueError crash",
                    why = "int('abc') fails, except prints bad, and finally always prints end.",
                    code = """
                    try:
                        int("abc")
                    except ValueError:
                        print("bad")
                    finally:
                        print("end")
                """.trimIndent()),
                mc("Which exception does int('abc') raise?", "ValueError", "TypeError", "KeyError", "ZeroDivisionError",
                    why = "The value is the wrong content for int, so it is a ValueError.")
            )
        ),
        Lesson(
            "Strings & f-strings", 15,
            "A string is an immutable sequence of characters. You can index it (s[0]), slice it (s[1:4]) and loop over it, but you cannot change a character in place.\n\nUseful methods: strip() removes outer spaces, upper() / lower() / title() change case, split() cuts text into a list, join() glues a list back together, replace() swaps text, find() and count() search.\n\nAn f-string starts with f and lets you place expressions inside braces: f\"{name} is {age}\".\n\nAfter a colon you can format the value: {price:.2f} gives two decimals, {n:,} adds thousands separators, {n:03d} pads with zeros and {text:>8} right-aligns in 8 characters.",
            """
            name = "  ada lovelace  "
            clean = name.strip().title()
            print(clean)
            print(clean[0:3], clean[-1])
            words = clean.split()
            print(len(words), "-".join(words))
            price = 1234.5
            print(f"{clean} paid {price:,.2f}")
            print(f"{7:03d}|{'hi':>5}|")
            """.trimIndent(),
            listOf(
                ty("What does this print?", "yth", "Index 1 to 3 of 'python' is y, t, h.", """
                    print("python"[1:4])
                """.trimIndent()),
                mc("What does f\"{3.14159:.2f}\" produce?", "3.14", "3.1", "3.14159", "3.15",
                    why = ".2f rounds to two digits after the decimal point.")
            ),
            simple = "A string is like a necklace of letter beads: you can look at any bead, but you cannot swap one without making a new necklace. An f-string is a fill-in-the-blanks sentence. In code, f\"Hi {name}\" drops the value of name right into the text.",
            quiz = listOf(
                ty("What does this print?", "2", "'banana' contains 'an' twice without overlapping: b-an-an-a.", """
                    s = "banana"
                    print(s.count("an"))
                """.trimIndent()),
                ty("What does this print?", "ELL", "upper makes HELLO, then [1:-1] removes the first and last letter.", """
                    s = "hello"
                    s = s.upper()
                    print(s[1:-1])
                """.trimIndent()),
                mc("What does '-'.join(['a', 'b', 'c']) return?", "a-b-c", "abc", "a-b-c-", "['a', 'b', 'c']",
                    why = "join places the separator between the items only."),
                mc("What happens with s = 'cat' then s[0] = 'b'?", "TypeError because strings are immutable", "s becomes 'bat'", "s stays 'cat' silently", "It returns None",
                    why = "You cannot assign to a character; build a new string instead.")
            )
        ),
        Lesson(
            "Functions Deep Dive", 20,
            "*args collects extra positional arguments into a tuple. **kwargs collects extra keyword arguments into a dictionary. Together they let a function accept any call shape.\n\nScope decides where a name is visible. A variable made inside a function is local. Python looks in local, then enclosing, then global, then built-in scope. To change a global from inside a function you must declare it with the global keyword.\n\nA lambda is a tiny anonymous function written in one expression: lambda x: x * x. It is handy as a key for sorted(), or with map() and filter().\n\nNever use a mutable default such as def f(x, items=[]), because the same list is shared by every call. Use None and create the list inside.",
            """
            def total(*nums):
                return sum(nums)

            def describe(**info):
                for key in sorted(info):
                    print(key, "=", info[key])

            print(total(1, 2, 3))
            describe(city="Dhaka", age=20)

            square = lambda x: x * x
            words = ["pear", "fig", "banana"]
            print(sorted(words, key=len))
            print(list(map(square, [1, 2, 3])))
            """.trimIndent(),
            listOf(
                ty("What does this print?", "3", "*a packs the three arguments into a tuple of length 3.", """
                    def f(*a):
                        return len(a)
                    print(f(4, 5, 6))
                """.trimIndent()),
                mc("What type is kwargs inside def f(**kwargs)?", "dict", "list", "tuple", "set",
                    why = "Keyword arguments are collected into a dictionary.")
            ),
            simple = "*args is like a shopping bag that holds however many loose items you throw in, and **kwargs is a bag of labelled items. Scope is like a room: things inside a room stay in the room. In code, a lambda is a quick throwaway recipe with no name.",
            quiz = listOf(
                ty("What does this print?", "10", "The x inside change() is a separate local variable.", """
                    x = 10
                    def change():
                        x = 5
                    change()
                    print(x)
                """.trimIndent()),
                ty("What does this print?", "13", "3 * 4 + 1 = 13.", """
                    print((lambda a, b: a * b + 1)(3, 4))
                """.trimIndent()),
                mc("What does show(1, 2, 3, k=4) print?", "1 (2, 3) {'k': 4}", "1 [2, 3] {'k': 4}", "1 2 3 k=4", "1 (2, 3, 4) {}",
                    why = "a gets 1, rest is a tuple of the extras, opts is a dict of keywords.",
                    code = """
                    def show(a, *rest, **opts):
                        print(a, rest, opts)
                """.trimIndent()),
                mc("What does this print?", "2", "0", "1", "UnboundLocalError",
                    why = "global lets bump change the module-level counter, and it runs twice.",
                    code = """
                    counter = 0
                    def bump():
                        global counter
                        counter += 1
                    bump()
                    bump()
                    print(counter)
                """.trimIndent())
            )
        ),
        Lesson(
            "File Handling", 15,
            "open(path, mode) gives you a file object. Modes: 'r' read (default), 'w' write (erases existing content), 'a' append to the end, and add 'b' for binary files.\n\nAlways use with open(...) as f. The with block closes the file for you, even when an error happens.\n\nread() returns the whole text, readline() returns one line, and looping over the file gives one line at a time. write() does not add a newline, so include \\n yourself.\n\nBuild paths with pathlib.Path or os.path.join so they work on every system. Opening a missing file in read mode raises FileNotFoundError.",
            """
            with open("notes.txt", "w") as f:
                f.write("first\n")
                f.write("second\n")

            with open("notes.txt", "a") as f:
                f.write("third\n")

            with open("notes.txt") as f:
                for line in f:
                    print(line.strip().upper())

            from pathlib import Path
            print(Path("notes.txt").exists())
            """.trimIndent(),
            listOf(
                ty("What does this print?", "2", "splitlines gives two lines: x and y.", """
                    text = "x\ny\n"
                    print(len(text.splitlines()))
                """.trimIndent()),
                mc("What happens when you open an existing file with mode 'w'?", "Its old content is erased", "New text is added at the end", "It opens read-only", "Python raises an error",
                    why = "'w' truncates the file; use 'a' to append.")
            ),
            simple = "A file is like a notebook on a shelf. You open it, read or write, and close it again. In code, with open(...) is a helpful friend who always closes the notebook for you, and the mode says if you only read, rewrite everything or add to the end.",
            quiz = listOf(
                ty("What does this print?", "6", "The characters are h, i, newline, y, o, newline.", """
                    print(len("hi\nyo\n"))
                """.trimIndent()),
                ty("What does this print?", "12", "split() gives ['5', '7'], which become 5 and 7.", """
                    data = "5\n7\n"
                    nums = [int(x) for x in data.split()]
                    print(sum(nums))
                """.trimIndent()),
                mc("After this code, what is inside t.txt?", "AB on one line", "A and B on separate lines", "Only B", "The file is empty",
                    why = "write adds no newline automatically.",
                    code = """
                    with open("t.txt", "w") as f:
                        f.write("A")
                        f.write("B")
                """.trimIndent()),
                mc("Why is with open(...) preferred?", "It closes the file automatically, even after an error", "It makes reading faster", "It makes the file read-only", "It is required for writing",
                    why = "The with block guarantees cleanup.")
            )
        ),
        Lesson(
            "CSV & JSON", 20,
            "CSV is plain text where each line is a row and commas separate the columns. The csv module reads it safely. csv.reader gives each row as a list; csv.DictReader gives each row as a dictionary keyed by the header line. Every value comes back as a string, so convert with int() or float().\n\nTo write, use csv.writer or csv.DictWriter (call writeheader() first). Open the file with newline='' to avoid blank lines on Windows.\n\nJSON is the text format APIs use. json.dumps(obj) turns Python data into a JSON string and json.loads(text) turns it back. json.dump and json.load do the same with files.\n\nJSON maps to Python like this: object to dict, array to list, true/false to True/False, null to None. Pass indent=2 to dumps for pretty output.",
            """
            import csv, json
            rows = [{"name": "Ana", "score": 90}, {"name": "Bo", "score": 75}]
            with open("scores.csv", "w", newline="") as f:
                writer = csv.DictWriter(f, fieldnames=["name", "score"])
                writer.writeheader()
                writer.writerows(rows)

            with open("scores.csv", newline="") as f:
                for row in csv.DictReader(f):
                    print(row["name"], int(row["score"]) + 5)

            text = json.dumps(rows[0])
            print(text)
            print(json.loads(text)["score"])
            """.trimIndent(),
            listOf(
                ty("What does this print?", "2", "loads turns the JSON text into a dict, and ['a'] reads 2.", """
                    import json
                    print(json.loads('{"a": 2}')["a"])
                """.trimIndent()),
                mc("What type are the values that the csv module reads?", "Strings", "Integers", "Floats", "Whatever they look like",
                    why = "csv does not guess types; convert them yourself.")
            ),
            simple = "A CSV file is like a spreadsheet saved as plain text, one row per line. JSON is like a filing cabinet of labelled folders that can hold other folders. In code, csv reads and writes the rows, and json turns your data into text and back.",
            quiz = listOf(
                ty("What does this print?", "[1, true, null]", "Python True and None become JSON true and null.", """
                    import json
                    print(json.dumps([1, True, None]))
                """.trimIndent()),
                ty("What does this print?", "12", "The list [3, 4, 5] sums to 12.", """
                    import json
                    data = json.loads('{"items": [3, 4, 5]}')
                    print(sum(data["items"]))
                """.trimIndent()),
                mc("What does this print?", "['x', 'y', '3']", "[x, y, 3]", "['x', 'y', 3]", "x,y,3",
                    why = "reader splits at commas and keeps every value as a string.",
                    code = """
                    import csv
                    print(list(csv.reader(["x,y,3"]))[0])
                """.trimIndent()),
                mc("Which call turns a Python dict into a JSON string?", "json.dumps", "json.loads", "json.load", "json.parse",
                    why = "dumps means dump to string; loads means load from string.")
            )
        ),
        Lesson(
            "Modules & Standard Library", 15,
            "A module is just a Python file whose names you can reuse. import math gives you math.sqrt; from math import sqrt lets you write sqrt directly; import numpy as np gives a short alias.\n\nPython ships with a huge standard library. math has sqrt, floor, ceil and pi. random has choice, randint and shuffle (random.seed makes results repeatable). datetime has date, datetime and timedelta. collections has Counter and defaultdict. os and sys talk to the system.\n\nYour own files are modules too. The line if __name__ == '__main__': runs its block only when the file is executed directly, not when it is imported.",
            """
            import math
            import random
            from datetime import date
            from collections import Counter

            print(math.sqrt(16), math.ceil(2.1))
            random.seed(1)
            print(random.choice([5]))
            d = date(2026, 12, 25)
            print(d.year, d.strftime("%d/%m/%Y"))
            print(Counter("hello").most_common(1))
            """.trimIndent(),
            listOf(
                ty("What does this print?", "3", "floor rounds down to the nearest whole number.", """
                    import math
                    print(math.floor(3.9))
                """.trimIndent()),
                mc("Which standard module is used to work with dates?", "datetime", "calendars", "timer", "dates",
                    why = "datetime provides date, datetime and timedelta.")
            ),
            simple = "A module is like a tool borrowed from a big community toolbox. You do not build a hammer yourself, you just borrow it. In code, import brings a tool into your file, so import math lets you use math.sqrt.",
            quiz = listOf(
                ty("What does this print?", "3", "Counter counts letters: a appears 2 times and b appears 3 times.", """
                    from collections import Counter
                    c = Counter("aabbb")
                    print(c["b"])
                """.trimIndent()),
                ty("What does this print?", "8.0", "math.pow always returns a float.", """
                    import math
                    print(math.pow(2, 3))
                """.trimIndent()),
                mc("What does this print?", "2 0", "2 KeyError", "1 0", "2 None",
                    why = "defaultdict(int) creates a missing key with 0 on first access.",
                    code = """
                    from collections import defaultdict
                    d = defaultdict(int)
                    for ch in "abca":
                        d[ch] += 1
                    print(d["a"], d["z"])
                """.trimIndent()),
                mc("What does if __name__ == '__main__': do?", "Runs the block only when the file is run directly", "Runs the block only when the file is imported", "Defines the main module name", "Stops the program",
                    why = "When imported, __name__ is the module's name, not '__main__'.")
            )
        ),
        Lesson(
            "pip & Virtual Environments", 15,
            "pip is Python's package installer. It downloads libraries from PyPI, the public package index. pip install requests installs one; pip list shows what you have; pip uninstall removes it.\n\nA virtual environment is a private folder of packages for one project. Create it with python -m venv .venv, activate it, and then pip installs go only there, so projects never fight over versions.\n\npip freeze > requirements.txt saves exact versions. Another person recreates your setup with pip install -r requirements.txt.\n\nPopular libraries: requests (web), numpy (fast arrays), pandas (tables), Pillow (images). The import name can differ from the install name: you install Pillow but write from PIL import Image.",
            """
            # In a terminal first:
            #   python -m venv .venv
            #   pip install numpy pandas
            import numpy as np
            import pandas as pd

            arr = np.array([1, 2, 3, 4])
            print(arr * 2)
            print(arr.mean())
            df = pd.DataFrame({"name": ["Ana", "Bo"], "score": [90, 75]})
            print(df["score"].max())
            print(len(df))
            """.trimIndent(),
            listOf(
                ty("Type the full command that installs the requests library.", "pip install requests", "pip downloads and installs packages by name.", ""),
                mc("Why do developers use a virtual environment?", "To keep each project's packages separate", "To make Python run faster", "To hide the code from others", "To avoid writing imports",
                    why = "Each project can have its own versions of libraries.")
            ),
            simple = "pip is like an app store for Python tools, and a virtual environment is a separate pantry for each recipe so the ingredients never get mixed. In code, you run pip install to fetch a library and then import it in your script.",
            quiz = listOf(
                ty("What does this print?", "36", "Adding 10 gives [11, 12, 13] and the sum is 36.", """
                    import numpy as np
                    a = np.array([1, 2, 3])
                    print((a + 10).sum())
                """.trimIndent()),
                ty("What does this print?", "4.0", "The mean of 2, 4 and 6 is 4.0.", """
                    import numpy as np
                    print(np.array([2, 4, 6]).mean())
                """.trimIndent()),
                mc("Which file does pip install -r read?", "requirements.txt", "packages.json", "setup.log", "venv.cfg",
                    why = "requirements.txt lists one package per line."),
                mc("After pip install Pillow, how do you import it?", "from PIL import Image", "import Pillow", "from pillow import Image", "import pil.image",
                    why = "The install name is Pillow but the module is called PIL.")
            )
        ),
        Lesson(
            "Requests, APIs & Keys", 20,
            "An API lets programs talk over HTTP. Your program sends a request (a method such as GET or POST, a URL, optional headers and parameters) and the server sends back a response with a status code and data, often JSON.\n\nWith the requests library: r = requests.get(url, params={'q': 'cats'}, timeout=5). Then r.status_code is the number, r.json() decodes JSON, r.text is raw text and r.raise_for_status() raises an error for 4xx and 5xx.\n\nCommon codes: 200 OK, 201 created, 400 bad request, 401 not logged in, 403 forbidden, 404 not found, 429 too many requests, 500 server error.\n\nAn API key identifies you. Never write it in your code or commit it to Git. Keep it in an environment variable and read it with os.getenv('MY_KEY'), or in a .env file listed in .gitignore.",
            """
            import os
            import requests

            api_key = os.getenv("WEATHER_KEY")
            params = {"city": "Dhaka", "units": "metric"}
            headers = {"Authorization": "Bearer " + str(api_key)}

            response = requests.get("https://httpbin.org/get", params=params,
                                    headers=headers, timeout=5)
            print(response.status_code)
            if response.ok:
                data = response.json()
                print(data["args"])
            else:
                print("Request failed")
            """.trimIndent(),
            listOf(
                ty("Which HTTP status code means 'page not found'?", "404", "404 is Not Found.", ""),
                mc("Where should an API key be stored?", "In an environment variable", "Directly in the source code", "In a public GitHub file", "In the URL of every page",
                    why = "Secrets stay outside the code so they are never shared by accident.")
            ),
            simple = "Using an API is like ordering at a restaurant: you give the waiter a slip (request), the kitchen cooks, and you get food back with a note saying how it went (status code). An API key is your membership card, so you keep it in your pocket and never leave it on the table. In code, requests.get sends the order.",
            quiz = listOf(
                ty("What does this print?", "dev", "os.environ acts like a dictionary of settings.", """
                    import os
                    os.environ["MODE"] = "dev"
                    print(os.getenv("MODE"))
                """.trimIndent()),
                ty("What does this print?", "none", "getenv returns the default when the variable is not set.", """
                    import os
                    print(os.getenv("MISSING_KEY_XYZ", "none"))
                """.trimIndent()),
                mc("What does this print?", "4", "31", "3", "An error",
                    why = "loads makes a dict, count is the integer 3, and 3 + 1 is 4.",
                    code = """
                    import json
                    raw = '{"status": "ok", "count": 3}'
                    data = json.loads(raw)
                    print(data["count"] + 1)
                """.trimIndent()),
                mc("What does status code 429 mean?", "Too many requests (rate limited)", "Page not found", "Not logged in", "Server crashed",
                    why = "The API is telling you to slow down.")
            )
        ),
        Lesson(
            "Images with Pillow", 15,
            "Pillow is the standard image library. Install it with pip install Pillow and import with from PIL import Image.\n\nImage.open('photo.jpg') loads a file. img.size is a (width, height) tuple, img.mode is the colour mode such as RGB or L (grey) and img.format is the file type.\n\nresize((w, h)) returns a new image of that exact size. thumbnail((w, h)) shrinks in place and keeps the aspect ratio. crop((left, upper, right, lower)) cuts a rectangle. rotate(90) turns the picture, and convert('L') makes it greyscale.\n\nFilters live in ImageFilter, for example img.filter(ImageFilter.BLUR). Most methods return a new image and leave the original alone. save('out.png') writes a file, choosing the format from the extension.",
            """
            from PIL import Image, ImageFilter

            img = Image.new("RGB", (400, 300), "skyblue")
            print(img.size, img.mode)
            small = img.resize((200, 150))
            print(small.size)
            piece = img.crop((0, 0, 100, 50))
            print(piece.size)
            gray = img.convert("L")
            print(gray.mode)
            blur = img.filter(ImageFilter.BLUR)
            blur.save("blur.png")
            print(Image.open("blur.png").size)
            """.trimIndent(),
            listOf(
                ty("What does this print?", "80", "size is (width, height), so index 0 is the width.", """
                    from PIL import Image
                    img = Image.new("RGB", (80, 60))
                    print(img.size[0])
                """.trimIndent()),
                mc("In what order does crop() expect its box?", "(left, upper, right, lower)", "(x, y, width, height)", "(top, left, bottom, right)", "(width, height, x, y)",
                    why = "The box lists the four edges: left, upper, right, lower.")
            ),
            simple = "Editing a picture in code is like using scissors, a photocopier and a photo filter. resize is the copier zoom, crop is the scissors and filter is the photo effect. In code, you open an image, change it with a method and save the result.",
            quiz = listOf(
                ty("What does this print?", "(50, 80)", "Width is 60 - 10 = 50 and height is 100 - 20 = 80.", """
                    from PIL import Image
                    img = Image.new("RGB", (200, 200))
                    print(img.crop((10, 20, 60, 100)).size)
                """.trimIndent()),
                ty("What does this print?", "(40, 100)", "A 90 degree turn with expand=True swaps the width and height.", """
                    from PIL import Image
                    im = Image.new("RGB", (100, 40))
                    print(im.rotate(90, expand=True).size)
                """.trimIndent()),
                mc("What does this print?", "(100, 50)", "(100, 100)", "(400, 200)", "(50, 100)",
                    why = "thumbnail keeps the 2:1 ratio and fits inside 100 x 100.",
                    code = """
                    from PIL import Image
                    img = Image.new("RGB", (400, 200))
                    img.thumbnail((100, 100))
                    print(img.size)
                """.trimIndent()),
                mc("Which line saves the image as a JPEG file?", "img.save('pic.jpg')", "img.write('pic.jpg')", "img.export('pic', 'jpg')", "Image.save(img)",
                    why = "save picks the format from the file extension.")
            )
        ),
        Lesson(
            "Classes Deeper", 20,
            "Dunder (double underscore) methods let your objects act like built-ins: __str__ controls print, __repr__ is for debugging, __eq__ compares, __len__ powers len() and __add__ powers +.\n\n@property turns a method into an attribute you read without brackets, so you can add checks later without changing how callers use it.\n\n@classmethod receives the class as cls and is often used as an alternative constructor. @staticmethod receives neither self nor cls and is just a function grouped inside the class.\n\nInheritance: class Savings(Account) reuses Account. super().__init__(...) runs the parent's setup. A child can override a method by defining one with the same name.",
            """
            class Account:
                def __init__(self, owner, balance=0):
                    self.owner = owner
                    self._balance = balance
                @property
                def balance(self):
                    return self._balance
                @classmethod
                def empty(cls, owner):
                    return cls(owner)
                def __str__(self):
                    return f"{self.owner}: {self._balance}"

            class Savings(Account):
                def __init__(self, owner, balance=0, rate=0.05):
                    super().__init__(owner, balance)
                    self.rate = rate

            a = Savings("Ana", 100)
            print(a, a.balance)
            print(Savings.empty("Bo"), Savings.empty("Bo").rate)
            """.trimIndent(),
            listOf(
                ty("What does this print?", "7", "The property x is read like an attribute.", """
                    class P:
                        def __init__(self, x):
                            self._x = x
                        @property
                        def x(self):
                            return self._x
                    print(P(7).x)
                """.trimIndent()),
                mc("What is the first parameter of a @classmethod?", "cls", "self", "this", "class",
                    why = "A class method receives the class itself, named cls by convention.")
            ),
            simple = "A class is a house blueprint, and dunder methods are the secret switches that tell Python how your house should behave with print or plus. A property is a front desk: visitors ask politely and the desk decides what to hand over. In code, a child class inherits the parent's blueprint and can change parts of it.",
            quiz = listOf(
                ty("What does this print?", "7", "__add__ builds a new V holding 2 + 5.", """
                    class V:
                        def __init__(self, n):
                            self.n = n
                        def __add__(self, other):
                            return V(self.n + other.n)
                    print((V(2) + V(5)).n)
                """.trimIndent()),
                ty("What does this print?", "B", "self.who() uses the child's overridden method.", """
                    class A:
                        def who(self):
                            return "A"
                        def show(self):
                            return self.who()
                    class B(A):
                        def who(self):
                            return "B"
                    print(B().show())
                """.trimIndent()),
                mc("What does this print?", "TOM", "tom", "Tom", "An error",
                    why = "The child passes the uppercase name to the parent's __init__.",
                    code = """
                    class Pet:
                        def __init__(self, name):
                            self.name = name
                    class Cat(Pet):
                        def __init__(self, name):
                            super().__init__(name.upper())
                    print(Cat("tom").name)
                """.trimIndent()),
                mc("What is special about a @staticmethod?", "It takes neither self nor cls", "It can only be called on objects", "It must return the class", "It runs automatically",
                    why = "A static method is a plain function stored inside a class.")
            )
        ),
        Lesson(
            "Decorators & Generators", 20,
            "In Python functions are values, so you can pass them around. A decorator is a function that takes a function and returns a new, wrapped one. Writing @shout above def greet() means greet = shout(greet). Decorators add logging, timing or checks without touching the original code. Use functools.wraps to keep the original name.\n\nA generator is a function that uses yield. Calling it does not run the body; it returns an iterator. Each next() runs until the next yield, hands out a value and pauses.\n\nWhen the generator has no more values it raises StopIteration, which a for loop handles quietly. Generators produce values lazily, so they can handle huge or endless sequences using little memory.\n\nA generator expression looks like a list comprehension but with round brackets: (x * x for x in range(3)).",
            """
            def shout(func):
                def wrapper(*args):
                    return func(*args).upper() + "!"
                return wrapper

            @shout
            def greet(name):
                return "hi " + name

            print(greet("ana"))

            def countdown(n):
                while n > 0:
                    yield n
                    n -= 1

            print(list(countdown(3)))
            gen = (x * x for x in range(3))
            print(next(gen), next(gen))
            """.trimIndent(),
            listOf(
                ty("What does this print?", "3", "The generator yields 1 and 2, and sum adds them.", """
                    def g():
                        yield 1
                        yield 2
                    print(sum(g()))
                """.trimIndent()),
                mc("What does the yield keyword do?", "Pauses the function and hands out a value", "Ends the program", "Defines a class", "Imports a module",
                    why = "The function resumes after the yield on the next call to next().")
            ),
            simple = "A decorator is gift wrapping: the present inside stays the same but it comes out with a ribbon. A generator is a ticket dispenser that gives you one ticket at a time instead of printing a thousand. In code, @name wraps a function, and yield hands out values one by one.",
            quiz = listOf(
                ty("What does this print?", "b", "The first next() gives a, the second gives b.", """
                    def g():
                        yield "a"
                        yield "b"
                    it = g()
                    next(it)
                    print(next(it))
                """.trimIndent()),
                ty("What does this print?", "[1, 3, 5]", "x % 2 is truthy for odd numbers only.", """
                    print(list(x for x in range(6) if x % 2))
                """.trimIndent()),
                mc("What does calling hi() print?", "hi on two lines", "hi once", "Nothing", "An error",
                    why = "The wrapper calls the original function twice.",
                    code = """
                    def twice(f):
                        def w():
                            f()
                            f()
                        return w

                    @twice
                    def hi():
                        print("hi")
                    hi()
                """.trimIndent()),
                mc("What does next() raise when a generator has no more values?", "StopIteration", "IndexError", "ValueError", "EndError",
                    why = "for loops catch StopIteration to know when to stop.")
            )
        ),
        Lesson(
            "Regular Expressions", 20,
            "A regular expression (regex) is a pattern for matching text. Import the re module and write patterns as raw strings, r'...', so backslashes are not treated as escapes.\n\nBuilding blocks: \\d a digit, \\w a letter, digit or underscore, \\s whitespace, . any character, [abc] one of a set, + one or more, * zero or more, ? optional, {3} exactly three, ^ start of text, | or. Parentheses make groups.\n\nFunctions: re.search finds the first match anywhere and returns a match object (or None), re.match only matches at the start, re.findall returns a list of all matches, re.sub replaces matches and re.split cuts text at matches.\n\nm.group(0) is the whole match and m.group(1) is the first parenthesised part. Quantifiers are greedy by default; add ? (like .+?) to make them take as little as possible.",
            """
            import re
            text = "Call 555-1234 or 555-9876 today"
            print(re.findall(r"\d{3}-\d{4}", text))
            m = re.search(r"(\d{3})-(\d{4})", text)
            print(m.group(1), m.group(2))
            print(re.sub(r"\d", "#", "a1b22"))
            print(re.split(r"[,;]", "a,b;c"))
            print(bool(re.match(r"hi", "oh hi")))
            """.trimIndent(),
            listOf(
                ty("What does this print?", "['12', '3']", "\\d+ matches each run of digits.", """
                    import re
                    print(re.findall(r"\d+", "a12b3"))
                """.trimIndent()),
                mc("What does \\d match in a regular expression?", "One digit", "One letter", "One space", "Any character",
                    why = "\\d stands for a digit from 0 to 9.")
            ),
            simple = "A regular expression is like a search with wildcards, such as 'any three digits, a dash, then four digits'. It is a stencil you slide over text to see where it fits. In code, the re module applies the stencil to find, replace or split text.",
            quiz = listOf(
                ty("What does this print?", "a b c", "\\s+ matches any run of whitespace and sub puts one space.", """
                    import re
                    print(re.sub(r"\s+", " ", "a   b  c"))
                """.trimIndent()),
                ty("What does this print?", "site", "Group 2 is the second (\\w+) which matches site.", """
                    import re
                    print(re.search(r"(\w+)@(\w+)", "mail bob@site now").group(2))
                """.trimIndent()),
                mc("What does this print?", "['ab', 'ac', 'ad']", "['a', 'a', 'a']", "['ab', 'ac']", "['ba', 'ca']",
                    why = "Each a is followed by any one character, giving ab, ac and ad.",
                    code = """
                    import re
                    print(re.findall(r"a.", "abacad"))
                """.trimIndent()),
                mc("Why write patterns as raw strings like r'\\d'?", "So Python does not treat backslashes as escapes", "To make them run faster", "Because re needs the letter r", "To make them case-insensitive",
                    why = "Raw strings pass the backslash through unchanged.")
            )
        ),
        Lesson(
            "Testing & Recursion", 20,
            "Testing means checking code automatically. The simplest tool is assert: assert add(2, 3) == 5 does nothing if true and raises AssertionError if false.\n\nunittest (built in) groups checks in a TestCase class with methods like assertEqual. pytest is a popular add-on: write functions named test_something with plain assert and run pytest. Test normal cases and edge cases such as empty input and zero.\n\nRecursion is a function calling itself on a smaller problem. It needs a base case that stops, and a recursive case that moves closer to it. Without a base case you get RecursionError.\n\nFor sorting, sorted(list) returns a new sorted list, while list.sort() sorts in place and returns None. Both accept key= and reverse=True.",
            """
            def factorial(n):
                if n <= 1:
                    return 1
                return n * factorial(n - 1)

            def test_factorial():
                assert factorial(1) == 1
                assert factorial(5) == 120

            test_factorial()
            print("all tests passed")

            nums = [5, 2, 9, 1]
            print(sorted(nums), sorted(nums, reverse=True))
            print(nums)
            """.trimIndent(),
            listOf(
                ty("What does this print?", "24", "4 * 3 * 2 * 1 = 24.", """
                    def factorial(n):
                        if n <= 1:
                            return 1
                        return n * factorial(n - 1)
                    print(factorial(4))
                """.trimIndent()),
                mc("What does assert do when its condition is False?", "Raises AssertionError", "Prints False and continues", "Returns None", "Exits silently",
                    why = "assert stops the program with an AssertionError.")
            ),
            simple = "Recursion is like Russian nesting dolls: open one doll and find a smaller doll, until you reach the tiny one that does not open. Tests are like a checklist you tick after baking to make sure the cake is right. In code, a function calls itself on a smaller piece, and assert checks your promises.",
            quiz = listOf(
                ty("What does this print?", "10", "f(4) = 4 + 3 + 2 + 1 + 0.", """
                    def f(n):
                        if n == 0:
                            return 0
                        return n + f(n - 1)
                    print(f(4))
                """.trimIndent()),
                ty("What does this print?", "8", "The Fibonacci numbers are 0, 1, 1, 2, 3, 5, 8, so fib(6) is 8.", """
                    def fib(n):
                        if n < 2:
                            return n
                        return fib(n - 1) + fib(n - 2)
                    print(fib(6))
                """.trimIndent()),
                mc("What does this print?", "None", "[1, 2, 3]", "[3, 1, 2]", "An error",
                    why = "sort() changes the list in place and returns None.",
                    code = """
                    nums = [3, 1, 2]
                    result = nums.sort()
                    print(result)
                """.trimIndent()),
                mc("What must every recursive function have to avoid RecursionError?", "A base case", "A global variable", "A loop", "A decorator",
                    why = "The base case is the stopping point of the chain of calls.")
            )
        )
    ),
    extra = listOf(
        mc("Which keyword defines a function?", "def", "func", "function", "fn", why = "Python uses def."),
        mc("What is len('hello')?", "5", "4", "6", "Error", why = "hello has five characters."),
        mc("Which of these types is immutable?", "tuple", "list", "dict", "set", why = "Tuples cannot be changed after creation."),
        ty("What does this print?", "3", "// is floor division.", "print(10 // 3)"),
        ty("What does this print?", "5", "The braces hold an expression that is calculated first.", "print(f\"{2 + 3}\")"),
        mc("Which module reads and writes JSON?", "json", "jsn", "csv", "pickle2", why = "The json module has dumps and loads."),
        mc("Which command installs a package?", "pip install", "python get", "import install", "pkg run", why = "pip install downloads packages from PyPI."),
        mc("Which status code means OK?", "200", "404", "500", "301", why = "200 means the request succeeded."),
        ty("What does this print?", "3", "split() cuts on whitespace into three words.", "print(len('a b c'.split()))"),
        ty("What does this print?", "7", "abs(-4) is 4 and max(1, 3) is 3.", "print(abs(-4) + max(1, 3))")
    )
)
