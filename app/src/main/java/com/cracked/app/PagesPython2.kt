package com.cracked.app

internal val PAGES_PYTHON_2: Map<String, List<LessonPage>> = mapOf(
    "Strings & f-strings" to listOf(
        LessonPage(
            title = "A string is a necklace of letters",
            text = "A string (str) is text: a chain of characters inside quotes. Think of a necklace of letter beads. Each bead has a position number starting from 0.\n\nIndexing reads one bead: s[0] is the first, s[-1] is the last. Slicing reads a piece: s[1:4] means from index 1 up to, but not including, index 4. len(s) counts the beads.\n\nStrings are immutable. You can look at any bead, but you cannot swap one in place. To change text you build a new string.\n\nTrace with s = \"python\": s[0] is p, s[-1] is n, s[1:4] is yth.",
            code = """
            s = "python"
            print(s[0])      # p
            print(s[-1])     # n
            print(s[1:4])    # yth
            print(len(s))    # 6
            for ch in "hi":
                print(ch)    # h then i
            """.trimIndent(),
            titleBn = "string হলো অক্ষরের মালা",
            textBn = "স্ট্রিং (str) হলো লেখা: উদ্ধৃতি চিহ্নের ভেতরে অক্ষরের সারি। ভাবো অক্ষরের পুঁতির মালা। প্রতিটি পুঁতির একটা অবস্থান নম্বর আছে, যা 0 থেকে শুরু।\n\nইনডেক্সিং একটা পুঁতি পড়ে: s[0] প্রথম, s[-1] শেষ। স্লাইসিং একটা টুকরো পড়ে: s[1:4] মানে ইনডেক্স 1 থেকে 4-এর আগ পর্যন্ত। len(s) পুঁতি গোনে।\n\nস্ট্রিং অপরিবর্তনীয় (immutable)। যেকোনো পুঁতি দেখা যায়, কিন্তু জায়গায় বসে বদলানো যায় না। লেখা বদলাতে নতুন string বানাতে হয়।\n\ns = \"python\" ধরে ট্রেস করো: s[0] হলো p, s[-1] হলো n, s[1:4] হলো yth।"
        ),
        LessonPage(
            title = "Handy string methods",
            text = "Strings come with ready-made tools called methods. You call them with a dot, and they return a new string, leaving the original untouched.\n\n- strip() removes spaces at both ends.\n- upper(), lower(), title() change the case.\n- replace(old, new) swaps text.\n- split() cuts text into a list of words.\n- \"-\".join(list) glues a list into one string.\n- find() gives a position, count() counts matches.\n\nYou can chain them: the call on the left runs first, and its result feeds the next one.",
            code = """
            raw = "  ada lovelace  "
            clean = raw.strip().title()
            print(clean)                 # Ada Lovelace
            words = clean.split()
            print(words)                 # ['Ada', 'Lovelace']
            print("-".join(words))       # Ada-Lovelace
            print("banana".count("a"))   # 3
            print("cat".replace("c", "b"))  # bat
            """.trimIndent(),
            titleBn = "কাজের string মেথড",
            textBn = "string-এর সাথে তৈরি করা কিছু যন্ত্র থাকে, যাদের মেথড (method) বলে। ডট দিয়ে ডাকতে হয়, আর এগুলো নতুন string ফেরত দেয়, আসলটা অপরিবর্তিত থাকে।\n\n- strip() দুই প্রান্তের ফাঁকা সরায়।\n- upper(), lower(), title() অক্ষরের কেস বদলায়।\n- replace(old, new) লেখা বদলায়।\n- split() লেখাকে শব্দের লিস্টে কাটে।\n- \"-\".join(list) লিস্টকে এক string-এ জোড়া দেয়।\n- find() অবস্থান দেয়, count() মিল গোনে।\n\nএকসাথে সাজানো যায়: বাঁয়ের ডাক আগে চলে, তার ফল পরের মেথডে যায়।"
        ),
        LessonPage(
            title = "f-strings: fill in the blanks",
            text = "Joining text and variables with + is clumsy, and numbers must be converted first. An f-string is a fill-in-the-blanks sentence. Put the letter f before the opening quote, then write any variable or calculation inside curly braces.\n\nPython calculates what is inside the braces and puts the result into the text.\n\nTrace the example: name is Ana and age is 20. The text becomes Ana is 20, and in the next line {age + 1} is calculated first, giving 21.\n\nIf you forget the f, Python prints the braces as plain characters.",
            code = """
            name = "Ana"
            age = 20
            print(f"{name} is {age}")          # Ana is 20
            print(f"Next year: {age + 1}")     # Next year: 21
            print("{name}")                    # {name} (no f)
            print(f"{name.upper()}!")          # ANA!
            """.trimIndent(),
            titleBn = "f-string: ফাঁকা পূরণ করো",
            textBn = "+ দিয়ে লেখা ও ভ্যারিয়েবল জোড়া দেওয়া ঝামেলার, আর সংখ্যাকে আগে বদলাতে হয়। f-string হলো ফাঁকা পূরণের বাক্যের মতো। শুরুর quote-এর আগে f অক্ষর বসাও, তারপর কোঁকড়া বন্ধনীর ভেতরে যেকোনো ভ্যারিয়েবল বা হিসাব লেখো।\n\nPython বন্ধনীর ভেতরের জিনিস হিসাব করে ফল লেখার মধ্যে বসিয়ে দেয়।\n\nউদাহরণ ট্রেস করো: name হলো Ana, age হলো 20। লেখা হয় Ana is 20, আর পরের লাইনে {age + 1} আগে হিসাব হয়ে 21 হয়।\n\nf ভুলে গেলে Python বন্ধনীসহ সাধারণ অক্ষর হিসেবেই ছাপে।"
        ),
        LessonPage(
            title = "Formatting numbers inside f-strings",
            text = "After a colon inside the braces you can control how a value looks.\n\n- {price:.2f} shows two digits after the decimal point.\n- {n:,} adds thousands separators.\n- {n:03d} pads a whole number with zeros to width 3.\n- {text:>8} right-aligns in 8 characters, and {text:<8} left-aligns.\n\nThis is perfect for receipts and tables, where columns must line up.\n\nTrace: 3.14159 with .2f rounds to 3.14. The number 7 with 03d becomes 007. The word hi with >5 gets three spaces in front.",
            code = """
            price = 1234.5
            print(f"{price:.2f}")        # 1234.50
            print(f"{price:,.2f}")       # 1,234.50
            print(f"{7:03d}")            # 007
            print(f"[{'hi':>5}]")        # [   hi]
            print(f"[{'hi':<5}]")        # [hi   ]
            """.trimIndent(),
            titleBn = "f-string-এ সংখ্যার ফরম্যাট",
            textBn = "বন্ধনীর ভেতরে কোলনের পরে লিখে মান কেমন দেখাবে তা ঠিক করা যায়।\n\n- {price:.2f} দশমিকের পরে দুই অঙ্ক দেখায়।\n- {n:,} হাজারের কমা বসায়।\n- {n:03d} পূর্ণসংখ্যার সামনে শূন্য বসিয়ে ৩ ঘর করে।\n- {text:>8} ৮ ঘরের মধ্যে ডানে সাজায়, আর {text:<8} বাঁয়ে সাজায়।\n\nরসিদ বা টেবিলে কলাম সোজা রাখতে এটা খুব কাজের।\n\nট্রেস: 3.14159 কে .2f দিলে 3.14 হয়। 7 কে 03d দিলে 007 হয়। hi কে >5 দিলে সামনে তিনটি ফাঁকা বসে।"
        ),
        LessonPage(
            title = "Common mistakes and a practice idea",
            text = "Watch out for:\n\n1. Trying to change a character: s[0] = \"b\" gives TypeError. Build a new string instead, for example \"b\" + s[1:].\n2. Forgetting that methods return new strings: s.upper() alone does nothing to s. Write s = s.upper().\n3. Adding a number to text: \"Age \" + 5 is TypeError. Use an f-string.\n4. Index out of range: \"hi\"[5] gives IndexError.\n5. Mixing the quote type inside the string. Use single quotes inside double quotes.\n\nPractice idea: ask for a full name, then print it in title case, count its letters, and print a greeting using an f-string.",
            code = """
            s = "cat"
            # s[0] = "b"            # TypeError
            s = "b" + s[1:]
            print(s)                # bat
            t = "hello"
            t.upper()               # result thrown away
            print(t)                # hello
            t = t.upper()
            print(t)                # HELLO
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলনের আইডিয়া",
            textBn = "এগুলো খেয়াল রাখো:\n\n1. অক্ষর বদলানোর চেষ্টা: s[0] = \"b\" দিলে TypeError আসে। বদলে নতুন string বানাও, যেমন \"b\" + s[1:]।\n2. মেথড নতুন string ফেরত দেয় এটা ভুলে যাওয়া: শুধু s.upper() লিখলে s-এর কিছু হয় না। লিখো s = s.upper()।\n3. লেখার সাথে সংখ্যা যোগ: \"Age \" + 5 হলো TypeError। f-string ব্যবহার করো।\n4. ইনডেক্স সীমার বাইরে: \"hi\"[5] দিলে IndexError আসে।\n5. string-এর ভেতরে একই ধরনের quote মেশানো। দুই quote-এর ভেতরে এক quote ব্যবহার করো।\n\nঅনুশীলনের আইডিয়া: পুরো নাম নিয়ে title case-এ ছাপাও, অক্ষর গোনো আর f-string দিয়ে শুভেচ্ছা ছাপাও।"
        )
    ),
    "Functions Deep Dive" to listOf(
        LessonPage(
            title = "*args: any number of arguments",
            text = "Sometimes you do not know how many values a caller will send, like a shopping bag that takes as many loose items as you throw in.\n\nPut a star before a parameter name, like *nums, and Python packs all the extra positional arguments into a tuple. Inside the function you can loop over it or use sum() and len().\n\nTrace total(1, 2, 3): nums becomes (1, 2, 3), and sum gives 6. Calling total() with nothing makes nums an empty tuple, and sum gives 0.\n\nThe name args is only a habit. The star is what matters.",
            code = """
            def total(*nums):
                print(nums)
                return sum(nums)

            print(total(1, 2, 3))   # (1, 2, 3) then 6
            print(total())          # () then 0
            """.trimIndent(),
            titleBn = "*args: যত খুশি আর্গুমেন্ট",
            textBn = "কখনো আগে থেকে জানা যায় না ডাকার সময় কয়টা মান আসবে, যেমন একটা ব্যাগ যাতে যত খুশি জিনিস ফেলা যায়।\n\nপ্যারামিটারের নামের আগে একটা তারা (star) দাও, যেমন *nums। Python বাড়তি সব পজিশনাল আর্গুমেন্টকে একটা টাপল (tuple) বানিয়ে রাখে। ভেতরে লুপ চালানো বা sum() ও len() ব্যবহার করা যায়।\n\ntotal(1, 2, 3) ট্রেস করো: nums হয় (1, 2, 3) আর sum দেয় 6। কিছু না দিয়ে total() ডাকলে nums ফাঁকা টাপল হয়, আর sum দেয় 0।\n\nargs নামটা শুধু অভ্যাস। আসল জিনিস হলো তারা চিহ্ন।"
        ),
        LessonPage(
            title = "**kwargs: labelled extras",
            text = "While *args collects loose items, **kwargs collects labelled items. Two stars before a name pack all extra keyword arguments into a dictionary.\n\nThis is useful for options and settings, where the caller picks only the ones they want.\n\nTrace describe(city=\"Dhaka\", age=20): info becomes {'city': 'Dhaka', 'age': 20}. The loop prints each key and value.\n\nYou can mix everything in one function. The order must be: normal parameters, then *args, then **kwargs.",
            code = """
            def describe(**info):
                for key in sorted(info):
                    print(key, "=", info[key])

            describe(city="Dhaka", age=20)
            # age = 20
            # city = Dhaka

            def show(a, *rest, **opts):
                print(a, rest, opts)
            show(1, 2, 3, k=4)     # 1 (2, 3) {'k': 4}
            """.trimIndent(),
            titleBn = "**kwargs: লেবেলসহ বাড়তি মান",
            textBn = "*args যেখানে খোলা জিনিস জমায়, **kwargs সেখানে লেবেল-লাগানো জিনিস জমায়। নামের আগে দুটো তারা দিলে সব বাড়তি কিওয়ার্ড আর্গুমেন্ট একটা ডিকশনারিতে (dictionary) জমা হয়।\n\nসেটিংস বা অপশনের জন্য এটা কাজের, কারণ ডাকনেওয়ালা যেগুলো চায় শুধু সেগুলোই দেয়।\n\ndescribe(city=\"Dhaka\", age=20) ট্রেস করো: info হয় {'city': 'Dhaka', 'age': 20}। লুপ প্রতিটি key ও value ছাপে।\n\nএকটা ফাংশনে সব মেশানো যায়। ক্রম হবে: সাধারণ প্যারামিটার, তারপর *args, তারপর **kwargs।"
        ),
        LessonPage(
            title = "Scope: which names can you see?",
            text = "Scope means where a name is visible, like rooms in a house. What you make inside a room stays in that room.\n\nA variable made inside a function is local. It is born when the function runs and vanishes when it ends. Python looks for a name in this order: local, enclosing, global, built-in.\n\nTrace the first part: the x inside change() is a different, local x, so the outside x stays 10.\n\nTo really change a global variable from inside, declare it with the global keyword first. Use this rarely, because functions that return values are easier to follow.",
            code = """
            x = 10
            def change():
                x = 5          # a new local x
            change()
            print(x)           # prints 10

            counter = 0
            def bump():
                global counter
                counter += 1
            bump()
            print(counter)     # prints 1
            """.trimIndent(),
            titleBn = "স্কোপ: কোন নাম দেখা যায়?",
            textBn = "স্কোপ (scope) মানে একটা নাম কোথায় দেখা যায়, যেন বাড়ির ঘরগুলো। এক ঘরে যা বানাবে তা সেই ঘরেই থাকে।\n\nফাংশনের ভেতরে বানানো ভ্যারিয়েবল লোকাল (local)। ফাংশন চলার সময় জন্মায় আর শেষ হলে হারিয়ে যায়। Python নাম খোঁজে এই ক্রমে: local, enclosing, global, built-in।\n\nপ্রথম অংশ ট্রেস করো: change()-এর ভেতরের x আলাদা একটা লোকাল x, তাই বাইরের x থাকে 10।\n\nভেতর থেকে সত্যিই গ্লোবাল ভ্যারিয়েবল বদলাতে চাইলে আগে global কিওয়ার্ড দিয়ে ঘোষণা করো। এটা কম ব্যবহার করো, কারণ মান return করা ফাংশন বোঝা সহজ।"
        ),
        LessonPage(
            title = "Lambda and the mutable default trap",
            text = "A lambda is a tiny nameless function in one expression: lambda x: x * x. It is handy as a throwaway helper, such as the key for sorted(), or with map().\n\nTrace sorted(words, key=len): Python measures each word with len and sorts by those numbers, so the shortest word comes first.\n\nNow the trap. Never write def add(x, items=[]). The default list is created once and shared by every call, so items keep piling up. Use None instead and make a fresh list inside:\n\nif items is None: items = []",
            code = """
            words = ["pear", "fig", "banana"]
            print(sorted(words, key=len))        # ['fig', 'pear', 'banana']
            print(list(map(lambda x: x * 2, [1, 2, 3])))  # [2, 4, 6]

            def add(x, items=None):
                if items is None:
                    items = []
                items.append(x)
                return items
            print(add(1), add(2))                # [1] [2]
            """.trimIndent(),
            titleBn = "লামডা (lambda) ও মিউটেবল ডিফল্টের ফাঁদ",
            textBn = "লামডা (lambda) হলো এক এক্সপ্রেশনের ছোট নামহীন ফাংশন: lambda x: x * x। এটা অস্থায়ী সাহায্যকারী হিসেবে কাজের, যেমন sorted()-এর key বা map()-এর সাথে।\n\nsorted(words, key=len) ট্রেস করো: Python প্রতিটি শব্দ len দিয়ে মাপে আর সেই সংখ্যা ধরে সাজায়, তাই সবচেয়ে ছোট শব্দ আগে আসে।\n\nএবার ফাঁদ। কখনো def add(x, items=[]) লিখো না। ডিফল্ট লিস্ট একবারই তৈরি হয় আর সব ডাকে শেয়ার হয়, তাই আইটেম জমতেই থাকে। বদলে None দাও আর ভেতরে নতুন লিস্ট বানাও:\n\nif items is None: items = []"
        ),
        LessonPage(
            title = "Common mistakes and a practice idea",
            text = "Typical slips:\n\n1. Putting *args after **kwargs in the def line is a SyntaxError.\n2. Expecting a local assignment to change a global. Without the global keyword it only makes a new local name.\n3. Using a mutable default like [] or {}.\n4. Writing long lambdas. If it needs more than one short expression, use def.\n5. Forgetting that *args is a tuple, so you cannot change it.\n\nPractice idea: write average(*nums) that returns the mean of any number of values. Then write profile(name, **details) that prints the name and each detail on its own line. Test both with different numbers of arguments.",
            code = """
            def average(*nums):
                return sum(nums) / len(nums)

            def profile(name, **details):
                print(name)
                for k in details:
                    print(" ", k, details[k])

            print(average(2, 4, 6))        # 4.0
            profile("Ana", city="Dhaka")   # Ana then   city Dhaka
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলনের আইডিয়া",
            textBn = "সাধারণ ভুলগুলো:\n\n1. def লাইনে **kwargs-এর পরে *args দিলে SyntaxError আসে।\n2. লোকাল অ্যাসাইনমেন্টে গ্লোবাল বদলাবে ভাবা। global কিওয়ার্ড ছাড়া শুধু নতুন লোকাল নাম তৈরি হয়।\n3. [] বা {}-এর মতো মিউটেবল ডিফল্ট ব্যবহার করা।\n4. লম্বা lambda লেখা। এক ছোট এক্সপ্রেশনের বেশি লাগলে def ব্যবহার করো।\n5. *args যে টাপল তা ভুলে যাওয়া, ফলে সেটা বদলানো যায় না।\n\nঅনুশীলনের আইডিয়া: যেকোনো সংখ্যক মানের গড় return করে এমন average(*nums) লেখো। তারপর profile(name, **details) লেখো যা নাম ও প্রতিটি তথ্য আলাদা লাইনে ছাপে। ভিন্ন সংখ্যক আর্গুমেন্ট দিয়ে পরীক্ষা করো।"
        )
    ),
    "File Handling" to listOf(
        LessonPage(
            title = "Files: a notebook on a shelf",
            text = "Variables disappear when your program ends. To keep data, you save it in a file, like writing in a notebook that stays on the shelf.\n\nWorking with a file has three steps: open it, read or write, close it. In Python, open(path, mode) opens a file and gives you a file object.\n\nThe mode says what you want to do:\n- 'r' read (the default)\n- 'w' write, which erases old content\n- 'a' append, which adds to the end\n\nIf you read a file that does not exist, Python raises FileNotFoundError.",
            code = """
            f = open("hello.txt", "w")
            f.write("Hi file")
            f.close()

            f = open("hello.txt", "r")
            print(f.read())      # prints Hi file
            f.close()
            """.trimIndent(),
            titleBn = "ফাইল: তাকে রাখা খাতা",
            textBn = "প্রোগ্রাম শেষ হলে ভ্যারিয়েবল হারিয়ে যায়। ডেটা রাখতে চাইলে ফাইলে সেভ করতে হয়, যেন তাকে রাখা খাতায় লিখে রাখা।\n\nফাইল নিয়ে কাজের তিন ধাপ: খোলো, পড়ো বা লেখো, বন্ধ করো। Python-এ open(path, mode) ফাইল খুলে একটা ফাইল অবজেক্ট দেয়।\n\nmode বলে দেয় কী করতে চাও:\n- 'r' পড়া (ডিফল্ট)\n- 'w' লেখা, যা পুরোনো লেখা মুছে দেয়\n- 'a' শেষে যোগ করা (append)\n\nযে ফাইল নেই তা পড়তে চাইলে Python FileNotFoundError তোলে।"
        ),
        LessonPage(
            title = "The safe way: with open",
            text = "If you forget close(), or an error happens in the middle, the file may stay open and lose data. The with statement solves this: it closes the file for you automatically, even when an error occurs.\n\nSee it as a helpful friend who always puts the notebook back.\n\nTrace the example: the first block creates notes.txt with two lines. Mode 'a' in the second block adds a third line at the end. Because write() does not add a newline by itself, we add the new-line character \\n at the end of each text.\n\nAlways prefer with open(...) as f.",
            code = """
            with open("notes.txt", "w") as f:
                f.write("first\n")
                f.write("second\n")

            with open("notes.txt", "a") as f:
                f.write("third\n")
            # notes.txt now has 3 lines
            """.trimIndent(),
            titleBn = "নিরাপদ উপায়: with open",
            textBn = "close() ভুলে গেলে বা মাঝপথে এরর হলে ফাইল খোলা থেকে যেতে পারে আর ডেটা হারাতে পারে। with স্টেটমেন্ট এর সমাধান: এরর হলেও ফাইল নিজে থেকেই বন্ধ করে দেয়।\n\nএকে এমন সাহায্যকারী বন্ধু ভাবো যে সবসময় খাতাটা জায়গামতো রেখে দেয়।\n\nউদাহরণ ট্রেস করো: প্রথম ব্লক notes.txt বানিয়ে দুই লাইন লেখে। দ্বিতীয় ব্লকে 'a' মোডে শেষে তৃতীয় লাইন যোগ হয়। write() নিজে নতুন লাইন দেয় না, তাই প্রতিটি লেখার শেষে নতুন লাইনের চিহ্ন \\n যোগ করেছি।\n\nসবসময় with open(...) as f ব্যবহার করো।"
        ),
        LessonPage(
            title = "Reading: whole, line by line",
            text = "You can read a file in several ways.\n\n- read() returns the whole text as one string.\n- readline() returns just one line.\n- Looping over the file gives one line at a time, which is best for big files.\n- readlines() returns a list of all lines.\n\nEach line still has the newline at its end, so print shows an extra blank line. Remove it with strip().\n\nTrace the loop: if notes.txt holds first, second and third, the loop prints FIRST, SECOND, THIRD, each in capitals on its own line.",
            code = """
            with open("notes.txt") as f:
                for line in f:
                    print(line.strip().upper())
            # FIRST
            # SECOND
            # THIRD

            with open("notes.txt") as f:
                text = f.read()
            print(len(text.splitlines()))   # 3
            """.trimIndent(),
            titleBn = "পড়া: পুরোটা, লাইন ধরে ধরে",
            textBn = "ফাইল কয়েকভাবে পড়া যায়।\n\n- read() পুরো লেখাকে একটা string হিসেবে দেয়।\n- readline() শুধু একটা লাইন দেয়।\n- ফাইলের ওপর লুপ চালালে একবারে একটা লাইন পাওয়া যায়, বড় ফাইলের জন্য এটাই সেরা।\n- readlines() সব লাইনের একটা লিস্ট দেয়।\n\nপ্রতিটি লাইনের শেষে নতুন লাইনের চিহ্ন থাকে, তাই print একটা বাড়তি ফাঁকা লাইন দেখায়। strip() দিয়ে সেটা সরাও।\n\nলুপ ট্রেস করো: notes.txt-এ first, second, third থাকলে লুপ বড় হাতের FIRST, SECOND, THIRD আলাদা লাইনে ছাপে।"
        ),
        LessonPage(
            title = "Paths, missing files and mistakes",
            text = "A path says where a file lives. Build paths with pathlib.Path so they work on Windows, Linux and Mac. Path(\"notes.txt\").exists() tells you whether the file is there before you open it.\n\nCommon mistakes:\n1. Using mode 'w' on a file you wanted to keep. It erases everything. Use 'a' to add.\n2. Forgetting the new-line character, so lines run together as AB.\n3. Opening a missing file in read mode (FileNotFoundError). Check exists() or use try / except.\n4. Writing a number: write() needs text, so use str(5).\n\nPractice idea: save three names to a file, then read them back and print how many there are.",
            code = """
            from pathlib import Path

            p = Path("data.txt")
            print(p.exists())            # False at first
            try:
                with open("data.txt") as f:
                    print(f.read())
            except FileNotFoundError:
                print("no such file")     # runs
            """.trimIndent(),
            titleBn = "পাথ, না-থাকা ফাইল ও ভুল",
            textBn = "পাথ (path) বলে দেয় ফাইল কোথায় আছে। pathlib.Path দিয়ে পাথ বানাও, তাহলে Windows, Linux ও Mac সবখানে চলে। খোলার আগে Path(\"notes.txt\").exists() দিয়ে দেখে নেওয়া যায় ফাইলটা আছে কিনা।\n\nসাধারণ ভুল:\n1. রাখতে চাওয়া ফাইলে 'w' মোড ব্যবহার করা। এটা সব মুছে দেয়। যোগ করতে 'a' ব্যবহার করো।\n2. নতুন লাইনের চিহ্ন ভুলে যাওয়া, ফলে লাইনগুলো AB হয়ে জুড়ে যায়।\n3. না-থাকা ফাইল read মোডে খোলা (FileNotFoundError)। exists() দেখো বা try / except ব্যবহার করো।\n4. সংখ্যা লেখা: write()-এ লেখা লাগে, তাই str(5) দাও।\n\nঅনুশীলনের আইডিয়া: তিনটি নাম ফাইলে সেভ করো, তারপর পড়ে কয়টা আছে ছাপাও।"
        )
    ),
    "CSV & JSON" to listOf(
        LessonPage(
            title = "CSV: a spreadsheet as plain text",
            text = "CSV stands for comma-separated values. It is a spreadsheet saved as plain text: each line is a row, and commas separate the columns. The first line usually holds the column names.\n\nExample file:\nname,score\nAna,90\nBo,75\n\nYou could split each line by hand, but the csv module handles tricky cases for you, like a comma inside quotes.\n\ncsv.reader gives each row as a list of strings. csv.DictReader gives each row as a dictionary using the header names as keys. Every value arrives as a string, so convert with int() or float() before doing maths.",
            code = """
            import csv

            lines = ["name,score", "Ana,90", "Bo,75"]
            for row in csv.reader(lines):
                print(row)         # ['name', 'score'] then ['Ana', '90'] ...
            for row in csv.DictReader(lines):
                print(row["name"], int(row["score"]) + 5)
            # Ana 95
            # Bo 80
            """.trimIndent(),
            titleBn = "CSV: সাধারণ লেখায় স্প্রেডশিট",
            textBn = "CSV মানে কমা-দিয়ে-আলাদা মান। এটা সাধারণ লেখায় সেভ করা স্প্রেডশিট: প্রতিটি লাইন একটা সারি (row), আর কমা কলামগুলো আলাদা করে। প্রথম লাইনে সাধারণত কলামের নাম থাকে।\n\nউদাহরণ ফাইল:\nname,score\nAna,90\nBo,75\n\nহাতে প্রতিটি লাইন ভাগ করা যায়, কিন্তু csv মডিউল কঠিন ক্ষেত্র সামলায়, যেমন quotes-এর ভেতরের কমা।\n\ncsv.reader প্রতিটি সারি string-এর লিস্ট হিসেবে দেয়। csv.DictReader প্রতিটি সারি ডিকশনারি হিসেবে দেয়, যেখানে হেডারের নামগুলো key। সব মান string হিসেবে আসে, তাই অঙ্ক কষার আগে int() বা float() দিয়ে বদলাও।"
        ),
        LessonPage(
            title = "Writing a CSV file",
            text = "To write, use csv.writer for lists or csv.DictWriter for dictionaries. With DictWriter you give the column names in fieldnames, call writeheader() to write the first line, and then writerows() to write many rows at once.\n\nOpen the file with newline=\"\" so Windows does not add blank lines between rows.\n\nTrace the example: the file scores.csv gets three lines: name,score then Ana,90 then Bo,75. Reading it back with DictReader and adding up the converted scores gives 165.",
            code = """
            import csv

            rows = [{"name": "Ana", "score": 90}, {"name": "Bo", "score": 75}]
            with open("scores.csv", "w", newline="") as f:
                w = csv.DictWriter(f, fieldnames=["name", "score"])
                w.writeheader()
                w.writerows(rows)

            with open("scores.csv", newline="") as f:
                print(sum(int(r["score"]) for r in csv.DictReader(f)))  # 165
            """.trimIndent(),
            titleBn = "CSV ফাইল লেখা",
            textBn = "লিখতে লিস্টের জন্য csv.writer আর ডিকশনারির জন্য csv.DictWriter ব্যবহার করো। DictWriter-এ fieldnames দিয়ে কলামের নাম দাও, writeheader() দিয়ে প্রথম লাইন লেখো, তারপর writerows() দিয়ে একসাথে অনেক সারি লেখো।\n\nফাইল খোলো newline=\"\" দিয়ে, যাতে Windows সারির মাঝে ফাঁকা লাইন না যোগ করে।\n\nউদাহরণ ট্রেস করো: scores.csv-তে তিন লাইন হয়: name,score তারপর Ana,90 তারপর Bo,75। DictReader দিয়ে আবার পড়ে বদলানো নম্বরগুলো যোগ করলে 165 হয়।"
        ),
        LessonPage(
            title = "JSON: the language of APIs",
            text = "JSON is a text format for structured data, and it is what web APIs speak. It looks very much like Python dictionaries and lists, so it is easy to read.\n\nTwo functions do the conversion:\n- json.dumps(obj) turns Python data into a JSON string.\n- json.loads(text) turns a JSON string back into Python data.\n\nJSON and Python map like this: object to dict, array to list, true/false to True/False, null to None.\n\nTrace: dumps of the dictionary gives the text {\"name\": \"Ana\", \"ok\": true}. Then loads brings it back, and [\"ok\"] reads True.",
            code = """
            import json

            data = {"name": "Ana", "ok": True, "tags": [1, 2]}
            text = json.dumps(data)
            print(text)            # {"name": "Ana", "ok": true, "tags": [1, 2]}
            back = json.loads(text)
            print(back["ok"])      # True
            print(back["tags"][1]) # 2
            """.trimIndent(),
            titleBn = "JSON: API-র ভাষা",
            textBn = "JSON হলো কাঠামোবদ্ধ ডেটার একটা লেখা-ফরম্যাট, আর ওয়েব API এই ভাষাতেই কথা বলে। দেখতে Python-এর ডিকশনারি ও লিস্টের মতো, তাই পড়া সহজ।\n\nদুটো ফাংশন বদলের কাজ করে:\n- json.dumps(obj) Python ডেটাকে JSON string বানায়।\n- json.loads(text) JSON string-কে আবার Python ডেটা বানায়।\n\nJSON ও Python-এর মিল: object হলো dict, array হলো list, true/false হলো True/False, null হলো None।\n\nট্রেস: ডিকশনারির dumps দেয় লেখা {\"name\": \"Ana\", \"ok\": true}। তারপর loads ফিরিয়ে আনে, আর [\"ok\"] পড়লে True পাওয়া যায়।"
        ),
        LessonPage(
            title = "JSON files and common mistakes",
            text = "To save JSON in a file use json.dump(data, f) and to read it use json.load(f). Note there is no s: the s version works on strings, the plain version works on files. A handy way to remember: dumps means dump to string.\n\nPass indent=2 to get pretty, readable output.\n\nCommon mistakes:\n1. Forgetting that CSV values are strings: \"90\" + 5 is TypeError.\n2. Mixing up load and loads.\n3. Expecting JSON to keep Python-only types, such as sets or tuples. Tuples come back as lists.\n4. Using single quotes in hand-written JSON. JSON requires double quotes.\n\nPractice idea: save a list of three students to a JSON file, then load it and print the best score.",
            code = """
            import json

            students = [{"n": "Ana", "s": 90}, {"n": "Bo", "s": 75}]
            with open("s.json", "w") as f:
                json.dump(students, f, indent=2)

            with open("s.json") as f:
                loaded = json.load(f)
            print(max(x["s"] for x in loaded))   # 90
            """.trimIndent(),
            titleBn = "JSON ফাইল ও সাধারণ ভুল",
            textBn = "JSON ফাইলে সেভ করতে json.dump(data, f) আর পড়তে json.load(f) ব্যবহার করো। খেয়াল করো, এখানে s নেই: s-ওয়ালা সংস্করণ string-এ কাজ করে, s-ছাড়া সংস্করণ ফাইলে কাজ করে। মনে রাখার উপায়: dumps মানে dump to string।\n\nindent=2 দিলে সুন্দর ও পড়ার মতো আউটপুট পাওয়া যায়।\n\nসাধারণ ভুল:\n1. CSV-র মান যে string তা ভুলে যাওয়া: \"90\" + 5 হলো TypeError।\n2. load আর loads গুলিয়ে ফেলা।\n3. JSON শুধু Python-এর ধরন, যেমন set বা tuple, ধরে রাখবে ভাবা। tuple লিস্ট হয়ে ফিরে আসে।\n4. হাতে লেখা JSON-এ single quote ব্যবহার। JSON-এ double quote লাগে।\n\nঅনুশীলনের আইডিয়া: তিন ছাত্রের লিস্ট JSON ফাইলে সেভ করো, তারপর লোড করে সর্বোচ্চ নম্বর ছাপাও।"
        )
    ),
    "Modules & Standard Library" to listOf(
        LessonPage(
            title = "Modules: borrowing tools",
            text = "You do not build a hammer every time you need one, you borrow it from a toolbox. In Python a module is a ready-made file of tools, and import brings it into your program.\n\nThree common styles:\n- import math, then write math.sqrt(16).\n- from math import sqrt, then write sqrt(16) directly.\n- import numpy as np gives a short nickname (alias).\n\nTrace: math.sqrt(16) returns 4.0, and math.pi is about 3.14159. The dot means 'the thing called sqrt that lives in math'.\n\nPython ships with a huge standard library, so many jobs need no installation at all.",
            code = """
            import math
            from math import floor

            print(math.sqrt(16))   # 4.0
            print(math.pi)         # 3.141592653589793
            print(floor(3.9))      # 3
            print(math.ceil(2.1))  # 3
            """.trimIndent(),
            titleBn = "মডিউল: যন্ত্র ধার করা",
            textBn = "যতবার হাতুড়ি লাগে ততবার বানাও না, যন্ত্রের বাক্স থেকে ধার নাও। Python-এ মডিউল (module) হলো তৈরি যন্ত্রের একটা ফাইল, আর import তাকে তোমার প্রোগ্রামে আনে।\n\nতিনটি সাধারণ ধরন:\n- import math, তারপর math.sqrt(16) লেখো।\n- from math import sqrt, তারপর সরাসরি sqrt(16) লেখো।\n- import numpy as np দিলে ছোট ডাকনাম (alias) পাওয়া যায়।\n\nট্রেস: math.sqrt(16) দেয় 4.0, আর math.pi প্রায় 3.14159। ডটের মানে 'math-এর ভেতরের sqrt নামের জিনিস'।\n\nPython-এর সাথে বিশাল স্ট্যান্ডার্ড লাইব্রেরি আসে, তাই অনেক কাজে কিছু ইনস্টলই লাগে না।"
        ),
        LessonPage(
            title = "random, datetime and more",
            text = "A few standard modules you will use all the time:\n\n- random: choice picks from a list, randint(1, 6) rolls a die, shuffle mixes a list. random.seed(1) makes the results repeatable.\n- datetime: date(2026, 12, 25) makes a date. You can read .year and format it with strftime.\n- os and sys: talk to the operating system.\n\nTrace the code: the dice value is always between 1 and 6. The date example prints the year 2026, then the date as 25/12/2026, because %d is the day, %m the month and %Y the four-digit year.",
            code = """
            import random
            from datetime import date

            roll = random.randint(1, 6)
            print(1 <= roll <= 6)            # True
            print(random.choice(["a"]))      # a

            d = date(2026, 12, 25)
            print(d.year)                    # 2026
            print(d.strftime("%d/%m/%Y"))    # 25/12/2026
            """.trimIndent(),
            titleBn = "random, datetime ও আরও কিছু",
            textBn = "কয়েকটি স্ট্যান্ডার্ড মডিউল যা প্রায়ই লাগবে:\n\n- random: choice লিস্ট থেকে একটা বাছে, randint(1, 6) লুডুর ছক্কা ফেলে, shuffle লিস্ট মেশায়। random.seed(1) দিলে ফল প্রতিবার একই থাকে।\n- datetime: date(2026, 12, 25) একটা তারিখ বানায়। .year পড়া যায় আর strftime দিয়ে ফরম্যাট করা যায়।\n- os ও sys: অপারেটিং সিস্টেমের সাথে কথা বলে।\n\nকোড ট্রেস করো: ছক্কার মান সবসময় 1 থেকে 6-এর মধ্যে। তারিখের উদাহরণ প্রথমে বছর 2026, তারপর 25/12/2026 ছাপে, কারণ %d হলো দিন, %m মাস আর %Y চার অঙ্কের বছর।"
        ),
        LessonPage(
            title = "collections: Counter and defaultdict",
            text = "The collections module has two favourites for counting.\n\nCounter counts how often each item appears. Counter(\"hello\") finds that l appears twice. most_common(1) gives the top item.\n\ndefaultdict(int) is a dictionary that creates a missing key with the value 0 the first time you touch it. So you can write d[x] += 1 without checking if the key exists, and a normal dictionary would raise KeyError there.\n\nTrace the loop over \"abca\": a becomes 1, b becomes 1, c becomes 1, then a becomes 2.",
            code = """
            from collections import Counter, defaultdict

            print(Counter("hello").most_common(1))   # [('l', 2)]

            d = defaultdict(int)
            for ch in "abca":
                d[ch] += 1
            print(d["a"], d["b"], d["z"])            # 2 1 0
            """.trimIndent(),
            titleBn = "collections: Counter ও defaultdict",
            textBn = "collections মডিউলে গোনার দুটো প্রিয় যন্ত্র আছে।\n\nCounter গোনে প্রতিটি আইটেম কতবার এসেছে। Counter(\"hello\") দেখে l দুবার আছে। most_common(1) সবচেয়ে বেশি আসাটা দেয়।\n\ndefaultdict(int) এমন ডিকশনারি যা না-থাকা key প্রথমবার ছুঁলে মান 0 দিয়ে সেটা বানিয়ে নেয়। তাই key আছে কিনা না দেখেই d[x] += 1 লেখা যায়, অথচ সাধারণ ডিকশনারিতে এখানে KeyError আসত।\n\n\"abca\"-র লুপ ট্রেস করো: a হয় 1, b হয় 1, c হয় 1, তারপর a হয় 2।"
        ),
        LessonPage(
            title = "Your own modules and common mistakes",
            text = "Your own .py file is also a module. If you save helpers in tools.py, another file can write import tools and use tools.helper().\n\nOne special line: if __name__ == \"__main__\": runs its block only when the file is run directly, not when it is imported. It is perfect for test code.\n\nCommon mistakes:\n1. Naming your file math.py or random.py. It hides the real module and causes strange errors.\n2. Forgetting the module name: sqrt(9) without importing it is NameError.\n3. Using from x import * everywhere, which makes it unclear where names come from.\n\nPractice idea: roll two dice 5 times and print each total, then use Counter to see the most common total.",
            code = """
            def greet():
                return "hi"

            if __name__ == "__main__":
                print(greet())     # runs only when this file is run directly

            import random
            random.seed(3)
            totals = [random.randint(1, 6) + random.randint(1, 6) for _ in range(5)]
            print(len(totals))     # 5
            """.trimIndent(),
            titleBn = "নিজের মডিউল ও সাধারণ ভুল",
            textBn = "তোমার নিজের .py ফাইলও একটা মডিউল। সাহায্যকারী ফাংশনগুলো tools.py-তে রাখলে অন্য ফাইলে import tools লিখে tools.helper() ব্যবহার করা যায়।\n\nএকটা বিশেষ লাইন: if __name__ == \"__main__\": এর ব্লক শুধু ফাইল সরাসরি চালালে চলে, import করলে নয়। টেস্ট কোডের জন্য এটা দারুণ।\n\nসাধারণ ভুল:\n1. ফাইলের নাম math.py বা random.py রাখা। এতে আসল মডিউল ঢাকা পড়ে আর অদ্ভুত এরর আসে।\n2. মডিউলের নাম ভুলে যাওয়া: import না করে sqrt(9) লিখলে NameError।\n3. সবখানে from x import * ব্যবহার করা, ফলে নাম কোথা থেকে এলো বোঝা যায় না।\n\nঅনুশীলনের আইডিয়া: দুটো ছক্কা ৫ বার ফেলে প্রতিবারের যোগফল ছাপাও, তারপর Counter দিয়ে সবচেয়ে বেশিবার আসা যোগফল দেখো।"
        )
    ),
    "pip & Virtual Environments" to listOf(
        LessonPage(
            title = "pip: an app store for Python",
            text = "The standard library is big, but millions of other tools were written by the community. They live on PyPI, the public package index, and pip is the program that downloads them. Think of pip as an app store for Python tools.\n\nYou type pip commands in the terminal, not inside Python code:\n- pip install requests installs a package.\n- pip list shows what is installed.\n- pip uninstall requests removes it.\n\nAfter installing, you import it in your script like any module. If you see ModuleNotFoundError, the package is probably not installed in the Python you are running.",
            code = """
            # In the terminal (not in Python):
            #   pip install requests
            #   pip list
            #   pip uninstall requests

            # Then in your script:
            import requests
            print(requests.__name__)    # prints requests
            """.trimIndent(),
            titleBn = "pip: Python-এর অ্যাপ স্টোর",
            textBn = "স্ট্যান্ডার্ড লাইব্রেরি বড়, কিন্তু কমিউনিটি আরও লক্ষ লক্ষ যন্ত্র বানিয়েছে। সেগুলো থাকে PyPI-তে, মানে পাবলিক প্যাকেজ ইন্ডেক্সে, আর pip সেগুলো ডাউনলোড করে। pip-কে Python যন্ত্রের অ্যাপ স্টোর ভাবো।\n\npip কমান্ড টার্মিনালে লিখতে হয়, Python কোডের ভেতরে নয়:\n- pip install requests প্যাকেজ ইনস্টল করে।\n- pip list কী কী ইনস্টল আছে দেখায়।\n- pip uninstall requests মুছে দেয়।\n\nইনস্টলের পর অন্য মডিউলের মতো স্ক্রিপ্টে import করো। ModuleNotFoundError দেখলে সম্ভবত যে Python চালাচ্ছ তাতে প্যাকেজটা ইনস্টল করা নেই।"
        ),
        LessonPage(
            title = "Virtual environments: a pantry per project",
            text = "Imagine two projects, one needing version 1 of a library and another needing version 2. If everything is installed in one place, they fight. A virtual environment is a separate pantry for each project, so ingredients never get mixed.\n\nSteps, in the terminal inside your project folder:\n1. python -m venv .venv creates the private folder.\n2. Activate it. On Windows: .venv\\Scripts\\activate. On Mac and Linux: source .venv/bin/activate.\n3. Your prompt now shows (.venv). Any pip install goes only into this pantry.\n\nTo leave, type deactivate.",
            code = """
            # Terminal steps, one per line:
            # python -m venv .venv
            # source .venv/bin/activate      (Mac / Linux)
            # .venv\Scripts\activate         (Windows)
            # pip install numpy
            # deactivate

            import sys
            print(sys.prefix != sys.base_prefix)   # True inside a venv
            """.trimIndent(),
            titleBn = "ভার্চুয়াল এনভায়রনমেন্ট: প্রতি প্রজেক্টের আলাদা ভাঁড়ার",
            textBn = "ভাবো দুটো প্রজেক্ট, একটার লাইব্রেরির সংস্করণ 1 লাগে আর অন্যটার সংস্করণ 2। সব এক জায়গায় ইনস্টল করলে ঝগড়া বাধে। ভার্চুয়াল এনভায়রনমেন্ট (virtual environment) হলো প্রতি প্রজেক্টের আলাদা ভাঁড়ার, তাই উপকরণ মেশে না।\n\nপ্রজেক্ট ফোল্ডারে টার্মিনালে ধাপগুলো:\n1. python -m venv .venv ব্যক্তিগত ফোল্ডার বানায়।\n2. অ্যাক্টিভেট করো। Windows-এ: .venv\\Scripts\\activate। Mac ও Linux-এ: source .venv/bin/activate।\n3. প্রম্পটে এখন (.venv) দেখাবে। যেকোনো pip install শুধু এই ভাঁড়ারে যাবে।\n\nবের হতে লেখো deactivate।"
        ),
        LessonPage(
            title = "requirements.txt: share your setup",
            text = "How does a friend get exactly the same libraries as you? You save a shopping list.\n\npip freeze > requirements.txt writes every installed package with its exact version into a text file, one per line, like numpy==1.26.4. The > sign sends the output into the file.\n\nYour friend creates a venv, activates it and runs pip install -r requirements.txt. pip reads the file and installs everything on the list.\n\nCommit requirements.txt to Git, but do not commit the .venv folder itself. It is big and can be rebuilt any time.",
            code = """
            # Terminal:
            #   pip freeze > requirements.txt
            #   pip install -r requirements.txt

            # A requirements.txt looks like this:
            #   numpy==1.26.4
            #   requests==2.31.0

            with open("requirements.txt", "w") as f:
                f.write("numpy\n")
            print(open("requirements.txt").read().strip())   # numpy
            """.trimIndent(),
            titleBn = "requirements.txt: সেটআপ শেয়ার করা",
            textBn = "বন্ধু কীভাবে ঠিক তোমার মতো লাইব্রেরি পাবে? তুমি একটা বাজারের তালিকা সেভ করো।\n\npip freeze > requirements.txt প্রতিটি ইনস্টল করা প্যাকেজ তার নির্দিষ্ট সংস্করণসহ একটা লেখার ফাইলে প্রতি লাইনে একটা করে লেখে, যেমন numpy==1.26.4। > চিহ্ন আউটপুটকে ফাইলে পাঠায়।\n\nবন্ধু একটা venv বানিয়ে অ্যাক্টিভেট করে pip install -r requirements.txt চালায়। pip ফাইল পড়ে তালিকার সব ইনস্টল করে।\n\nrequirements.txt Git-এ কমিট করো, কিন্তু .venv ফোল্ডার নয়। সেটা বড় আর যেকোনো সময় আবার বানানো যায়।"
        ),
        LessonPage(
            title = "Popular libraries and common mistakes",
            text = "A taste of popular libraries:\n- requests for the web\n- numpy for fast arrays of numbers\n- pandas for tables of data\n- Pillow for images\n\nThe install name and the import name can differ. You install Pillow but write from PIL import Image.\n\nTrace numpy: np.array([1, 2, 3]) * 2 doubles every item to [2 4 6], which a plain list would not do.\n\nCommon mistakes:\n1. Installing into the wrong Python, then not finding it. Activate the venv first.\n2. Typing pip install inside the Python prompt. Use the terminal.\n3. Forgetting to save requirements.txt.",
            code = """
            import numpy as np

            arr = np.array([1, 2, 3])
            print(arr * 2)        # [2 4 6]
            print(arr.sum())      # 6
            print(arr.mean())     # 2.0

            print([1, 2, 3] * 2)  # [1, 2, 3, 1, 2, 3]  (plain list)
            """.trimIndent(),
            titleBn = "জনপ্রিয় লাইব্রেরি ও সাধারণ ভুল",
            textBn = "জনপ্রিয় কয়েকটি লাইব্রেরির পরিচয়:\n- requests ওয়েবের জন্য\n- numpy দ্রুত সংখ্যার অ্যারের জন্য\n- pandas ডেটার টেবিলের জন্য\n- Pillow ছবির জন্য\n\nইনস্টলের নাম আর import-এর নাম ভিন্ন হতে পারে। তুমি Pillow ইনস্টল করো কিন্তু লেখো from PIL import Image।\n\nnumpy ট্রেস: np.array([1, 2, 3]) * 2 প্রতিটি আইটেম দ্বিগুণ করে [2 4 6] করে, সাধারণ লিস্ট তা করে না।\n\nসাধারণ ভুল:\n1. ভুল Python-এ ইনস্টল করে পরে খুঁজে না পাওয়া। আগে venv অ্যাক্টিভেট করো।\n2. Python প্রম্পটের ভেতরে pip install লেখা। টার্মিনাল ব্যবহার করো।\n3. requirements.txt সেভ করতে ভুলে যাওয়া।"
        )
    )
)
