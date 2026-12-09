package com.cracked.app

internal fun kotlinCourse() = Course(
    id = "kotlin",
    name = "Kotlin",
    tagline = "Modern, concise, null-safe",
    lessons = listOf(
        Lesson(
            "Hello & Variables", 5,
            "Every Kotlin program starts at fun main(). val declares a read-only variable that cannot be reassigned, and var declares a variable you can change.\n\nKotlin infers types, so val age = 20 is an Int. You can also write the type yourself: val name: String = 'Sam'. Common types are Int, Double, Boolean, Char and String.\n\nString templates let you put a variable inside a string: you write a dollar sign in front of the variable name. In this course the samples join text with + instead, which always works.\n\nprintln prints a value and moves to a new line, while print stays on the same line.",
            """
            fun main() {
                val name = "Sam"
                var score = 10
                score += 5
                println(name + " has " + score)
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "9", "x starts at 4, then becomes 4 * 2 + 1 = 9.", """
                    var x = 4
                    x = x * 2 + 1
                    println(x)
                """.trimIndent()),
                mc("Which keyword declares a variable that cannot be reassigned?", "val", "var", "let", "final var", why = "val is read-only after the first assignment; var can change.")
            ),
            simple = "Think of a variable as a labeled jar. With val you seal the jar after filling it, and with var you leave the lid off so you can swap what is inside. println is like reading the label out loud so everyone hears it.",
            quiz = listOf(
                mc("Does this compile?", "No, val cannot be reassigned", "Yes, it prints 2", "Yes, it prints 1", "Only with a warning", why = "count is a val, so count += 1 is rejected by the compiler.", code = """
                    val count = 1
                    count += 1
                    println(count)
                """.trimIndent()),
                ty("What does this print?", "3", "Both operands are Int, so the division is an integer division: 7 / 2 = 3.", """
                    val a = 7
                    val b = 2
                    println(a / b)
                """.trimIndent()),
                ty("What does this print?", "3.5", "One operand is a Double, so the result is a Double.", """
                    val d = 7 / 2.0
                    println(d)
                """.trimIndent()),
                mc("What type does Kotlin infer for val x = 3.14 ?", "Double", "Float", "Int", "Decimal", why = "Decimal literals are Double unless you add an f suffix.")
            )
        ),
        Lesson(
            "Conditions & when", 5,
            "if is an expression in Kotlin, so it can give back a value: val big = if (a > b) a else b. That is why Kotlin has no ternary operator.\n\nwhen replaces switch. Each branch uses an arrow, you can list several values with commas, test ranges with in, and finish with else.\n\nwhen without an argument works like an if / else if chain, where every branch is a condition.\n\n== compares contents (it calls equals), while === checks whether two references are the very same object.",
            """
            fun main() {
                val score = 85
                val grade = when {
                    score >= 90 -> "A"
                    score >= 80 -> "B"
                    else -> "C"
                }
                println(grade)
                val label = if (score % 2 == 0) "even" else "odd"
                println(label)
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "mid", "n is 3, which matches the branch 3, 4.", """
                    val n = 3
                    val r = when (n) {
                        1, 2 -> "low"
                        3, 4 -> "mid"
                        else -> "high"
                    }
                    println(r)
                """.trimIndent()),
                mc("Which Kotlin keyword takes the place of switch?", "when", "match", "case", "select", why = "when is the Kotlin multi-way branch.")
            ),
            simple = "A when is like a vending machine panel: you press one button and exactly one snack drops out. if works the same way as a fork in the road, and in Kotlin the road you pick can hand you a value to keep.",
            quiz = listOf(
                ty("What does this print?", "b", "7 is not in 1..5 but it is in 6..10.", """
                    val x = 7
                    val r = when (x) {
                        in 1..5 -> "a"
                        in 6..10 -> "b"
                        else -> "c"
                    }
                    println(r)
                """.trimIndent()),
                mc("Does this compile?", "No, when used as an expression needs an else branch", "Yes, r is null for 5", "Yes, r is an empty string", "Only if n is a var", why = "When when gives a value it must cover every case, usually with else.", code = """
                    val n = 5
                    val r = when (n) {
                        1 -> "one"
                        2 -> "two"
                    }
                """.trimIndent()),
                ty("What does this print?", "true", "== compares the contents of strings, and both are hi.", """
                    val a = "hi"
                    val b = "h" + "i"
                    println(a == b)
                """.trimIndent()),
                mc("For two Strings, what does == compare?", "Their contents", "Their memory addresses", "Only their lengths", "Only their first letters", why = "In Kotlin == calls equals. Use === to compare identity.")
            )
        ),
        Lesson(
            "Loops & Ranges", 8,
            "for (i in 1..5) walks through a range, and 1..5 includes both ends. Use 1 until 5 to leave out the end, 5 downTo 1 to count backwards, and step to skip values.\n\nYou can loop over any collection with for (item in list). while and do-while repeat while a condition holds; do-while always runs at least once.\n\nbreak leaves the loop and continue jumps to the next round. If you try to count up with 5..1 the range is simply empty.",
            """
            fun main() {
                var sum = 0
                for (i in 1..5) {
                    sum += i
                }
                println(sum)
                for (i in 10 downTo 1 step 3) {
                    print(i.toString() + " ")
                }
                println()
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "6", "1 until 4 is 1, 2, 3 and their sum is 6.", """
                    var s = 0
                    for (i in 1 until 4) {
                        s += i
                    }
                    println(s)
                """.trimIndent()),
                mc("Which numbers does 1 until 5 produce?", "1, 2, 3, 4", "1, 2, 3, 4, 5", "2, 3, 4", "0, 1, 2, 3, 4", why = "until excludes the end value.")
            ),
            simple = "A loop is like walking laps around a track. for says do exactly these laps, while says keep going until the whistle blows, and break means you leave the track early. A range such as 1..5 is just the list of lap numbers.",
            quiz = listOf(
                ty("What does this print?", "3", "0..10 step 5 gives 0, 5, 10, so the body runs three times.", """
                    var count = 0
                    for (i in 0..10 step 5) {
                        count++
                    }
                    println(count)
                """.trimIndent()),
                ty("What does this print?", "12", "i goes 0, 4, 8, 12. At 12 the condition i < 10 is false.", """
                    var i = 0
                    while (i < 10) {
                        i += 4
                    }
                    println(i)
                """.trimIndent()),
                mc("What does this print?", "13", "123", "1345", "134", why = "2 is skipped by continue, and at 4 the loop stops with break before printing it.", code = """
                    for (i in 1..5) {
                        if (i == 2) continue
                        if (i == 4) break
                        print(i)
                    }
                """.trimIndent()),
                mc("What does for (i in 5..1) { print(i) } do?", "Nothing, the range is empty", "Prints 54321", "Does not compile", "Throws an exception", why = "A range counts upward only. Use 5 downTo 1 to go backwards.")
            )
        ),
        Lesson(
            "Functions", 10,
            "Functions are declared with fun, parameters are written name: Type, and the return type comes after the parentheses. A function with no useful result returns Unit.\n\nParameters can have default values, and callers can pass arguments by name, which makes calls easy to read and lets you skip parameters in the middle.\n\nA function whose body is a single expression can be written with an equals sign: fun square(x: Int) = x * x. The return type is inferred.\n\nParameters are read-only inside the function. vararg lets a function accept any number of arguments of one type.",
            """
            fun greet(name: String, greeting: String = "Hello"): String {
                return greeting + ", " + name
            }

            fun square(x: Int) = x * x

            fun main() {
                println(greet("Sam"))
                println(greet(greeting = "Hi", name = "Ana"))
                println(square(6))
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "15", "b is not passed, so it uses its default of 10: 5 + 10 = 15.", """
                    fun add(a: Int, b: Int = 10) = a + b
                    println(add(5))
                """.trimIndent()),
                mc("What does a function that declares no return type return?", "Unit", "void", "null", "Nothing", why = "Unit is Kotlin's 'no meaningful value' type.")
            ),
            simple = "A function is like a recipe card: you give it the ingredients (parameters) and it hands back a dish (the result). Default values are like a recipe that says 'add salt unless told otherwise', and named arguments let you say exactly which ingredient is which.",
            quiz = listOf(
                ty("What does this print?", "129", "a = 1, b keeps its default 2, c = 9, so the result is 100 + 20 + 9.", """
                    fun f(a: Int, b: Int = 2, c: Int = 3) = a * 100 + b * 10 + c
                    println(f(1, c = 9))
                """.trimIndent()),
                mc("Does this compile?", "No, Int is not a String", "Yes, r holds 8", "Yes, r holds the text 8", "Only with a cast", why = "twice returns an Int, which cannot be stored in a String variable.", code = """
                    fun twice(x: Int) = x * 2
                    fun main() {
                        val r: String = twice(4)
                    }
                """.trimIndent()),
                ty("What does this print?", "10", "vararg collects the arguments into an array: 1 + 2 + 3 + 4.", """
                    fun total(vararg n: Int) = n.sum()
                    println(total(1, 2, 3, 4))
                """.trimIndent()),
                mc("Does this compile?", "No, parameters are read-only", "Yes, x becomes 6", "Yes, but only for Int", "Only inside main", why = "Function parameters behave like val, so you cannot assign to them.", code = """
                    fun inc(x: Int) {
                        x = x + 1
                    }
                """.trimIndent())
            )
        ),
        Lesson(
            "Null Safety", 10,
            "In Kotlin a normal type such as String can never hold null. To allow null you add a question mark: String?. This moves most null crashes from runtime to compile time.\n\nThe safe call a?.length gives null instead of crashing when a is null. The Elvis operator a ?: b gives b when a is null. The not-null assertion a!! throws a NullPointerException if a is null, so use it rarely.\n\nlet is handy with safe calls: name?.let { ... } runs the block only when name is not null, and inside it the value is called it.\n\nAfter a null check such as if (a != null), Kotlin smart-casts a to the non-null type.",
            """
            fun main() {
                var name: String? = "Kotlin"
                println(name?.length)
                name = null
                println(name?.length)
                println(name ?: "unknown")
                name?.let { println("got " + it) }
                val len: Int = name?.length ?: 0
                println(len)
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "none", "s is null, so the Elvis operator supplies the default.", """
                    val s: String? = null
                    println(s ?: "none")
                """.trimIndent()),
                mc("What does the safe call ?. do when the receiver is null?", "Gives null instead of crashing", "Throws an exception", "Gives an empty string", "Gives 0", why = "a?.b evaluates to null when a is null.")
            ),
            simple = "A nullable value is like a gift box that might be empty. The safe call ?. is peeking in carefully and getting 'nothing' if it is empty, ?: is your backup gift when the box is empty, and !! is shaking the box and shouting that it must have something, which blows up if it does not.",
            quiz = listOf(
                ty("What does this print?", "6", "x is null, so y becomes 5, and y + 1 is 6.", """
                    val x: Int? = null
                    val y = x ?: 5
                    println(y + 1)
                """.trimIndent()),
                mc("What happens when this runs?", "Throws NullPointerException", "Prints 0", "Prints null", "Does not compile", why = "!! asserts the value is not null and throws if it is.", code = """
                    val s: String? = null
                    println(s!!.length)
                """.trimIndent()),
                mc("Does this compile?", "No, s may be null so s.length is not allowed", "Yes, it prints 2", "Yes, it prints null", "Only with a warning", why = "Use s?.length or check for null first.", code = """
                    val s: String? = "hi"
                    println(s.length)
                """.trimIndent()),
                ty("What does this print?", "14", "1 + 10 (for the null) + 3 = 14.", """
                    val list: List<Int?> = listOf(1, null, 3)
                    var sum = 0
                    for (v in list) {
                        sum += v ?: 10
                    }
                    println(sum)
                """.trimIndent())
            )
        ),
        Lesson(
            "Classes & Objects", 10,
            "A class is declared with class. Parameters of the primary constructor marked val or var become properties right away: class Player(val name: String, var score: Int = 0).\n\nYou create an object by calling the class like a function, with no new keyword: Player('Sam').\n\nAn init block runs when an object is created, in the order it appears with the property initializers. Secondary constructors are written with the constructor keyword.\n\nProperties can have custom getters, and functions inside a class are called members.",
            """
            class Player(val name: String, var score: Int = 0) {
                var level = 1

                init {
                    println("Created " + name)
                }

                fun addScore(points: Int) {
                    score += points
                    if (score >= 100) level++
                }
            }

            fun main() {
                val p = Player("Sam")
                p.addScore(120)
                println(p.score.toString() + " " + p.level)
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "12", "area() multiplies 3 by 4.", """
                    class Box(val w: Int, val h: Int) {
                        fun area() = w * h
                    }
                    println(Box(3, 4).area())
                """.trimIndent()),
                mc("How do you create an object of class Box in Kotlin?", "Box(3, 4)", "new Box(3, 4)", "Box.new(3, 4)", "create Box(3, 4)", why = "Kotlin has no new keyword; you call the constructor like a function.")
            ),
            simple = "A class is like a cookie cutter and an object is one cookie. The constructor is where you choose the flavor, and init is the little step that always happens as soon as the cookie is cut. Properties are the sprinkles stuck on each cookie.",
            quiz = listOf(
                ty("What does this print?", "xy", "init blocks run before the body of a secondary constructor.", """
                    class A {
                        init { print("x") }
                        constructor() { print("y") }
                    }
                    fun main() {
                        A()
                    }
                """.trimIndent()),
                mc("Does this compile?", "No, n is a val", "Yes, n becomes 2", "Yes, but it prints a warning", "Only inside the class", why = "A val property has no setter.", code = """
                    class P(val n: Int)
                    fun main() {
                        val p = P(1)
                        p.n = 2
                    }
                """.trimIndent()),
                ty("What does this print?", "2", "a and b point to the same object, so both inc() calls change one counter.", """
                    class Counter {
                        var count = 0
                        fun inc() { count++ }
                    }
                    val a = Counter()
                    val b = a
                    b.inc()
                    a.inc()
                    println(a.count)
                """.trimIndent()),
                mc("What does this print?", "10", "7", "0", "It does not compile", why = "The custom getter computes 2 * 5 each time area is read.", code = """
                    class Rect(val w: Int, val h: Int) {
                        val area: Int
                            get() = w * h
                    }
                    println(Rect(2, 5).area)
                """.trimIndent())
            )
        ),
        Lesson(
            "Inheritance, Interfaces & Abstract Classes", 12,
            "Kotlin classes are final by default. To allow inheritance mark the class open, and mark each overridable member open too. A subclass writes : Parent() and uses override.\n\nAn abstract class cannot be instantiated and may contain abstract members without a body that subclasses must implement.\n\nAn interface describes behavior. It can have abstract functions and also functions with default bodies. A class can extend only one class but implement many interfaces.\n\nsuper.method() calls the parent version.",
            """
            interface Speaker {
                fun speak(): String
            }

            abstract class Animal(val name: String) : Speaker {
                open fun describe() = name + " says " + speak()
            }

            class Dog(name: String) : Animal(name) {
                override fun speak() = "Woof"
            }

            fun main() {
                val a: Animal = Dog("Rex")
                println(a.describe())
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "B", "The overriding function in B is the one that runs.", """
                    open class A { open fun f() = "A" }
                    class B : A() { override fun f() = "B" }
                    println(B().f())
                """.trimIndent()),
                mc("Unless marked otherwise, Kotlin classes are...", "final (cannot be inherited)", "open", "abstract", "sealed", why = "You must write open to allow subclasses.")
            ),
            simple = "An interface is like a job description: it says what must be done but not how. An abstract class is a half-built house you must finish, and an open class is a finished house that you are allowed to renovate. override means 'I am doing this job my own way'.",
            quiz = listOf(
                ty("What does this print?", "base+child", "super.hi() calls the parent version, then the child adds text.", """
                    open class Base {
                        open fun hi() = "base"
                    }
                    class Child : Base() {
                        override fun hi() = super.hi() + "+child"
                    }
                    println(Child().hi())
                """.trimIndent()),
                mc("Does this compile?", "No, A is final so B cannot extend it", "Yes", "Only if B is abstract", "Only with a warning", why = "Add open to class A to allow inheritance.", code = """
                    class A
                    class B : A()
                """.trimIndent()),
                ty("What does this print?", "hi", "Interfaces can provide default function bodies.", """
                    interface Greeter {
                        fun hi() = "hi"
                    }
                    class G : Greeter
                    println(G().hi())
                """.trimIndent()),
                mc("How many classes and interfaces can one Kotlin class extend or implement?", "One class and any number of interfaces", "Any number of classes and interfaces", "One class and one interface", "No classes, only interfaces", why = "Kotlin has single class inheritance but multiple interface implementation.")
            )
        ),
        Lesson(
            "Data Classes, Enums & Sealed Classes", 15,
            "A data class is meant to hold data. The compiler writes toString, equals, hashCode, copy and componentN functions from the primary constructor properties.\n\ncopy lets you build a changed version: user.copy(age = 21). Two data objects with equal properties are equal with ==.\n\nAn enum class has a fixed set of constants such as RED and GREEN, each with name and ordinal (its position, starting at 0).\n\nA sealed class has a known, limited set of subclasses. A when over a sealed type needs no else branch because the compiler can check every case.",
            """
            data class User(val name: String, val age: Int)

            enum class Color { RED, GREEN, BLUE }

            sealed class Shape {
                class Circle(val r: Int) : Shape()
                class Square(val s: Int) : Shape()
            }

            fun area(shape: Shape): Int = when (shape) {
                is Shape.Circle -> 3 * shape.r * shape.r
                is Shape.Square -> shape.s * shape.s
            }

            fun main() {
                val u = User("Ana", 20)
                println(u)
                println(u.copy(age = 21))
                println(Color.GREEN.ordinal)
                println(area(Shape.Square(4)))
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "true", "Data classes compare their properties with ==.", """
                    data class P(val x: Int, val y: Int)
                    println(P(1, 2) == P(1, 2))
                """.trimIndent()),
                mc("Which function makes a modified copy of a data class instance?", "copy()", "clone()", "duplicate()", "with()", why = "copy() is generated for data classes and accepts named arguments.")
            ),
            simple = "A data class is like an ID card: it just holds facts, and two cards with the same facts count as the same person. An enum is a menu with only a few fixed choices. A sealed class is a menu where the restaurant promises there are no secret dishes, so the waiter can check every option.",
            quiz = listOf(
                ty("What does this print?", "7", "a.y is 2 and b.y is 5.", """
                    data class P(val x: Int, val y: Int)
                    val a = P(1, 2)
                    val b = a.copy(y = 5)
                    println(a.y + b.y)
                """.trimIndent()),
                mc("What does this print?", "Item(id=7)", "Item", "7", "Item@7", why = "A data class generates a readable toString.", code = """
                    data class Item(val id: Int)
                    println(Item(7))
                """.trimIndent()),
                ty("What does this print?", "2", "ordinal is the zero-based position: LOW 0, MID 1, HIGH 2.", """
                    enum class Level { LOW, MID, HIGH }
                    println(Level.HIGH.ordinal)
                """.trimIndent()),
                mc("Why does a when over a sealed class often need no else?", "The compiler knows every possible subclass", "else is always optional", "Sealed classes cannot be matched", "when ignores missing cases", why = "All direct subclasses are known, so the compiler can check that every case is covered.")
            )
        ),
        Lesson(
            "Collections", 15,
            "Kotlin has three main collections: List (ordered, duplicates allowed), Set (no duplicates) and Map (key to value pairs).\n\nlistOf, setOf and mapOf create read-only collections: you can read them but not add or remove. mutableListOf, mutableSetOf and mutableMapOf create ones you can change.\n\nIndex a list with list[0], and look up a map with map['key'], which gives null when the key is missing. Pairs are written key to value.\n\nRead-only does not mean immutable forever, it means the type gives no way to modify it.",
            """
            fun main() {
                val names = listOf("Ann", "Bob", "Cy")
                val nums = mutableListOf(1, 2, 3)
                nums.add(4)
                val set = setOf(1, 2, 2, 3)
                val ages = mapOf("Ann" to 20, "Bob" to 25)
                println(names[1])
                println(nums)
                println(set.size)
                println(ages["Bob"])
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "3", "A set drops the duplicates, leaving 1, 2, 3.", """
                    val s = setOf(1, 2, 2, 3, 3, 3)
                    println(s.size)
                """.trimIndent()),
                mc("What does listOf(1, 2, 3) return?", "A read-only List", "A list you can add to", "An array", "A Set", why = "Use mutableListOf when you need to add or remove items.")
            ),
            simple = "A list is a shopping list where order matters, a set is a stamp collection where you never keep two of the same, and a map is a phone book that finds a number from a name. listOf gives you a list written in pen, while mutableListOf gives you one written in pencil.",
            quiz = listOf(
                ty("What does this print?", "12", "m has keys a and b, a was changed to 10, so 10 + 2 = 12.", """
                    val m = mutableMapOf("a" to 1)
                    m["b"] = 2
                    m["a"] = 10
                    val total = m["a"]!! + m.size
                    println(total)
                """.trimIndent()),
                mc("Does this compile?", "No, List has no add function", "Yes, it adds 4", "Yes, but it is ignored", "Only for numbers", why = "listOf returns a read-only List. Use mutableListOf to add.", code = """
                    val list = listOf(1, 2, 3)
                    list.add(4)
                """.trimIndent()),
                ty("What does this print?", "null", "A missing key gives null.", """
                    val m = mapOf("x" to 1)
                    println(m["y"])
                """.trimIndent()),
                ty("What does this print?", "6", "After removing index 0 (the 5), the list is 6, 7.", """
                    val list = mutableListOf(5, 6, 7)
                    list.removeAt(0)
                    println(list[0])
                """.trimIndent())
            )
        ),
        Lesson(
            "Lambdas & Higher-order Functions", 15,
            "A lambda is a small function written in curly braces: { x: Int -> x * 2 }. Its last expression is its result.\n\nWhen a lambda has one parameter you may leave out its name and use it. If the lambda is the last argument, it can go outside the parentheses.\n\nA higher-order function takes a function as a parameter or returns one. A function type is written like (Int) -> Int, meaning takes an Int and gives an Int.\n\nLambdas can read and change variables from the surrounding code; this is called capturing.",
            """
            fun applyTwice(x: Int, f: (Int) -> Int): Int = f(f(x))

            fun main() {
                val double = { n: Int -> n * 2 }
                println(double(5))
                println(applyTwice(3, double))
                println(applyTwice(3) { it + 10 })
                val nums = listOf(1, 2, 3)
                nums.forEach { println(it * it) }
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "5", "The lambda adds its two parameters.", """
                    val add = { a: Int, b: Int -> a + b }
                    println(add(2, 3))
                """.trimIndent()),
                mc("In a lambda with exactly one parameter, what is its implicit name?", "it", "this", "param", "arg", why = "it is the default name of a single lambda parameter.")
            ),
            simple = "A lambda is like a sticky note with a tiny instruction on it, such as 'double the number'. A higher-order function is a helper who accepts your sticky note and follows it, maybe even twice. You can pass different notes to the same helper to get different jobs done.",
            quiz = listOf(
                ty("What does this print?", "18", "2 * 3 = 6, then 6 * 3 = 18.", """
                    fun twice(f: (Int) -> Int, x: Int) = f(f(x))
                    println(twice({ it * 3 }, 2))
                """.trimIndent()),
                mc("What is the type of f?", "(Int) -> Boolean", "(Int) -> Int", "Int -> Boolean", "(Boolean) -> Int", why = "It takes an Int and the comparison gives a Boolean.", code = """
                    val f = { x: Int -> x > 0 }
                """.trimIndent()),
                ty("What does this print?", "6", "The lambda runs for 1, 2, 3 and adds each to total.", """
                    fun repeatDo(n: Int, action: (Int) -> Unit) {
                        for (i in 1..n) action(i)
                    }
                    var total = 0
                    repeatDo(3) { total += it }
                    println(total)
                """.trimIndent()),
                mc("Does this compile?", "No, the lambda has two parameters but the type expects one", "Yes, it returns the sum", "Yes, it returns 0", "Only with it", why = "The declared type (Int) -> Int allows exactly one parameter.", code = """
                    val f: (Int) -> Int = { a, b -> a + b }
                """.trimIndent())
            )
        ),
        Lesson(
            "Collection Operations", 16,
            "Collections come with many functions that take lambdas. map builds a new list by transforming each element, and filter keeps only the elements that match.\n\nfold starts from an initial value and combines every element into one result: fold(0) { acc, n -> acc + n }. sum, count, any and all are shortcuts for common cases.\n\nsortedBy orders elements by a key and groupBy builds a map from a key to the list of matching elements.\n\nThese functions do not change the original collection; they return new ones. You can chain them in a pipeline.",
            """
            fun main() {
                val nums = listOf(5, 3, 8, 1, 4)
                println(nums.filter { it > 3 })
                println(nums.map { it * 2 })
                println(nums.sortedBy { -it })
                println(nums.fold(0) { acc, n -> acc + n })
                val words = listOf("apple", "avocado", "banana")
                println(words.groupBy { it.first() })
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "6", "The even numbers are 2 and 4, and 2 + 4 = 6.", """
                    val r = listOf(1, 2, 3, 4).filter { it % 2 == 0 }
                    println(r.sum())
                """.trimIndent()),
                mc("What does map return?", "A new list with the lambda applied to every element", "The original list changed in place", "Only the first match", "A single number", why = "map transforms each element and collects the results.")
            ),
            simple = "Picture a factory conveyor belt: filter is a worker who removes the broken items, map is a worker who paints each item, and fold is the packer who squeezes everything into one box at the end. groupBy is sorting the items into labeled bins.",
            quiz = listOf(
                ty("What does this print?", "24", "The running product is 1, 2, 6, 24.", """
                    val r = listOf(1, 2, 3, 4).fold(1) { acc, n -> acc * n }
                    println(r)
                """.trimIndent()),
                mc("What does this print?", "[30, 40, 50]", "[3, 4, 5]", "[10, 20, 30, 40, 50]", "[30, 40]", why = "filter keeps 3, 4, 5, then map multiplies each by 10.", code = """
                    println(listOf(1, 2, 3, 4, 5).filter { it > 2 }.map { it * 10 })
                """.trimIndent()),
                ty("What does this print?", "2", "The keys are the lengths 1 and 2, so the map has 2 groups.", """
                    val g = listOf("a", "bb", "cc", "d").groupBy { it.length }
                    println(g.size)
                """.trimIndent()),
                ty("What does this print?", "true", "All of 2, 4 and 6 are even.", """
                    println(listOf(2, 4, 6).all { it % 2 == 0 })
                """.trimIndent())
            )
        ),
        Lesson(
            "Extension & Scope Functions", 16,
            "An extension function adds a function to an existing class without changing it: fun String.shout() = this.uppercase() + '!'. Inside it, this is the receiver object.\n\nScope functions run a block of code on an object. let and also give the object as it; apply, run and with give it as this.\n\napply and also return the object itself, while let, run and with return the result of the block.\n\nTypical uses: apply to configure an object, let for null checks (x?.let { }), also for side effects like logging, and with to work on one object several times.",
            """
            fun String.shout() = this.uppercase() + "!"

            class Person {
                var name = ""
                var age = 0
            }

            fun main() {
                println("hey".shout())
                val p = Person().apply {
                    name = "Ana"
                    age = 20
                }
                val len = p.name.let { it.length }
                println(len)
                p.also { println("Logging " + it.name) }
                val text = with(p) { name + " " + age }
                println(text)
                println(p.run { age + 1 })
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "10", "In the extension, this is the Int 5.", """
                    fun Int.double() = this * 2
                    println(5.double())
                """.trimIndent()),
                mc("Which scope function returns the receiver object itself and uses this inside?", "apply", "let", "run", "with", why = "apply is used to configure an object and gives the object back.")
            ),
            simple = "An extension function is like giving someone a new skill badge without rebuilding them. Scope functions are different ways of saying 'while I am holding this object, do these things': apply hands the object back when finished, while let hands you the result of your work.",
            quiz = listOf(
                ty("What does this print?", "7", "let returns the lambda result: 6 + 1.", """
                    val r = "kotlin".let { it.length + 1 }
                    println(r)
                """.trimIndent()),
                mc("What does this print?", "ab", "Unit", "StringBuilder", "Nothing, it does not compile", why = "apply returns the StringBuilder itself, which prints as ab.", code = """
                    val sb = StringBuilder().apply {
                        append("a")
                        append("b")
                    }
                    println(sb)
                """.trimIndent()),
                mc("Does this compile?", "No, twice is only defined for String", "Yes, it prints 10", "Yes, it prints 55", "Only with a cast", why = "An extension on String cannot be called on an Int.", code = """
                    fun String.twice() = this + this
                    println(5.twice())
                """.trimIndent()),
                ty("What does this print?", "3", "add(3) changes the list to size 3, and with returns the last expression, size.", """
                    val list = mutableListOf(1, 2)
                    val r = with(list) { add(3); size }
                    println(r)
                """.trimIndent())
            )
        ),
        Lesson(
            "Generics & Operator Overloading", 18,
            "Generics let one class or function work with many types. class Box<T>(val value: T) stores a value of any type T, and fun <T> firstOf(a: T, b: T): T is a generic function. Kotlin usually infers T for you.\n\nA type argument can be limited with a bound: fun <T : Comparable<T>> biggest(a: T, b: T).\n\nOperator overloading gives your own classes the usual symbols. You write a function with the operator keyword and a fixed name: plus for +, minus for -, times for *, get for [], compareTo for comparisons and unaryMinus for a leading minus.\n\nWithout the operator keyword the function exists but the symbol does not work.",
            """
            class Box<T>(val value: T) {
                fun get(): T = value
            }

            fun <T> firstOf(a: T, b: T): T = a

            data class Point(val x: Int, val y: Int) {
                operator fun plus(o: Point) = Point(x + o.x, y + o.y)
            }

            fun main() {
                val b = Box(42)
                println(b.get() + 1)
                println(firstOf("a", "b"))
                println(Point(1, 2) + Point(3, 4))
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "hi", "Wrapper<String> holds the text hi.", """
                    class Wrapper<T>(val item: T)
                    println(Wrapper("hi").item)
                """.trimIndent()),
                mc("What must you write so that a + b works for your own class?", "operator fun plus(...)", "fun add(...)", "override fun +(...)", "infix fun plus(...)", why = "The function must be named plus and be marked operator.")
            ),
            simple = "A generic box is like a lunchbox that can carry any food, but once you pack a sandwich the box knows it holds a sandwich. Operator overloading is teaching your own things how to react to the plus sign, like teaching two Lego towers how to join when someone says 'add them'.",
            quiz = listOf(
                ty("What does this print?", "12", "V(3) * 4 calls times, giving V(12).", """
                    data class V(val n: Int) {
                        operator fun times(k: Int) = V(n * k)
                    }
                    println((V(3) * 4).n)
                """.trimIndent()),
                mc("Does this compile?", "No, plus is not marked operator", "Yes, s holds P(3)", "Yes, but it returns null", "Only for data classes", why = "The + symbol only works with a function marked operator.", code = """
                    class P(val x: Int) {
                        fun plus(o: P) = P(x + o.x)
                    }
                    val s = P(1) + P(2)
                """.trimIndent()),
                ty("What does this print?", "2", "first is false, so the second argument is chosen.", """
                    fun <T> pick(a: T, b: T, first: Boolean): T = if (first) a else b
                    println(pick(1, 2, false))
                """.trimIndent()),
                ty("What does this print?", "40", "Grid()[4] calls get(4), which returns 4 * 10.", """
                    class Grid {
                        operator fun get(i: Int) = i * 10
                    }
                    println(Grid()[4])
                """.trimIndent())
            )
        ),
        Lesson(
            "Exceptions & Result", 18,
            "Kotlin has no checked exceptions. You throw with throw and handle with try / catch / finally. Like if, try is an expression, so it can give a value.\n\nfinally always runs, whether or not an exception happened. error('message') throws IllegalStateException, and toInt() throws NumberFormatException on bad text.\n\nSafer alternatives: toIntOrNull gives null for bad text, and runCatching { ... } wraps the outcome in a Result.\n\nA Result offers isSuccess, isFailure, getOrNull, getOrDefault, getOrElse and exceptionOrNull, so you can handle failure without try / catch.",
            """
            fun parse(s: String): Int {
                return try {
                    s.toInt()
                } catch (e: NumberFormatException) {
                    -1
                } finally {
                    println("parsed " + s)
                }
            }

            fun main() {
                println(parse("12"))
                println(parse("abc"))
                val zero = 0
                val r = runCatching { 10 / zero }
                println(r.isFailure)
                println(r.getOrDefault(0))
                println(r.getOrNull())
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "42", "No exception happens, so the try value is used.", """
                    val r = try { "42".toInt() } catch (e: Exception) { 0 }
                    println(r)
                """.trimIndent()),
                mc("What does toIntOrNull() return for the text abc?", "null", "0", "-1", "It throws", why = "The OrNull variant gives null instead of throwing.")
            ),
            simple = "An exception is like a smoke alarm: something went wrong and everyone is told. try is the safe room where you test something risky, catch is the fire fighter who deals with it, and finally is the cleanup you always do afterwards. runCatching puts the result in a gift bag that says either 'worked' or 'failed'.",
            quiz = listOf(
                ty("What does this print?", "7", "toInt fails, so the catch branch gives 7.", """
                    val v = try {
                        "x".toInt()
                    } catch (e: NumberFormatException) {
                        7
                    }
                    println(v)
                """.trimIndent()),
                mc("What is printed, line by line?", "a, b, c", "a, c", "a, b", "b, c", why = "a prints, the throw jumps to catch which prints b, then finally prints c.", code = """
                    try {
                        println("a")
                        throw IllegalStateException("boom")
                    } catch (e: Exception) {
                        println("b")
                    } finally {
                        println("c")
                    }
                """.trimIndent()),
                ty("What does this print?", "-1", "1x is not a number, so toIntOrNull gives null and Elvis supplies -1.", """
                    println("1x".toIntOrNull() ?: -1)
                """.trimIndent()),
                ty("What does this print?", "bad", "error(...) throws IllegalStateException with that message, which runCatching captures.", """
                    val r = runCatching { error("bad") }
                    println(r.exceptionOrNull()?.message)
                """.trimIndent())
            )
        ),
        Lesson(
            "Objects, Companions & Delegation", 18,
            "An object declaration creates a class with exactly one instance (a singleton): object Logger { fun log(...) }. You call Logger.log(...) directly.\n\nA companion object inside a class holds members that belong to the class itself, similar to static in Java: User.make('a').\n\nDelegation lets another object do the work. Class delegation uses by: class Cat(s: Sound) : Sound by s forwards the interface calls to s. Property delegation uses by too.\n\nby lazy runs its block the first time the property is read and remembers the result, which is perfect for expensive setup.",
            """
            object Logger {
                fun log(msg: String) = println("LOG: " + msg)
            }

            class User(val name: String) {
                companion object {
                    var created = 0
                    fun make(name: String): User {
                        created++
                        return User(name)
                    }
                }
            }

            class Config {
                val heavy: String by lazy {
                    println("computing")
                    "ready"
                }
            }

            fun main() {
                Logger.log("start")
                User.make("a")
                User.make("b")
                println(User.created)
                val c = Config()
                println(c.heavy)
                println(c.heavy)
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "2", "There is one shared Counter, and it was incremented twice.", """
                    object Counter { var n = 0 }
                    Counter.n++
                    Counter.n++
                    println(Counter.n)
                """.trimIndent()),
                mc("What does by lazy do?", "Runs the initializer on first access and remembers the result", "Runs the initializer on every access", "Runs it in a new thread", "Delays the program start", why = "The value is computed once, the first time it is needed.")
            ),
            simple = "An object is like the one school bell: there is only ever one and everybody uses the same one. A companion object is the notice board on the school building itself rather than on any student. by lazy is like cooking dinner only when the first person is hungry, and then keeping the leftovers for everyone else.",
            quiz = listOf(
                ty("What does this print?", "6", "A.id() is called on the class itself and returns 5.", """
                    class A {
                        companion object {
                            fun id() = 5
                        }
                    }
                    println(A.id() + 1)
                """.trimIndent()),
                mc("What does this print?", "init 3 then 3", "init 3 then init 3", "3 then 3", "It does not compile", why = "The lazy block runs once on the first read, and the value 3 is reused.", code = """
                    val x: Int by lazy {
                        print("init ")
                        3
                    }
                    println(x)
                    println(x)
                """.trimIndent()),
                mc("How many instances does an object declaration have?", "Exactly one", "One per call", "Zero until new is used", "As many as you create", why = "An object is a singleton created by the language.")
                ,
                ty("What does this print?", "meow", "Cat forwards make() to the Meow object it was given.", """
                    interface Sound { fun make(): String }
                    class Meow : Sound { override fun make() = "meow" }
                    class Cat(s: Sound) : Sound by s
                    println(Cat(Meow()).make())
                """.trimIndent())
            )
        ),
        Lesson(
            "Coroutines Basics", 20,
            "Coroutines let you write asynchronous code that looks like normal code. They come from the kotlinx.coroutines library, which Android projects add as a dependency.\n\nA suspend function can pause without blocking its thread, and can only be called from another suspend function or from a coroutine. delay is a suspend function that waits without blocking.\n\nlaunch starts a coroutine and returns a Job; async starts one that returns a Deferred, and await gets its result. runBlocking starts a coroutine and blocks the current thread until it finishes, which is mostly for main and tests.\n\nDispatchers choose the thread: Main for the UI, IO for disk and network, Default for heavy computing.",
            """
            import kotlinx.coroutines.*

            suspend fun fetch(n: Int): Int {
                delay(100)
                return n * 2
            }

            fun main() = runBlocking {
                val a = async { fetch(1) }
                val b = async { fetch(2) }
                println(a.await() + b.await())
                launch(Dispatchers.Default) {
                    println("working")
                }.join()
                println("done")
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "42", "await returns the value computed by async.", """
                    fun main() = runBlocking {
                        val d = async { 20 + 22 }
                        println(d.await())
                    }
                """.trimIndent()),
                mc("Which keyword marks a function that can pause without blocking a thread?", "suspend", "async", "lazy", "inline", why = "suspend functions can be paused and resumed by the coroutine system.")
            ),
            simple = "A coroutine is like a waiter who takes your order, goes to do other tables while the kitchen cooks, and comes back when the food is ready, instead of standing frozen at the kitchen door. suspend marks the moments where the waiter can walk away, and launch and async are ways of hiring more waiters.",
            quiz = listOf(
                mc("In what order is text printed?", "A, then B", "B, then A", "Only A", "Only B", why = "launch pauses for 100 ms inside its coroutine, while the parent keeps going and prints A first.", code = """
                    runBlocking {
                        launch {
                            delay(100)
                            println("B")
                        }
                        println("A")
                    }
                """.trimIndent()),
                mc("What is the difference between launch and async?", "async returns a Deferred holding a result, launch returns a Job", "launch returns a result, async does not", "async runs on the main thread only", "There is no difference", why = "Use async when you need a value back and await it."),
                ty("What does this print?", "12", "The two async blocks give 3 and 4, and 3 * 4 = 12.", """
                    val r = runBlocking {
                        val x = async { 3 }
                        val y = async { 4 }
                        x.await() * y.await()
                    }
                    println(r)
                """.trimIndent()),
                mc("Does this compile?", "No, a suspend function can only be called from a coroutine or another suspend function", "Yes, it prints 1", "Yes, but it prints nothing", "Only on Android", why = "main is a normal function, so it cannot call load directly. Wrap the call in runBlocking.", code = """
                    suspend fun load() = 1
                    fun main() {
                        println(load())
                    }
                """.trimIndent())
            )
        ),
        Lesson(
            "Flow & Sequences", 20,
            "A Sequence computes its elements lazily. Operations such as map and filter do nothing until a terminal operation like toList, first or count asks for results, and elements travel through the whole pipeline one at a time.\n\nsequenceOf and generateSequence build sequences, and asSequence turns a collection into one. Sequences help on big data or when you only need the first few results.\n\nA Flow is the coroutine version: a cold stream of values over time. Inside flow { } you call emit(value). The flow does not start until a terminal operator such as collect runs.\n\nFlows have map and filter too, and they are widely used on Android for data that changes, such as database updates.",
            """
            import kotlinx.coroutines.*
            import kotlinx.coroutines.flow.*

            fun numbers(): Flow<Int> = flow {
                for (i in 1..3) {
                    delay(100)
                    emit(i)
                }
            }

            fun main() = runBlocking {
                numbers()
                    .map { it * 10 }
                    .collect { println(it) }
                val seq = sequenceOf(1, 2, 3, 4, 5)
                    .filter { it % 2 == 1 }
                    .map { it * it }
                println(seq.toList())
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "20", "The sequence doubles to 2, 4, 6, 8, and the sum is 20.", """
                    val s = sequenceOf(1, 2, 3, 4).map { it * 2 }.toList()
                    println(s.sum())
                """.trimIndent()),
                mc("Which function sends a value from inside a flow builder?", "emit", "send", "yield", "push", why = "flow { emit(x) } produces values for the collector.")
            ),
            simple = "A list is a full tray of cookies baked all at once. A sequence is a baker who bakes one cookie only when you ask for it, so if you only want one cookie there is no wasted work. A flow is a conveyor belt of cookies arriving over time, and nothing moves until somebody stands at the end and starts collecting.",
            quiz = listOf(
                mc("What is printed?", "start, then m1 2 on one line", "m1 m2 m3 on one line, then start, then 2", "m1 start 2", "Only start", why = "map is lazy. first() needs only one element, so only the first one is mapped, after start is printed.", code = """
                    val s = sequenceOf(1, 2, 3).map {
                        print("m" + it + " ")
                        it * 2
                    }
                    println("start")
                    println(s.first())
                """.trimIndent()),
                ty("What does this print?", "16", "The sequence is 1, 2, 4, 8, 16, and last of the first five is 16.", """
                    val r = generateSequence(1) { it * 2 }.take(5).last()
                    println(r)
                """.trimIndent()),
                mc("When does the code inside a flow { } builder start running?", "When a terminal operator such as collect is called", "When the flow is created", "When the app starts", "Never until emit is called outside", why = "Flows are cold: they run per collector."),
                ty("What does this print?", "3", "The multiples of 3 up to 10 are 3, 6 and 9.", """
                    val r = (1..10).asSequence().filter { it % 3 == 0 }.count()
                    println(r)
                """.trimIndent())
            )
        ),
        Lesson(
            "Testing & Idioms", 20,
            "Kotlin has built-in checks. require(condition) { message } validates arguments and throws IllegalArgumentException. check(condition) validates state and throws IllegalStateException. assert only runs when assertions are enabled.\n\nFor tests use the kotlin.test library: mark a function with the Test annotation and call assertEquals(expected, actual), assertTrue, or assertFailsWith to check that an exception happens.\n\nDestructuring splits an object into variables: val (name, age) = user. It works with data classes, Pair and Triple, and you can ignore a part with an underscore.\n\nIdiomatic Kotlin prefers val, expressions over statements, safe calls over null checks, data classes for data, and collection functions over manual loops.",
            """
            data class User(val name: String, val age: Int)

            fun divide(a: Int, b: Int): Int {
                require(b != 0) { "b must not be zero" }
                return a / b
            }

            fun main() {
                val (name, age) = User("Ana", 20)
                println(name + " " + age)
                println(divide(8, 2))
                val result = runCatching { divide(1, 0) }
                println(result.exceptionOrNull()?.message)
                check(age > 0)
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "7", "Destructuring gives a = 3 and b = 4.", """
                    val (a, b) = Pair(3, 4)
                    println(a + b)
                """.trimIndent()),
                mc("Which function throws IllegalArgumentException when a condition on the arguments is false?", "require", "check", "assert", "verify", why = "require is for arguments; check is for state and throws IllegalStateException.")
            ),
            simple = "require and check are like a bouncer at the door: require refuses bad guests (arguments), while check stops the party when something inside has gone wrong. Destructuring is unpacking a gift box into separate items on the table. Tests are practice drills that tell you right away if your code still plays by the rules.",
            quiz = listOf(
                mc("Which exception does check(false) throw?", "IllegalStateException", "IllegalArgumentException", "NullPointerException", "AssertionError", why = "check signals a bad state; require signals a bad argument."),
                ty("What does this print?", "4", "The middle value is skipped with an underscore. x = 1, z = 3.", """
                    val (x, _, z) = Triple(1, 2, 3)
                    println(x + z)
                """.trimIndent()),
                ty("What does this print?", "true", "require throws IllegalArgumentException, which runCatching captures.", """
                    val n = 0
                    val r = runCatching { require(n > 0) }
                    println(r.exceptionOrNull() is IllegalArgumentException)
                """.trimIndent()),
                mc("In kotlin.test, which function checks that a block throws an exception?", "assertFailsWith", "assertEquals", "assertTrue", "assertNull", why = "assertFailsWith<Type> { ... } passes when the block throws that exception type.")
            )
        )
    ),
    extra = listOf(
        mc("What is the type of val n = 10 ?", "Int", "Double", "String", "Long", why = "Whole-number literals are Int by default."),
        ty("What does this print?", "1", "10 divided by 3 leaves remainder 1.", """
            println(10 % 3)
        """.trimIndent()),
        mc("Which symbol after a type makes it nullable?", "?", "!!", "&", "#", why = "String? can hold null, String cannot."),
        ty("What does this print?", "6", "Kotlin has 6 letters.", """
            println("Kotlin".length)
        """.trimIndent()),
        mc("Which line is the usual entry point of a Kotlin program?", "fun main()", "start()", "public void run()", "init main", why = "Execution starts at main."),
        mc("What does the Elvis operator ?: do?", "Gives a default when the left side is null", "Compares two strings", "Throws an exception", "Declares a nullable type", why = "name ?: 'none' gives none when name is null."),
        ty("What does this print?", "10", "x is greater than 1, so y is 10.", """
            val x = 2
            val y = if (x > 1) 10 else 20
            println(y)
        """.trimIndent()),
        mc("Which kind of class automatically gets toString, equals and copy?", "data class", "abstract class", "open class", "object", why = "The compiler generates them from the constructor properties."),
        ty("What does this print?", "123", "print does not add a newline, so the digits join.", """
            for (i in 1..3) print(i)
        """.trimIndent()),
        mc("Which function prints text and then starts a new line?", "println", "print", "echo", "write", why = "print stays on the same line; println ends it.")
    )
)
