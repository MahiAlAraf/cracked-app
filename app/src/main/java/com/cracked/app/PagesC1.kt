package com.cracked.app

internal val PAGES_C_1: Map<String, List<LessonPage>> = mapOf(
    "Hello, World & Output" to listOf(
        LessonPage(
            title = "What is a C program?",
            text = "Think of a recipe. A recipe is a list of steps that a cook follows from the top to the bottom. A C program is the same: a list of instructions that the computer follows, one after another.\n\nEvery C program has one special place where the computer starts reading. It is called main. When you run the program, the computer jumps straight to main and begins there.\n\nOur first program has three parts:\n1. #include <stdio.h> borrows ready-made tools for printing.\n2. int main(void) { ... } is the starting place. The instructions live between the curly braces.\n3. return 0; tells the operating system \"all went well\".\n\nOutput:\nHello, World!",
            code = """
            #include <stdio.h>

            int main(void) {
                printf("Hello, World!\n");
                return 0;
            }
            """.trimIndent(),
            titleBn = "C প্রোগ্রাম কী?",
            textBn = "একটা রান্নার রেসিপির কথা ভাবো। রেসিপি হলো ধাপের তালিকা, রাঁধুনি উপর থেকে নিচে একটা একটা করে ধাপ মানে। C প্রোগ্রামও তাই: কম্পিউটারের জন্য নির্দেশের একটা তালিকা, যা সে একটার পর একটা পালন করে।\n\nপ্রতিটা C প্রোগ্রামে একটা বিশেষ জায়গা থাকে, যেখান থেকে কম্পিউটার পড়া শুরু করে। এর নাম main। প্রোগ্রাম চালালে কম্পিউটার সোজা main-এ যায় আর সেখান থেকেই শুরু করে।\n\nআমাদের প্রথম প্রোগ্রামের তিনটা অংশ:\n1. #include <stdio.h> দিয়ে প্রিন্ট করার তৈরি করা টুল ধার নেওয়া হয়।\n2. int main(void) { ... } হলো শুরুর জায়গা। নির্দেশগুলো কার্লি ব্রেসের ভেতরে থাকে।\n3. return 0; অপারেটিং সিস্টেমকে জানায় \"সব ঠিকঠাক ছিল\"।\n\nআউটপুট:\nHello, World!"
        ),
        LessonPage(
            title = "Printing with printf",
            text = "printf is the function that prints text on the screen. You write the text inside double quotes, and it appears exactly as you typed it.\n\nThere is one surprise. printf does not move to a new line by itself. To go to the next line you must write the two characters \\n inside the text. They stand for \"new line\", like pressing the Enter key.\n\nTrace the code:\n1. The first printf prints Hi and stays on the same line.\n2. The second printf prints there, then \\n moves the cursor down.\n3. The third printf prints on the new line.\n\nOutput:\nHithere\nNext line",
            code = """
            #include <stdio.h>

            int main(void) {
                printf("Hi");
                printf("there\n");
                printf("Next line\n");
                return 0;
            }
            """.trimIndent(),
            titleBn = "printf দিয়ে প্রিন্ট করা",
            textBn = "printf হলো সেই ফাংশন (function), যা স্ক্রিনে লেখা দেখায়। ডাবল কোটের ভেতরে যা লিখবে, ঠিক তাই স্ক্রিনে আসবে।\n\nএখানে একটা চমক আছে। printf নিজে থেকে নতুন লাইনে যায় না। নতুন লাইনে যেতে হলে লেখার ভেতরে \\n এই দুটো অক্ষর লিখতে হয়। এটা \"নতুন লাইন\" বোঝায়, অনেকটা Enter চাপার মতো।\n\nকোডটা ধাপে ধাপে দেখো:\n1. প্রথম printf লেখে Hi আর একই লাইনে থাকে।\n2. দ্বিতীয় printf লেখে there, তারপর \\n কার্সরকে নিচে নামায়।\n3. তৃতীয় printf নতুন লাইনে লেখে।\n\nআউটপুট:\nHithere\nNext line"
        ),
        LessonPage(
            title = "Format specifiers: filling the blanks",
            text = "Often you want to print a value, not fixed text. For that, printf uses blanks that start with a percent sign. They are called format specifiers.\n\n- %d fills a whole number (int)\n- %f fills a decimal number\n- %c fills one character\n- %s fills a piece of text (string)\n\nThe values come after the text, separated by commas, and they fill the blanks in order from left to right. In %.2f the .2 means \"show 2 digits after the decimal point\".\n\nOutput:\nAlex is 20 years old.\nGrade: A\nPi is 3.14",
            code = """
            #include <stdio.h>

            int main(void) {
                printf("%s is %d years old.\n", "Alex", 20);
                printf("Grade: %c\n", 'A');
                printf("Pi is %.2f\n", 3.14159);
                return 0;
            }
            """.trimIndent(),
            titleBn = "ফরম্যাট স্পেসিফায়ার: ফাঁকা জায়গা ভরা",
            textBn = "অনেক সময় ঠিক করা লেখা নয়, একটা মান (value) প্রিন্ট করতে হয়। তখন printf শতকরা চিহ্ন (%) দিয়ে শুরু হওয়া ফাঁকা জায়গা ব্যবহার করে। এদের বলে ফরম্যাট স্পেসিফায়ার (format specifier)।\n\n- %d পূর্ণসংখ্যা (int) বসায়\n- %f দশমিক সংখ্যা বসায়\n- %c একটা অক্ষর (character) বসায়\n- %s একটা লেখা (string) বসায়\n\nমানগুলো লেখার পরে কমা দিয়ে দিতে হয়, আর সেগুলো বাঁ থেকে ডানে ক্রমানুসারে ফাঁকা জায়গা ভরে। %.2f-এর .2 মানে \"দশমিকের পরে 2 ঘর দেখাও\"।\n\nআউটপুট:\nAlex is 20 years old.\nGrade: A\nPi is 3.14"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Beginners hit the same four problems again and again:\n\n1. Forgetting the semicolon at the end of a statement. The compiler complains about the line after it.\n2. Forgetting \\n, so the next output sticks to the previous one.\n3. Forgetting #include <stdio.h>, so printf is unknown.\n4. Giving the wrong number of values for the blanks, or the wrong kind (like %d for a decimal number).\n\nHere the number of blanks and values matches, so the output is:\n7 apples and 2 pears\n\nRecap: main is where the program starts, printf prints, \\n means new line, and %d %f %c %s are blanks filled by the values you pass in order.",
            code = """
            #include <stdio.h>

            int main(void) {
                int a = 7;
                int p = 2;
                printf("%d apples and %d pears\n", a, p);
                return 0;
            }
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সারকথা",
            textBn = "নতুনরা একই চারটা সমস্যায় বারবার পড়ে:\n\n1. স্টেটমেন্টের শেষে সেমিকোলন (;) ভুলে যাওয়া। কম্পাইলার তার পরের লাইন নিয়ে অভিযোগ করে।\n2. \\n ভুলে যাওয়া, ফলে পরের আউটপুট আগেরটার সাথে লেগে যায়।\n3. #include <stdio.h> ভুলে যাওয়া, তখন printf অচেনা হয়ে যায়।\n4. ফাঁকা জায়গার সংখ্যার সাথে মানের সংখ্যা না মেলানো, অথবা ভুল ধরনের স্পেসিফায়ার দেওয়া (যেমন দশমিক সংখ্যার জন্য %d)।\n\nএখানে ফাঁকা জায়গা আর মানের সংখ্যা মিলেছে, তাই আউটপুট:\n7 apples and 2 pears\n\nসারকথা: main থেকে প্রোগ্রাম শুরু হয়, printf প্রিন্ট করে, \\n মানে নতুন লাইন, আর %d %f %c %s হলো ফাঁকা জায়গা, যেগুলো তুমি ক্রমানুসারে যে মান দাও তা দিয়ে ভরে।"
        )
    ),
    "Variables & Data Types" to listOf(
        LessonPage(
            title = "What is a variable?",
            text = "A variable is a labelled box in the computer's memory. The label is its name, and inside the box sits a value. Imagine a school locker with your name on it: you can open it, look inside, or put something new in.\n\nC is strict. Before you use a box, you must say what kind of thing it will hold. This is called declaring a variable. You write the type first, then the name:\n\nint age;\n\nThis creates a box named age that can hold whole numbers. To put a value in, use the equals sign. Read it as \"put the right side into the left side\".\n\nOutput:\nAge is 20",
            code = """
            #include <stdio.h>

            int main(void) {
                int age;
                age = 20;
                printf("Age is %d\n", age);
                return 0;
            }
            """.trimIndent(),
            titleBn = "ভ্যারিয়েবল (variable) কী?",
            textBn = "ভ্যারিয়েবল হলো কম্পিউটারের মেমরিতে একটা লেবেল লাগানো বাক্স। লেবেলটা তার নাম, আর বাক্সের ভেতরে থাকে একটা মান (value)। ভাবো স্কুলের লকার, যার গায়ে তোমার নাম লেখা: তুমি খুলে ভেতরে দেখতে পারো, বা নতুন কিছু রাখতে পারো।\n\nC বেশ কড়া। বাক্স ব্যবহার করার আগে বলে দিতে হয় সেখানে কী ধরনের জিনিস থাকবে। একে বলে ভ্যারিয়েবল ডিক্লেয়ার (declare) করা। আগে টাইপ, তারপর নাম লিখতে হয়:\n\nint age;\n\nএতে age নামে একটা বাক্স তৈরি হয়, যাতে পূর্ণসংখ্যা থাকতে পারে। মান রাখতে সমান চিহ্ন (=) ব্যবহার করো। এটাকে পড়ো \"ডানদিকের মান বাঁদিকে রাখো\"।\n\nআউটপুট:\nAge is 20"
        ),
        LessonPage(
            title = "The basic data types",
            text = "A data type tells C what kind of value a box holds and how much room it needs. The four you will use most:\n\n- int: whole numbers like 5, -12, 1000\n- double: decimal numbers like 3.14 or -0.5 (float is a smaller, less precise version)\n- char: exactly one character, written in single quotes like 'A'\n- strings (text) are not one type; they are many chars in a row, covered in a later lesson\n\nNotice the quotes. A char uses single quotes 'A'. Double quotes \"A\" mean text.\n\nOutput:\n7 2.50 Z",
            code = """
            #include <stdio.h>

            int main(void) {
                int count = 7;
                double price = 2.5;
                char letter = 'Z';
                printf("%d %.2f %c\n", count, price, letter);
                return 0;
            }
            """.trimIndent(),
            titleBn = "মূল ডেটা টাইপ (data type)",
            textBn = "ডেটা টাইপ C-কে বলে দেয় বাক্সে কী ধরনের মান থাকবে এবং কতটা জায়গা লাগবে। সবচেয়ে বেশি ব্যবহৃত চারটা:\n\n- int: পূর্ণসংখ্যা, যেমন 5, -12, 1000\n- double: দশমিক সংখ্যা, যেমন 3.14 বা -0.5 (float হলো ছোট ও কম নির্ভুল সংস্করণ)\n- char: ঠিক একটা অক্ষর, একক কোটে লেখা হয়, যেমন 'A'\n- স্ট্রিং (string) বা লেখা কোনো আলাদা টাইপ নয়; এটা পরপর অনেকগুলো char, পরের পাঠে আসবে\n\nকোট খেয়াল করো। char-এ একক কোট 'A' ব্যবহার হয়। ডাবল কোট \"A\" মানে লেখা (text)।\n\nআউটপুট:\n7 2.50 Z"
        ),
        LessonPage(
            title = "Initializing, changing and naming",
            text = "Declaring a box does not clean it. If you write int x; and print x right away, you get garbage, whatever old bits were lying in that memory. So give a value at the start. This is called initializing.\n\nYou can change the value later as many times as you like. The old value is replaced.\n\nNaming rules: use letters, digits and underscore, never start with a digit, and no spaces. Names are case sensitive, so score and Score are different boxes. Pick meaningful names like total_marks.\n\nTrace:\n1. n starts as 10.\n2. n = n + 1 calculates 10 + 1 = 11 and stores it back.\n\nOutput:\n10\n11",
            code = """
            #include <stdio.h>

            int main(void) {
                int n = 10;
                printf("%d\n", n);
                n = n + 1;
                printf("%d\n", n);
                return 0;
            }
            """.trimIndent(),
            titleBn = "শুরুর মান, বদলানো ও নামকরণ",
            textBn = "বাক্স ডিক্লেয়ার করলেই সেটা পরিষ্কার হয়ে যায় না। int x; লিখে সাথে সাথে x প্রিন্ট করলে আজেবাজে মান (garbage) আসবে, কারণ ওই মেমরিতে আগের কোনো বিট পড়ে ছিল। তাই শুরুতেই একটা মান দাও। একে বলে ইনিশিয়ালাইজ (initialize) করা।\n\nপরে যতবার ইচ্ছা মান বদলাতে পারো। পুরোনো মান মুছে নতুনটা বসে।\n\nনামের নিয়ম: অক্ষর, অঙ্ক ও আন্ডারস্কোর ব্যবহার করা যায়, অঙ্ক দিয়ে শুরু করা যায় না, ফাঁকা জায়গা চলে না। বড় ও ছোট হাতের অক্ষর আলাদা ধরা হয়, তাই score আর Score দুটো আলাদা বাক্স। total_marks-এর মতো অর্থবহ নাম দাও।\n\nধাপে ধাপে:\n1. n শুরুতে 10।\n2. n = n + 1 হিসাব করে 10 + 1 = 11 আর সেটা আবার n-এ রাখে।\n\nআউটপুট:\n10\n11"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Watch out for these traps:\n\n1. Using a variable without a value. It holds garbage.\n2. Putting a decimal into an int. The part after the point is chopped off, not rounded.\n3. Mixing single and double quotes: 'A' is a char, \"A\" is text.\n4. Forgetting that C needs the type before the name.\n\nLook at trap 2: the box is an int, so 9.99 becomes 9.\n\nOutput:\n9\n\nRecap: a variable is a named box, you declare it with a type, give it a starting value, and use %d for int, %f for double and %c for char when printing.",
            code = """
            #include <stdio.h>

            int main(void) {
                int whole = 9.99;
                printf("%d\n", whole);
                return 0;
            }
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সারকথা",
            textBn = "এই ফাঁদগুলো থেকে সাবধান:\n\n1. মান না দিয়ে ভ্যারিয়েবল ব্যবহার করা। তাতে আজেবাজে মান (garbage) থাকে।\n2. int-এ দশমিক সংখ্যা রাখা। দশমিকের পরের অংশ কেটে ফেলা হয়, রাউন্ড করা হয় না।\n3. একক ও ডাবল কোট গুলিয়ে ফেলা: 'A' হলো char, \"A\" হলো লেখা।\n4. নামের আগে টাইপ লিখতে ভুলে যাওয়া।\n\nফাঁদ 2 দেখো: বাক্সটা int, তাই 9.99 হয়ে যায় 9।\n\nআউটপুট:\n9\n\nসারকথা: ভ্যারিয়েবল হলো নামওয়ালা বাক্স। টাইপ দিয়ে ডিক্লেয়ার করো, শুরুর মান দাও, আর প্রিন্টের সময় int-এর জন্য %d, double-এর জন্য %f ও char-এর জন্য %c ব্যবহার করো।"
        )
    ),
    "Operators & Expressions" to listOf(
        LessonPage(
            title = "What is an operator?",
            text = "An operator is a symbol that tells the computer to do something with values, just like the buttons on a calculator. The values it works on are called operands, and the whole piece such as 7 + 3 is an expression. An expression always produces a result.\n\nThe arithmetic operators are:\n+ add, - subtract, * multiply, / divide, % remainder.\n\nOutput:\n13\n4\n30\n2\n1",
            code = """
            #include <stdio.h>

            int main(void) {
                printf("%d\n", 10 + 3);
                printf("%d\n", 10 - 6);
                printf("%d\n", 10 * 3);
                printf("%d\n", 10 / 4);
                printf("%d\n", 10 % 3);
                return 0;
            }
            """.trimIndent(),
            titleBn = "অপারেটর (operator) কী?",
            textBn = "অপারেটর হলো একটা চিহ্ন, যা কম্পিউটারকে মান নিয়ে কিছু করতে বলে, ক্যালকুলেটরের বোতামের মতো। যেসব মানের ওপর কাজ হয় তাদের বলে অপারেন্ড (operand), আর 7 + 3-এর মতো পুরো অংশটাকে বলে এক্সপ্রেশন (expression)। এক্সপ্রেশন সবসময় একটা ফল দেয়।\n\nগাণিতিক অপারেটরগুলো:\n+ যোগ, - বিয়োগ, * গুণ, / ভাগ, % ভাগশেষ।\n\nআউটপুট:\n13\n4\n30\n2\n1"
        ),
        LessonPage(
            title = "Integer division and the remainder",
            text = "Here is the surprise that catches every beginner. When both sides of / are int, C throws away the fractional part. So 10 / 4 is 2, not 2.5. It is like sharing 10 chocolates among 4 friends: each gets 2, and 2 are left over.\n\nThe leftover is what % gives you: 10 % 4 is 2. The % operator works only on integers and is great for checking things like \"is this number even?\" (n % 2 is 0).\n\nTo get a decimal answer, make at least one side a decimal, such as 10.0 / 4.\n\nOutput:\n2\n2\n2.5",
            code = """
            #include <stdio.h>

            int main(void) {
                printf("%d\n", 10 / 4);
                printf("%d\n", 10 % 4);
                printf("%.1f\n", 10.0 / 4);
                return 0;
            }
            """.trimIndent(),
            titleBn = "পূর্ণসংখ্যার ভাগ ও ভাগশেষ",
            textBn = "এখানে এমন একটা চমক আছে, যাতে সব নতুনই পড়ে। / এর দুই পাশেই int থাকলে C দশমিকের অংশ ফেলে দেয়। তাই 10 / 4 হয় 2, 2.5 নয়। ব্যাপারটা যেন 10টা চকলেট 4 বন্ধুর মধ্যে ভাগ করা: প্রত্যেকে 2টা পায়, আর 2টা বাকি থাকে।\n\nযা বাকি থাকে সেটাই % দেয়: 10 % 4 হলো 2। % শুধু পূর্ণসংখ্যায় চলে, আর \"সংখ্যাটা জোড় কি না\" (n % 2 শূন্য কি না) দেখার জন্য দারুণ কাজে লাগে।\n\nদশমিক উত্তর পেতে অন্তত একদিকে দশমিক সংখ্যা দাও, যেমন 10.0 / 4।\n\nআউটপুট:\n2\n2\n2.5"
        ),
        LessonPage(
            title = "Shortcuts, comparison and logic",
            text = "Programmers love shortcuts. x += 5 means x = x + 5. And x++ means \"add one to x\"; x-- means \"subtract one\".\n\nComparison operators ask a question: ==, !=, <, >, <=, >=. In C the answer is a number: 1 for true and 0 for false.\n\nLogical operators combine questions: && means \"and\", || means \"or\", ! means \"not\".\n\nTrace:\n1. x starts at 4, then x += 5 makes 9, then x++ makes 10.\n2. 10 > 5 is true, so 1.\n3. Both (10 > 5) and (10 < 8): the second is false, so && gives 0.\n\nOutput:\n10\n1\n0",
            code = """
            #include <stdio.h>

            int main(void) {
                int x = 4;
                x += 5;
                x++;
                printf("%d\n", x);
                printf("%d\n", x > 5);
                printf("%d\n", x > 5 && x < 8);
                return 0;
            }
            """.trimIndent(),
            titleBn = "শর্টকাট, তুলনা ও লজিক",
            textBn = "প্রোগ্রামাররা শর্টকাট পছন্দ করে। x += 5 মানে x = x + 5। আর x++ মানে \"x-এর সাথে এক যোগ করো\"; x-- মানে \"এক বিয়োগ করো\"।\n\nতুলনার অপারেটর একটা প্রশ্ন করে: ==, !=, <, >, <=, >=। C-তে উত্তরটা একটা সংখ্যা: সত্য হলে 1, মিথ্যা হলে 0।\n\nলজিক্যাল অপারেটর প্রশ্নগুলো জোড়া লাগায়: && মানে \"এবং\", || মানে \"অথবা\", ! মানে \"না\"।\n\nধাপে ধাপে:\n1. x শুরুতে 4, x += 5 করলে 9, তারপর x++ করলে 10।\n2. 10 > 5 সত্য, তাই 1।\n3. (10 > 5) এবং (10 < 8) দুটোই লাগবে: দ্বিতীয়টা মিথ্যা, তাই && দেয় 0।\n\nআউটপুট:\n10\n1\n0"
        ),
        LessonPage(
            title = "Precedence, mistakes and recap",
            text = "C follows the same order as school maths: brackets first, then * / %, then + -. So 2 + 3 * 4 is 14, not 20. When unsure, add brackets to make your meaning clear.\n\nCommon mistakes:\n1. Writing = when you mean ==. One equals stores a value, two equals compares.\n2. Expecting 7 / 2 to be 3.5. It is 3.\n3. Dividing by zero, which crashes the program.\n\nOutput:\n14\n20\n\nRecap: arithmetic gives numbers, int division drops decimals, % gives the remainder, comparisons give 1 or 0, and brackets control the order.",
            code = """
            #include <stdio.h>

            int main(void) {
                printf("%d\n", 2 + 3 * 4);
                printf("%d\n", (2 + 3) * 4);
                return 0;
            }
            """.trimIndent(),
            titleBn = "অগ্রাধিকার, ভুল ও সারকথা",
            textBn = "C স্কুলের অঙ্কের ক্রমই মানে: আগে বন্ধনী, তারপর * / %, তারপর + -। তাই 2 + 3 * 4 হয় 14, 20 নয়। সন্দেহ হলে বন্ধনী দিয়ে নিজের উদ্দেশ্য পরিষ্কার করো।\n\nসাধারণ ভুল:\n1. == লেখার জায়গায় = লেখা। একটা = মান রাখে, দুটো == তুলনা করে।\n2. ভাবা যে 7 / 2 হবে 3.5। আসলে হয় 3।\n3. শূন্য দিয়ে ভাগ করা, এতে প্রোগ্রাম ক্র্যাশ করে।\n\nআউটপুট:\n14\n20\n\nসারকথা: গাণিতিক অপারেটর সংখ্যা দেয়, int ভাগে দশমিক বাদ যায়, % ভাগশেষ দেয়, তুলনা 1 বা 0 দেয়, আর বন্ধনী ক্রম নিয়ন্ত্রণ করে।"
        )
    ),
    "Input with scanf" to listOf(
        LessonPage(
            title = "What is scanf?",
            text = "So far our programs talk but never listen. scanf is the opposite of printf: it reads what the user types on the keyboard and stores it in a variable.\n\nThink of a form with an empty box. printf is the question printed on the form, and scanf is the pen that fills in the answer.\n\nscanf needs two things: the format of what to read (like %d for a whole number) and the address of the variable where the answer goes. The address is written with an ampersand & in front of the name.\n\nIf the user types 25 and presses Enter:\nYou are 25.",
            code = """
            #include <stdio.h>

            int main(void) {
                int age;
                printf("Enter your age: ");
                scanf("%d", &age);
                printf("You are %d.\n", age);
                return 0;
            }
            """.trimIndent(),
            titleBn = "scanf কী?",
            textBn = "এখন পর্যন্ত আমাদের প্রোগ্রাম শুধু কথা বলে, কিছু শোনে না। scanf হলো printf-এর উল্টো: ব্যবহারকারী কিবোর্ডে যা টাইপ করে তা পড়ে ভ্যারিয়েবলে রাখে।\n\nভাবো একটা ফর্ম, যাতে খালি ঘর আছে। printf হলো ফর্মে ছাপা প্রশ্ন, আর scanf হলো সেই কলম, যা উত্তর লিখে দেয়।\n\nscanf-এর দুটো জিনিস লাগে: কী পড়বে তার ফরম্যাট (যেমন পূর্ণসংখ্যার জন্য %d) আর যে ভ্যারিয়েবলে উত্তর যাবে তার ঠিকানা (address)। ঠিকানা লিখতে নামের আগে অ্যাম্পারস্যান্ড & বসাতে হয়।\n\nব্যবহারকারী 25 টাইপ করে Enter চাপলে:\nYou are 25."
        ),
        LessonPage(
            title = "Format specifiers for input",
            text = "The specifier must match the type of the variable:\n\n- %d for int\n- %f for float\n- %lf for double (note the letter l!)\n- %c for char\n\nThis is a classic trap: printf uses %f for double, but scanf needs %lf. If you mix them up, you get strange numbers.\n\nYou can also read several values in one scanf. Separate your numbers by a space or Enter when typing.\n\nIf the user types 5 3 here:\nSum = 8",
            code = """
            #include <stdio.h>

            int main(void) {
                int a, b;
                scanf("%d %d", &a, &b);
                printf("Sum = %d\n", a + b);

                double price;
                scanf("%lf", &price);
                printf("Price = %.1f\n", price);
                return 0;
            }
            """.trimIndent(),
            titleBn = "ইনপুটের ফরম্যাট স্পেসিফায়ার",
            textBn = "স্পেসিফায়ার অবশ্যই ভ্যারিয়েবলের টাইপের সাথে মিলতে হবে:\n\n- int-এর জন্য %d\n- float-এর জন্য %f\n- double-এর জন্য %lf (লক্ষ করো অক্ষর l!)\n- char-এর জন্য %c\n\nএটা একটা পুরোনো ফাঁদ: printf-এ double-এর জন্য %f চলে, কিন্তু scanf-এ লাগে %lf। গুলিয়ে ফেললে অদ্ভুত সংখ্যা আসে।\n\nএক scanf-এ একাধিক মানও পড়া যায়। টাইপ করার সময় সংখ্যাগুলো স্পেস বা Enter দিয়ে আলাদা করো।\n\nএখানে ব্যবহারকারী 5 3 টাইপ করলে:\nSum = 8"
        ),
        LessonPage(
            title = "Why the ampersand matters",
            text = "Why does scanf need &? A function normally receives only a copy of a value, so it could never change your variable. By giving the address (the location of the box in memory), you tell scanf exactly where to put the answer.\n\nTrace with input 7:\n1. int n; creates the box.\n2. scanf(\"%d\", &n); reads 7 and writes it into the box at that address.\n3. printf shows the box contents.\n\nOutput:\nDouble is 14\n\nNotice that printf does not use & because it only needs to read the value, not change it.",
            code = """
            #include <stdio.h>

            int main(void) {
                int n;
                scanf("%d", &n);
                printf("Double is %d\n", n * 2);
                return 0;
            }
            """.trimIndent(),
            titleBn = "অ্যাম্পারস্যান্ড কেন দরকার",
            textBn = "scanf-এর & কেন লাগে? সাধারণত একটা ফাংশন মানের শুধু একটা কপি পায়, তাই সে তোমার ভ্যারিয়েবল বদলাতে পারে না। ঠিকানা (মেমরিতে বাক্সটা কোথায় আছে) দিলে scanf ঠিক জানে উত্তর কোথায় রাখতে হবে।\n\nইনপুট 7 হলে ধাপে ধাপে:\n1. int n; বাক্স বানায়।\n2. scanf(\"%d\", &n); 7 পড়ে আর ওই ঠিকানার বাক্সে লিখে দেয়।\n3. printf বাক্সের ভেতরের মান দেখায়।\n\nআউটপুট:\nDouble is 14\n\nখেয়াল করো, printf-এ & লাগে না, কারণ সে শুধু মান পড়ে, বদলায় না।"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Typical errors:\n\n1. Forgetting & before the variable name. The program may crash.\n2. Using %d for a double or %f for double in scanf.\n3. Reading a char after a number. The Enter key you pressed is still waiting in the input and gets read as the character. Fix: put a space before %c, like \" %c\", which skips whitespace.\n4. Forgetting that scanf does not print a question. Use printf first.\n\nWith the fix, if you type 4, Enter, then x:\nGot 4 and x\n\nRecap: scanf reads input, needs the matching specifier and & before the variable.",
            code = """
            #include <stdio.h>

            int main(void) {
                int n;
                char c;
                scanf("%d", &n);
                scanf(" %c", &c);
                printf("Got %d and %c\n", n, c);
                return 0;
            }
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সারকথা",
            textBn = "সাধারণ ভুলগুলো:\n\n1. ভ্যারিয়েবলের নামের আগে & ভুলে যাওয়া। প্রোগ্রাম ক্র্যাশ করতে পারে।\n2. double-এর জন্য %d ব্যবহার করা, বা scanf-এ double-এর জন্য %f দেওয়া।\n3. সংখ্যার পরে char পড়া। তুমি যে Enter চেপেছিলে সেটা ইনপুটে বাকি থেকে যায় আর অক্ষর হিসেবে পড়া হয়ে যায়। সমাধান: %c-এর আগে স্পেস দাও, যেমন \" %c\", এতে ফাঁকা অংশ বাদ যায়।\n4. scanf নিজে প্রশ্ন ছাপে না, এটা ভুলে যাওয়া। আগে printf ব্যবহার করো।\n\nসমাধানসহ, তুমি 4, Enter, তারপর x টাইপ করলে:\nGot 4 and x\n\nসারকথা: scanf ইনপুট পড়ে, মানানসই স্পেসিফায়ার লাগে আর ভ্যারিয়েবলের আগে & লাগে।"
        )
    ),
    "Decisions: if, else, switch" to listOf(
        LessonPage(
            title = "What is a decision?",
            text = "Every day you make decisions: \"If it is raining, take an umbrella, otherwise wear sunglasses.\" A program needs the same power, otherwise it would do exactly the same thing every time.\n\nIn C, the if statement checks a condition inside brackets. If the condition is true (any non-zero value), the block in curly braces runs. If it is false (zero), the block is skipped. The optional else block runs when the condition was false.\n\nWith marks = 72:\nPass",
            code = """
            #include <stdio.h>

            int main(void) {
                int marks = 72;
                if (marks >= 40) {
                    printf("Pass\n");
                } else {
                    printf("Fail\n");
                }
                return 0;
            }
            """.trimIndent(),
            titleBn = "সিদ্ধান্ত (decision) কী?",
            textBn = "প্রতিদিন তুমি সিদ্ধান্ত নাও: \"বৃষ্টি হলে ছাতা নাও, নইলে রোদচশমা পরো।\" প্রোগ্রামেরও এই ক্ষমতা দরকার, নইলে সে প্রতিবার একই কাজ করবে।\n\nC-তে if স্টেটমেন্ট বন্ধনীর ভেতরের শর্ত (condition) যাচাই করে। শর্ত সত্য হলে (শূন্য ছাড়া যেকোনো মান) কার্লি ব্রেসের ব্লক চলে। মিথ্যা হলে (শূন্য) ব্লকটা বাদ পড়ে। ঐচ্ছিক else ব্লক চলে শর্ত মিথ্যা হলে।\n\nmarks = 72 হলে:\nPass"
        ),
        LessonPage(
            title = "Many choices: else if",
            text = "When there are more than two outcomes, chain the checks with else if. The computer tests from the top and stops at the first true condition. All the rest are skipped.\n\nLike a school grading table: check for the highest grade first, then the next, and so on. The final else catches everything left.\n\nTrace with marks = 72:\n1. 72 >= 80? No.\n2. 72 >= 60? Yes, so print B and stop.\n\nOutput:\nGrade B\n\nBecause the order matters, putting the check for 40 at the top would wrongly catch all marks above 40.",
            code = """
            #include <stdio.h>
            int main(void) {
                int marks = 72;
                if (marks >= 80) {
                    printf("Grade A\n");
                } else if (marks >= 60) {
                    printf("Grade B\n");
                } else {
                    printf("Grade C\n");
                }
                return 0;
            }
            """.trimIndent(),
            titleBn = "অনেক বিকল্প: else if",
            textBn = "দুটোর বেশি ফলাফল থাকলে else if দিয়ে যাচাইগুলো একটার পর একটা জোড়া দাও। কম্পিউটার উপর থেকে পরীক্ষা করে আর প্রথম সত্য শর্তে থেমে যায়। বাকিগুলো বাদ পড়ে।\n\nস্কুলের গ্রেড টেবিলের মতো: আগে সবচেয়ে বড় গ্রেড দেখো, তারপর পরেরটা, এভাবে। শেষের else বাকি সবকিছু ধরে।\n\nmarks = 72 হলে ধাপে ধাপে:\n1. 72 >= 80? না।\n2. 72 >= 60? হ্যাঁ, তাই B ছাপে আর থেমে যায়।\n\nআউটপুট:\nGrade B\n\nক্রম গুরুত্বপূর্ণ, কারণ 40-এর যাচাই সবার উপরে রাখলে 40-এর বেশি সব নম্বর ভুলভাবে সেখানেই ধরা পড়ত।"
        ),
        LessonPage(
            title = "The switch statement",
            text = "When you compare one variable against many fixed values, switch is cleaner than a long else if chain. It looks at the value and jumps to the matching case.\n\nVery important: each case should end with break. Without break the program \"falls through\" and keeps running the next cases too. The default case runs when nothing matched.\n\nWith day = 3:\nWednesday\n\nRemember: switch works with whole numbers and characters, not with decimals or text.",
            code = """
            #include <stdio.h>

            int main(void) {
                int day = 3;
                switch (day) {
                    case 1: printf("Monday\n"); break;
                    case 2: printf("Tuesday\n"); break;
                    case 3: printf("Wednesday\n"); break;
                    default: printf("Other day\n");
                }
                return 0;
            }
            """.trimIndent(),
            titleBn = "switch স্টেটমেন্ট",
            textBn = "একটা ভ্যারিয়েবলকে অনেকগুলো নির্দিষ্ট মানের সাথে মেলাতে হলে লম্বা else if সারির চেয়ে switch বেশি পরিষ্কার। সে মানটা দেখে মিলে যাওয়া case-এ লাফ দেয়।\n\nখুব জরুরি: প্রতিটা case-এর শেষে break দেওয়া উচিত। break না থাকলে প্রোগ্রাম \"গড়িয়ে পড়ে\" আর পরের case-গুলোও চালিয়ে যায়। কিছুই না মিললে default case চলে।\n\nday = 3 হলে:\nWednesday\n\nমনে রেখো: switch পূর্ণসংখ্যা ও অক্ষরের সাথে চলে, দশমিক সংখ্যা বা লেখার সাথে নয়।"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Watch for these:\n\n1. Using = instead of ==. Writing if (x = 5) assigns 5 to x and is always true.\n2. A semicolon right after the condition: if (x > 3); ends the if immediately, so the block always runs.\n3. Forgetting break in a switch.\n4. Skipping the curly braces, then adding a second line that is not part of the if.\n\nSee mistake 3 in action with n = 1 and no break:\nOne\nTwo\n\nBoth lines print because the program fell through.\n\nRecap: if checks a condition, else if and else add more paths, switch picks among fixed values, and break stops fall-through.",
            code = """
            #include <stdio.h>

            int main(void) {
                int n = 1;
                switch (n) {
                    case 1: printf("One\n");
                    case 2: printf("Two\n"); break;
                }
                return 0;
            }
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সারকথা",
            textBn = "এগুলো খেয়াল রাখো:\n\n1. == এর জায়গায় = ব্যবহার। if (x = 5) লিখলে x-এ 5 বসে যায় আর শর্ত সবসময় সত্য থাকে।\n2. শর্তের ঠিক পরে সেমিকোলন: if (x > 3); দিলে if সাথে সাথে শেষ হয়ে যায়, ফলে ব্লক সবসময় চলে।\n3. switch-এ break ভুলে যাওয়া।\n4. কার্লি ব্রেস বাদ দিয়ে পরে দ্বিতীয় লাইন যোগ করা, যা আসলে if-এর অংশ নয়।\n\nভুল 3 দেখো, n = 1 আর break ছাড়া:\nOne\nTwo\n\nদুটো লাইনই ছাপে, কারণ প্রোগ্রাম গড়িয়ে পড়েছে।\n\nসারকথা: if শর্ত যাচাই করে, else if ও else আরও পথ দেয়, switch নির্দিষ্ট মানের মধ্যে বাছে, আর break গড়িয়ে পড়া থামায়।"
        )
    ),
    "Loops" to listOf(
        LessonPage(
            title = "What is a loop?",
            text = "Imagine you must write \"I will not be late\" on the board 100 times. You would not write 100 separate lines; you would say \"repeat 100 times\". A loop does exactly that: it runs the same block of code again and again.\n\nLoops save you from copy and paste, and they let a program repeat a number of times that is only known while it runs.\n\nC has three loops: for, while and do-while. They all do the same job in slightly different styles. Start with the for loop. Its bracket has three parts: start; keep-going condition; step.\n\nOutput:\n1\n2\n3",
            code = """
            #include <stdio.h>

            int main(void) {
                for (int i = 1; i <= 3; i++) {
                    printf("%d\n", i);
                }
                return 0;
            }
            """.trimIndent(),
            titleBn = "লুপ (loop) কী?",
            textBn = "ভাবো তোমাকে বোর্ডে 100 বার \"I will not be late\" লিখতে হবে। তুমি 100টা আলাদা লাইন লিখবে না; বলবে \"100 বার পুনরাবৃত্তি করো\"। লুপ ঠিক তাই করে: একই কোডের ব্লক বারবার চালায়।\n\nলুপ তোমাকে কপি-পেস্ট থেকে বাঁচায়, আর প্রোগ্রামকে এমন সংখ্যকবার পুনরাবৃত্তি করতে দেয় যা চলার সময়েই জানা যায়।\n\nC-তে তিনটা লুপ আছে: for, while ও do-while। সবাই একই কাজ করে, শুধু ধরন একটু আলাদা। for লুপ দিয়ে শুরু করো। এর বন্ধনীতে তিন অংশ: শুরু; চলতে থাকার শর্ত; ধাপ।\n\nআউটপুট:\n1\n2\n3"
        ),
        LessonPage(
            title = "Tracing a for loop",
            text = "Let us follow the loop for (int i = 1; i <= 3; i++) step by step:\n\n1. Start: i becomes 1 (done only once).\n2. Check: is 1 <= 3? Yes, run the body.\n3. Step: i++ makes i = 2. Check 2 <= 3, yes, run the body.\n4. Step: i = 3. Check yes, run the body.\n5. Step: i = 4. Check 4 <= 3? No. The loop ends.\n\nSo the body ran 3 times. A running total is a very common use: sum starts at 0 and grows each time.\n\nOutput:\nSum = 6",
            code = """
            #include <stdio.h>

            int main(void) {
                int sum = 0;
                for (int i = 1; i <= 3; i++) {
                    sum = sum + i;
                }
                printf("Sum = %d\n", sum);
                return 0;
            }
            """.trimIndent(),
            titleBn = "for লুপ ধাপে ধাপে দেখা",
            textBn = "চলো for (int i = 1; i <= 3; i++) লুপটা ধাপে ধাপে অনুসরণ করি:\n\n1. শুরু: i হয় 1 (এটা মাত্র একবারই হয়)।\n2. যাচাই: 1 <= 3 কি? হ্যাঁ, বডি চলে।\n3. ধাপ: i++ করে i = 2। যাচাই 2 <= 3, হ্যাঁ, বডি চলে।\n4. ধাপ: i = 3। যাচাই হ্যাঁ, বডি চলে।\n5. ধাপ: i = 4। যাচাই 4 <= 3? না। লুপ শেষ।\n\nঅর্থাৎ বডি 3 বার চলল। চলমান যোগফল খুব পরিচিত ব্যবহার: sum শুরুতে 0, প্রতিবার বাড়ে।\n\nআউটপুট:\nSum = 6"
        ),
        LessonPage(
            title = "while, do-while, break and continue",
            text = "A while loop checks the condition first, and repeats as long as it is true. Use it when you do not know in advance how many times to repeat.\n\nA do-while loop runs the body once first, then checks. So it always runs at least one time.\n\nTwo helpers: break leaves the loop immediately, and continue skips the rest of this round and goes to the next one.\n\nTrace: n starts at 3. Print 3, n becomes 2. Print 2, n becomes 1. Print 1, n becomes 0 and the check fails.\n\nOutput:\n3\n2\n1\nGo!",
            code = """
            #include <stdio.h>

            int main(void) {
                int n = 3;
                while (n > 0) {
                    printf("%d\n", n);
                    n--;
                }
                printf("Go!\n");
                return 0;
            }
            """.trimIndent(),
            titleBn = "while, do-while, break ও continue",
            textBn = "while লুপ আগে শর্ত দেখে, আর শর্ত সত্য থাকলে পুনরাবৃত্তি করে। কতবার চলবে আগে থেকে না জানা থাকলে এটা ব্যবহার করো।\n\ndo-while লুপ আগে একবার বডি চালায়, তারপর শর্ত দেখে। তাই সে অন্তত একবার চলেই।\n\nদুটো সাহায্যকারী: break সাথে সাথে লুপ থেকে বের করে দেয়, আর continue এই পাকের বাকি অংশ বাদ দিয়ে পরের পাকে যায়।\n\nধাপে ধাপে: n শুরুতে 3। 3 ছাপে, n হয় 2। 2 ছাপে, n হয় 1। 1 ছাপে, n হয় 0 আর যাচাই ব্যর্থ হয়।\n\nআউটপুট:\n3\n2\n1\nGo!"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Classic loop bugs:\n\n1. Infinite loop: you forget to change the variable, so the condition never becomes false. The program hangs. Press Ctrl+C to stop it.\n2. Off-by-one: using < when you meant <= (or the reverse), so you run one time too few or too many.\n3. A semicolon after the for bracket: for (...); makes an empty loop.\n4. Changing the loop variable inside the body by mistake.\n\nHere i < 3 stops before 3, so only three numbers print.\n\nOutput:\n0 1 2\n\nRecap: for is great when the count is known, while checks first, do-while checks last, and break and continue control the flow.",
            code = """
            #include <stdio.h>

            int main(void) {
                for (int i = 0; i < 3; i++) {
                    printf("%d ", i);
                }
                printf("\n");
                return 0;
            }
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সারকথা",
            textBn = "লুপের পরিচিত বাগ:\n\n1. অসীম লুপ (infinite loop): ভ্যারিয়েবল বদলাতে ভুলে যাও, ফলে শর্ত কখনো মিথ্যা হয় না। প্রোগ্রাম আটকে যায়। থামাতে Ctrl+C চাপো।\n2. এক-ভুল (off-by-one): < আর <= গুলিয়ে ফেলা, ফলে একবার কম বা বেশি চলে।\n3. for-এর বন্ধনীর পরে সেমিকোলন: for (...); দিলে ফাঁকা লুপ হয়ে যায়।\n4. ভুল করে বডির ভেতরে লুপের ভ্যারিয়েবল বদলে ফেলা।\n\nএখানে i < 3 তাই 3-এর আগেই থামে, শুধু তিনটা সংখ্যা ছাপে।\n\nআউটপুট:\n0 1 2\n\nসারকথা: গুনতি জানা থাকলে for দারুণ, while আগে যাচাই করে, do-while পরে যাচাই করে, আর break ও continue গতিপথ নিয়ন্ত্রণ করে।"
        )
    )
)
