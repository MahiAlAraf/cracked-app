package com.cracked.app

internal val PAGES_KOTLIN_2: Map<String, List<LessonPage>> = mapOf(
    "Inheritance, Interfaces & Abstract Classes" to listOf(
        LessonPage(
            title = "Inheritance: open and override",
            text = "Inheritance lets a new class reuse an existing one, like a child inheriting a family recipe and then tweaking it.\n\nIn Kotlin, classes are final by default, which means nobody can inherit from them. To allow it, mark the class open. Mark each function that may change as open too. The child writes : Parent() and uses override.\n\nTrace: Dog replaces sound(), so Dog().sound() gives the child version.\n\nOutput:\n\nWoof",
            code = """
                open class Animal {
                    open fun sound() = "..."
                }

                class Dog : Animal() {
                    override fun sound() = "Woof"
                }

                fun main() {
                    println(Dog().sound())
                }
            """.trimIndent(),
            titleBn = "ইনহেরিটেন্স: open এবং override",
            textBn = "ইনহেরিটেন্স (inheritance) মানে নতুন ক্লাস একটি পুরনো ক্লাসের জিনিস আবার ব্যবহার করে, যেন সন্তান পারিবারিক রেসিপি পেয়ে তাতে কিছু বদল আনে।\n\nKotlin এ ক্লাস ডিফল্টভাবে final, অর্থাৎ কেউ তা থেকে ইনহেরিট করতে পারে না। অনুমতি দিতে ক্লাসে open লেখো। যে ফাংশন বদলানো যাবে সেটিতেও open লেখো। চাইল্ড ক্লাস : Parent() লেখে এবং override ব্যবহার করে।\n\nধাপ: Dog, sound() কে বদলে দেয়, তাই Dog().sound() চাইল্ডের সংস্করণ দেয়।\n\nআউটপুট:\n\nWoof"
        ),
        LessonPage(
            title = "Abstract classes",
            text = "An abstract class is a half-built house. You cannot live in it directly, but it gives a frame that every finished house must complete.\n\nIt may contain abstract members with no body. Every subclass must implement them. You can also put normal, finished functions inside.\n\nTrace: Cat must write the missing piece itself, so it supplies speak(). describe() is already written in Animal and uses it.\n\nOutput:\n\nTom says Meow",
            code = """
                abstract class Animal(val name: String) {
                    abstract fun speak(): String
                    fun describe() = name + " says " + speak()
                }

                class Cat(name: String) : Animal(name) {
                    override fun speak() = "Meow"
                }

                fun main() {
                    println(Cat("Tom").describe())
                }
            """.trimIndent(),
            titleBn = "অ্যাবস্ট্রাক্ট ক্লাস",
            textBn = "অ্যাবস্ট্রাক্ট (abstract) ক্লাস হলো অর্ধেক বানানো বাড়ি। সরাসরি এতে থাকা যায় না, কিন্তু এটি একটি কাঠামো দেয় যা প্রতিটি সম্পূর্ণ বাড়িকে শেষ করতে হয়।\n\nএতে বডি ছাড়া abstract সদস্য থাকতে পারে। প্রতিটি সাবক্লাসকে সেগুলো লিখতে হয়। সাধারণ, সম্পূর্ণ ফাংশনও রাখা যায়।\n\nধাপ: Cat কে নিজে speak() দিতে হয়। describe() আগে থেকেই Animal এ লেখা আছে এবং সেটি speak() ব্যবহার করে।\n\nআউটপুট:\n\nTom says Meow"
        ),
        LessonPage(
            title = "Interfaces",
            text = "An interface is a job description. It says what must be done, not how. A class that signs the contract must do those jobs.\n\nAn interface can have abstract functions and also functions with a default body. A class can extend only one class but can implement many interfaces, separated by commas.\n\nTrace: G gets hi() for free from Greeter, while Robot overrides it.\n\nOutput:\n\nhi\nbeep",
            code = """
                interface Greeter {
                    fun hi() = "hi"
                }

                class G : Greeter

                class Robot : Greeter {
                    override fun hi() = "beep"
                }

                fun main() {
                    println(G().hi())
                    println(Robot().hi())
                }
            """.trimIndent(),
            titleBn = "ইন্টারফেস (interface)",
            textBn = "ইন্টারফেস হলো একটি কাজের বিবরণ। এটি বলে কী করতে হবে, কীভাবে নয়। যে ক্লাস চুক্তিতে সই করে তাকে সেই কাজগুলো করতেই হয়।\n\nইন্টারফেসে abstract ফাংশন এবং ডিফল্ট বডিসহ ফাংশন দুটোই থাকতে পারে। একটি ক্লাস শুধু একটি ক্লাস থেকে extend করতে পারে, কিন্তু কমা দিয়ে অনেকগুলো ইন্টারফেস implement করতে পারে।\n\nধাপ: G, Greeter থেকে hi() বিনামূল্যে পায়, আর Robot সেটি override করে।\n\nআউটপুট:\n\nhi\nbeep"
        ),
        LessonPage(
            title = "super, mistakes and practice",
            text = "super.method() calls the parent's version, so a child can add to it instead of replacing it.\n\nTrace: Child.hi() first gets \"base\" from super.hi(), then adds \"+child\".\n\nOutput:\n\nbase+child\n\nMistake 1: extending a class that is not open. Kotlin refuses because it is final.\n\nMistake 2: forgetting override. Mistake 3: trying to create an object of an abstract class or interface.\n\nPractice idea: make an interface Shape with fun area(): Int, then two classes that implement it.",
            code = """
                open class Base {
                    open fun hi() = "base"
                }

                class Child : Base() {
                    override fun hi() = super.hi() + "+child"
                }

                fun main() {
                    println(Child().hi())
                }
            """.trimIndent(),
            titleBn = "super, সাধারণ ভুল ও অনুশীলন",
            textBn = "super.method() প্যারেন্টের সংস্করণ কল করে, ফলে চাইল্ড সেটি পুরো বদলে না দিয়ে তার সাথে কিছু যোগ করতে পারে।\n\nধাপ: Child.hi() প্রথমে super.hi() থেকে \"base\" পায়, তারপর \"+child\" যোগ করে।\n\nআউটপুট:\n\nbase+child\n\nভুল ১: open নয় এমন ক্লাস extend করা। ক্লাসটি final বলে Kotlin তা মানে না।\n\nভুল ২: override লিখতে ভুলে যাওয়া। ভুল ৩: abstract ক্লাস বা interface এর সরাসরি অবজেক্ট বানানোর চেষ্টা করা।\n\nঅনুশীলন: fun area(): Int সহ Shape নামে একটি ইন্টারফেস বানাও, তারপর তা implement করে এমন দুটি ক্লাস লেখো।"
        )
    ),
    "Data Classes, Enums & Sealed Classes" to listOf(
        LessonPage(
            title = "Data classes",
            text = "Some classes exist only to hold facts, like an ID card. Writing all the helper code by hand is boring, so Kotlin does it for you when you write data class.\n\nThe compiler creates toString, equals, hashCode, copy and more, using the constructor properties.\n\nTrace: println(u) uses the generated toString. Two data objects with the same facts are equal with ==.\n\nOutput:\n\nUser(name=Ana, age=20)\ntrue",
            code = """
                data class User(val name: String, val age: Int)

                fun main() {
                    val u = User("Ana", 20)
                    println(u)
                    println(u == User("Ana", 20))
                }
            """.trimIndent(),
            titleBn = "ডেটা ক্লাস (data class)",
            textBn = "কিছু ক্লাস শুধু তথ্য ধরে রাখার জন্য, যেমন একটি আইডি কার্ড। সব সহায়ক কোড হাতে লেখা বিরক্তিকর, তাই data class লিখলে Kotlin তা নিজেই করে দেয়।\n\nকনস্ট্রাক্টরের প্রপার্টি দেখে কম্পাইলার toString, equals, hashCode, copy ইত্যাদি বানিয়ে দেয়।\n\nধাপ: println(u) তৈরি করা toString ব্যবহার করে। একই তথ্যের দুটি data অবজেক্ট == দিয়ে সমান হয়।\n\nআউটপুট:\n\nUser(name=Ana, age=20)\ntrue"
        ),
        LessonPage(
            title = "copy and destructuring",
            text = "A data object is best kept unchanged. To get a changed version, use copy and name only the field you want to change. The original stays as it was.\n\nDestructuring unpacks an object into separate variables in the order of the constructor.\n\nTrace: copy(age = 21) keeps name Ana and sets age to 21.\n\nOutput:\n\nUser(name=Ana, age=21)\nAna\n20",
            code = """
                data class User(val name: String, val age: Int)

                fun main() {
                    val u = User("Ana", 20)
                    println(u.copy(age = 21))
                    val (name, age) = u
                    println(name)
                    println(age)
                }
            """.trimIndent(),
            titleBn = "copy এবং ডিস্ট্রাকচারিং",
            textBn = "data অবজেক্ট না বদলানোই ভালো। বদলানো সংস্করণ চাইলে copy ব্যবহার করো এবং শুধু যে ফিল্ড বদলাতে চাও তার নাম দাও। আসলটি আগের মতোই থাকে।\n\nডিস্ট্রাকচারিং (destructuring) একটি অবজেক্টকে কনস্ট্রাক্টরের ক্রম অনুযায়ী আলাদা ভ্যারিয়েবলে খুলে দেয়।\n\nধাপ: copy(age = 21) নাম Ana রেখে বয়স 21 করে।\n\nআউটপুট:\n\nUser(name=Ana, age=21)\nAna\n20"
        ),
        LessonPage(
            title = "Enums",
            text = "An enum is a menu with only a few fixed choices, like traffic light colors. Nothing else is allowed.\n\nEach constant has a name and an ordinal, which is its position starting from 0.\n\nTrace: RED is 0, GREEN is 1, BLUE is 2. A when over an enum can list each constant.\n\nOutput:\n\nGREEN\n1\nGo",
            code = """
                enum class Color { RED, GREEN, BLUE }

                fun main() {
                    val c = Color.GREEN
                    println(c.name)
                    println(c.ordinal)
                    val msg = when (c) {
                        Color.RED -> "Stop"
                        Color.GREEN -> "Go"
                        Color.BLUE -> "Other"
                    }
                    println(msg)
                }
            """.trimIndent(),
            titleBn = "এনাম (enum)",
            textBn = "এনাম হলো মাত্র কয়েকটি নির্দিষ্ট বিকল্পের মেনু, যেমন ট্রাফিক বাতির রং। এর বাইরে কিছু চলে না।\n\nপ্রতিটি ধ্রুবকের একটি name এবং একটি ordinal থাকে, যা 0 থেকে শুরু হওয়া অবস্থান।\n\nধাপ: RED হলো 0, GREEN হলো 1, BLUE হলো 2। এনামের উপর when এ প্রতিটি ধ্রুবক লেখা যায়।\n\nআউটপুট:\n\nGREEN\n1\nGo"
        ),
        LessonPage(
            title = "Sealed classes, mistakes and practice",
            text = "A sealed class is a menu where the restaurant promises there are no secret dishes. All subclasses are known, so a when over it needs no else, and the compiler warns you if you forget a case.\n\nTrace: Square(4) is a Square, so area gives 4 * 4 = 16.\n\nOutput:\n\n16\n\nMistake 1: adding a plain class property outside the constructor and expecting it in toString. Only constructor properties count.\n\nPractice idea: add a Triangle subclass and see the compiler ask you to handle it in when.",
            code = """
                sealed class Shape {
                    class Circle(val r: Int) : Shape()
                    class Square(val s: Int) : Shape()
                }

                fun area(shape: Shape): Int = when (shape) {
                    is Shape.Circle -> 3 * shape.r * shape.r
                    is Shape.Square -> shape.s * shape.s
                }

                fun main() {
                    println(area(Shape.Square(4)))
                }
            """.trimIndent(),
            titleBn = "সিল্ড ক্লাস, সাধারণ ভুল ও অনুশীলন",
            textBn = "সিল্ড (sealed) ক্লাস হলো এমন মেনু যেখানে রেস্তোরাঁ কথা দেয় কোনো গোপন খাবার নেই। সব সাবক্লাস জানা থাকে, তাই এর উপর when এ else লাগে না, আর কোনো ক্ষেত্র বাদ গেলে কম্পাইলার সতর্ক করে।\n\nধাপ: Square(4) একটি Square, তাই area দেয় 4 * 4 = 16।\n\nআউটপুট:\n\n16\n\nভুল ১: কনস্ট্রাক্টরের বাইরে প্রপার্টি রেখে ভাবা যে সেটি toString এ আসবে। শুধু কনস্ট্রাক্টরের প্রপার্টি গণ্য হয়।\n\nঅনুশীলন: Triangle নামে একটি সাবক্লাস যোগ করো এবং দেখো কম্পাইলার when এ তা সামলাতে বলে কি না।"
        )
    ),
    "Collections" to listOf(
        LessonPage(
            title = "Three kinds of collections",
            text = "A collection holds many values at once. Kotlin has three main kinds.\n\nList: a shopping list where order matters and repeats are fine.\n\nSet: a stamp collection where you never keep two of the same.\n\nMap: a phone book that finds a value from a key.\n\nTrace: the set drops the extra 2, so its size is 3.\n\nOutput:\n\n[Ann, Bob, Cy]\n3\n{Ann=20, Bob=25}",
            code = """
                fun main() {
                    val names = listOf("Ann", "Bob", "Cy")
                    val set = setOf(1, 2, 2, 3)
                    val ages = mapOf("Ann" to 20, "Bob" to 25)
                    println(names)
                    println(set.size)
                    println(ages)
                }
            """.trimIndent(),
            titleBn = "তিন ধরনের কালেকশন",
            textBn = "কালেকশন (collection) একসাথে অনেক মান ধরে রাখে। Kotlin এ তিনটি প্রধান ধরন আছে।\n\nList: কেনাকাটার তালিকা, যেখানে ক্রম গুরুত্বপূর্ণ এবং পুনরাবৃত্তি চলে।\n\nSet: ডাকটিকিট সংগ্রহ, যেখানে একই জিনিস দুটি রাখা হয় না।\n\nMap: ফোনবুক, যা key দিয়ে মান খুঁজে দেয়।\n\nধাপ: set বাড়তি 2 টি বাদ দেয়, তাই এর size হয় 3।\n\nআউটপুট:\n\n[Ann, Bob, Cy]\n3\n{Ann=20, Bob=25}"
        ),
        LessonPage(
            title = "Read-only and mutable",
            text = "listOf, setOf and mapOf make read-only collections, written in pen. You can look but not add or remove.\n\nmutableListOf, mutableSetOf and mutableMapOf make collections written in pencil, which you can change.\n\nTrace: nums starts as [1, 2, 3]. add(4) makes [1, 2, 3, 4]. removeAt(0) removes the item at index 0, leaving [2, 3, 4].\n\nOutput:\n\n[1, 2, 3, 4]\n[2, 3, 4]",
            code = """
                fun main() {
                    val nums = mutableListOf(1, 2, 3)
                    nums.add(4)
                    println(nums)
                    nums.removeAt(0)
                    println(nums)
                }
            """.trimIndent(),
            titleBn = "শুধু-পড়া এবং পরিবর্তনযোগ্য",
            textBn = "listOf, setOf ও mapOf শুধু-পড়া (read-only) কালেকশন বানায়, যেন কলমে লেখা। দেখা যায়, কিন্তু যোগ বা মোছা যায় না।\n\nmutableListOf, mutableSetOf ও mutableMapOf পেন্সিলে লেখা কালেকশন বানায়, যা বদলানো যায়।\n\nধাপ: nums শুরুতে [1, 2, 3]। add(4) করলে [1, 2, 3, 4]। removeAt(0) ইনডেক্স 0 এর জিনিসটি মুছে দেয়, ফলে থাকে [2, 3, 4]।\n\nআউটপুট:\n\n[1, 2, 3, 4]\n[2, 3, 4]"
        ),
        LessonPage(
            title = "Reading items and looking up keys",
            text = "Index a list with square brackets. Counting starts at 0, so the first item is list[0].\n\nFor a map, map[\"key\"] finds the value. If the key is missing you get null, not a crash, so combine it with ?: for a default.\n\nYou can also add to a mutable map with m[\"b\"] = 2.\n\nOutput:\n\nBob\n25\nnull\n0",
            code = """
                fun main() {
                    val names = listOf("Ann", "Bob", "Cy")
                    val ages = mapOf("Ann" to 20, "Bob" to 25)
                    println(names[1])
                    println(ages["Bob"])
                    println(ages["Zed"])
                    println(ages["Zed"] ?: 0)
                }
            """.trimIndent(),
            titleBn = "আইটেম পড়া ও key দিয়ে খোঁজা",
            textBn = "লিস্টে বর্গ বন্ধনী দিয়ে ইনডেক্স করা হয়। গোনা শুরু হয় 0 থেকে, তাই প্রথম আইটেম হলো list[0]।\n\nম্যাপে map[\"key\"] দিয়ে মান পাওয়া যায়। key না থাকলে ক্র্যাশ নয়, null পাওয়া যায়, তাই ডিফল্টের জন্য ?: ব্যবহার করো।\n\nপরিবর্তনযোগ্য ম্যাপে m[\"b\"] = 2 দিয়ে নতুন জোড়াও যোগ করা যায়।\n\nআউটপুট:\n\nBob\n25\nnull\n0"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Mistake 1: calling add on a listOf list. It is read-only, so the compiler says no. Use mutableListOf.\n\nMistake 2: forgetting that indexes start at 0, so a list of 3 items has indexes 0, 1, 2. Index 3 crashes.\n\nMistake 3: expecting a Set to keep duplicates.\n\nRead-only does not mean frozen forever. It means this type gives you no way to change it.\n\nPractice idea: store three friends' ages in a mutableMap, add a fourth, and print the map.",
            code = """
                fun main() {
                    val m = mutableMapOf("a" to 1)
                    m["b"] = 2
                    m["a"] = 10
                    println(m)
                    println(m.size)
                }
                // Output:
                // {a=10, b=2}
                // 2
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলন",
            textBn = "ভুল ১: listOf লিস্টে add কল করা। এটি শুধু-পড়া, তাই কম্পাইলার না করে। mutableListOf ব্যবহার করো।\n\nভুল ২: ইনডেক্স 0 থেকে শুরু হয় ভুলে যাওয়া। ৩টি আইটেমের লিস্টে ইনডেক্স 0, 1, 2। ইনডেক্স 3 দিলে ক্র্যাশ।\n\nভুল ৩: Set এ ডুপ্লিকেট থাকবে আশা করা।\n\nশুধু-পড়া মানে চিরকালের জন্য জমাট নয়। মানে এই টাইপে বদলানোর কোনো উপায় নেই।\n\nঅনুশীলন: একটি mutableMap এ তিন বন্ধুর বয়স রাখো, চতুর্থ জন যোগ করো এবং ম্যাপটি প্রিন্ট করো।"
        )
    ),
    "Lambdas & Higher-order Functions" to listOf(
        LessonPage(
            title = "What is a lambda?",
            text = "A lambda is a sticky note with a tiny instruction on it, such as 'double the number'. It is a small function without a name, written in curly braces.\n\nThe format is { parameters -> body }. The last expression in the body is the result.\n\nYou can store a lambda in a variable and call it like a function.\n\nTrace: double(5) runs 5 * 2.\n\nOutput:\n\n10\n5",
            code = """
                fun main() {
                    val double = { n: Int -> n * 2 }
                    println(double(5))
                    val add = { a: Int, b: Int -> a + b }
                    println(add(2, 3))
                }
            """.trimIndent(),
            titleBn = "ল্যাম্বডা (lambda) কী?",
            textBn = "ল্যাম্বডা হলো একটি স্টিকি নোট, যাতে ছোট নির্দেশ লেখা থাকে, যেমন 'সংখ্যাটি দ্বিগুণ করো'। এটি নামহীন একটি ছোট ফাংশন, যা কোঁকড়া বন্ধনীতে লেখা হয়।\n\nগঠন হলো { parameters -> body }। বডির শেষ expression টিই ফলাফল।\n\nল্যাম্বডা ভ্যারিয়েবলে রেখে ফাংশনের মতো কল করা যায়।\n\nধাপ: double(5) চালায় 5 * 2।\n\nআউটপুট:\n\n10\n5"
        ),
        LessonPage(
            title = "The shortcut it",
            text = "When a lambda has exactly one parameter, you can skip its name and the arrow. The parameter is then called it.\n\nThis is used a lot with collections.\n\nTrace: forEach runs the lambda for 1, then 2, then 3, so it prints each squared.\n\nOutput:\n\n1\n4\n9",
            code = """
                fun main() {
                    val nums = listOf(1, 2, 3)
                    nums.forEach { println(it * it) }
                }
            """.trimIndent(),
            titleBn = "শর্টকাট it",
            textBn = "ল্যাম্বডায় ঠিক একটি প্যারামিটার থাকলে তার নাম ও তীর বাদ দেওয়া যায়। তখন প্যারামিটারটির নাম হয় it।\n\nকালেকশনের সাথে এটি খুব বেশি ব্যবহার হয়।\n\nধাপ: forEach ল্যাম্বডাটি 1, তারপর 2, তারপর 3 এর জন্য চালায়, তাই প্রতিটির বর্গ প্রিন্ট হয়।\n\nআউটপুট:\n\n1\n4\n9"
        ),
        LessonPage(
            title = "Higher-order functions",
            text = "A higher-order function is a helper that accepts your sticky note and follows it. Its parameter has a function type such as (Int) -> Int, meaning takes an Int and gives an Int.\n\nIf the lambda is the last argument, you can write it outside the parentheses.\n\nTrace: applyTwice(3) { it + 10 } does 3 + 10 = 13, then 13 + 10 = 23.\n\nOutput:\n\n12\n23",
            code = """
                fun applyTwice(x: Int, f: (Int) -> Int): Int = f(f(x))

                fun main() {
                    val double = { n: Int -> n * 2 }
                    println(applyTwice(3, double))
                    println(applyTwice(3) { it + 10 })
                }
            """.trimIndent(),
            titleBn = "হাইয়ার-অর্ডার ফাংশন",
            textBn = "হাইয়ার-অর্ডার (higher-order) ফাংশন হলো এমন সহায়ক যে তোমার স্টিকি নোট নিয়ে তা মেনে চলে। তার প্যারামিটারের টাইপ হয় ফাংশন টাইপ, যেমন (Int) -> Int, মানে একটি Int নেয় ও একটি Int দেয়।\n\nল্যাম্বডা শেষ আর্গুমেন্ট হলে তা বন্ধনীর বাইরে লেখা যায়।\n\nধাপ: applyTwice(3) { it + 10 } করে 3 + 10 = 13, তারপর 13 + 10 = 23।\n\nআউটপুট:\n\n12\n23"
        ),
        LessonPage(
            title = "Capturing, mistakes and practice",
            text = "A lambda can read and change variables from the code around it. This is called capturing.\n\nTrace: repeatDo(3) calls the lambda with 1, 2, 3, and each time total grows: 1, 3, 6.\n\nOutput:\n\n6\n\nMistake 1: wrong number of parameters. A type like (Int) -> Int allows exactly one parameter.\n\nMistake 2: forgetting that the last expression is the result.\n\nPractice idea: write a function that takes a number and a lambda, and runs the lambda that many times.",
            code = """
                fun repeatDo(n: Int, action: (Int) -> Unit) {
                    for (i in 1..n) action(i)
                }

                fun main() {
                    var total = 0
                    repeatDo(3) { total += it }
                    println(total)
                }
            """.trimIndent(),
            titleBn = "ক্যাপচারিং, সাধারণ ভুল ও অনুশীলন",
            textBn = "ল্যাম্বডা আশেপাশের কোডের ভ্যারিয়েবল পড়তে ও বদলাতে পারে। একে বলে ক্যাপচারিং (capturing)।\n\nধাপ: repeatDo(3) ল্যাম্বডাকে 1, 2, 3 দিয়ে কল করে, আর প্রতিবার total বাড়ে: 1, 3, 6।\n\nআউটপুট:\n\n6\n\nভুল ১: প্যারামিটারের সংখ্যা ভুল। (Int) -> Int টাইপে ঠিক একটি প্যারামিটার চলে।\n\nভুল ২: শেষ expression ই যে ফলাফল তা ভুলে যাওয়া।\n\nঅনুশীলন: একটি সংখ্যা ও একটি ল্যাম্বডা নেয় এমন ফাংশন লেখো, যা ল্যাম্বডাটি সেই সংখ্যক বার চালায়।"
        )
    ),
    "Collection Operations" to listOf(
        LessonPage(
            title = "filter and map",
            text = "Picture a factory conveyor belt. filter is a worker who removes items that do not match. map is a worker who paints every item.\n\nBoth return a brand-new list. The original is not changed.\n\nTrace: filter { it > 3 } keeps 5, 8, 4. map { it * 2 } doubles all five numbers.\n\nOutput:\n\n[5, 8, 4]\n[10, 6, 16, 2, 8]",
            code = """
                fun main() {
                    val nums = listOf(5, 3, 8, 1, 4)
                    println(nums.filter { it > 3 })
                    println(nums.map { it * 2 })
                }
            """.trimIndent(),
            titleBn = "filter এবং map",
            textBn = "একটি কারখানার কনভেয়ার বেল্টের কথা ভাবো। filter হলো সেই কর্মী যে অমিল জিনিস সরিয়ে দেয়। map হলো সেই কর্মী যে প্রতিটি জিনিসে রং করে।\n\nদুটিই একেবারে নতুন লিস্ট ফেরত দেয়। আসল লিস্ট বদলায় না।\n\nধাপ: filter { it > 3 } রাখে 5, 8, 4। map { it * 2 } পাঁচটি সংখ্যাকেই দ্বিগুণ করে।\n\nআউটপুট:\n\n[5, 8, 4]\n[10, 6, 16, 2, 8]"
        ),
        LessonPage(
            title = "fold, sum, count, any, all",
            text = "fold is the packer at the end of the belt who squeezes everything into one box. You give a starting value, and the lambda combines the running result (acc) with each element.\n\nTrace of fold(0) on 1, 2, 3, 4: acc goes 0, 1, 3, 6, 10.\n\nShortcuts: sum adds, count counts, any asks if at least one matches, all asks if every one matches.\n\nOutput:\n\n10\n10\ntrue\nfalse",
            code = """
                fun main() {
                    val nums = listOf(1, 2, 3, 4)
                    println(nums.fold(0) { acc, n -> acc + n })
                    println(nums.sum())
                    println(nums.any { it > 3 })
                    println(nums.all { it > 3 })
                }
            """.trimIndent(),
            titleBn = "fold, sum, count, any, all",
            textBn = "fold হলো বেল্টের শেষের প্যাকার, যে সবকিছু একটি বাক্সে ভরে দেয়। তুমি একটি শুরুর মান দাও, আর ল্যাম্বডা চলমান ফলাফল (acc) ও প্রতিটি উপাদানকে মিলিয়ে দেয়।\n\n1, 2, 3, 4 এর উপর fold(0) এর ধাপ: acc হয় 0, 1, 3, 6, 10।\n\nশর্টকাট: sum যোগ করে, count গোনে, any জিজ্ঞেস করে অন্তত একটি মেলে কি না, all জিজ্ঞেস করে সবগুলো মেলে কি না।\n\nআউটপুট:\n\n10\n10\ntrue\nfalse"
        ),
        LessonPage(
            title = "sortedBy and groupBy",
            text = "sortedBy orders items by a key you choose. Using a minus sign sorts from biggest to smallest.\n\ngroupBy sorts items into labeled bins. It builds a map from a key to the list of items that share that key.\n\nTrace: the first letters are a, a, b, so apple and avocado go in bin a, and banana in bin b.\n\nOutput:\n\n[8, 5, 4, 3, 1]\n{a=[apple, avocado], b=[banana]}",
            code = """
                fun main() {
                    val nums = listOf(5, 3, 8, 1, 4)
                    println(nums.sortedBy { -it })
                    val words = listOf("apple", "avocado", "banana")
                    println(words.groupBy { it.first() })
                }
            """.trimIndent(),
            titleBn = "sortedBy এবং groupBy",
            textBn = "sortedBy তোমার বেছে নেওয়া key অনুযায়ী আইটেম সাজায়। মাইনাস চিহ্ন দিলে বড় থেকে ছোট ক্রমে সাজে।\n\ngroupBy আইটেমগুলোকে লেবেল লাগানো ঝুড়িতে ভাগ করে। এটি একটি key থেকে একই key এর আইটেমের লিস্টে ম্যাপ বানায়।\n\nধাপ: প্রথম অক্ষরগুলো a, a, b, তাই apple ও avocado যায় a ঝুড়িতে, আর banana যায় b ঝুড়িতে।\n\nআউটপুট:\n\n[8, 5, 4, 3, 1]\n{a=[apple, avocado], b=[banana]}"
        ),
        LessonPage(
            title = "Chaining, mistakes and practice",
            text = "You can chain these functions into a pipeline. Each step hands a new list to the next.\n\nTrace: filter keeps 3, 4, 5. Then map multiplies each by 10.\n\nOutput:\n\n[30, 40, 50]\n\nMistake 1: expecting filter or map to change the original list. They return a new one, so store or print the result.\n\nMistake 2: forgetting the starting value in fold. For a product, start at 1, not 0.\n\nPractice idea: from 1..10, keep the even numbers, square them, and sum the result.",
            code = """
                fun main() {
                    val r = listOf(1, 2, 3, 4, 5)
                        .filter { it > 2 }
                        .map { it * 10 }
                    println(r)
                    println(listOf(1, 2, 3, 4).fold(1) { acc, n -> acc * n })
                }
                // Output:
                // [30, 40, 50]
                // 24
            """.trimIndent(),
            titleBn = "চেইনিং, সাধারণ ভুল ও অনুশীলন",
            textBn = "এই ফাংশনগুলো পাইপলাইনের মতো জোড়া দেওয়া যায়। প্রতিটি ধাপ পরেরটিকে একটি নতুন লিস্ট দেয়।\n\nধাপ: filter রাখে 3, 4, 5। তারপর map প্রতিটিকে 10 দিয়ে গুণ করে।\n\nআউটপুট:\n\n[30, 40, 50]\n\nভুল ১: filter বা map আসল লিস্ট বদলাবে আশা করা। এরা নতুন লিস্ট দেয়, তাই ফলাফল রাখো বা প্রিন্ট করো।\n\nভুল ২: fold এ শুরুর মান ভুল দেওয়া। গুণফলের জন্য 0 নয়, 1 থেকে শুরু করো।\n\nঅনুশীলন: 1..10 থেকে জোড় সংখ্যা রাখো, বর্গ করো এবং ফলের যোগফল বের করো।"
        )
    ),
    "Extension & Scope Functions" to listOf(
        LessonPage(
            title = "Extension functions",
            text = "An extension function gives an existing type a new skill, like a skill badge, without rebuilding it.\n\nYou write the type before the function name: fun String.shout(). Inside, this means the object the function is called on.\n\nTrace: \"hey\".shout() makes this equal to \"hey\", uppercases it to HEY, and adds an exclamation mark.\n\nOutput:\n\nHEY!\n10",
            code = """
                fun String.shout() = this.uppercase() + "!"

                fun Int.double() = this * 2

                fun main() {
                    println("hey".shout())
                    println(5.double())
                }
            """.trimIndent(),
            titleBn = "এক্সটেনশন ফাংশন",
            textBn = "এক্সটেনশন ফাংশন কোনো বিদ্যমান টাইপকে নতুন দক্ষতা দেয়, ঠিক যেন একটি স্কিল ব্যাজ, টাইপটি নতুন করে না বানিয়েই।\n\nফাংশনের নামের আগে টাইপ লিখতে হয়: fun String.shout()। ভেতরে this মানে যে অবজেক্টে ফাংশনটি কল হয়েছে সেটি।\n\nধাপ: \"hey\".shout() এ this হয় \"hey\", বড় হাতের করলে HEY, তারপর বিস্ময়চিহ্ন যোগ হয়।\n\nআউটপুট:\n\nHEY!\n10"
        ),
        LessonPage(
            title = "let and also",
            text = "Scope functions run a block of code on an object, like saying 'while I am holding this, do these things'.\n\nlet and also give you the object as it.\n\nlet returns the result of the block. also returns the object itself, so it is good for side effects like logging.\n\nTrace: let gives 6 + 1 = 7. also prints a log line and passes the text along unchanged.\n\nOutput:\n\n7\nLog: kotlin\nkotlin",
            code = """
                fun main() {
                    val r = "kotlin".let { it.length + 1 }
                    println(r)
                    val t = "kotlin".also { println("Log: " + it) }
                    println(t)
                }
            """.trimIndent(),
            titleBn = "let এবং also",
            textBn = "স্কোপ ফাংশন একটি অবজেক্টের উপর কোডের ব্লক চালায়, যেন বলা হচ্ছে 'এটা হাতে ধরে থাকা অবস্থায় এই কাজগুলো করো'।\n\nlet ও also অবজেক্টটিকে it নামে দেয়।\n\nlet ব্লকের ফলাফল ফেরত দেয়। also অবজেক্টটিকেই ফেরত দেয়, তাই লগ করার মতো পার্শ্ব-কাজের জন্য ভালো।\n\nধাপ: let দেয় 6 + 1 = 7। also একটি লগ লাইন প্রিন্ট করে এবং লেখাটি অপরিবর্তিত পাঠিয়ে দেয়।\n\nআউটপুট:\n\n7\nLog: kotlin\nkotlin"
        ),
        LessonPage(
            title = "apply, with and run",
            text = "apply, run and with give you the object as this, so you can use its properties without typing the name.\n\napply returns the object itself, which makes it perfect for setting up a new object.\n\nrun and with return the result of the block.\n\nTrace: apply sets name and age on the new Person. with(p) builds the text, and run returns age + 1.\n\nOutput:\n\nAna 20\n21",
            code = """
                class Person {
                    var name = ""
                    var age = 0
                }

                fun main() {
                    val p = Person().apply {
                        name = "Ana"
                        age = 20
                    }
                    println(with(p) { name + " " + age })
                    println(p.run { age + 1 })
                }
            """.trimIndent(),
            titleBn = "apply, with এবং run",
            textBn = "apply, run ও with অবজেক্টটিকে this নামে দেয়, ফলে নাম না লিখেই তার প্রপার্টি ব্যবহার করা যায়।\n\napply অবজেক্টটিকেই ফেরত দেয়, তাই নতুন অবজেক্ট সাজানোর জন্য একেবারে উপযুক্ত।\n\nrun ও with ব্লকের ফলাফল ফেরত দেয়।\n\nধাপ: apply নতুন Person এ name ও age বসায়। with(p) লেখাটি বানায়, আর run ফেরত দেয় age + 1।\n\nআউটপুট:\n\nAna 20\n21"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Mistake 1: calling an extension on the wrong type. fun String.twice() works on text only, so 5.twice() does not compile.\n\nMistake 2: mixing up what each scope function returns. apply and also give back the object. let, run and with give back the block result.\n\nMistake 3: forgetting that with is written with(obj) { }, not obj.with { }.\n\nPractice idea: write fun List<Int>.average2() that returns the sum divided by the size, and test it.",
            code = """
                fun main() {
                    val list = mutableListOf(1, 2)
                    val r = with(list) {
                        add(3)
                        size
                    }
                    println(r)
                }
                // Output: 3
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলন",
            textBn = "ভুল ১: ভুল টাইপে এক্সটেনশন কল করা। fun String.twice() শুধু লেখার জন্য, তাই 5.twice() কম্পাইল হয় না।\n\nভুল ২: কোন স্কোপ ফাংশন কী ফেরত দেয় গুলিয়ে ফেলা। apply ও also অবজেক্ট ফেরত দেয়। let, run ও with ব্লকের ফলাফল ফেরত দেয়।\n\nভুল ৩: with কে with(obj) { } আকারে লেখতে হয়, obj.with { } নয়, তা ভুলে যাওয়া।\n\nঅনুশীলন: fun List<Int>.average2() লেখো যা যোগফলকে size দিয়ে ভাগ করে ফেরত দেয়, এবং পরীক্ষা করো।"
        )
    )
)
