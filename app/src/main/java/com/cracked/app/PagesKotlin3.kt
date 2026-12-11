package com.cracked.app

internal val PAGES_KOTLIN_3: Map<String, List<LessonPage>> = mapOf(
    "Generics & Operator Overloading" to listOf(
        LessonPage(
            title = "Generic classes",
            text = "A generic box is a lunchbox that can carry any food. Once you pack a sandwich, the box knows it holds a sandwich.\n\nIn code, class Box<T> uses T as a placeholder for 'some type'. When you create Box(42), Kotlin works out that T is Int. With Box(\"hi\"), T is String.\n\nThis lets you write one class and reuse it with many types, while staying type safe.\n\nTrace: b.get() returns the Int 42, so adding 1 works.\n\nOutput:\n\n43\nhi",
            code = """
                class Box<T>(val value: T) {
                    fun get(): T = value
                }

                fun main() {
                    val b = Box(42)
                    println(b.get() + 1)
                    println(Box("hi").get())
                }
            """.trimIndent(),
            titleBn = "জেনেরিক ক্লাস",
            textBn = "জেনেরিক (generic) বাক্স হলো এমন একটি টিফিন বক্স যা যেকোনো খাবার বহন করতে পারে। একবার স্যান্ডউইচ ভরলে বাক্স জানে এতে স্যান্ডউইচ আছে।\n\nকোডে class Box<T> এ T হলো 'কোনো একটি টাইপ' এর জায়গাধারক। Box(42) বানালে Kotlin বুঝে নেয় T হলো Int। Box(\"hi\") এ T হলো String।\n\nএতে একটি ক্লাস লিখে অনেক টাইপের সাথে ব্যবহার করা যায়, আবার টাইপ নিরাপত্তাও থাকে।\n\nধাপ: b.get() ফেরত দেয় Int 42, তাই 1 যোগ করা যায়।\n\nআউটপুট:\n\n43\nhi"
        ),
        LessonPage(
            title = "Generic functions and bounds",
            text = "Functions can be generic too. fun <T> firstOf(a: T, b: T): T works for any type, and Kotlin infers T from the arguments.\n\nSometimes you need the type to have a certain ability. A bound limits T. With T : Comparable<T>, you can only pass types that can be compared, so using > is allowed.\n\nTrace: biggest(3, 9) compares 3 and 9 and returns 9.\n\nOutput:\n\na\n9\nzoo",
            code = """
                fun <T> firstOf(a: T, b: T): T = a

                fun <T : Comparable<T>> biggest(a: T, b: T): T {
                    return if (a > b) a else b
                }

                fun main() {
                    println(firstOf("a", "b"))
                    println(biggest(3, 9))
                    println(biggest("cat", "zoo"))
                }
            """.trimIndent(),
            titleBn = "জেনেরিক ফাংশন ও bound",
            textBn = "ফাংশনও জেনেরিক হতে পারে। fun <T> firstOf(a: T, b: T): T যেকোনো টাইপে কাজ করে, আর আর্গুমেন্ট দেখে Kotlin নিজেই T বুঝে নেয়।\n\nকখনো কখনো টাইপের একটি নির্দিষ্ট ক্ষমতা লাগে। bound দিয়ে T কে সীমিত করা যায়। T : Comparable<T> দিলে শুধু তুলনাযোগ্য টাইপই দেওয়া যায়, তাই > ব্যবহার করা যায়।\n\nধাপ: biggest(3, 9) 3 ও 9 তুলনা করে 9 ফেরত দেয়।\n\nআউটপুট:\n\na\n9\nzoo"
        ),
        LessonPage(
            title = "Operator overloading: plus",
            text = "Operator overloading teaches your own class how to react to symbols like +, like teaching two Lego towers how to join when someone says 'add them'.\n\nYou write a function with a fixed name and mark it operator. For + the name is plus.\n\nTrace: Point(1, 2) + Point(3, 4) calls plus, which builds Point(1 + 3, 2 + 4).\n\nOutput:\n\nPoint(x=4, y=6)",
            code = """
                data class Point(val x: Int, val y: Int) {
                    operator fun plus(o: Point) = Point(x + o.x, y + o.y)
                }

                fun main() {
                    val p = Point(1, 2) + Point(3, 4)
                    println(p)
                }
            """.trimIndent(),
            titleBn = "অপারেটর ওভারলোডিং: plus",
            textBn = "অপারেটর ওভারলোডিং (operator overloading) মানে নিজের ক্লাসকে শেখানো + এর মতো চিহ্নে কীভাবে সাড়া দিতে হয়, যেন দুটি লেগো টাওয়ারকে শেখানো হচ্ছে 'যোগ করো' বললে কীভাবে জুড়তে হয়।\n\nনির্দিষ্ট নামের একটি ফাংশন লিখে তাতে operator চিহ্নিত করতে হয়। + এর জন্য নাম হলো plus।\n\nধাপ: Point(1, 2) + Point(3, 4) plus কল করে, যা Point(1 + 3, 2 + 4) বানায়।\n\nআউটপুট:\n\nPoint(x=4, y=6)"
        ),
        LessonPage(
            title = "More operators, mistakes and practice",
            text = "Other names work the same way: minus for -, times for *, get for [ ], compareTo for comparisons, unaryMinus for a leading minus.\n\nTrace: Grid()[4] calls get(4), which returns 4 * 10. V(3) * 4 calls times and gives V(12).\n\nOutput:\n\n40\n12\n\nMistake 1: leaving out the operator keyword. The function exists, but the symbol will not work.\n\nMistake 2: using the wrong function name, such as add instead of plus.\n\nPractice idea: add a minus function to Point and test it.",
            code = """
                class Grid {
                    operator fun get(i: Int) = i * 10
                }

                data class V(val n: Int) {
                    operator fun times(k: Int) = V(n * k)
                }

                fun main() {
                    println(Grid()[4])
                    println((V(3) * 4).n)
                }
            """.trimIndent(),
            titleBn = "আরও অপারেটর, সাধারণ ভুল ও অনুশীলন",
            textBn = "অন্য নামগুলোও একইভাবে কাজ করে: - এর জন্য minus, * এর জন্য times, [ ] এর জন্য get, তুলনার জন্য compareTo, আর শুরুর মাইনাসের জন্য unaryMinus।\n\nধাপ: Grid()[4] কল করে get(4), যা দেয় 4 * 10। V(3) * 4 কল করে times এবং দেয় V(12)।\n\nআউটপুট:\n\n40\n12\n\nভুল ১: operator কিওয়ার্ড বাদ দেওয়া। ফাংশন থাকে, কিন্তু চিহ্নটি কাজ করে না।\n\nভুল ২: ভুল ফাংশনের নাম, যেমন plus এর বদলে add।\n\nঅনুশীলন: Point এ একটি minus ফাংশন যোগ করো এবং পরীক্ষা করো।"
        )
    ),
    "Exceptions & Result" to listOf(
        LessonPage(
            title = "try and catch",
            text = "An exception is a smoke alarm: something went wrong and everyone is told. If nobody handles it, the program stops.\n\ntry is the safe room where you test something risky. catch is the fire fighter who deals with the problem. The program then carries on.\n\nTrace: \"abc\".toInt() fails with NumberFormatException, so the catch block runs.\n\nOutput:\n\nNot a number\nAfter",
            code = """
                fun main() {
                    try {
                        val n = "abc".toInt()
                        println(n)
                    } catch (e: NumberFormatException) {
                        println("Not a number")
                    }
                    println("After")
                }
            """.trimIndent(),
            titleBn = "try এবং catch",
            textBn = "এক্সেপশন (exception) হলো ধোঁয়া শনাক্তকারী অ্যালার্ম: কিছু একটা ভুল হয়েছে এবং সবাইকে জানানো হচ্ছে। কেউ না সামলালে প্রোগ্রাম থেমে যায়।\n\ntry হলো নিরাপদ ঘর যেখানে ঝুঁকিপূর্ণ কিছু পরীক্ষা করা হয়। catch হলো দমকলকর্মী যে সমস্যা সামলায়। এরপর প্রোগ্রাম চলতে থাকে।\n\nধাপ: \"abc\".toInt() NumberFormatException দিয়ে ব্যর্থ হয়, তাই catch ব্লক চলে।\n\nআউটপুট:\n\nNot a number\nAfter"
        ),
        LessonPage(
            title = "try as expression, and finally",
            text = "Like if, try is an expression, so it can give back a value. The last value of the block that ran is the result.\n\nfinally is the cleanup you always do, whether or not something went wrong.\n\nTrace of parse(\"12\"): toInt gives 12, finally prints, 12 is returned. For \"abc\": toInt fails, catch gives -1, finally still prints.\n\nOutput:\n\nparsed 12\n12\nparsed abc\n-1",
            code = """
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
                }
            """.trimIndent(),
            titleBn = "expression হিসেবে try এবং finally",
            textBn = "if এর মতো try ও একটি expression, তাই এটি মান ফেরত দিতে পারে। যে ব্লক চলেছে তার শেষ মানটি ফলাফল।\n\nfinally হলো পরিষ্কারের কাজ, যা কিছু ভুল হোক বা না হোক সবসময় করা হয়।\n\nparse(\"12\") এর ধাপ: toInt দেয় 12, finally প্রিন্ট করে, 12 ফেরত যায়। \"abc\" এর ক্ষেত্রে: toInt ব্যর্থ হয়, catch দেয় -1, finally তবুও প্রিন্ট করে।\n\nআউটপুট:\n\nparsed 12\n12\nparsed abc\n-1"
        ),
        LessonPage(
            title = "Throwing and safer alternatives",
            text = "You can raise your own alarm with throw. The shortcut error(\"message\") throws an IllegalStateException with that message.\n\nOften there is a calmer choice. toIntOrNull gives null instead of throwing, and you can pair it with the Elvis operator.\n\nTrace: \"1x\" is not a number, so toIntOrNull gives null and ?: supplies -1.\n\nOutput:\n\n-1\n42\nboom",
            code = """
                fun main() {
                    println("1x".toIntOrNull() ?: -1)
                    println("42".toIntOrNull() ?: -1)
                    try {
                        error("boom")
                    } catch (e: Exception) {
                        println(e.message)
                    }
                }
            """.trimIndent(),
            titleBn = "throw করা এবং নিরাপদ বিকল্প",
            textBn = "throw দিয়ে তুমি নিজেও অ্যালার্ম বাজাতে পারো। শর্টকাট error(\"message\") সেই বার্তাসহ IllegalStateException ছোড়ে।\n\nপ্রায়ই শান্ত বিকল্পও থাকে। toIntOrNull এক্সেপশন না ছুড়ে null দেয়, এবং Elvis operator এর সাথে ব্যবহার করা যায়।\n\nধাপ: \"1x\" সংখ্যা নয়, তাই toIntOrNull দেয় null এবং ?: দেয় -1।\n\nআউটপুট:\n\n-1\n42\nboom"
        ),
        LessonPage(
            title = "runCatching and Result",
            text = "runCatching puts the outcome in a gift bag that says either 'worked' or 'failed'. This is a Result, and you can handle failure without try / catch.\n\nUseful functions: isFailure, getOrNull, getOrDefault, getOrElse and exceptionOrNull.\n\nTrace: 10 / 0 throws ArithmeticException, so the result is a failure.\n\nOutput:\n\ntrue\n0\nnull\n\nMistake: catching Exception everywhere and ignoring it. Handle only what you can fix.\n\nPractice idea: wrap \"x\".toInt() in runCatching and print the message.",
            code = """
                fun main() {
                    val zero = 0
                    val r = runCatching { 10 / zero }
                    println(r.isFailure)
                    println(r.getOrDefault(0))
                    println(r.getOrNull())
                }
            """.trimIndent(),
            titleBn = "runCatching এবং Result",
            textBn = "runCatching ফলাফলটি একটি উপহারের ব্যাগে ভরে, যাতে লেখা থাকে 'সফল' অথবা 'ব্যর্থ'। এটিই Result, এবং try / catch ছাড়াই ব্যর্থতা সামলানো যায়।\n\nকাজের ফাংশন: isFailure, getOrNull, getOrDefault, getOrElse এবং exceptionOrNull।\n\nধাপ: 10 / 0 ArithmeticException ছোড়ে, তাই ফলাফল ব্যর্থ।\n\nআউটপুট:\n\ntrue\n0\nnull\n\nভুল: সব জায়গায় Exception ধরে তা উপেক্ষা করা। শুধু যা ঠিক করতে পারো তা সামলাও।\n\nঅনুশীলন: \"x\".toInt() কে runCatching এ মুড়ে বার্তাটি প্রিন্ট করো।"
        )
    ),
    "Objects, Companions & Delegation" to listOf(
        LessonPage(
            title = "object: exactly one",
            text = "An object declaration makes a class with exactly one instance. It is like the school bell: there is only one, and everybody uses the same one. This is a singleton.\n\nYou never create it with parentheses. Just use its name.\n\nTrace: Counter.n starts at 0, and each increment changes the one shared value.\n\nOutput:\n\nLOG: start\n2",
            code = """
                object Logger {
                    fun log(msg: String) = println("LOG: " + msg)
                }

                object Counter { var n = 0 }

                fun main() {
                    Logger.log("start")
                    Counter.n++
                    Counter.n++
                    println(Counter.n)
                }
            """.trimIndent(),
            titleBn = "object: ঠিক একটি",
            textBn = "object ঘোষণা এমন একটি ক্লাস বানায় যার ঠিক একটিই ইনস্ট্যান্স থাকে। এটি স্কুলের ঘণ্টার মতো: একটিই আছে, আর সবাই একটিই ব্যবহার করে। একে বলে সিঙ্গেলটন (singleton)।\n\nএটি বন্ধনী দিয়ে বানাতে হয় না। শুধু নাম ব্যবহার করো।\n\nধাপ: Counter.n শুরুতে 0, আর প্রতিবার বাড়ালে সেই একটি ভাগ করা মানই বদলায়।\n\nআউটপুট:\n\nLOG: start\n2"
        ),
        LessonPage(
            title = "companion object",
            text = "A companion object lives inside a class but belongs to the class itself, not to any single object. It is the notice board on the school building, not on any one student. It is similar to static in Java.\n\nYou call its members with the class name.\n\nTrace: make(\"a\") and make(\"b\") each add 1 to created, which is shared by the whole class.\n\nOutput:\n\n2",
            code = """
                class User(val name: String) {
                    companion object {
                        var created = 0
                        fun make(name: String): User {
                            created++
                            return User(name)
                        }
                    }
                }

                fun main() {
                    User.make("a")
                    User.make("b")
                    println(User.created)
                }
            """.trimIndent(),
            titleBn = "কম্প্যানিয়ন অবজেক্ট (companion object)",
            textBn = "কম্প্যানিয়ন অবজেক্ট ক্লাসের ভেতরে থাকে কিন্তু কোনো একটি অবজেক্টের নয়, ক্লাসেরই অংশ। এটি স্কুল ভবনের নোটিশ বোর্ড, কোনো একজন ছাত্রের নয়। জাভার static এর মতো।\n\nএর সদস্যদের ক্লাসের নাম দিয়ে কল করা হয়।\n\nধাপ: make(\"a\") ও make(\"b\") প্রতিটি created এ 1 যোগ করে, যা পুরো ক্লাসের জন্য এক।\n\nআউটপুট:\n\n2"
        ),
        LessonPage(
            title = "Class delegation with by",
            text = "Delegation means letting another object do the work. With class delegation you write by, and Kotlin forwards the interface calls for you.\n\nTrace: Cat promises to be a Sound, but it passes the real work to the Meow object it received.\n\nThis is a nice alternative to inheritance when you just want to reuse behavior.\n\nOutput:\n\nmeow",
            code = """
                interface Sound { fun make(): String }

                class Meow : Sound {
                    override fun make() = "meow"
                }

                class Cat(s: Sound) : Sound by s

                fun main() {
                    println(Cat(Meow()).make())
                }
            """.trimIndent(),
            titleBn = "by দিয়ে ক্লাস ডেলিগেশন",
            textBn = "ডেলিগেশন (delegation) মানে অন্য একটি অবজেক্টকে কাজ করতে দেওয়া। ক্লাস ডেলিগেশনে by লিখলে Kotlin ইন্টারফেসের কলগুলো তোমার জন্য সামনে এগিয়ে দেয়।\n\nধাপ: Cat প্রতিশ্রুতি দেয় সে একটি Sound, কিন্তু আসল কাজ সে পাওয়া Meow অবজেক্টকে দিয়ে দেয়।\n\nশুধু আচরণ আবার ব্যবহার করতে চাইলে এটি ইনহেরিটেন্সের একটি ভালো বিকল্প।\n\nআউটপুট:\n\nmeow"
        ),
        LessonPage(
            title = "by lazy, mistakes and practice",
            text = "by lazy runs its block the first time the property is read and remembers the answer. It is like cooking dinner only when the first person is hungry, then keeping the leftovers for everyone.\n\nTrace: the first read prints computing and gives ready. The second read reuses ready without running the block again.\n\nOutput:\n\ncomputing\nready\nready\n\nMistake: expecting lazy to run again on every read. It runs once.\n\nPractice idea: make a lazy property that prints a message so you can see it run once.",
            code = """
                class Config {
                    val heavy: String by lazy {
                        println("computing")
                        "ready"
                    }
                }

                fun main() {
                    val c = Config()
                    println(c.heavy)
                    println(c.heavy)
                }
            """.trimIndent(),
            titleBn = "by lazy, সাধারণ ভুল ও অনুশীলন",
            textBn = "by lazy তার ব্লক প্রপার্টি প্রথমবার পড়ার সময় চালায় এবং উত্তরটি মনে রাখে। যেন প্রথম জন ক্ষুধার্ত হলে তবেই রাতের খাবার রান্না করা, আর বাকিটা সবার জন্য রেখে দেওয়া।\n\nধাপ: প্রথমবার পড়লে computing প্রিন্ট হয় এবং ready পাওয়া যায়। দ্বিতীয়বার ব্লক না চালিয়েই ready আবার ব্যবহার হয়।\n\nআউটপুট:\n\ncomputing\nready\nready\n\nভুল: প্রতিবার পড়ার সময় lazy আবার চলবে আশা করা। এটি একবারই চলে।\n\nঅনুশীলন: একটি বার্তা প্রিন্ট করে এমন lazy প্রপার্টি বানাও, যাতে দেখতে পাও এটি একবারই চলে।"
        )
    ),
    "Coroutines Basics" to listOf(
        LessonPage(
            title = "What is a coroutine?",
            text = "A coroutine is like a waiter who takes your order, goes to serve other tables while the kitchen cooks, and returns when the food is ready, instead of freezing at the kitchen door.\n\nIn an app this keeps the screen smooth while slow work, like a network call, is waiting.\n\nCoroutines come from the kotlinx.coroutines library. A suspend function can pause without blocking its thread. delay is a suspend function that waits.\n\nWe start with runBlocking, which runs a coroutine and waits for it to finish.\n\nOutput:\n\nHello\nDone",
            code = """
                import kotlinx.coroutines.*

                fun main() = runBlocking {
                    println("Hello")
                    delay(100)
                    println("Done")
                }
            """.trimIndent(),
            titleBn = "কোরুটিন (coroutine) কী?",
            textBn = "কোরুটিন হলো এমন একজন ওয়েটারের মতো যে তোমার অর্ডার নিয়ে রান্না হওয়ার সময় অন্য টেবিলে সেবা দিতে যায় এবং খাবার তৈরি হলে ফিরে আসে, রান্নাঘরের দরজায় দাঁড়িয়ে জমে থাকে না।\n\nঅ্যাপে এটি স্ক্রিন মসৃণ রাখে, যখন নেটওয়ার্ক কলের মতো ধীর কাজ অপেক্ষা করে।\n\nকোরুটিন আসে kotlinx.coroutines লাইব্রেরি থেকে। suspend ফাংশন থ্রেড আটকে না দিয়ে থামতে পারে। delay হলো একটি suspend ফাংশন যা অপেক্ষা করে।\n\nআমরা শুরু করছি runBlocking দিয়ে, যা একটি কোরুটিন চালিয়ে তার শেষ পর্যন্ত অপেক্ষা করে।\n\nআউটপুট:\n\nHello\nDone"
        ),
        LessonPage(
            title = "launch and suspend",
            text = "launch starts a new coroutine and carries on without waiting. It is like hiring another waiter.\n\nTrace: launch begins and pauses for 100 ms at delay. Meanwhile the parent prints A. After the pause, B is printed.\n\nA suspend function can only be called from a coroutine or another suspend function. That is why fetch is called inside runBlocking.\n\nOutput (watch the order):\n\nA\n2\nB",
            code = """
                import kotlinx.coroutines.*

                suspend fun fetch(n: Int): Int {
                    delay(50)
                    return n * 2
                }

                fun main() = runBlocking {
                    launch {
                        delay(100)
                        println("B")
                    }
                    println("A")
                    println(fetch(1))
                }
            """.trimIndent(),
            titleBn = "launch এবং suspend",
            textBn = "launch একটি নতুন কোরুটিন শুরু করে এবং অপেক্ষা না করে এগিয়ে যায়। যেন আরেকজন ওয়েটার নিয়োগ দেওয়া হলো।\n\nধাপ: launch শুরু হয়ে delay এ 100 ms থামে। এর মধ্যে প্যারেন্ট A প্রিন্ট করে। বিরতির পরে B প্রিন্ট হয়।\n\nsuspend ফাংশন শুধু কোরুটিন বা অন্য suspend ফাংশন থেকে কল করা যায়। তাই fetch কে runBlocking এর ভেতরে কল করা হয়েছে।\n\nআউটপুট (ক্রম লক্ষ করো):\n\nA\n2\nB"
        ),
        LessonPage(
            title = "async and await",
            text = "When you need a value back, use async. It returns a Deferred, like a ticket for a result that is not ready yet. Calling await hands you the result once it is done.\n\nTwo async blocks start together, so they work at the same time.\n\nTrace: a computes 3, b computes 4, and multiplying gives 12.\n\nOutput:\n\n12\n\nlaunch returns a Job and no result. async returns a Deferred with a result.",
            code = """
                import kotlinx.coroutines.*

                fun main() = runBlocking {
                    val a = async { 3 }
                    val b = async { 4 }
                    println(a.await() * b.await())
                }
            """.trimIndent(),
            titleBn = "async এবং await",
            textBn = "মান ফেরত চাইলে async ব্যবহার করো। এটি একটি Deferred ফেরত দেয়, যেন এখনো তৈরি হয়নি এমন ফলাফলের একটি টিকিট। await ডাকলে ফলাফল তৈরি হওয়ার পর তা হাতে আসে।\n\nদুটি async ব্লক একসাথে শুরু হয়, তাই তারা একই সময়ে কাজ করে।\n\nধাপ: a হিসাব করে 3, b হিসাব করে 4, আর গুণ করলে 12।\n\nআউটপুট:\n\n12\n\nlaunch একটি Job দেয়, কোনো ফলাফল নয়। async ফলাফলসহ Deferred দেয়।"
        ),
        LessonPage(
            title = "Dispatchers, mistakes and practice",
            text = "Dispatchers choose which thread a coroutine uses. Main is for the UI, IO is for disk and network, and Default is for heavy computing.\n\nTrace: launch(Dispatchers.Default) runs on a background thread, and join waits for it.\n\nOutput:\n\nworking\ndone\n\nMistake 1: calling a suspend function from a normal function like main. Wrap it in runBlocking.\n\nMistake 2: using runBlocking inside a real app's UI code. It blocks the screen.\n\nPractice idea: launch three coroutines with different delays and watch the order.",
            code = """
                import kotlinx.coroutines.*

                fun main() = runBlocking {
                    launch(Dispatchers.Default) {
                        println("working")
                    }.join()
                    println("done")
                }
            """.trimIndent(),
            titleBn = "ডিসপ্যাচার, সাধারণ ভুল ও অনুশীলন",
            textBn = "ডিসপ্যাচার (dispatcher) ঠিক করে কোরুটিন কোন থ্রেড ব্যবহার করবে। Main হলো UI এর জন্য, IO হলো ডিস্ক ও নেটওয়ার্কের জন্য, আর Default হলো ভারী হিসাবের জন্য।\n\nধাপ: launch(Dispatchers.Default) ব্যাকগ্রাউন্ড থ্রেডে চলে, আর join তার জন্য অপেক্ষা করে।\n\nআউটপুট:\n\nworking\ndone\n\nভুল ১: main এর মতো সাধারণ ফাংশন থেকে suspend ফাংশন কল করা। এটি runBlocking এ মুড়ে নাও।\n\nভুল ২: আসল অ্যাপের UI কোডে runBlocking ব্যবহার করা। এতে স্ক্রিন আটকে যায়।\n\nঅনুশীলন: ভিন্ন delay সহ তিনটি কোরুটিন launch করো এবং ক্রম দেখো।"
        )
    ),
    "Flow & Sequences" to listOf(
        LessonPage(
            title = "Lazy sequences",
            text = "A list is a full tray of cookies baked all at once. A sequence is a baker who bakes one cookie only when you ask, so no work is wasted.\n\nmap and filter on a sequence do nothing until a terminal operation like first, count or toList asks for results.\n\nTrace: first() needs only one element, so only the first one goes through map, and that happens after start is printed.\n\nOutput:\n\nstart\nm1 2",
            code = """
                fun main() {
                    val s = sequenceOf(1, 2, 3).map {
                        print("m" + it + " ")
                        it * 2
                    }
                    println("start")
                    println(s.first())
                }
            """.trimIndent(),
            titleBn = "লেজি সিকোয়েন্স (sequence)",
            textBn = "লিস্ট হলো একসাথে বেক করা কুকির পূর্ণ ট্রে। সিকোয়েন্স হলো এমন একজন বেকার যে তুমি চাইলে তবেই একটি কুকি বানায়, তাই কোনো কাজ নষ্ট হয় না।\n\nসিকোয়েন্সে map ও filter কিছুই করে না, যতক্ষণ না first, count বা toList এর মতো শেষ ধাপ ফলাফল চায়।\n\nধাপ: first() এর একটি উপাদানই দরকার, তাই শুধু প্রথমটি map এর ভেতর দিয়ে যায়, এবং তা ঘটে start প্রিন্ট হওয়ার পর।\n\nআউটপুট:\n\nstart\nm1 2"
        ),
        LessonPage(
            title = "Building sequences",
            text = "sequenceOf makes a sequence from values. asSequence turns a collection into one. generateSequence builds a never-ending one from a rule, and take limits how many you use.\n\nSequences help with big data or when you only need the first few results.\n\nTrace: generateSequence(1) { it * 2 } gives 1, 2, 4, 8, 16, and so on. take(5) keeps the first five, and the multiples-of-3 filter counts 3, 6, 9.\n\nOutput:\n\n[1, 2, 4, 8, 16]\n3",
            code = """
                fun main() {
                    val pow = generateSequence(1) { it * 2 }.take(5).toList()
                    println(pow)
                    val c = (1..10).asSequence()
                        .filter { it % 3 == 0 }
                        .count()
                    println(c)
                }
            """.trimIndent(),
            titleBn = "সিকোয়েন্স বানানো",
            textBn = "sequenceOf কয়েকটি মান থেকে সিকোয়েন্স বানায়। asSequence একটি কালেকশনকে সিকোয়েন্সে বদলায়। generateSequence একটি নিয়ম থেকে অন্তহীন সিকোয়েন্স বানায়, আর take কতগুলো নেবে তা সীমিত করে।\n\nবড় ডেটা থাকলে বা শুধু প্রথম কয়েকটি ফল দরকার হলে সিকোয়েন্স কাজে আসে।\n\nধাপ: generateSequence(1) { it * 2 } দেয় 1, 2, 4, 8, 16 ইত্যাদি। take(5) প্রথম পাঁচটি রাখে, আর 3 এর গুণিতক ফিল্টার গোনে 3, 6, 9।\n\nআউটপুট:\n\n[1, 2, 4, 8, 16]\n3"
        ),
        LessonPage(
            title = "Flow: values over time",
            text = "A Flow is a conveyor belt of cookies arriving over time. Inside flow { } you call emit(value) to put one on the belt.\n\nNothing moves until somebody stands at the end and collects. Flows are cold: they start only when a terminal operator such as collect runs.\n\nFlows also have map and filter.\n\nTrace: each number is emitted, multiplied by 10, then printed.\n\nOutput:\n\n10\n20\n30",
            code = """
                import kotlinx.coroutines.*
                import kotlinx.coroutines.flow.*

                fun numbers(): Flow<Int> = flow {
                    for (i in 1..3) {
                        delay(100)
                        emit(i)
                    }
                }

                fun main() = runBlocking {
                    numbers().map { it * 10 }.collect { println(it) }
                }
            """.trimIndent(),
            titleBn = "Flow: সময়ের সাথে আসা মান",
            textBn = "Flow হলো সময়ের সাথে আসতে থাকা কুকির একটি কনভেয়ার বেল্ট। flow { } এর ভেতরে emit(value) ডাকলে একটি মান বেল্টে ওঠে।\n\nকেউ শেষ প্রান্তে দাঁড়িয়ে collect না করলে কিছুই নড়ে না। Flow ঠান্ডা (cold): collect এর মতো শেষ ধাপ না চললে এটি শুরুই হয় না।\n\nFlow এও map ও filter আছে।\n\nধাপ: প্রতিটি সংখ্যা emit হয়, 10 দিয়ে গুণ হয়, তারপর প্রিন্ট হয়।\n\nআউটপুট:\n\n10\n20\n30"
        ),
        LessonPage(
            title = "Sequence vs Flow, mistakes and practice",
            text = "Use a Sequence for lazy work on data you already have. Use a Flow when values arrive over time and need coroutines, such as database updates on Android.\n\nMistake 1: expecting map to run right away. Without a terminal operator, nothing happens.\n\nMistake 2: expecting code in flow { } to run when the flow is created. It runs when you collect.\n\nMistake 3: calling collect outside a coroutine. collect is a suspend function.\n\nPractice idea: make a flow that emits 1 to 5 and collect only the even ones.",
            code = """
                fun main() {
                    val s = sequenceOf(1, 2, 3, 4).map { it * 2 }
                    println(s.toList().sum())
                }
                // Output: 20
            """.trimIndent(),
            titleBn = "Sequence বনাম Flow, সাধারণ ভুল ও অনুশীলন",
            textBn = "ইতিমধ্যে হাতে থাকা ডেটায় লেজি কাজের জন্য Sequence ব্যবহার করো। সময়ের সাথে মান এলে এবং কোরুটিন লাগলে Flow ব্যবহার করো, যেমন অ্যান্ড্রয়েডে ডাটাবেস আপডেট।\n\nভুল ১: map সঙ্গে সঙ্গে চলবে আশা করা। শেষ ধাপ ছাড়া কিছুই হয় না।\n\nভুল ২: flow { } এর কোড flow তৈরির সময় চলবে ভাবা। এটি collect করার সময় চলে।\n\nভুল ৩: কোরুটিনের বাইরে collect ডাকা। collect একটি suspend ফাংশন।\n\nঅনুশীলন: 1 থেকে 5 emit করে এমন একটি flow বানাও এবং শুধু জোড়গুলো collect করো।"
        )
    ),
    "Testing & Idioms" to listOf(
        LessonPage(
            title = "require and check",
            text = "Kotlin has built-in guards. They are like bouncers.\n\nrequire(condition) { message } refuses bad arguments and throws IllegalArgumentException.\n\ncheck(condition) stops the party when something inside is in a bad state and throws IllegalStateException.\n\nTrace: divide(1, 0) fails the require, so runCatching captures it and we print its message.\n\nOutput:\n\n4\nb must not be zero",
            code = """
                fun divide(a: Int, b: Int): Int {
                    require(b != 0) { "b must not be zero" }
                    return a / b
                }

                fun main() {
                    println(divide(8, 2))
                    val r = runCatching { divide(1, 0) }
                    println(r.exceptionOrNull()?.message)
                }
            """.trimIndent(),
            titleBn = "require এবং check",
            textBn = "Kotlin এ কিছু ভেতরের পাহারাদার আছে। এরা দারোয়ানের মতো।\n\nrequire(condition) { message } খারাপ আর্গুমেন্ট ফিরিয়ে দেয় এবং IllegalArgumentException ছোড়ে।\n\ncheck(condition) ভেতরে কিছু খারাপ অবস্থায় থাকলে পার্টি থামিয়ে দেয় এবং IllegalStateException ছোড়ে।\n\nধাপ: divide(1, 0) এ require ব্যর্থ হয়, runCatching তা ধরে এবং আমরা তার বার্তা প্রিন্ট করি।\n\nআউটপুট:\n\n4\nb must not be zero"
        ),
        LessonPage(
            title = "Writing tests",
            text = "Tests are practice drills that tell you right away if your code still plays by the rules.\n\nWith the kotlin.test library, mark a function with @Test and use assertions: assertEquals(expected, actual), assertTrue, and assertFailsWith to check that an exception happens.\n\nTrace: add(2, 3) should be 5, so the first test passes. The second test passes because dividing by zero throws ArithmeticException.\n\nA passing test is silent. A failing test shows what was expected and what was found.",
            code = """
                import kotlin.test.*

                fun add(a: Int, b: Int) = a + b

                class MathTest {
                    @Test
                    fun addWorks() {
                        assertEquals(5, add(2, 3))
                    }

                    @Test
                    fun divideByZeroFails() {
                        val zero = 0
                        assertFailsWith<ArithmeticException> { 1 / zero }
                    }
                }
            """.trimIndent(),
            titleBn = "টেস্ট লেখা",
            textBn = "টেস্ট হলো অনুশীলনী ড্রিল, যা সঙ্গে সঙ্গে জানায় তোমার কোড এখনো নিয়ম মেনে চলছে কি না।\n\nkotlin.test লাইব্রেরিতে ফাংশনে @Test দাও এবং assertion ব্যবহার করো: assertEquals(expected, actual), assertTrue, আর এক্সেপশন ঘটে কি না দেখতে assertFailsWith।\n\nধাপ: add(2, 3) এর ফল 5 হওয়া উচিত, তাই প্রথম টেস্ট পাস করে। দ্বিতীয় টেস্ট পাস করে কারণ শূন্য দিয়ে ভাগ করলে ArithmeticException ওঠে।\n\nপাস করা টেস্ট চুপচাপ থাকে। ব্যর্থ টেস্ট দেখায় কী আশা করা হয়েছিল আর কী পাওয়া গেল।"
        ),
        LessonPage(
            title = "Destructuring",
            text = "Destructuring is unpacking a gift box into separate items on the table. It works with data classes, Pair and Triple.\n\nIf you do not need one part, write an underscore to ignore it.\n\nTrace: Triple(1, 2, 3) gives x = 1, the middle is skipped, and z = 3. Then x + z is 4.\n\nOutput:\n\nAna 20\n7\n4",
            code = """
                data class User(val name: String, val age: Int)

                fun main() {
                    val (name, age) = User("Ana", 20)
                    println(name + " " + age)
                    val (a, b) = Pair(3, 4)
                    println(a + b)
                    val (x, _, z) = Triple(1, 2, 3)
                    println(x + z)
                }
            """.trimIndent(),
            titleBn = "ডিস্ট্রাকচারিং",
            textBn = "ডিস্ট্রাকচারিং (destructuring) হলো উপহারের বাক্স খুলে জিনিসগুলো আলাদা করে টেবিলে রাখা। এটি data class, Pair ও Triple এর সাথে কাজ করে।\n\nকোনো অংশ দরকার না হলে আন্ডারস্কোর _ লিখে তা বাদ দাও।\n\nধাপ: Triple(1, 2, 3) থেকে x = 1, মাঝেরটি বাদ, আর z = 3। তাহলে x + z হয় 4।\n\nআউটপুট:\n\nAna 20\n7\n4"
        ),
        LessonPage(
            title = "Idiomatic Kotlin, mistakes and practice",
            text = "Idiomatic means writing the way Kotlin people usually write. The habits are:\n\n1. Prefer val over var.\n2. Use expressions, like val x = if (...) a else b.\n3. Use safe calls and Elvis instead of manual null checks.\n4. Use data classes for data.\n5. Use collection functions instead of manual loops.\n\nTrace: the idiomatic line filters even numbers, doubles them and sums, with no var and no loop.\n\nOutput:\n\n12\n\nMistake: using require for state problems. require is for arguments, check is for state.\n\nPractice idea: rewrite one of your old for loops using filter and map.",
            code = """
                fun main() {
                    val nums = listOf(1, 2, 3, 4)
                    val total = nums
                        .filter { it % 2 == 0 }
                        .map { it * 2 }
                        .sum()
                    println(total)
                }
            """.trimIndent(),
            titleBn = "Kotlin এর নিজস্ব ধাঁচ, সাধারণ ভুল ও অনুশীলন",
            textBn = "ইডিয়োম্যাটিক (idiomatic) মানে Kotlin প্রোগ্রামাররা সাধারণত যেভাবে লেখে সেভাবে লেখা। অভ্যাসগুলো হলো:\n\n১. var এর বদলে val বেছে নাও।\n২. expression ব্যবহার করো, যেমন val x = if (...) a else b।\n৩. হাতে null পরীক্ষার বদলে সেইফ কল ও Elvis ব্যবহার করো।\n৪. তথ্যের জন্য data class ব্যবহার করো।\n৫. হাতে লুপ লেখার বদলে কালেকশন ফাংশন ব্যবহার করো।\n\nধাপ: ধাঁচ মানা লাইনটি জোড় সংখ্যা ছেঁকে নেয়, দ্বিগুণ করে ও যোগ করে, var বা লুপ ছাড়াই।\n\nআউটপুট:\n\n12\n\nভুল: অবস্থার সমস্যায় require ব্যবহার করা। require আর্গুমেন্টের জন্য, check অবস্থার জন্য।\n\nঅনুশীলন: তোমার পুরনো একটি for লুপ filter ও map দিয়ে নতুন করে লেখো।"
        )
    )
)
