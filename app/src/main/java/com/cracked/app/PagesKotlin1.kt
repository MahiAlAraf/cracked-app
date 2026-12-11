package com.cracked.app

internal val PAGES_KOTLIN_1: Map<String, List<LessonPage>> = mapOf(
    "Hello & Variables" to listOf(
        LessonPage(
            title = "What is a variable?",
            text = "A variable is a labeled jar. You put a value inside (a number, a word) and write a name on the label. Later you can say the name and get the value back.\n\nEvery Kotlin program starts at a function called main. The computer begins reading your instructions there, from top to bottom.\n\nprintln means 'print this and go to a new line'.\n\nIn the code below, name is the label and \"Sam\" is what is inside the jar. The program prints:\n\nSam",
            code = """
                fun main() {
                    val name = "Sam"
                    println(name)
                }
            """.trimIndent(),
            titleBn = "ভ্যারিয়েবল (variable) কী?",
            textBn = "ভ্যারিয়েবল হলো লেবেল লাগানো একটি বয়াম। তুমি বয়ামের ভেতরে একটি মান (সংখ্যা বা শব্দ) রাখো এবং গায়ে একটি নাম লিখে দাও। পরে শুধু নামটা বললেই মানটা ফিরে পাওয়া যায়।\n\nপ্রতিটি Kotlin প্রোগ্রাম main নামের একটি ফাংশন থেকে শুরু হয়। কম্পিউটার সেখান থেকে উপর থেকে নিচে নির্দেশ পড়তে থাকে।\n\nprintln মানে 'এটা প্রিন্ট করো এবং নতুন লাইনে যাও'।\n\nউপরের কোডে name হলো লেবেল আর \"Sam\" হলো বয়ামের ভেতরের জিনিস। প্রোগ্রাম প্রিন্ট করবে:\n\nSam"
        ),
        LessonPage(
            title = "val and var",
            text = "Kotlin gives you two kinds of jars.\n\nval is a sealed jar: once you fill it, you cannot swap the value. var is an open jar: you can put a new value in whenever you like.\n\nPrefer val when the value never changes. It makes your program safer and easier to read. Use var only when you really need change, like a score that goes up.\n\nTrace of the code below: score starts at 10, then score = 10 + 5 = 15. The output is:\n\nDhaka 15",
            code = """
                fun main() {
                    val city = "Dhaka"
                    var score = 10
                    score = score + 5
                    println(city + " " + score)
                }
            """.trimIndent(),
            titleBn = "val এবং var",
            textBn = "Kotlin তোমাকে দুই ধরনের বয়াম দেয়।\n\nval হলো সিল করা বয়াম: একবার ভরলে আর মান বদলানো যায় না। var হলো খোলা বয়াম: যখন খুশি নতুন মান রাখতে পারো।\n\nমান যদি কখনো না বদলায়, তাহলে val ব্যবহার করো। এতে প্রোগ্রাম নিরাপদ ও পড়তে সহজ হয়। শুধু যেখানে সত্যিই পরিবর্তন দরকার, যেমন বাড়তে থাকা স্কোর, সেখানে var ব্যবহার করো।\n\nনিচের কোডের ধাপ: score শুরুতে 10, তারপর score = 10 + 5 = 15। আউটপুট:\n\nDhaka 15"
        ),
        LessonPage(
            title = "Types and printing",
            text = "Every value has a type. The common ones are Int (whole numbers), Double (decimals), Boolean (true or false), Char (one letter) and String (text).\n\nKotlin guesses the type for you. This is called type inference. val age = 20 is an Int.\n\nprintln ends with a new line, but print stays on the same line.\n\nOutput of the code below:\n\n21\nHi there",
            code = """
                fun main() {
                    val age = 20
                    val price = 9.5
                    val isOpen = true
                    val grade = 'A'
                    println(age + 1)
                    print("Hi ")
                    println("there")
                }
            """.trimIndent(),
            titleBn = "টাইপ (type) এবং প্রিন্ট",
            textBn = "প্রতিটি মানের একটি টাইপ থাকে। সাধারণ টাইপগুলো হলো Int (পূর্ণ সংখ্যা), Double (দশমিক সংখ্যা), Boolean (true বা false), Char (একটি অক্ষর) এবং String (লেখা)।\n\nKotlin নিজেই টাইপ অনুমান করে নেয়। একে বলে type inference। val age = 20 লিখলে এটি Int হয়।\n\nprintln শেষে নতুন লাইন দেয়, কিন্তু print একই লাইনে থাকে।\n\nনিচের কোডের আউটপুট:\n\n21\nHi there"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Mistake 1: changing a val. If count is a val, then count = 2 is a compile error. Change it to var if it must change.\n\nMistake 2: integer division. When both numbers are Int, 7 / 2 gives 3, not 3.5, because the decimal part is dropped. Make one side a Double (7 / 2.0) to get 3.5.\n\nMistake 3: forgetting that text needs double quotes: \"Sam\" is text, Sam is a name.\n\nPractice idea: make a val for your name and a var for your age, add 1 to the age, and print both.",
            code = """
                fun main() {
                    println(7 / 2)
                    println(7 / 2.0)
                }
                // Output:
                // 3
                // 3.5
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলন",
            textBn = "ভুল ১: val বদলানো। count যদি val হয়, তাহলে count = 2 লিখলে compile error হবে। বদলাতে চাইলে var ব্যবহার করো।\n\nভুল ২: পূর্ণ সংখ্যার ভাগ। দুটি সংখ্যাই Int হলে 7 / 2 এর ফল 3, 3.5 নয়, কারণ দশমিক অংশ বাদ যায়। একটি সংখ্যা Double করলে (7 / 2.0) ফল 3.5 হয়।\n\nভুল ৩: লেখার জন্য double quote দিতে ভুলে যাওয়া। \"Sam\" হলো লেখা, আর Sam হলো একটি নাম।\n\nঅনুশীলন: নামের জন্য একটি val এবং বয়সের জন্য একটি var বানাও, বয়সে 1 যোগ করো এবং দুটোই প্রিন্ট করো।"
        )
    ),
    "Conditions & when" to listOf(
        LessonPage(
            title = "Making decisions with if",
            text = "Programs often need to choose. Think of a fork in the road: if it is raining you take an umbrella, otherwise you do not.\n\nif checks a condition that is either true or false. If it is true, the first block runs. If not, the else block runs.\n\nIn the code below, temp > 25 is true because 30 is bigger than 25. The output is:\n\nHot",
            code = """
                fun main() {
                    val temp = 30
                    if (temp > 25) {
                        println("Hot")
                    } else {
                        println("Cool")
                    }
                }
            """.trimIndent(),
            titleBn = "if দিয়ে সিদ্ধান্ত নেওয়া",
            textBn = "প্রোগ্রামকে প্রায়ই বেছে নিতে হয়। ভাবো একটি দু-মাথার রাস্তা: বৃষ্টি হলে ছাতা নাও, না হলে নিও না।\n\nif একটি শর্ত পরীক্ষা করে, যা হয় true নয় false। শর্ত true হলে প্রথম ব্লক চলে। না হলে else ব্লক চলে।\n\nনিচের কোডে temp > 25 শর্তটি true, কারণ 30 বড় 25 এর চেয়ে। আউটপুট:\n\nHot"
        ),
        LessonPage(
            title = "if gives back a value",
            text = "In Kotlin, if is an expression. That means it can hand you a value, like a vending machine handing out a snack.\n\nThis is why Kotlin has no ternary operator (the ? : of other languages). You simply write if (...) a else b.\n\nTrace: a = 8, b = 5. Is 8 > 5? Yes, so big becomes 8. The label is 'even' because 8 % 2 is 0.\n\nOutput:\n\n8\neven",
            code = """
                fun main() {
                    val a = 8
                    val b = 5
                    val big = if (a > b) a else b
                    println(big)
                    val label = if (a % 2 == 0) "even" else "odd"
                    println(label)
                }
            """.trimIndent(),
            titleBn = "if একটি মান ফেরত দেয়",
            textBn = "Kotlin এ if হলো একটি expression। অর্থাৎ এটি একটি মান তোমার হাতে তুলে দিতে পারে, ঠিক যেমন ভেন্ডিং মেশিন একটি স্ন্যাক বের করে দেয়।\n\nএ কারণেই Kotlin এ ternary operator (অন্য ভাষার ? : ) নেই। তুমি শুধু লেখো if (...) a else b।\n\nধাপ: a = 8, b = 5। 8 > 5 কি সত্যি? হ্যাঁ, তাই big হয় 8। 8 % 2 হলো 0, তাই label হয় 'even'।\n\nআউটপুট:\n\n8\neven"
        ),
        LessonPage(
            title = "when: many choices",
            text = "When you have many options, a long chain of if gets messy. Kotlin has when instead of switch.\n\nPress one button and exactly one branch runs. Each branch uses an arrow ->. You can list several values with commas, test a range with in, and finish with else for everything left.\n\nTrace: day is 3, which matches the branch 3, so name becomes \"Wed\". For the second when, 7 is in 6..10 so we get b.\n\nOutput:\n\nWed\nb",
            code = """
                fun main() {
                    val day = 3
                    val name = when (day) {
                        1 -> "Mon"
                        2 -> "Tue"
                        3 -> "Wed"
                        else -> "Other"
                    }
                    println(name)
                    val x = 7
                    println(when (x) { in 1..5 -> "a"; in 6..10 -> "b"; else -> "c" })
                }
            """.trimIndent(),
            titleBn = "when: অনেক বিকল্প",
            textBn = "অনেক বিকল্প থাকলে লম্বা if এর সারি এলোমেলো হয়ে যায়। Kotlin এ switch এর বদলে আছে when।\n\nএকটি বাটন চাপলে ঠিক একটি শাখা (branch) চলে। প্রতিটি শাখায় তীর চিহ্ন -> থাকে। কমা দিয়ে কয়েকটি মান লেখা যায়, in দিয়ে রেঞ্জ পরীক্ষা করা যায়, আর বাকি সবকিছুর জন্য শেষে else দেওয়া হয়।\n\nধাপ: day হলো 3, যা শাখা 3 এর সাথে মেলে, তাই name হয় \"Wed\"। দ্বিতীয় when এ 7 হলো 6..10 এর মধ্যে, তাই b পাই।\n\nআউটপুট:\n\nWed\nb"
        ),
        LessonPage(
            title = "when without argument, and == vs ===",
            text = "A when with no argument works like an if / else if chain. Every branch is a full condition, and the first true one wins.\n\nTrace: score is 85. 85 >= 90 is false, 85 >= 80 is true, so the grade is B.\n\nAlso remember: == compares contents (are the two strings equal?), while === asks whether two references are the very same object. For everyday work, use ==.\n\nOutput:\n\nB\ntrue",
            code = """
                fun main() {
                    val score = 85
                    val grade = when {
                        score >= 90 -> "A"
                        score >= 80 -> "B"
                        else -> "C"
                    }
                    println(grade)
                    println("hi" == "h" + "i")
                }
            """.trimIndent(),
            titleBn = "আর্গুমেন্ট ছাড়া when এবং == বনাম ===",
            textBn = "আর্গুমেন্ট ছাড়া when অনেকটা if / else if সারির মতো কাজ করে। প্রতিটি শাখা একটি পূর্ণ শর্ত, আর প্রথম যে শর্তটি true হয় সেটিই জেতে।\n\nধাপ: score হলো 85। 85 >= 90 মিথ্যা, 85 >= 80 সত্যি, তাই grade হয় B।\n\nআরও মনে রাখো: == মানের তুলনা করে (দুটি লেখা কি সমান?), আর === জিজ্ঞেস করে দুটি রেফারেন্স একই অবজেক্ট কি না। সাধারণ কাজে == ব্যবহার করো।\n\nআউটপুট:\n\nB\ntrue"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Mistake 1: using = instead of ==. A single = stores a value, a double == compares.\n\nMistake 2: forgetting else when you use when as an expression. If when must give a value, it has to cover every case, so add else.\n\nMistake 3: thinking when falls through like old switch. It does not. Only one branch runs, and no break is needed.\n\nPractice idea: write a when that turns a number 1 to 7 into a day name, with else for anything else.",
            code = """
                fun main() {
                    val n = 5
                    // val r = when (n) { 1 -> "one" }   <- error, no else
                    val r = when (n) {
                        1 -> "one"
                        else -> "many"
                    }
                    println(r)
                }
                // Output: many
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলন",
            textBn = "ভুল ১: == এর জায়গায় = লেখা। একটি = মান রাখে, আর দুটি == তুলনা করে।\n\nভুল ২: when কে expression হিসেবে ব্যবহার করলে else দিতে ভুলে যাওয়া। when কে মান দিতে হলে সব ক্ষেত্র ঢাকতে হয়, তাই else যোগ করো।\n\nভুল ৩: পুরনো switch এর মতো fall through ভাবা। Kotlin এ তা হয় না। শুধু একটি শাখা চলে, break লাগে না।\n\nঅনুশীলন: 1 থেকে 7 সংখ্যাকে বারের নামে বদলানোর একটি when লেখো, বাকি সবকিছুর জন্য else রাখো।"
        )
    ),
    "Loops & Ranges" to listOf(
        LessonPage(
            title = "Why loops?",
            text = "Imagine writing println 100 times by hand. A loop does the repeating for you, like running laps around a track.\n\nA range such as 1..5 is just the list of lap numbers: 1, 2, 3, 4, 5. Both ends are included.\n\nfor (i in 1..5) means 'for each number i from 1 to 5, run the block'. The variable i takes a new value every lap.\n\nOutput of the code below:\n\n1\n2\n3",
            code = """
                fun main() {
                    for (i in 1..3) {
                        println(i)
                    }
                }
            """.trimIndent(),
            titleBn = "লুপ কেন দরকার?",
            textBn = "কল্পনা করো println হাতে 100 বার লিখতে হচ্ছে। লুপ এই পুনরাবৃত্তির কাজটি তোমার জন্য করে দেয়, ঠিক যেমন মাঠের চারপাশে ল্যাপ দেওয়া।\n\n1..5 এর মতো রেঞ্জ হলো ল্যাপ নম্বরের তালিকা: 1, 2, 3, 4, 5। দুই প্রান্তই ধরা হয়।\n\nfor (i in 1..5) মানে 'i এর প্রতিটি মানের জন্য, 1 থেকে 5 পর্যন্ত, ব্লকটি চালাও'। প্রতি ল্যাপে i নতুন মান পায়।\n\nনিচের কোডের আউটপুট:\n\n1\n2\n3"
        ),
        LessonPage(
            title = "Range tools: until, downTo, step",
            text = "Ranges have friendly helpers.\n\n1 until 5 stops before 5, so you get 1, 2, 3, 4.\n\n5 downTo 1 counts backwards: 5, 4, 3, 2, 1.\n\nstep skips values: 10 downTo 1 step 3 gives 10, 7, 4, 1.\n\nTrace of the sum loop: sum starts at 0, then 1, 3, 6, 10, 15 as i goes 1 to 5.\n\nOutput:\n\n15\n10 7 4 1",
            code = """
                fun main() {
                    var sum = 0
                    for (i in 1..5) {
                        sum += i
                    }
                    println(sum)
                    for (i in 10 downTo 1 step 3) {
                        print(i.toString() + " ")
                    }
                }
            """.trimIndent(),
            titleBn = "রেঞ্জের সহায়ক: until, downTo, step",
            textBn = "রেঞ্জের কিছু সুবিধাজনক সহায়ক আছে।\n\n1 until 5 পাঁচের আগেই থামে, তাই পাওয়া যায় 1, 2, 3, 4।\n\n5 downTo 1 উল্টো দিকে গোনে: 5, 4, 3, 2, 1।\n\nstep কিছু মান বাদ দেয়: 10 downTo 1 step 3 দেয় 10, 7, 4, 1।\n\nযোগফলের লুপের ধাপ: sum শুরুতে 0, i যখন 1 থেকে 5 যায় তখন sum হয় 1, 3, 6, 10, 15।\n\nআউটপুট:\n\n15\n10 7 4 1"
        ),
        LessonPage(
            title = "while and do-while",
            text = "Use while when you do not know how many laps you need. It keeps going while the condition is true.\n\nTrace: i = 0, then 4, then 8, then 12. At 12 the condition i < 10 is false, so the loop stops.\n\ndo-while is similar, but it runs the block first and checks the condition after. So it always runs at least once.\n\nOutput of the code below:\n\n12\nran once",
            code = """
                fun main() {
                    var i = 0
                    while (i < 10) {
                        i += 4
                    }
                    println(i)
                    do {
                        println("ran once")
                    } while (false)
                }
            """.trimIndent(),
            titleBn = "while এবং do-while",
            textBn = "কত ল্যাপ লাগবে জানা না থাকলে while ব্যবহার করো। শর্ত true থাকা পর্যন্ত এটি চলতে থাকে।\n\nধাপ: i = 0, তারপর 4, তারপর 8, তারপর 12। 12 এ i < 10 শর্তটি মিথ্যা, তাই লুপ থামে।\n\ndo-while একই রকম, কিন্তু আগে ব্লক চালায় এবং পরে শর্ত দেখে। তাই এটি অন্তত একবার চলেই।\n\nনিচের কোডের আউটপুট:\n\n12\nran once"
        ),
        LessonPage(
            title = "break and continue",
            text = "break means 'leave the track now'. continue means 'skip this lap and go to the next one'.\n\nTrace for i from 1 to 5: i = 1 prints 1. i = 2 hits continue, so nothing is printed. i = 3 prints 3. i = 4 hits break, so the loop ends.\n\nOutput:\n\n13",
            code = """
                fun main() {
                    for (i in 1..5) {
                        if (i == 2) continue
                        if (i == 4) break
                        print(i)
                    }
                }
            """.trimIndent(),
            titleBn = "break এবং continue",
            textBn = "break মানে 'এখনই ট্র্যাক ছেড়ে বেরিয়ে যাও'। continue মানে 'এই ল্যাপটা বাদ দিয়ে পরেরটায় যাও'।\n\n1 থেকে 5 পর্যন্ত i এর ধাপ: i = 1 হলে 1 প্রিন্ট হয়। i = 2 এ continue চলে, তাই কিছু প্রিন্ট হয় না। i = 3 এ 3 প্রিন্ট হয়। i = 4 এ break চলে, তাই লুপ শেষ।\n\nআউটপুট:\n\n13"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Mistake 1: counting backwards with 5..1. A range only counts up, so it is empty and the loop body never runs. Use 5 downTo 1.\n\nMistake 2: forgetting that 1..5 includes 5, but 1 until 5 does not.\n\nMistake 3: an infinite loop. If the variable in a while condition never changes, the loop never ends.\n\nPractice idea: print the even numbers from 2 to 20 using step, then add them all up with a var.",
            code = """
                fun main() {
                    for (i in 5..1) {
                        println(i)
                    }
                    println("done")
                }
                // Output: done
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলন",
            textBn = "ভুল ১: 5..1 দিয়ে উল্টো গোনা। রেঞ্জ শুধু উপরের দিকে গোনে, তাই এটি খালি এবং লুপের ভেতরের কোড কখনো চলে না। 5 downTo 1 ব্যবহার করো।\n\nভুল ২: ভুলে যাওয়া যে 1..5 এ 5 ধরা হয়, কিন্তু 1 until 5 এ ধরা হয় না।\n\nভুল ৩: অনন্ত লুপ। while এর শর্তের ভ্যারিয়েবল কখনো না বদলালে লুপ কখনো শেষ হয় না।\n\nঅনুশীলন: step ব্যবহার করে 2 থেকে 20 পর্যন্ত জোড় সংখ্যা প্রিন্ট করো, তারপর একটি var দিয়ে সবগুলো যোগ করো।"
        )
    ),
    "Functions" to listOf(
        LessonPage(
            title = "What is a function?",
            text = "A function is a recipe card. You write the steps once, give the recipe a name, and then 'cook' it whenever you want just by saying the name.\n\nYou declare it with the keyword fun. Writing the name with parentheses, like sayHi(), is called calling the function.\n\nWhy use them? You avoid repeating code, and every piece gets a clear name.\n\nOutput of the code below:\n\nHi!\nHi!",
            code = """
                fun sayHi() {
                    println("Hi!")
                }

                fun main() {
                    sayHi()
                    sayHi()
                }
            """.trimIndent(),
            titleBn = "ফাংশন (function) কী?",
            textBn = "ফাংশন হলো একটি রেসিপি কার্ড। ধাপগুলো তুমি একবার লেখো, রেসিপির একটি নাম দাও, তারপর যখন খুশি শুধু নাম বলেই সেটি 'রান্না' করতে পারো।\n\nfun কিওয়ার্ড দিয়ে ফাংশন ঘোষণা করা হয়। sayHi() এর মতো নাম ও বন্ধনী লেখাকে বলে ফাংশন কল করা।\n\nকেন ব্যবহার করব? একই কোড বারবার লিখতে হয় না, আর প্রতিটি অংশের একটি স্পষ্ট নাম থাকে।\n\nনিচের কোডের আউটপুট:\n\nHi!\nHi!"
        ),
        LessonPage(
            title = "Parameters and return values",
            text = "Ingredients go in, a dish comes out. The ingredients are parameters, written as name: Type. The dish is the return value, whose type is written after the parentheses.\n\nreturn hands the result back to whoever called the function.\n\nTrace: add(2, 3) sets a = 2 and b = 3, computes 5, and returns it. The variable total holds 5.\n\nOutput:\n\n5",
            code = """
                fun add(a: Int, b: Int): Int {
                    return a + b
                }

                fun main() {
                    val total = add(2, 3)
                    println(total)
                }
            """.trimIndent(),
            titleBn = "প্যারামিটার ও রিটার্ন মান",
            textBn = "উপাদান ভেতরে যায়, খাবার বেরিয়ে আসে। উপাদানগুলো হলো প্যারামিটার (parameter), যা name: Type আকারে লেখা হয়। খাবারটি হলো রিটার্ন মান, যার টাইপ বন্ধনীর পরে লেখা হয়।\n\nreturn ফলাফলটি ফাংশন যে ডেকেছে তার কাছে ফিরিয়ে দেয়।\n\nধাপ: add(2, 3) এ a = 2 ও b = 3 হয়, যোগফল 5 হিসাব হয় এবং তা ফেরত যায়। total এ থাকে 5।\n\nআউটপুট:\n\n5"
        ),
        LessonPage(
            title = "Default and named arguments",
            text = "A parameter can have a default value, like a recipe that says 'add salt unless told otherwise'. If the caller skips it, the default is used.\n\nYou can also pass arguments by name, which makes calls easy to read and lets you change the order.\n\nTrace: greet(\"Sam\") uses the default greeting \"Hello\". The second call names both arguments.\n\nOutput:\n\nHello, Sam\nHi, Ana",
            code = """
                fun greet(name: String, greeting: String = "Hello"): String {
                    return greeting + ", " + name
                }

                fun main() {
                    println(greet("Sam"))
                    println(greet(greeting = "Hi", name = "Ana"))
                }
            """.trimIndent(),
            titleBn = "ডিফল্ট ও নামযুক্ত আর্গুমেন্ট",
            textBn = "প্যারামিটারের একটি ডিফল্ট মান থাকতে পারে, ঠিক যেমন রেসিপিতে লেখা থাকে 'অন্য কিছু না বললে লবণ দাও'। কল করার সময় বাদ দিলে ডিফল্ট মানটি ব্যবহার হয়।\n\nআর্গুমেন্ট নাম দিয়েও পাঠানো যায়। এতে কল পড়া সহজ হয় এবং ক্রম বদলানো যায়।\n\nধাপ: greet(\"Sam\") ডিফল্ট greeting \"Hello\" ব্যবহার করে। দ্বিতীয় কলে দুটি আর্গুমেন্টেরই নাম দেওয়া আছে।\n\nআউটপুট:\n\nHello, Sam\nHi, Ana"
        ),
        LessonPage(
            title = "Shorter functions, Unit and vararg",
            text = "If a function is just one expression, write it with an equals sign: fun square(x: Int) = x * x. Kotlin works out the return type.\n\nA function that gives back nothing useful returns Unit (like void in other languages). You never need to write it.\n\nvararg lets a function take any number of arguments of one type.\n\nOutput of the code below:\n\n36\n10",
            code = """
                fun square(x: Int) = x * x

                fun total(vararg n: Int) = n.sum()

                fun main() {
                    println(square(6))
                    println(total(1, 2, 3, 4))
                }
            """.trimIndent(),
            titleBn = "ছোট ফাংশন, Unit এবং vararg",
            textBn = "ফাংশন যদি মাত্র একটি expression হয়, তাহলে সমান চিহ্ন দিয়ে লেখা যায়: fun square(x: Int) = x * x। রিটার্ন টাইপ Kotlin নিজেই বুঝে নেয়।\n\nযে ফাংশন কাজের মতো কিছু ফেরত দেয় না সে Unit ফেরত দেয় (অন্য ভাষার void এর মতো)। এটি লিখতে হয় না।\n\nvararg দিয়ে একই টাইপের যেকোনো সংখ্যক আর্গুমেন্ট নেওয়া যায়।\n\nনিচের কোডের আউটপুট:\n\n36\n10"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Mistake 1: changing a parameter inside the function. Parameters are read-only, like val, so x = x + 1 is an error. Make a new variable instead.\n\nMistake 2: wrong return type. If a function returns an Int, you cannot store the result in a String variable.\n\nMistake 3: forgetting to use the result. Calling add(2, 3) alone computes 5 but throws it away. Print it or store it.\n\nPractice idea: write fun isEven(n: Int) that returns true for even numbers, and test it with 4 and 7.",
            code = """
                fun inc(x: Int): Int {
                    val y = x + 1
                    return y
                }

                fun main() {
                    println(inc(5))
                }
                // Output: 6
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলন",
            textBn = "ভুল ১: ফাংশনের ভেতরে প্যারামিটার বদলানো। প্যারামিটার val এর মতো শুধু পড়ার জন্য, তাই x = x + 1 লিখলে error হয়। এর বদলে নতুন ভ্যারিয়েবল বানাও।\n\nভুল ২: ভুল রিটার্ন টাইপ। ফাংশন Int ফেরত দিলে ফলটি String ভ্যারিয়েবলে রাখা যায় না।\n\nভুল ৩: ফলাফল ব্যবহার না করা। শুধু add(2, 3) কল করলে 5 হিসাব হয় কিন্তু ফেলে দেওয়া হয়। এটি প্রিন্ট করো বা কোথাও রাখো।\n\nঅনুশীলন: fun isEven(n: Int) লেখো যা জোড় সংখ্যার জন্য true ফেরত দেয়, এবং 4 ও 7 দিয়ে পরীক্ষা করো।"
        )
    ),
    "Null Safety" to listOf(
        LessonPage(
            title = "The empty box problem",
            text = "null means 'nothing here', like an empty gift box. In many languages, using a null by mistake crashes the app. It is one of the most famous bugs.\n\nKotlin fixes this with a rule: a normal type such as String can never hold null. If you want a box that may be empty, you add a question mark: String?.\n\nThe compiler then makes you handle the empty case before the app ever runs.\n\nThe code below compiles fine. Output:\n\nnull",
            code = """
                fun main() {
                    val a: String = "hi"
                    val b: String? = null
                    println(a)
                    println(b)
                }
                // Output:
                // hi
                // null
            """.trimIndent(),
            titleBn = "খালি বাক্সের সমস্যা",
            textBn = "null মানে 'এখানে কিছু নেই', যেন একটি খালি উপহারের বাক্স। অনেক ভাষায় ভুলে null ব্যবহার করলে অ্যাপ ক্র্যাশ করে। এটি সবচেয়ে বিখ্যাত বাগগুলোর একটি।\n\nKotlin এর নিয়ম হলো: String এর মতো সাধারণ টাইপ কখনো null রাখতে পারে না। খালি থাকতে পারে এমন বাক্স চাইলে প্রশ্নচিহ্ন যোগ করো: String?।\n\nতখন অ্যাপ চালানোর আগেই কম্পাইলার তোমাকে খালি অবস্থা সামলাতে বাধ্য করে।\n\nউপরের কোড ঠিকমতো কম্পাইল হয়। আউটপুট:\n\nhi\nnull"
        ),
        LessonPage(
            title = "Safe call ?.",
            text = "You cannot ask an empty box for its length. The safe call ?. is like peeking in carefully: if the box has something, you get the answer, and if it is empty, you get null instead of a crash.\n\nTrace: name has \"Kotlin\" (6 letters), so name?.length is 6. After we set name to null, name?.length is null.\n\nOutput:\n\n6\nnull",
            code = """
                fun main() {
                    var name: String? = "Kotlin"
                    println(name?.length)
                    name = null
                    println(name?.length)
                }
            """.trimIndent(),
            titleBn = "সেইফ কল ?.",
            textBn = "খালি বাক্সকে তুমি তার দৈর্ঘ্য জিজ্ঞেস করতে পারো না। সেইফ কল ?. হলো সাবধানে উঁকি দেওয়ার মতো: বাক্সে কিছু থাকলে উত্তর পাবে, আর খালি থাকলে ক্র্যাশ না হয়ে null পাবে।\n\nধাপ: name এ আছে \"Kotlin\" (6 অক্ষর), তাই name?.length হলো 6। name কে null করার পরে name?.length হয় null।\n\nআউটপুট:\n\n6\nnull"
        ),
        LessonPage(
            title = "Elvis ?: and let",
            text = "The Elvis operator ?: gives a backup value when the left side is null. It is your spare gift.\n\nlet runs a block only when the value is not null. Inside the block the value is called it.\n\nTrace: nick is null, so Elvis gives \"unknown\". city is not null, so let runs and prints the greeting. For a missing size we can also write a number default.\n\nOutput:\n\nunknown\nHello Dhaka\n0",
            code = """
                fun main() {
                    val nick: String? = null
                    println(nick ?: "unknown")
                    val city: String? = "Dhaka"
                    city?.let { println("Hello " + it) }
                    val len: Int = nick?.length ?: 0
                    println(len)
                }
            """.trimIndent(),
            titleBn = "Elvis ?: এবং let",
            textBn = "Elvis operator ?: বাঁ দিকের মান null হলে একটি বিকল্প মান দেয়। এটি তোমার অতিরিক্ত উপহার।\n\nlet ব্লকটি শুধু তখনই চালায় যখন মান null নয়। ব্লকের ভেতরে মানটির নাম হয় it।\n\nধাপ: nick হলো null, তাই Elvis দেয় \"unknown\"। city null নয়, তাই let চলে এবং শুভেচ্ছা প্রিন্ট করে। দৈর্ঘ্য না থাকলে সংখ্যার ডিফল্টও দেওয়া যায়।\n\nআউটপুট:\n\nunknown\nHello Dhaka\n0"
        ),
        LessonPage(
            title = "!! and smart casts",
            text = "The not-null assertion !! shakes the box and shouts 'it must have something!'. If the box is empty, the app crashes with a NullPointerException. Use it rarely.\n\nA better way is a null check. After if (s != null), Kotlin knows s is safe inside the block and lets you use s.length directly. This is a smart cast.\n\nOutput of the code below:\n\n2",
            code = """
                fun main() {
                    val s: String? = "hi"
                    if (s != null) {
                        println(s.length)
                    }
                    val t: String? = null
                    // println(t!!.length)  <- would crash
                }
            """.trimIndent(),
            titleBn = "!! এবং স্মার্ট কাস্ট",
            textBn = "not-null assertion !! বাক্স ঝাঁকিয়ে চিৎকার করে বলে 'এতে কিছু একটা থাকতেই হবে!'। বাক্স খালি থাকলে অ্যাপ NullPointerException দিয়ে ক্র্যাশ করে। এটি কম ব্যবহার করো।\n\nভালো উপায় হলো null পরীক্ষা করা। if (s != null) এর পরে Kotlin জানে ব্লকের ভেতরে s নিরাপদ, তাই সরাসরি s.length ব্যবহার করা যায়। একে বলে স্মার্ট কাস্ট (smart cast)।\n\nনিচের কোডের আউটপুট:\n\n2"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Mistake 1: calling s.length on a String? directly. The compiler refuses. Use s?.length, a null check, or give a default with ?:.\n\nMistake 2: using !! everywhere just to silence the compiler. That brings the crash back.\n\nMistake 3: giving null to a normal type: val x: String = null is an error. Declare String? instead.\n\nPractice idea: make a val of type Int? that is null, then print it plus 1 using ?: 0 as the default.",
            code = """
                fun main() {
                    val x: Int? = null
                    val y = x ?: 5
                    println(y + 1)
                }
                // Output: 6
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলন",
            textBn = "ভুল ১: String? এর উপর সরাসরি s.length কল করা। কম্পাইলার তা মানে না। s?.length, null পরীক্ষা, বা ?: দিয়ে ডিফল্ট ব্যবহার করো।\n\nভুল ২: কম্পাইলারকে চুপ করাতে সব জায়গায় !! ব্যবহার করা। এতে ক্র্যাশ আবার ফিরে আসে।\n\nভুল ৩: সাধারণ টাইপে null দেওয়া: val x: String = null লিখলে error হয়। এর বদলে String? ঘোষণা করো।\n\nঅনুশীলন: Int? টাইপের একটি val বানাও যার মান null, তারপর ডিফল্ট হিসেবে ?: 0 দিয়ে তার সাথে 1 যোগ করে প্রিন্ট করো।"
        )
    ),
    "Classes & Objects" to listOf(
        LessonPage(
            title = "A class is a blueprint",
            text = "Think of a cookie cutter. The cutter is the class, and each cookie you cut is an object. Every cookie has the same shape but can have its own sprinkles.\n\nA class describes what something has (properties) and what it can do (functions). In Kotlin you create an object by calling the class like a function. There is no new keyword.\n\nOutput of the code below:\n\nSam\n0",
            code = """
                class Player(val name: String, var score: Int = 0)

                fun main() {
                    val p = Player("Sam")
                    println(p.name)
                    println(p.score)
                }
            """.trimIndent(),
            titleBn = "ক্লাস হলো নকশা",
            textBn = "একটি কুকি কাটার ভাবো। কাটারটি হলো ক্লাস (class), আর তুমি যে কুকিগুলো কাটো সেগুলো এক-একটি অবজেক্ট (object)। সব কুকির আকার একই, কিন্তু প্রতিটির নিজের স্প্রিঙ্কল থাকতে পারে।\n\nক্লাস বর্ণনা করে কোনো জিনিসের কী আছে (property) এবং সে কী করতে পারে (function)। Kotlin এ ক্লাসকে ফাংশনের মতো কল করলেই অবজেক্ট তৈরি হয়। new কিওয়ার্ড লাগে না।\n\nনিচের কোডের আউটপুট:\n\nSam\n0"
        ),
        LessonPage(
            title = "Constructor properties",
            text = "The part in parentheses after the class name is the primary constructor. It is where you choose the flavor of each cookie.\n\nIf a parameter is marked val or var, it becomes a property right away. val is read-only, var can change. A default value like score: Int = 0 lets you skip that argument.\n\nTrace: p.score starts at 0, then we assign 50. The name cannot be changed because it is a val.\n\nOutput:\n\n50",
            code = """
                class Player(val name: String, var score: Int = 0)

                fun main() {
                    val p = Player("Sam")
                    p.score = 50
                    println(p.score)
                    // p.name = "Bob"  <- error, name is val
                }
            """.trimIndent(),
            titleBn = "কনস্ট্রাক্টরের প্রপার্টি",
            textBn = "ক্লাসের নামের পরে বন্ধনীর ভেতরের অংশটি হলো primary constructor। এখানেই তুমি প্রতিটি কুকির স্বাদ ঠিক করো।\n\nকোনো প্যারামিটারের আগে val বা var থাকলে সেটি সঙ্গে সঙ্গে প্রপার্টি হয়ে যায়। val শুধু পড়া যায়, var বদলানো যায়। score: Int = 0 এর মতো ডিফল্ট মান থাকলে ঐ আর্গুমেন্ট বাদ দেওয়া যায়।\n\nধাপ: p.score শুরুতে 0, তারপর আমরা 50 দিই। name বদলানো যাবে না কারণ সেটি val।\n\nআউটপুট:\n\n50"
        ),
        LessonPage(
            title = "init and member functions",
            text = "An init block is a little step that always runs the moment an object is created, like the first stamp on a new cookie.\n\nFunctions inside a class are called members. They can read and change the object's own properties.\n\nTrace: creating Player(\"Sam\") runs init and prints the first line. addScore(30) changes score from 0 to 30.\n\nOutput:\n\nCreated Sam\n30",
            code = """
                class Player(val name: String, var score: Int = 0) {
                    init {
                        println("Created " + name)
                    }
                    fun addScore(points: Int) {
                        score += points
                    }
                }

                fun main() {
                    val p = Player("Sam")
                    p.addScore(30)
                    println(p.score)
                }
            """.trimIndent(),
            titleBn = "init এবং সদস্য ফাংশন",
            textBn = "init ব্লক হলো একটি ছোট ধাপ যা অবজেক্ট তৈরির মুহূর্তেই সবসময় চলে, যেন নতুন কুকির উপর প্রথম ছাপ।\n\nক্লাসের ভেতরের ফাংশনগুলোকে বলে member। এরা অবজেক্টের নিজের প্রপার্টি পড়তে ও বদলাতে পারে।\n\nধাপ: Player(\"Sam\") বানালে init চলে এবং প্রথম লাইন প্রিন্ট হয়। addScore(30) score কে 0 থেকে 30 করে।\n\nআউটপুট:\n\nCreated Sam\n30"
        ),
        LessonPage(
            title = "Custom getters and references",
            text = "A property can compute its value with a custom getter. The getter runs every time you read the property.\n\nAlso, a variable holds a reference to an object, like a TV remote. If you copy the variable, you copy the remote, not the TV. Both remotes control the same object.\n\nTrace: a and b point to one Counter, so two inc() calls make count 2.\n\nOutput:\n\n10\n2",
            code = """
                class Rect(val w: Int, val h: Int) {
                    val area: Int
                        get() = w * h
                }

                class Counter { var count = 0 }

                fun main() {
                    println(Rect(2, 5).area)
                    val a = Counter()
                    val b = a
                    a.count++
                    b.count++
                    println(a.count)
                }
            """.trimIndent(),
            titleBn = "কাস্টম getter এবং রেফারেন্স",
            textBn = "একটি প্রপার্টি কাস্টম getter দিয়ে নিজের মান হিসাব করতে পারে। প্রপার্টি পড়লেই প্রতিবার getter চলে।\n\nআরও মনে রাখো, ভ্যারিয়েবল অবজেক্টের রেফারেন্স রাখে, অনেকটা টিভির রিমোটের মতো। ভ্যারিয়েবল কপি করলে রিমোট কপি হয়, টিভি নয়। দুটি রিমোটই একই অবজেক্ট চালায়।\n\nধাপ: a ও b একটি Counter এর দিকেই নির্দেশ করে, তাই দুবার count বাড়ালে count হয় 2।\n\nআউটপুট:\n\n10\n2"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Mistake 1: writing new Player(\"Sam\"). Kotlin has no new. Just write Player(\"Sam\").\n\nMistake 2: changing a val property. If the constructor says val n, then p.n = 2 is an error. Use var if it must change.\n\nMistake 3: thinking val b = a makes a separate copy. It does not. Both names point to the same object.\n\nPractice idea: make a class Book(val title: String, var pages: Int) with a function that adds pages, and print the total.",
            code = """
                class P(val n: Int)

                fun main() {
                    val p = P(1)
                    println(p.n)
                    // p.n = 2  <- error, n is val
                }
                // Output: 1
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলন",
            textBn = "ভুল ১: new Player(\"Sam\") লেখা। Kotlin এ new নেই। শুধু Player(\"Sam\") লেখো।\n\nভুল ২: val প্রপার্টি বদলানো। কনস্ট্রাক্টরে val n থাকলে p.n = 2 লিখলে error হয়। বদলাতে হলে var ব্যবহার করো।\n\nভুল ৩: val b = a লিখলে আলাদা কপি তৈরি হয় ভাবা। তা হয় না। দুটি নামই একই অবজেক্টকে দেখায়।\n\nঅনুশীলন: Book(val title: String, var pages: Int) নামে একটি ক্লাস বানাও, যার একটি ফাংশন পৃষ্ঠা যোগ করে, তারপর মোট পৃষ্ঠা প্রিন্ট করো।"
        )
    )
)
