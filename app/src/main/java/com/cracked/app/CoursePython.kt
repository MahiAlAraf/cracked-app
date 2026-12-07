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
            )
        )
    ),
    extra = listOf(
        mc("Which keyword defines a function?", "def", "func", "function", "fn", why = "Python uses def."),
        mc("What is len('hello')?", "5", "4", "6", "Error", why = "hello has five characters."),
        mc("Which of these types is immutable?", "tuple", "list", "dict", "set", why = "Tuples cannot be changed after creation."),
        ty("What does this print?", "3", "// is floor division.", "print(10 // 3)")
    )
)
