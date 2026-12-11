package com.cracked.app

internal val PAGES_PYTHON_1: Map<String, List<LessonPage>> = mapOf(
    "Variables & Print" to listOf(
        LessonPage(
            title = "What is a variable?",
            text = "Imagine a small box with a label on it. The label says age and inside the box there is the number 20. That is exactly what a variable is: a name (the label) that points to a value (the thing inside).\n\nWhy do we need it? Because programs must remember things: a player's score, a user's name, the price of a product. Without a name you could not find the value again later.\n\nIn Python you make a variable with the equals sign. Read it as 'put the value on the right into the name on the left'. You never have to say what kind of value it is. Python looks at the value and works out the type by itself.",
            code = """
            age = 20
            name = "Sam"
            print(age)     # prints 20
            print(name)    # prints Sam
            """.trimIndent(),
            titleBn = "ভ্যারিয়েবল (variable) কী?",
            textBn = "ভাবো একটা ছোট বাক্সের গায়ে লেবেল লাগানো আছে। লেবেলে লেখা age আর বাক্সের ভেতরে আছে সংখ্যা 20। ভ্যারিয়েবল (variable) ঠিক এমনই: একটা নাম (লেবেল), যা একটা মানকে (value) চেনায়।\n\nএটা কেন দরকার? কারণ প্রোগ্রামকে অনেক কিছু মনে রাখতে হয়, যেমন খেলোয়াড়ের স্কোর, ব্যবহারকারীর নাম বা পণ্যের দাম। নাম না থাকলে পরে সেই মান আর খুঁজে পাওয়া যেত না।\n\nPython-এ সমান চিহ্ন (=) দিয়ে ভ্যারিয়েবল বানাতে হয়। এটাকে পড়ো এভাবে: ডানের মানটা বাঁয়ের নামে রাখো। মানটা কী ধরনের তা আলাদা করে বলতে হয় না, Python নিজেই বুঝে নেয়।"
        ),
        LessonPage(
            title = "Storing and changing values",
            text = "A variable is not stuck forever. You can put a new value in the same box any time, and the old value is thrown away.\n\nWhen you write y = x, Python copies the value that x holds into y. After that the two are independent. Changing x later does not touch y.\n\nTrace this code line by line:\n1. score = 10 makes a box with 10.\n2. score = score + 5 first calculates 10 + 5 = 15 on the right side, then stores 15 back.\n3. print shows 15.\n\nThe right side is always calculated first, then the result goes into the name on the left.",
            code = """
            score = 10
            score = score + 5
            print(score)        # prints 15

            best = score        # copy the value 15
            score = 0
            print(best, score)  # prints 15 0
            """.trimIndent(),
            titleBn = "মান রাখা ও বদলানো",
            textBn = "ভ্যারিয়েবল চিরকাল একই মান ধরে রাখে না। তুমি যেকোনো সময় একই বাক্সে নতুন মান রাখতে পারো, তখন পুরোনো মানটা চলে যায়।\n\ny = x লিখলে Python x-এর মানটা কপি করে y-তে রাখে। এরপর দুটো আলাদা। পরে x বদলালে y বদলায় না।\n\nলাইন ধরে ধরে দেখো:\n1. score = 10 দিয়ে 10 সহ একটা বাক্স তৈরি হলো।\n2. score = score + 5 লিখলে আগে ডানদিকে 10 + 5 = 15 হিসাব হয়, তারপর 15 আবার score-এ জমা হয়।\n3. print দিয়ে 15 দেখায়।\n\nমনে রেখো, সমান চিহ্নের ডানদিকের হিসাব আগে হয়, তারপর ফল বাঁদিকের নামে যায়।"
        ),
        LessonPage(
            title = "Showing things with print()",
            text = "print() is how your program talks to you. Whatever you put in the brackets appears on the screen.\n\nText must be inside quotes, like \"Hello\". Numbers and variables go without quotes. If you put a variable name inside quotes, Python prints the name itself, not the value.\n\nYou can print several things at once by separating them with commas. Python puts one space between them automatically.\n\nEach print normally ends the line. If you want to stay on the same line, add end=\"\" and choose what to put at the end. You can also change the space with sep.",
            code = """
            name = "Sam"
            print("name")            # prints name
            print(name)              # prints Sam
            print("Hi", name, 3)     # prints Hi Sam 3
            print("A", "B", sep="-") # prints A-B
            print("one", end=" ")
            print("two")             # prints one two
            """.trimIndent(),
            titleBn = "print() দিয়ে কিছু দেখানো",
            textBn = "print() হলো তোমার প্রোগ্রামের কথা বলার উপায়। বন্ধনীর ভেতরে যা দেবে, তা পর্দায় দেখাবে।\n\nলেখা (text) অবশ্যই উদ্ধৃতি চিহ্নের (quotes) ভেতরে থাকবে, যেমন \"Hello\"। সংখ্যা ও ভ্যারিয়েবল quotes ছাড়া লিখতে হয়। ভ্যারিয়েবলের নাম quotes-এর ভেতরে দিলে Python মান নয়, নামটাই ছাপে।\n\nকমা দিয়ে আলাদা করে একসাথে অনেক কিছু print করা যায়। Python নিজে প্রতিটির মাঝে একটা ফাঁকা (space) দেয়।\n\nসাধারণত প্রতিটি print শেষে নতুন লাইনে যায়। একই লাইনে থাকতে চাইলে end=\"\" দাও আর শেষে কী বসবে তা ঠিক করো। sep দিয়ে মাঝের ফাঁকাও বদলানো যায়।"
        ),
        LessonPage(
            title = "Types and naming rules",
            text = "Every value has a type. The three you will meet first are int (whole numbers like 7), float (numbers with a decimal point like 3.5) and str (text like \"hi\"). Ask Python with type().\n\nThe type decides what is allowed. Adding two numbers gives a sum, but adding two strings glues them together: \"a\" + \"b\" gives ab.\n\nNaming rules for variables:\n- Use letters, digits and underscores only.\n- Do not start with a digit.\n- Do not use a keyword such as class or if.\n- Capital letters matter: Age and age are two different names.\n\nChoose clear names like total_price, not x1.",
            code = """
            print(type(7))        # <class 'int'>
            print(type(3.5))      # <class 'float'>
            print(type("hi"))     # <class 'str'>
            print(2 + 3)          # 5
            print("2" + "3")      # 23
            total_price = 99      # a good name
            """.trimIndent(),
            titleBn = "ধরন (type) ও নাম রাখার নিয়ম",
            textBn = "প্রতিটি মানের একটা ধরন (type) আছে। শুরুতে তিনটি পাবে: int (পূর্ণসংখ্যা, যেমন 7), float (দশমিকসহ সংখ্যা, যেমন 3.5) আর str (লেখা, যেমন \"hi\")। type() দিয়ে Python-কে জিজ্ঞেস করা যায়।\n\nধরন ঠিক করে দেয় কী করা যাবে। দুটো সংখ্যা যোগ করলে যোগফল আসে, কিন্তু দুটো string যোগ করলে জোড়া লাগে: \"a\" + \"b\" হয় ab।\n\nভ্যারিয়েবলের নামের নিয়ম:\n- শুধু অক্ষর, অঙ্ক ও আন্ডারস্কোর (_) ব্যবহার করা যাবে।\n- অঙ্ক দিয়ে শুরু করা যাবে না।\n- class বা if-এর মতো কিওয়ার্ড (keyword) নাম হিসেবে দেওয়া যাবে না।\n- বড় হাতের আর ছোট হাতের অক্ষর আলাদা: Age আর age দুটো ভিন্ন নাম।\n\nx1 না লিখে total_price-এর মতো পরিষ্কার নাম দাও।"
        ),
        LessonPage(
            title = "Common mistakes and a practice idea",
            text = "Watch out for these beginner slips:\n\n1. Using a variable before creating it gives NameError. Create it first.\n2. Forgetting quotes: print(Hello) looks for a variable called Hello. Write print(\"Hello\").\n3. Mixing text and numbers: \"Age: \" + 20 gives TypeError. Use a comma instead: print(\"Age:\", 20).\n4. Confusing = (store a value) with == (compare two values, covered later).\n\nPractice idea: make variables for your name, your age and your city. Print one friendly sentence using all three with commas. Then change the age and print again. Predict the output before you run it.",
            code = """
            # print(total)          # NameError: not created yet
            total = 4
            print("Total:", total)  # prints Total: 4
            # print("Total: " + total)  # TypeError
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলনের আইডিয়া",
            textBn = "শিক্ষানবিশরা এই ভুলগুলো প্রায়ই করে:\n\n1. ভ্যারিয়েবল বানানোর আগে ব্যবহার করলে NameError আসে। আগে বানাও।\n2. quotes ভুলে যাওয়া: print(Hello) লিখলে Python Hello নামের ভ্যারিয়েবল খোঁজে। লিখো print(\"Hello\")।\n3. লেখা আর সংখ্যা মেশানো: \"Age: \" + 20 দিলে TypeError আসে। বদলে কমা ব্যবহার করো: print(\"Age:\", 20)।\n4. = (মান রাখা) আর == (দুটো মান তুলনা, পরে শিখবে) গুলিয়ে ফেলা।\n\nঅনুশীলনের আইডিয়া: তোমার নাম, বয়স ও শহরের জন্য ভ্যারিয়েবল বানাও। কমা দিয়ে তিনটি মিলিয়ে একটা বাক্য print করো। তারপর বয়স বদলে আবার print করো। চালানোর আগে ফল অনুমান করো।"
        )
    ),
    "Conditions & Loops" to listOf(
        LessonPage(
            title = "Making decisions with if",
            text = "Every day you decide things: if it rains, take an umbrella, otherwise wear sunglasses. A program needs the same power, and in Python it is called if.\n\nAn if has a condition, which is a question with a True or False answer, such as age >= 18. If the answer is True, the indented lines below run. If False, Python skips them. else gives the plan for the False case.\n\nNotice two details: the colon at the end of the if line, and the four spaces of indentation. The indentation tells Python which lines belong inside the if.",
            code = """
            age = 20
            if age >= 18:
                print("adult")      # runs
            else:
                print("minor")      # skipped
            print("done")           # always runs
            # output: adult, then done
            """.trimIndent(),
            titleBn = "if দিয়ে সিদ্ধান্ত নেওয়া",
            textBn = "প্রতিদিন আমরা সিদ্ধান্ত নিই: বৃষ্টি হলে ছাতা নাও, নইলে সানগ্লাস পরো। প্রোগ্রামেরও এই ক্ষমতা দরকার, Python-এ এর নাম if।\n\nif-এর একটা শর্ত (condition) থাকে, যা এমন প্রশ্ন যার উত্তর True বা False, যেমন age >= 18। উত্তর True হলে নিচের ইন্ডেন্ট করা লাইনগুলো চলে। False হলে Python সেগুলো বাদ দেয়। else দিয়ে False হলে কী হবে তা বলা যায়।\n\nদুটো জিনিস খেয়াল করো: if লাইনের শেষে কোলন (:) আর চারটি স্পেসের ইন্ডেন্টেশন। ইন্ডেন্টেশন দেখেই Python বোঝে কোন লাইনগুলো if-এর ভেতরে।"
        ),
        LessonPage(
            title = "More choices with elif",
            text = "Sometimes there are more than two paths, like grades A, B or C. Use elif (short for else if) to add middle options.\n\nPython checks the conditions from top to bottom and runs only the first one that is True. Then it skips the rest. So the order matters: put the strictest test first.\n\nComparison signs you will use: == equal, != not equal, <, >, <=, >=. You can join conditions with and, or and not. For example score >= 50 and score < 80 is True only when both parts are True.",
            code = """
            score = 72
            if score >= 80:
                print("A")
            elif score >= 60:
                print("B")       # this one runs
            else:
                print("C")
            # output: B
            """.trimIndent(),
            titleBn = "elif দিয়ে আরও পথ",
            textBn = "কখনো দুইয়ের বেশি পথ লাগে, যেমন গ্রেড A, B বা C। মাঝের বিকল্পের জন্য elif (else if-এর সংক্ষেপ) ব্যবহার করো।\n\nPython শর্তগুলো ওপর থেকে নিচে দেখে এবং প্রথম যেটা True সেটাই চালায়, বাকিগুলো বাদ দেয়। তাই ক্রম গুরুত্বপূর্ণ: সবচেয়ে কঠিন শর্ত আগে রাখো।\n\nতুলনার চিহ্নগুলো: == সমান, != সমান নয়, <, >, <=, >=। শর্ত জোড়া দিতে and, or, not ব্যবহার হয়। যেমন score >= 50 and score < 80 তখনই True যখন দুই অংশই True।"
        ),
        LessonPage(
            title = "Repeating with for and range",
            text = "A loop repeats work so you do not have to write it many times. Think of walking down a row of mailboxes and checking each one.\n\nA for loop visits items one by one. range(n) makes the numbers 0 up to n-1, and range(a, b) makes a up to b-1. It always stops one short of the end.\n\nThe variable after for (here i) takes the next value on every round. The indented lines are the loop body, and they run once per round.\n\nTrace: range(3) gives 0, 1, 2. So the body runs three times, printing 0, 1 and 2.",
            code = """
            for i in range(3):
                print("round", i)
            # round 0
            # round 1
            # round 2

            for n in range(2, 5):
                print(n * n)    # 4, 9, 16
            """.trimIndent(),
            titleBn = "for ও range দিয়ে পুনরাবৃত্তি",
            textBn = "লুপ (loop) একই কাজ বারবার করে, তাই বারবার লিখতে হয় না। ভাবো সারি করে রাখা চিঠির বাক্সগুলো একটা একটা করে দেখে যাচ্ছ।\n\nfor লুপ একটা একটা করে আইটেমে যায়। range(n) দেয় 0 থেকে n-1 পর্যন্ত সংখ্যা, আর range(a, b) দেয় a থেকে b-1 পর্যন্ত। শেষ সংখ্যার ঠিক আগে থেমে যায়।\n\nfor-এর পরের ভ্যারিয়েবল (এখানে i) প্রতি রাউন্ডে পরের মান নেয়। ইন্ডেন্ট করা লাইনগুলো লুপের বডি, প্রতি রাউন্ডে একবার চলে।\n\nট্রেস: range(3) দেয় 0, 1, 2। তাই বডি তিনবার চলে আর 0, 1, 2 ছাপে।"
        ),
        LessonPage(
            title = "Repeating with while",
            text = "A while loop keeps going as long as its condition stays True. Use it when you do not know in advance how many rounds you need, like 'keep walking until you reach the shop'.\n\nThe pattern has three parts: set a starting value, test the condition, and change something inside the loop so the condition can eventually become False.\n\nTrace the example: n starts at 1. 1 < 4 is True, print 1, n becomes 2. Then 2, then 3. When n becomes 4, the test 4 < 4 is False and the loop ends.\n\nYou can leave early with break, or skip to the next round with continue.",
            code = """
            n = 1
            while n < 4:
                print(n)
                n += 1
            # prints 1, 2, 3

            for k in range(10):
                if k == 2:
                    break
                print("k", k)    # k 0, k 1
            """.trimIndent(),
            titleBn = "while দিয়ে পুনরাবৃত্তি",
            textBn = "while লুপ ততক্ষণ চলতে থাকে যতক্ষণ তার শর্ত True থাকে। কত রাউন্ড লাগবে আগে থেকে না জানলে এটা কাজে লাগে, যেমন 'দোকানে না পৌঁছানো পর্যন্ত হাঁটো'।\n\nপ্যাটার্নের তিনটি অংশ: শুরুর মান ঠিক করো, শর্ত পরীক্ষা করো, আর লুপের ভেতরে কিছু বদলাও যাতে শর্ত একসময় False হয়।\n\nউদাহরণ ট্রেস করো: n শুরুতে 1। 1 < 4 True, তাই 1 ছাপে আর n হয় 2। তারপর 2, তারপর 3। n যখন 4 হয়, 4 < 4 False হয়ে লুপ শেষ।\n\nbreak দিয়ে আগেই বেরিয়ে আসা যায়, আর continue দিয়ে পরের রাউন্ডে যাওয়া যায়।"
        ),
        LessonPage(
            title = "Common mistakes and a practice idea",
            text = "Classic loop and if mistakes:\n\n1. Forgetting the colon after if, for or while gives SyntaxError.\n2. Wrong indentation gives IndentationError, or worse, code that runs at the wrong time.\n3. Writing = instead of == in a condition. Use == to compare.\n4. An infinite loop: a while loop whose condition never becomes False, because you forgot to change the variable. Stop it with Ctrl+C.\n5. Off-by-one: range(5) stops at 4, not 5.\n\nPractice idea: write a loop that prints the numbers 1 to 10, and inside it use if to print 'even' or 'odd' next to each number. Check a few answers by hand.",
            code = """
            total = 0
            for i in range(1, 6):
                if i % 2 == 0:
                    total += i
            print(total)   # prints 6 (2 + 4)
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলনের আইডিয়া",
            textBn = "if ও লুপে সচরাচর ভুলগুলো:\n\n1. if, for বা while-এর পরে কোলন ভুলে গেলে SyntaxError আসে।\n2. ভুল ইন্ডেন্টেশনে IndentationError আসে, বা আরও খারাপ হলো কোড ভুল সময়ে চলে।\n3. শর্তে == এর জায়গায় = লেখা। তুলনার জন্য == ব্যবহার করো।\n4. অসীম লুপ (infinite loop): while-এর শর্ত কখনো False হয় না কারণ ভ্যারিয়েবল বদলাতে ভুলে গেছ। Ctrl+C দিয়ে থামাও।\n5. এক ভুল (off-by-one): range(5) 4 পর্যন্ত যায়, 5 পর্যন্ত নয়।\n\nঅনুশীলনের আইডিয়া: 1 থেকে 10 পর্যন্ত সংখ্যা ছাপানোর একটা লুপ লেখো, আর ভেতরে if দিয়ে প্রতিটির পাশে 'even' বা 'odd' ছাপাও। কয়েকটা উত্তর হাতে মিলিয়ে দেখো।"
        )
    ),
    "Lists & Dictionaries" to listOf(
        LessonPage(
            title = "A list is a row of lockers",
            text = "Until now a variable held one value. What if you need to keep 30 marks? A list holds many values in order, like a row of numbered lockers.\n\nWrite a list with square brackets and commas: [10, 20, 30]. Each item sits at an index (its locker number), and the numbering starts at 0, not 1. So the first item is at index 0.\n\nUse nums[0] to read an item and len(nums) to count the items. Negative indexes count from the end: nums[-1] is the last item.\n\nA list can hold any types, even a mix of numbers and text.",
            code = """
            nums = [10, 20, 30]
            print(nums[0])     # prints 10
            print(nums[2])     # prints 30
            print(nums[-1])    # prints 30
            print(len(nums))   # prints 3
            """.trimIndent(),
            titleBn = "লিস্ট হলো লকারের সারি",
            textBn = "এতক্ষণ একটা ভ্যারিয়েবলে একটাই মান রেখেছি। কিন্তু 30টা নম্বর রাখতে হলে? লিস্ট (list) অনেক মান ক্রমানুসারে রাখে, যেন নম্বর দেওয়া লকারের সারি।\n\nবর্গ বন্ধনী ও কমা দিয়ে লিস্ট লেখা হয়: [10, 20, 30]। প্রতিটি আইটেম একটা ইনডেক্সে (লকার নম্বর) থাকে, আর গণনা 1 নয়, 0 থেকে শুরু। তাই প্রথম আইটেমের ইনডেক্স 0।\n\nআইটেম পড়তে nums[0] আর আইটেম গুনতে len(nums) ব্যবহার করো। ঋণাত্মক ইনডেক্স শেষ থেকে গোনে: nums[-1] হলো শেষ আইটেম।\n\nলিস্টে যেকোনো ধরনের মান রাখা যায়, এমনকি সংখ্যা আর লেখা মিশিয়েও।"
        ),
        LessonPage(
            title = "Changing a list",
            text = "Lists can be changed after they are made. This is called being mutable.\n\n- nums[1] = 99 replaces the item at index 1.\n- nums.append(5) adds an item at the end.\n- nums.remove(10) removes the first item equal to 10.\n- nums.pop() removes and returns the last item.\n\nSlicing cuts out a piece. nums[1:3] means 'from index 1 up to but not including index 3'. Leaving a number out means 'from the start' or 'to the end'.\n\nTrace the code: after append the list is [4, 8, 6]; after the replacement it is [4, 7, 6]; the slice [0:2] is [4, 7].",
            code = """
            nums = [4, 8]
            nums.append(6)
            print(nums)        # [4, 8, 6]
            nums[1] = 7
            print(nums)        # [4, 7, 6]
            print(nums[0:2])   # [4, 7]
            print(sum(nums))   # 17
            """.trimIndent(),
            titleBn = "লিস্ট বদলানো",
            textBn = "লিস্ট বানানোর পরেও বদলানো যায়। একে বলে মিউটেবল (mutable)।\n\n- nums[1] = 99 দিলে ইনডেক্স 1-এর আইটেম বদলে যায়।\n- nums.append(5) শেষে একটা আইটেম যোগ করে।\n- nums.remove(10) প্রথম 10 মুছে দেয়।\n- nums.pop() শেষ আইটেম মুছে ফেরত দেয়।\n\nস্লাইসিং (slicing) দিয়ে একটা অংশ কাটা যায়। nums[1:3] মানে 'ইনডেক্স 1 থেকে 3-এর আগ পর্যন্ত'। সংখ্যা বাদ দিলে মানে 'শুরু থেকে' বা 'শেষ পর্যন্ত'।\n\nকোড ট্রেস করো: append-এর পর লিস্ট [4, 8, 6]; বদলানোর পর [4, 7, 6]; স্লাইস [0:2] হলো [4, 7]।"
        ),
        LessonPage(
            title = "Looping through a list",
            text = "The most common job with a list is to visit every item. A for loop does this without any index.\n\nfor x in nums means: take the items one at a time, and call the current one x. You can add them up, count them or test each one with if.\n\nIf you need the position as well, use enumerate, which gives pairs of (index, item).\n\nThe loop below keeps a running total. total starts at 0, then becomes 3, then 3 + 5 = 8, then 8 + 2 = 10.",
            code = """
            marks = [3, 5, 2]
            total = 0
            for m in marks:
                total += m
            print(total)           # prints 10

            for i, m in enumerate(marks):
                print(i, m)        # 0 3, then 1 5, then 2 2
            """.trimIndent(),
            titleBn = "লিস্টের ওপর লুপ চালানো",
            textBn = "লিস্ট নিয়ে সবচেয়ে সাধারণ কাজ হলো প্রতিটি আইটেম দেখা। ইনডেক্স ছাড়াই for লুপ এটা করে দেয়।\n\nfor x in nums মানে: আইটেমগুলো একটা একটা করে নাও আর বর্তমানটার নাম দাও x। তুমি যোগ করতে পারো, গুনতে পারো বা if দিয়ে পরীক্ষা করতে পারো।\n\nঅবস্থান (index) ও লাগলে enumerate ব্যবহার করো, এটা (index, item) জোড়া দেয়।\n\nনিচের লুপ চলতি যোগফল রাখে। total শুরুতে 0, তারপর 3, তারপর 3 + 5 = 8, তারপর 8 + 2 = 10 হয়।"
        ),
        LessonPage(
            title = "Dictionaries: look up by key",
            text = "A dictionary is like a phone book. You do not look for the 5th page, you look up a name and get the number. The name is the key and the number is the value.\n\nWrite it with curly braces and key: value pairs: {\"sam\": 20}. Read with d[\"sam\"]. Add or change with d[\"lee\"] = 22. Remove with del d[\"sam\"].\n\nYou can loop over a dictionary with items(), which gives each key and value together.\n\nKeys are unique: assigning to an existing key replaces its value instead of adding a second one.",
            code = """
            ages = {"sam": 20, "lee": 22}
            ages["ana"] = 19
            print(ages["lee"])        # prints 22
            ages["sam"] = 21
            for name, age in ages.items():
                print(name, age)
            # sam 21, lee 22, ana 19
            """.trimIndent(),
            titleBn = "ডিকশনারি: কী (key) দিয়ে খোঁজা",
            textBn = "ডিকশনারি (dictionary) হলো ফোনবুকের মতো। তুমি ৫ নম্বর পাতা খোঁজো না, নাম খুঁজে নম্বর পাও। নামটা হলো কী (key) আর নম্বরটা হলো মান (value)।\n\nকোঁকড়া বন্ধনী আর key: value জোড়া দিয়ে লেখা হয়: {\"sam\": 20}। পড়তে d[\"sam\"], যোগ বা বদলাতে d[\"lee\"] = 22, আর মুছতে del d[\"sam\"]।\n\nitems() দিয়ে ডিকশনারির ওপর লুপ চালানো যায়, এটা প্রতিবার key আর value একসাথে দেয়।\n\nকী অনন্য (unique): আগের কী-তে মান দিলে দ্বিতীয়টা যোগ হয় না, পুরোনো মান বদলে যায়।"
        ),
        LessonPage(
            title = "Common mistakes and a practice idea",
            text = "Typical slips:\n\n1. IndexError: asking for an index that does not exist. A list of 3 items has indexes 0, 1, 2 only.\n2. KeyError: reading a key that is not in the dictionary. Use d.get(\"z\", 0) to get a safe default instead of an error.\n3. Thinking the first item is nums[1]. It is nums[0].\n4. Using a list as a key. Keys must be unchangeable, such as strings or numbers.\n\nPractice idea: make a list of five marks, then print the biggest with max(), the total with sum(), and the average. Next, build a dictionary of three friends and their ages and print the oldest.",
            code = """
            nums = [1, 2, 3]
            # print(nums[3])          # IndexError
            d = {"a": 1}
            # print(d["z"])           # KeyError
            print(d.get("z", 0))      # prints 0
            print(max(nums), sum(nums) / len(nums))  # 3 2.0
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলনের আইডিয়া",
            textBn = "সাধারণ ভুলগুলো:\n\n1. IndexError: যে ইনডেক্স নেই তা চাওয়া। ৩টি আইটেমের লিস্টে শুধু 0, 1, 2 ইনডেক্স আছে।\n2. KeyError: ডিকশনারিতে নেই এমন কী পড়া। এরর এড়াতে d.get(\"z\", 0) দিয়ে নিরাপদ ডিফল্ট মান নাও।\n3. প্রথম আইটেমকে nums[1] ভাবা। আসলে সেটা nums[0]।\n4. লিস্টকে কী হিসেবে ব্যবহার করা। কী অবশ্যই অপরিবর্তনীয় হতে হবে, যেমন string বা সংখ্যা।\n\nঅনুশীলনের আইডিয়া: পাঁচটি নম্বরের লিস্ট বানাও, তারপর max() দিয়ে সর্বোচ্চ, sum() দিয়ে যোগফল আর গড় ছাপাও। এরপর তিন বন্ধুর নাম ও বয়সের ডিকশনারি বানিয়ে সবচেয়ে বড়জনকে ছাপাও।"
        )
    ),
    "Functions" to listOf(
        LessonPage(
            title = "What is a function?",
            text = "A function is a recipe card. You write the steps once and give them a name. Later, whenever you want that dish, you just call the name instead of writing all the steps again.\n\nYou already use built-in functions like print() and len(). The brackets are the sign of a call.\n\nIn Python you create your own with def. The line def greet(): says 'here comes a function named greet'. The indented lines below are the steps. Nothing runs until you call it by writing greet().\n\nFunctions save typing, reduce mistakes and make big programs easier to read.",
            code = """
            def greet():
                print("Hello!")
                print("Welcome to Python")

            greet()    # Hello! then Welcome to Python
            greet()    # runs the steps again
            """.trimIndent(),
            titleBn = "ফাংশন (function) কী?",
            textBn = "ফাংশন হলো একটা রেসিপি কার্ড। ধাপগুলো একবার লিখে একটা নাম দাও। পরে সেই পদ চাইলে পুরো ধাপ আবার না লিখে শুধু নামটা ডাকো।\n\nprint() আর len()-এর মতো বিল্ট-ইন ফাংশন তুমি আগেই ব্যবহার করেছ। বন্ধনী দেখলেই বোঝা যায় ফাংশন ডাকা হচ্ছে।\n\nPython-এ নিজের ফাংশন বানাতে def লাগে। def greet(): লাইন বলে 'greet নামের একটা ফাংশন আসছে'। নিচের ইন্ডেন্ট করা লাইনগুলো তার ধাপ। greet() লিখে ডাক না দেওয়া পর্যন্ত কিছু চলে না।\n\nফাংশন টাইপিং বাঁচায়, ভুল কমায় আর বড় প্রোগ্রাম পড়া সহজ করে।"
        ),
        LessonPage(
            title = "Parameters and return",
            text = "A recipe needs ingredients. A function gets its ingredients through parameters, the names inside the brackets of def. The values you pass when calling are called arguments.\n\nA function can hand back a result with return. The result replaces the call, so you can store it or print it.\n\nTrace add(3, 4):\n1. a gets 3 and b gets 4.\n2. a + b is 7.\n3. return sends 7 back.\n4. result now holds 7.\n\nreturn also ends the function immediately. Lines after it in the same path never run.",
            code = """
            def add(a, b):
                return a + b

            result = add(3, 4)
            print(result)          # prints 7
            print(add(10, 5) * 2)  # prints 30
            """.trimIndent(),
            titleBn = "প্যারামিটার ও return",
            textBn = "রেসিপির জন্য উপকরণ লাগে। ফাংশন তার উপকরণ পায় প্যারামিটারের (parameter) মাধ্যমে, যা def-এর বন্ধনীর ভেতরের নাম। ডাকার সময় যে মান দাও তাকে বলে আর্গুমেন্ট (argument)।\n\nreturn দিয়ে ফাংশন ফলাফল ফেরত দেয়। ফলটা ফাংশন ডাকার জায়গায় বসে যায়, তাই সেটা জমা রাখা বা print করা যায়।\n\nadd(3, 4) ট্রেস করো:\n1. a পায় 3 আর b পায় 4।\n2. a + b হয় 7।\n3. return 7 ফেরত পাঠায়।\n4. result এখন 7 ধরে রাখে।\n\nreturn ফাংশনকে সাথে সাথে শেষও করে দেয়। একই পথে এর পরের লাইন আর চলে না।"
        ),
        LessonPage(
            title = "Default and keyword arguments",
            text = "A parameter can have a default value, used when the caller gives nothing. Write it as b=2 in the def line. Parameters with defaults go after those without.\n\nWhen calling, you can name the arguments: greet(name=\"Ana\", times=2). These are keyword arguments. Their order does not matter, and the code becomes easier to read.\n\nTrace power(3): exp is not given, so it uses the default 2, and 3 ** 2 is 9. In power(2, exp=3), exp is 3, so the answer is 8.",
            code = """
            def power(base, exp=2):
                return base ** exp

            print(power(3))           # prints 9
            print(power(2, 3))        # prints 8
            print(power(exp=4, base=2))  # prints 16
            """.trimIndent(),
            titleBn = "ডিফল্ট ও কিওয়ার্ড আর্গুমেন্ট",
            textBn = "প্যারামিটারের একটা ডিফল্ট মান থাকতে পারে, যা ডাকার সময় কিছু না দিলে ব্যবহার হয়। def লাইনে b=2 এভাবে লেখো। ডিফল্টওয়ালা প্যারামিটার ডিফল্টবিহীনদের পরে বসে।\n\nডাকার সময় আর্গুমেন্টের নামও দেওয়া যায়: greet(name=\"Ana\", times=2)। এগুলোকে কিওয়ার্ড আর্গুমেন্ট (keyword argument) বলে। এতে ক্রম বিষয় নয়, আর কোড পড়াও সহজ হয়।\n\npower(3) ট্রেস করো: exp দেওয়া হয়নি, তাই ডিফল্ট 2 ব্যবহার হয় আর 3 ** 2 হয় 9। power(2, exp=3)-এ exp হলো 3, তাই উত্তর 8।"
        ),
        LessonPage(
            title = "return vs print, and None",
            text = "Beginners often mix up print and return.\n\n- print shows something on the screen for a human. The value is gone afterwards.\n- return gives a value back to the code that called the function, so it can be used again.\n\nIf a function has no return, it quietly returns None, Python's word for 'nothing'.\n\nTrace the example: show(5) prints 5 but returns None. So after r = show(5), r is None. In double(5), return 10 goes into d, and 10 + 1 is 11.\n\nRule of thumb: when a function calculates something, return it.",
            code = """
            def show(x):
                print(x)

            def double(x):
                return x * 2

            r = show(5)       # prints 5
            print(r)          # prints None
            d = double(5)
            print(d + 1)      # prints 11
            """.trimIndent(),
            titleBn = "return বনাম print এবং None",
            textBn = "শিক্ষানবিশরা প্রায়ই print আর return গুলিয়ে ফেলে।\n\n- print মানুষের জন্য পর্দায় কিছু দেখায়। এরপর মানটা হারিয়ে যায়।\n- return ফাংশন যে কোড ডেকেছে তার কাছে মান ফেরত দেয়, তাই আবার ব্যবহার করা যায়।\n\nফাংশনে return না থাকলে সে চুপচাপ None ফেরত দেয়, Python-এ যার মানে 'কিছু নেই'।\n\nউদাহরণ ট্রেস করো: show(5) 5 ছাপে কিন্তু None ফেরত দেয়। তাই r = show(5)-এর পর r হলো None। double(5)-এ return 10 গিয়ে d-তে বসে, আর 10 + 1 হয় 11।\n\nসহজ নিয়ম: ফাংশন কিছু হিসাব করলে সেটা return করো।"
        ),
        LessonPage(
            title = "Common mistakes and a practice idea",
            text = "Watch out for:\n\n1. Forgetting the brackets: greet without () does not call the function.\n2. Calling a function before the def line has run gives NameError.\n3. Wrong number of arguments: add(1) when two are needed gives TypeError.\n4. Using print where return was needed, then getting None.\n5. Variables made inside a function vanish when it ends.\n\nPractice idea: write a function area(width, height=1) that returns width times height. Call it with one argument, two arguments and with names. Then write is_even(n) that returns True or False, and use it inside an if.",
            code = """
            def is_even(n):
                return n % 2 == 0

            if is_even(8):
                print("even")      # prints even
            print(is_even(7))      # prints False
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলনের আইডিয়া",
            textBn = "এগুলো খেয়াল রাখো:\n\n1. বন্ধনী ভুলে যাওয়া: () ছাড়া greet লিখলে ফাংশন ডাকা হয় না।\n2. def লাইন চলার আগেই ফাংশন ডাকলে NameError আসে।\n3. আর্গুমেন্টের সংখ্যা ভুল: দুটো লাগলে add(1) দিলে TypeError আসে।\n4. return-এর জায়গায় print দিয়ে ফেলা, ফলে None পাওয়া।\n5. ফাংশনের ভেতরে বানানো ভ্যারিয়েবল ফাংশন শেষ হলে হারিয়ে যায়।\n\nঅনুশীলনের আইডিয়া: area(width, height=1) নামে একটা ফাংশন লেখো যা width আর height গুণ করে return করে। এক আর্গুমেন্টে, দুই আর্গুমেন্টে এবং নাম দিয়ে ডাকো। তারপর True বা False ফেরত দেয় এমন is_even(n) লিখে if-এর ভেতরে ব্যবহার করো।"
        )
    ),
    "Classes & OOP" to listOf(
        LessonPage(
            title = "Why classes? The blueprint idea",
            text = "Suppose your program needs many dogs, each with its own name and its own tricks. Keeping separate lists of names and tricks gets messy fast.\n\nA class is a blueprint, like a cookie cutter. It describes what every dog has (data) and what every dog can do (methods). An object is one real thing made from the blueprint, like one cookie.\n\nAll cookies share the shape, but each has its own icing. In the same way every Dog object has a name, but each has a different one.\n\nThis style of programming is called object-oriented programming, or OOP. It keeps data and the actions on that data together in one place.",
            code = """
            class Dog:
                pass          # an empty blueprint

            a = Dog()         # one object (cookie)
            b = Dog()         # another object
            print(type(a))    # <class '__main__.Dog'>
            """.trimIndent(),
            titleBn = "ক্লাস কেন? ব্লুপ্রিন্টের ধারণা",
            textBn = "ধরো তোমার প্রোগ্রামে অনেক কুকুর দরকার, প্রত্যেকের নিজস্ব নাম ও কৌশল আছে। নাম আর কৌশলের আলাদা আলাদা লিস্ট রাখলে খুব তাড়াতাড়ি এলোমেলো হয়ে যায়।\n\nক্লাস (class) হলো একটা ব্লুপ্রিন্ট, যেন বিস্কুট কাটার ছাঁচ। এটা বলে প্রতিটি কুকুরের কী আছে (data) আর কী করতে পারে (methods)। অবজেক্ট (object) হলো ব্লুপ্রিন্ট থেকে বানানো একটা আসল জিনিস, যেন একটা বিস্কুট।\n\nসব বিস্কুটের আকার এক, কিন্তু প্রতিটির আইসিং আলাদা। একইভাবে প্রতিটি Dog অবজেক্টের নাম আছে, কিন্তু আলাদা আলাদা।\n\nএই পদ্ধতিকে বলে অবজেক্ট-ওরিয়েন্টেড প্রোগ্রামিং বা OOP। এতে ডেটা আর তার ওপর কাজ এক জায়গায় থাকে।"
        ),
        LessonPage(
            title = "__init__ and self",
            text = "When you create an object, Python runs a special method called __init__ automatically. Use it to set up the object's starting data.\n\nEvery method gets self as its first parameter. self means 'this very object'. Writing self.name = name stores the name inside this object, so it is remembered later.\n\nYou do not pass self yourself. When you write Dog(\"Rex\"), Python creates the object, passes it as self and passes \"Rex\" as name.\n\nTrace: d = Dog(\"Rex\") runs __init__, which stores \"Rex\" in d.name. Then print(d.name) shows Rex.",
            code = """
            class Dog:
                def __init__(self, name):
                    self.name = name

            d = Dog("Rex")
            print(d.name)     # prints Rex
            e = Dog("Bella")
            print(e.name)     # prints Bella
            """.trimIndent(),
            titleBn = "__init__ ও self",
            textBn = "অবজেক্ট বানালে Python নিজে নিজেই __init__ নামের বিশেষ মেথড চালায়। এটা দিয়ে অবজেক্টের শুরুর ডেটা ঠিক করা হয়।\n\nপ্রতিটি মেথডের প্রথম প্যারামিটার self। self মানে 'এই অবজেক্টটাই'। self.name = name লিখলে নামটা এই অবজেক্টের ভেতরে জমা থাকে, ফলে পরেও মনে থাকে।\n\nself তুমি নিজে পাঠাও না। Dog(\"Rex\") লিখলে Python অবজেক্ট বানিয়ে সেটা self হিসেবে দেয় আর \"Rex\" দেয় name হিসেবে।\n\nট্রেস: d = Dog(\"Rex\") লিখলে __init__ চলে আর d.name-এ \"Rex\" জমা হয়। এরপর print(d.name) দেখায় Rex।"
        ),
        LessonPage(
            title = "Methods: what objects can do",
            text = "A method is a function that lives inside a class. It describes an action the object can do, and it can read or change the object's own data through self.\n\nEach object has its own copy of the data. Calling a method on one object does not affect another.\n\nTrace the code: c1 starts with count 0. c1.add() makes it 1, and the second call makes it 2. c2 is a different object, so its count is still 0.\n\nYou call a method with a dot: object.method(). The dot reads as 'of'.",
            code = """
            class Counter:
                def __init__(self):
                    self.count = 0
                def add(self):
                    self.count += 1

            c1 = Counter()
            c2 = Counter()
            c1.add()
            c1.add()
            print(c1.count, c2.count)   # prints 2 0
            """.trimIndent(),
            titleBn = "মেথড: অবজেক্ট কী করতে পারে",
            textBn = "মেথড (method) হলো ক্লাসের ভেতরের একটা ফাংশন। এটা অবজেক্টের একটা কাজ বোঝায়, আর self দিয়ে অবজেক্টের নিজের ডেটা পড়তে বা বদলাতে পারে।\n\nপ্রতিটি অবজেক্টের নিজস্ব ডেটার কপি আছে। একটা অবজেক্টে মেথড চালালে অন্যটার কিছু হয় না।\n\nকোড ট্রেস করো: c1 শুরুতে count 0। c1.add() দিলে 1 হয়, দ্বিতীয়বার দিলে 2। c2 আলাদা অবজেক্ট, তাই তার count এখনও 0।\n\nমেথড ডাকতে ডট (.) লাগে: object.method()। ডটকে পড়ো 'এর' হিসেবে।"
        ),
        LessonPage(
            title = "Inheritance: reuse a blueprint",
            text = "Inheritance lets a new class start from an existing one. Think of a Puppy: it is a Dog with a few differences, so why rewrite everything?\n\nWrite class Puppy(Dog). Puppy automatically gets every method of Dog. This is called the child class using the parent class.\n\nA child can override a method by defining one with the same name. Python then uses the child's version for child objects.\n\nTrace: Dog().speak() gives woof. Puppy().speak() uses the new method and gives yip. Puppy().eat() is not defined in Puppy, so it is inherited from Dog.",
            code = """
            class Dog:
                def speak(self):
                    return "woof"
                def eat(self):
                    return "nom"

            class Puppy(Dog):
                def speak(self):
                    return "yip"

            p = Puppy()
            print(p.speak(), p.eat())   # prints yip nom
            """.trimIndent(),
            titleBn = "ইনহেরিট্যান্স: ব্লুপ্রিন্ট আবার ব্যবহার",
            textBn = "ইনহেরিট্যান্স (inheritance) মানে নতুন ক্লাস আগের একটা ক্লাস থেকে শুরু করে। Puppy-র কথা ভাবো: সে একটা Dog, শুধু কিছু পার্থক্য আছে। তাহলে সবকিছু আবার লিখব কেন?\n\nclass Puppy(Dog) লেখো। Puppy নিজে থেকেই Dog-এর সব মেথড পেয়ে যায়। একে বলে চাইল্ড ক্লাস প্যারেন্ট ক্লাসকে ব্যবহার করছে।\n\nচাইল্ড একই নামের মেথড লিখে ওভাররাইড (override) করতে পারে। তখন চাইল্ডের অবজেক্টে Python চাইল্ডের সংস্করণ ব্যবহার করে।\n\nট্রেস: Dog().speak() দেয় woof। Puppy().speak() নতুন মেথড ব্যবহার করে yip দেয়। Puppy-তে eat() লেখা নেই, তাই Dog থেকে আসে।"
        ),
        LessonPage(
            title = "Common mistakes and a practice idea",
            text = "Common mistakes with classes:\n\n1. Forgetting self in the def line: def speak() instead of def speak(self) gives TypeError.\n2. Forgetting self. before a data name: name = name only sets a local variable and the object forgets it.\n3. Writing __init__ with the wrong spelling. It has two underscores on each side.\n4. Confusing the class (Dog) with an object (Dog(\"Rex\")).\n5. Forgetting the brackets when creating an object: Dog is the blueprint, Dog() is a new object.\n\nPractice idea: make a class Student with a name and a list of marks. Add a method average() that returns the average. Create two students and print both averages.",
            code = """
            class Student:
                def __init__(self, name):
                    self.name = name
                    self.marks = []
                def add_mark(self, m):
                    self.marks.append(m)

            s = Student("Ana")
            s.add_mark(80)
            s.add_mark(90)
            print(s.name, sum(s.marks) / len(s.marks))  # Ana 85.0
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলনের আইডিয়া",
            textBn = "ক্লাসে সাধারণ ভুলগুলো:\n\n1. def লাইনে self ভুলে যাওয়া: def speak(self)-এর বদলে def speak() লিখলে TypeError আসে।\n2. ডেটার নামের আগে self. ভুলে যাওয়া: শুধু name = name লিখলে লোকাল ভ্যারিয়েবল হয়, অবজেক্ট মনে রাখে না।\n3. __init__ বানান ভুল করা। দুই পাশে দুটো করে আন্ডারস্কোর লাগে।\n4. ক্লাস (Dog) আর অবজেক্ট (Dog(\"Rex\")) গুলিয়ে ফেলা।\n5. অবজেক্ট বানাতে বন্ধনী ভুলে যাওয়া: Dog হলো ব্লুপ্রিন্ট, Dog() হলো নতুন অবজেক্ট।\n\nঅনুশীলনের আইডিয়া: নাম ও নম্বরের লিস্টসহ Student ক্লাস বানাও। গড় return করে এমন average() মেথড যোগ করো। দুজন ছাত্র বানিয়ে দুজনের গড় ছাপাও।"
        )
    ),
    "Comprehensions & Exceptions" to listOf(
        LessonPage(
            title = "List comprehensions: a list in one line",
            text = "Often you build a new list from a loop: start with an empty list, loop, append. That takes three or four lines. A list comprehension does the same in one readable line, like filling a whole cupcake tray with one recipe.\n\nThe pattern is [what_to_make for item in source]. Read it aloud: 'make this, for each item in that'.\n\nTrace [n * n for n in range(5)]: n takes 0, 1, 2, 3, 4, and each is squared, so the result is [0, 1, 4, 9, 16].\n\nThe old way and the new way give exactly the same list.",
            code = """
            squares = []
            for n in range(4):
                squares.append(n * n)
            print(squares)               # [0, 1, 4, 9]

            same = [n * n for n in range(4)]
            print(same)                  # [0, 1, 4, 9]
            names = ["ana", "bo"]
            print([s.upper() for s in names])  # ['ANA', 'BO']
            """.trimIndent(),
            titleBn = "লিস্ট কমপ্রিহেনশন: এক লাইনে লিস্ট",
            textBn = "প্রায়ই লুপ দিয়ে নতুন লিস্ট বানাতে হয়: ফাঁকা লিস্ট নাও, লুপ চালাও, append করো। এতে তিন-চার লাইন লাগে। লিস্ট কমপ্রিহেনশন (list comprehension) একই কাজ এক লাইনে পড়ার মতো করে করে, যেন এক রেসিপিতে পুরো কাপকেক ট্রে ভরা।\n\nপ্যাটার্ন হলো [কী_বানাবে for item in উৎস]। জোরে পড়ো: 'এটা বানাও, ওই উৎসের প্রতিটি item-এর জন্য'।\n\n[n * n for n in range(5)] ট্রেস করো: n নেয় 0, 1, 2, 3, 4 আর প্রতিটির বর্গ হয়, ফল [0, 1, 4, 9, 16]।\n\nপুরোনো আর নতুন পদ্ধতি হুবহু একই লিস্ট দেয়।"
        ),
        LessonPage(
            title = "Adding a filter with if",
            text = "You can keep only some items by adding an if at the end: [x for x in source if condition]. Items that fail the test are skipped.\n\nTrace [x for x in range(8) if x % 2 == 0]:\n- 0 passes, 1 fails, 2 passes, 3 fails, and so on.\n- The result is [0, 2, 4, 6].\n\nYou can combine a change and a filter: [x * 10 for x in nums if x > 1] first keeps numbers above 1, then multiplies them by 10.\n\nIf the comprehension becomes hard to read, use a normal loop. Clear code is better than clever code.",
            code = """
            evens = [x for x in range(8) if x % 2 == 0]
            print(evens)                   # [0, 2, 4, 6]

            nums = [1, 2, 3]
            print([x * 10 for x in nums if x > 1])   # [20, 30]

            words = ["hi", "hello", "yo"]
            print([w for w in words if len(w) > 2])  # ['hello']
            """.trimIndent(),
            titleBn = "if দিয়ে ফিল্টার করা",
            textBn = "শেষে একটা if যোগ করে কিছু আইটেম রাখা যায়: [x for x in source if condition]। যেগুলো পরীক্ষায় ফেল করে সেগুলো বাদ যায়।\n\n[x for x in range(8) if x % 2 == 0] ট্রেস করো:\n- 0 পাস, 1 ফেল, 2 পাস, 3 ফেল, এভাবে চলে।\n- ফল হয় [0, 2, 4, 6]।\n\nবদলানো আর ফিল্টার একসাথেও করা যায়: [x * 10 for x in nums if x > 1] আগে 1-এর বড় সংখ্যাগুলো রাখে, তারপর 10 দিয়ে গুণ করে।\n\nকমপ্রিহেনশন পড়তে কঠিন হয়ে গেলে সাধারণ লুপ ব্যবহার করো। চালাক কোডের চেয়ে পরিষ্কার কোড ভালো।"
        ),
        LessonPage(
            title = "try and except: a safety net",
            text = "Some things go wrong while a program runs: dividing by zero, converting 'abc' to a number, opening a missing file. Python raises an exception, and if nothing catches it, the program crashes.\n\ntry / except is a safety net under a trapeze artist. Put the risky code in try. If an error happens there, Python jumps to except and the show goes on.\n\nTrace the example: int(\"abc\") fails with ValueError, so the rest of the try block is skipped and except prints the message. Without it, the program would stop with a red error.\n\nName the error type after except so you only catch what you expect.",
            code = """
            try:
                number = int("abc")      # fails here
                print("not reached")
            except ValueError:
                print("not a number")    # runs
            print("program continues")
            # output: not a number, then program continues
            """.trimIndent(),
            titleBn = "try ও except: নিরাপত্তা জাল",
            textBn = "প্রোগ্রাম চলার সময় কিছু ভুল হতেই পারে: শূন্য দিয়ে ভাগ, 'abc'-কে সংখ্যায় বদলানো, না-থাকা ফাইল খোলা। Python তখন একটা এক্সসেপশন (exception) তোলে, আর কেউ না ধরলে প্রোগ্রাম ক্র্যাশ করে।\n\ntry / except হলো ট্রাপিজ শিল্পীর নিচের নিরাপত্তা জালের মতো। ঝুঁকিপূর্ণ কোড try-এর ভেতরে রাখো। সেখানে এরর হলে Python except-এ লাফ দেয় আর শো চলতে থাকে।\n\nউদাহরণ ট্রেস করো: int(\"abc\") ValueError দিয়ে ফেল করে, তাই try-এর বাকি অংশ বাদ যায় আর except বার্তা ছাপে। না থাকলে প্রোগ্রাম লাল এরর দিয়ে থেমে যেত।\n\nexcept-এর পরে এররের নাম দাও, যাতে শুধু প্রত্যাশিত এররই ধরা পড়ে।"
        ),
        LessonPage(
            title = "finally and several excepts",
            text = "You can handle different problems differently with several except blocks. Python uses the first one that matches.\n\nA finally block always runs, whether there was an error or not. It is perfect for cleanup, like closing a file or printing 'done'.\n\nThere is also else, which runs only if no error happened.\n\nTrace safe_divide(10, 0): the division raises ZeroDivisionError, the matching except prints a message, and finally still prints 'finished'. For safe_divide(10, 2), try prints 5.0, else is skipped here, and finally prints 'finished' too.",
            code = """
            def safe_divide(a, b):
                try:
                    print(a / b)
                except ZeroDivisionError:
                    print("cannot divide by zero")
                except TypeError:
                    print("need numbers")
                finally:
                    print("finished")

            safe_divide(10, 0)   # cannot divide by zero, finished
            safe_divide(10, 2)   # 5.0, finished
            """.trimIndent(),
            titleBn = "finally ও একাধিক except",
            textBn = "একাধিক except ব্লক দিয়ে ভিন্ন সমস্যা ভিন্নভাবে সামলানো যায়। Python প্রথম যেটা মেলে সেটা ব্যবহার করে।\n\nfinally ব্লক সবসময় চলে, এরর হোক বা না হোক। ফাইল বন্ধ করা বা 'done' ছাপানোর মতো পরিষ্কারের কাজে এটা দারুণ।\n\nelse-ও আছে, যা শুধু এরর না হলে চলে।\n\nsafe_divide(10, 0) ট্রেস করো: ভাগে ZeroDivisionError ওঠে, মিলে যাওয়া except বার্তা ছাপে, আর finally তবুও 'finished' ছাপে। safe_divide(10, 2)-এ try 5.0 ছাপে, finally-ও 'finished' ছাপে।"
        ),
        LessonPage(
            title = "Common mistakes and a practice idea",
            text = "Typical slips:\n\n1. Writing a bare except: that hides every error, even your typos. Name the exception type.\n2. Putting too much code inside try. Wrap only the risky line.\n3. Leaving the comprehension brackets out. Square brackets make a list, round brackets make a generator.\n4. Writing a huge comprehension with many nested loops that nobody can read.\n5. Expecting finally to skip when there is an error. It never skips.\n\nPractice idea: ask the user for a number with input(), convert it with int() inside try, and print 'Please type digits' on ValueError. Then use a comprehension to print the squares of 1 to 5.",
            code = """
            try:
                value = int("42")
                print(value + 1)         # prints 43
            except ValueError:
                print("Please type digits")

            print([n * n for n in range(1, 6)])  # [1, 4, 9, 16, 25]
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলনের আইডিয়া",
            textBn = "সাধারণ ভুলগুলো:\n\n1. শুধু except: লেখা, যা সব এরর লুকায়, এমনকি তোমার টাইপো-ও। এররের নাম দাও।\n2. try-এর ভেতরে অনেক বেশি কোড রাখা। শুধু ঝুঁকিপূর্ণ লাইনটা ঘিরো।\n3. কমপ্রিহেনশনের বন্ধনী গুলিয়ে ফেলা। বর্গ বন্ধনীতে লিস্ট হয়, গোল বন্ধনীতে জেনারেটর হয়।\n4. অনেক নেস্টেড লুপসহ বিশাল কমপ্রিহেনশন লেখা, যা কেউ পড়তে পারে না।\n5. এরর হলে finally বাদ যাবে ভাবা। এটা কখনো বাদ যায় না।\n\nঅনুশীলনের আইডিয়া: input() দিয়ে ব্যবহারকারীর কাছ থেকে সংখ্যা নাও, try-এর ভেতরে int() দিয়ে বদলাও, আর ValueError হলে 'Please type digits' ছাপাও। তারপর কমপ্রিহেনশন দিয়ে 1 থেকে 5-এর বর্গ ছাপাও।"
        )
    )
)
