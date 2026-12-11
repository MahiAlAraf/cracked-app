package com.cracked.app

internal val PAGES_C_2: Map<String, List<LessonPage>> = mapOf(
    "Arrays" to listOf(
        LessonPage(
            title = "What is an array?",
            text = "Suppose you want to store the marks of 5 students. Making five separate variables (m1, m2, m3, m4, m5) is tiring. An array solves this: it is one name for a row of boxes of the same type, sitting side by side in memory.\n\nThink of a row of lockers in a school corridor. The whole row has one name, and each locker has a number.\n\nYou declare an array with the type, the name, and the size in square brackets:\n\nint marks[5];\n\nThis makes 5 int boxes. You reach a box with its number, called the index, written in square brackets.\n\nOutput:\n80 65",
            code = """
            #include <stdio.h>

            int main(void) {
                int marks[3] = {80, 65, 90};
                printf("%d %d\n", marks[0], marks[1]);
                return 0;
            }
            """.trimIndent(),
            titleBn = "অ্যারে (array) কী?",
            textBn = "ধরো 5 জন ছাত্রের নম্বর রাখতে হবে। পাঁচটা আলাদা ভ্যারিয়েবল (m1, m2, m3, m4, m5) বানানো ক্লান্তিকর। অ্যারে এর সমাধান: একই টাইপের একসারি বাক্সের জন্য একটাই নাম, যারা মেমরিতে পাশাপাশি থাকে।\n\nভাবো স্কুলের করিডোরে একসারি লকার। পুরো সারির একটা নাম, আর প্রতিটা লকারের একটা নম্বর।\n\nঅ্যারে ডিক্লেয়ার করতে টাইপ, নাম আর বর্গ বন্ধনীতে আকার লিখতে হয়:\n\nint marks[5];\n\nএতে 5টা int বাক্স তৈরি হয়। বাক্সে পৌঁছাতে তার নম্বর লাগে, যাকে ইনডেক্স (index) বলে, আর সেটা বর্গ বন্ধনীতে লেখা হয়।\n\nআউটপুট:\n80 65"
        ),
        LessonPage(
            title = "Indexes start at zero",
            text = "Here is the rule that surprises everyone: the first box is number 0, not 1. In an array of 3 items the valid indexes are 0, 1 and 2. The last valid index is always size minus one.\n\nYou can read a box with arr[i], and also change it by assigning: arr[1] = 70;\n\nTrace:\n1. The array starts as {10, 20, 30}.\n2. a[0] is 10, the first item.\n3. a[2] = 99 replaces the last item, 30, with 99.\n4. a[2] now prints 99.\n\nOutput:\n10\n99",
            code = """
            #include <stdio.h>

            int main(void) {
                int a[3] = {10, 20, 30};
                printf("%d\n", a[0]);
                a[2] = 99;
                printf("%d\n", a[2]);
                return 0;
            }
            """.trimIndent(),
            titleBn = "ইনডেক্স শুরু হয় শূন্য থেকে",
            textBn = "এখানে এমন একটা নিয়ম আছে যা সবাইকে অবাক করে: প্রথম বাক্সের নম্বর 0, 1 নয়। 3টা আইটেমের অ্যারেতে বৈধ ইনডেক্স হলো 0, 1 ও 2। শেষ বৈধ ইনডেক্স সবসময় আকার থেকে এক কম।\n\narr[i] দিয়ে বাক্সের মান পড়া যায়, আবার মান দিয়েও বদলানো যায়: arr[1] = 70;\n\nধাপে ধাপে:\n1. অ্যারে শুরুতে {10, 20, 30}।\n2. a[0] হলো 10, প্রথম আইটেম।\n3. a[2] = 99 শেষ আইটেম 30-কে বদলে 99 করে।\n4. a[2] এখন 99 ছাপে।\n\nআউটপুট:\n10\n99"
        ),
        LessonPage(
            title = "Arrays and loops",
            text = "Arrays and loops are best friends. A for loop can visit every index one by one, so you can add, search or print all items with a few lines.\n\nThe loop variable i acts as the index. It starts at 0 and stops before the size.\n\nTrace with {4, 8, 6}:\n1. i = 0: total = 0 + 4 = 4\n2. i = 1: total = 4 + 8 = 12\n3. i = 2: total = 12 + 6 = 18\n4. i = 3: 3 < 3 is false, stop.\n\nOutput:\nTotal = 18",
            code = """
            #include <stdio.h>

            int main(void) {
                int a[3] = {4, 8, 6};
                int total = 0;
                for (int i = 0; i < 3; i++) {
                    total += a[i];
                }
                printf("Total = %d\n", total);
                return 0;
            }
            """.trimIndent(),
            titleBn = "অ্যারে ও লুপ",
            textBn = "অ্যারে আর লুপ প্রাণের বন্ধু। for লুপ একটার পর একটা সব ইনডেক্স ঘুরে আসতে পারে, তাই কয়েক লাইনে সব আইটেম যোগ, খোঁজা বা প্রিন্ট করা যায়।\n\nলুপের ভ্যারিয়েবল i এখানে ইনডেক্সের কাজ করে। সে 0 থেকে শুরু হয় আর আকারের আগেই থামে।\n\n{4, 8, 6} নিয়ে ধাপে ধাপে:\n1. i = 0: total = 0 + 4 = 4\n2. i = 1: total = 4 + 8 = 12\n3. i = 2: total = 12 + 6 = 18\n4. i = 3: 3 < 3 মিথ্যা, থামো।\n\nআউটপুট:\nTotal = 18"
        ),
        LessonPage(
            title = "Two-dimensional arrays",
            text = "A table with rows and columns is a 2D array. Think of a cinema hall: seat number depends on the row and the column. You write two indexes: first the row, then the column.\n\nint t[2][3] means 2 rows and 3 columns. To visit every cell, use one loop inside another (a nested loop): the outer loop picks the row, the inner loop walks along the columns.\n\nOutput:\n1 2 3\n4 5 6",
            code = """
            #include <stdio.h>

            int main(void) {
                int t[2][3] = {{1, 2, 3}, {4, 5, 6}};
                for (int r = 0; r < 2; r++) {
                    for (int c = 0; c < 3; c++) {
                        printf("%d ", t[r][c]);
                    }
                    printf("\n");
                }
                return 0;
            }
            """.trimIndent(),
            titleBn = "দ্বিমাত্রিক অ্যারে",
            textBn = "সারি (row) আর কলাম (column) সহ টেবিলই হলো 2D অ্যারে। ভাবো সিনেমা হল: আসনের নম্বর নির্ভর করে সারি ও কলামের ওপর। তাই দুটো ইনডেক্স লেখা হয়: আগে সারি, তারপর কলাম।\n\nint t[2][3] মানে 2 সারি আর 3 কলাম। প্রতিটা ঘর ঘুরতে একটা লুপের ভেতরে আরেকটা লুপ (নেস্টেড লুপ) লাগে: বাইরের লুপ সারি বাছে, ভেতরের লুপ কলাম ধরে হাঁটে।\n\nআউটপুট:\n1 2 3\n4 5 6"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Watch out:\n\n1. Going out of bounds. If a has 3 items, a[3] is not yours. C does not warn you; it may print garbage or crash. This is the most famous C bug.\n2. Counting from 1 instead of 0.\n3. Forgetting to give the size, or using a size that is not fixed in older C.\n4. Thinking you can copy an array with b = a. You must copy item by item in a loop.\n\nA safe loop uses i < size, never i <= size.\n\nOutput:\n10 20 30\n\nRecap: an array is a row of same-type boxes, the index starts at 0, the last index is size - 1, and loops make it easy to process every item.",
            code = """
            #include <stdio.h>

            int main(void) {
                int a[3] = {10, 20, 30};
                for (int i = 0; i < 3; i++) {
                    printf("%d ", a[i]);
                }
                printf("\n");
                return 0;
            }
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সারকথা",
            textBn = "সাবধান:\n\n1. সীমার বাইরে যাওয়া। a-তে 3টা আইটেম থাকলে a[3] তোমার নয়। C কোনো সতর্কতা দেয় না; আজেবাজে মান আসতে পারে বা ক্র্যাশ করতে পারে। এটা C-এর সবচেয়ে বিখ্যাত বাগ।\n2. 0 এর বদলে 1 থেকে গোনা।\n3. আকার না দেওয়া, বা এমন আকার দেওয়া যা আগে থেকে নির্দিষ্ট নয় (পুরোনো C-তে)।\n4. ভাবা যে b = a দিয়ে অ্যারে কপি হয়। কপি করতে লুপ দিয়ে এক এক আইটেম নিতে হয়।\n\nনিরাপদ লুপে i < size ব্যবহার করো, কখনো i <= size নয়।\n\nআউটপুট:\n10 20 30\n\nসারকথা: অ্যারে একই টাইপের বাক্সের সারি, ইনডেক্স 0 থেকে শুরু, শেষ ইনডেক্স size - 1, আর লুপ দিয়ে প্রতিটা আইটেম সহজে সামলানো যায়।"
        )
    ),
    "Strings" to listOf(
        LessonPage(
            title = "What is a string?",
            text = "C has no special string type. A string is simply an array of characters that ends with a hidden marker, the null character, written '\\0'. The marker tells functions where the text ends, like a full stop at the end of a sentence.\n\nSo \"Hi\" really takes 3 boxes: 'H', 'i' and '\\0'. That is why you must always leave one extra box for the '\\0'.\n\nThink of a train: each coach carries one character, and the last coach carries the \"end of train\" flag.\n\nOutput:\nHello\nH",
            code = """
            #include <stdio.h>

            int main(void) {
                char word[6] = "Hello";
                printf("%s\n", word);
                printf("%c\n", word[0]);
                return 0;
            }
            """.trimIndent(),
            titleBn = "স্ট্রিং (string) কী?",
            textBn = "C-তে আলাদা কোনো স্ট্রিং টাইপ নেই। স্ট্রিং হলো অক্ষরের (char) একটা অ্যারে, যার শেষে একটা লুকানো চিহ্ন থাকে, নাল ক্যারেক্টার (null character), লেখা হয় '\\0'। এই চিহ্ন ফাংশনকে বলে লেখা কোথায় শেষ, বাক্যের শেষে দাঁড়ির মতো।\n\nতাই \"Hi\" আসলে 3টা বাক্স নেয়: 'H', 'i' আর '\\0'। এজন্যই '\\0'-এর জন্য সবসময় একটা বাড়তি বাক্স রাখতে হয়।\n\nভাবো একটা ট্রেন: প্রতিটা বগিতে একটা অক্ষর, আর শেষ বগিতে \"ট্রেন শেষ\" পতাকা।\n\nআউটপুট:\nHello\nH"
        ),
        LessonPage(
            title = "Reading and walking through a string",
            text = "To print a string use %s. To read one word from the keyboard use scanf with %s, and note that there is no & because an array name already stands for its address. scanf stops at the first space, so it reads only one word.\n\nTo read a whole line with spaces, use fgets(name, size, stdin).\n\nBecause the text ends with '\\0', you can walk through it with a loop until you meet that marker.\n\nTrace with \"cat\":\n1. i = 0, 'c' is not '\\0', count becomes 1\n2. i = 1, 'a', count 2\n3. i = 2, 't', count 3\n4. i = 3 is '\\0', stop.\n\nOutput:\nLength = 3",
            code = """
            #include <stdio.h>

            int main(void) {
                char s[] = "cat";
                int i = 0;
                while (s[i] != '\0') {
                    i++;
                }
                printf("Length = %d\n", i);
                return 0;
            }
            """.trimIndent(),
            titleBn = "স্ট্রিং পড়া ও ঘোরা",
            textBn = "স্ট্রিং প্রিন্ট করতে %s ব্যবহার করো। কিবোর্ড থেকে একটা শব্দ পড়তে scanf-এ %s দাও, আর খেয়াল করো এখানে & লাগে না, কারণ অ্যারের নামই তার ঠিকানা বোঝায়। scanf প্রথম স্পেসেই থেমে যায়, তাই শুধু একটা শব্দ পড়ে।\n\nস্পেসসহ পুরো লাইন পড়তে fgets(name, size, stdin) ব্যবহার করো।\n\nযেহেতু লেখা '\\0' দিয়ে শেষ হয়, তাই ওই চিহ্ন না পাওয়া পর্যন্ত লুপ চালিয়ে পুরো লেখায় হাঁটা যায়।\n\n\"cat\" নিয়ে ধাপে ধাপে:\n1. i = 0, 'c' '\\0' নয়, count হয় 1\n2. i = 1, 'a', count 2\n3. i = 2, 't', count 3\n4. i = 3 হলো '\\0', থামো।\n\nআউটপুট:\nLength = 3"
        ),
        LessonPage(
            title = "Useful functions from string.h",
            text = "You do not need to write the loops yourself. The header string.h gives ready-made tools:\n\n- strlen(s) gives the length, not counting '\\0'\n- strcpy(dest, src) copies text into dest\n- strcat(dest, src) glues src at the end of dest\n- strcmp(a, b) compares; it returns 0 when the two are equal\n\nTrace: copy \"Sun\" into a, then add \"day\" at the end. The result is Sunday, which has 6 letters.\n\nOutput:\nSunday 6\nequal",
            code = """
            #include <stdio.h>
            #include <string.h>

            int main(void) {
                char a[20];
                strcpy(a, "Sun");
                strcat(a, "day");
                printf("%s %d\n", a, (int)strlen(a));
                if (strcmp(a, "Sunday") == 0) printf("equal\n");
                return 0;
            }
            """.trimIndent(),
            titleBn = "string.h-এর দরকারি ফাংশন",
            textBn = "লুপগুলো নিজে লিখতে হবে না। string.h হেডার তৈরি করা টুল দেয়:\n\n- strlen(s) দৈর্ঘ্য দেয়, '\\0' গোনে না\n- strcpy(dest, src) লেখা dest-এ কপি করে\n- strcat(dest, src) dest-এর শেষে src জুড়ে দেয়\n- strcmp(a, b) তুলনা করে; দুটো সমান হলে 0 ফেরত দেয়\n\nধাপে ধাপে: a-তে \"Sun\" কপি করো, তারপর শেষে \"day\" জোড়ো। ফল Sunday, যার 6টা অক্ষর।\n\nআউটপুট:\nSunday 6\nequal"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Typical string bugs:\n\n1. Comparing with ==. That compares addresses, not letters. Use strcmp.\n2. Too small an array. \"Hello\" needs 6 boxes, not 5. Copying a long text into a small array overwrites other memory.\n3. Mixing quotes: 'A' is one char, \"A\" is a string of two boxes ('A' and '\\0').\n4. Trying to assign with s = \"text\" after declaring. Use strcpy instead.\n\nOutput with the fix:\nsame\n\nRecap: a string is a char array ending in '\\0', print it with %s, and use strlen, strcpy, strcat and strcmp from string.h.",
            code = """
            #include <stdio.h>
            #include <string.h>

            int main(void) {
                char a[] = "yes";
                char b[] = "yes";
                if (strcmp(a, b) == 0) {
                    printf("same\n");
                }
                return 0;
            }
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সারকথা",
            textBn = "স্ট্রিংয়ের পরিচিত বাগ:\n\n1. == দিয়ে তুলনা করা। এতে ঠিকানা তুলনা হয়, অক্ষর নয়। strcmp ব্যবহার করো।\n2. অ্যারে খুব ছোট রাখা। \"Hello\"-র জন্য 6টা বাক্স লাগে, 5টা নয়। বড় লেখা ছোট অ্যারেতে কপি করলে অন্য মেমরি নষ্ট হয়।\n3. কোট গুলিয়ে ফেলা: 'A' একটা char, \"A\" দুই বাক্সের স্ট্রিং ('A' ও '\\0')।\n4. ডিক্লেয়ারের পরে s = \"text\" দিয়ে মান দেওয়ার চেষ্টা। এর বদলে strcpy ব্যবহার করো।\n\nসমাধানসহ আউটপুট:\nsame\n\nসারকথা: স্ট্রিং হলো '\\0' দিয়ে শেষ হওয়া char অ্যারে, %s দিয়ে প্রিন্ট করো, আর string.h-এর strlen, strcpy, strcat ও strcmp ব্যবহার করো।"
        )
    ),
    "Functions" to listOf(
        LessonPage(
            title = "What is a function?",
            text = "A function is a named mini-program that does one job. Think of a juice machine: you put fruit in, press a button, and juice comes out. You do not need to know what happens inside; you just use it by name.\n\nYou have already used functions: printf and main are functions. Now you will write your own.\n\nWhy bother? Code you write once can be used many times, big programs become small readable pieces, and bugs are easier to find.\n\nA function has a return type, a name, parameters in brackets, and a body. This one takes a number and gives back its double.\n\nOutput:\nResult: 14",
            code = """
            #include <stdio.h>

            int twice(int x) {
                return x * 2;
            }

            int main(void) {
                printf("Result: %d\n", twice(7));
                return 0;
            }
            """.trimIndent(),
            titleBn = "ফাংশন (function) কী?",
            textBn = "ফাংশন হলো নামওয়ালা একটা ছোট প্রোগ্রাম, যা একটা কাজ করে। ভাবো জুস মেশিন: ফল ঢোকাও, বোতাম চাপো, জুস বের হয়। ভেতরে কী হয় জানার দরকার নেই; শুধু নাম ধরে ব্যবহার করো।\n\nতুমি আগেই ফাংশন ব্যবহার করেছ: printf ও main দুটোই ফাংশন। এবার নিজের ফাংশন লিখবে।\n\nকেন লিখব? একবার লেখা কোড বারবার ব্যবহার করা যায়, বড় প্রোগ্রাম ছোট ছোট পাঠযোগ্য অংশে ভাগ হয়, আর বাগ খোঁজা সহজ হয়।\n\nফাংশনের থাকে রিটার্ন টাইপ, নাম, বন্ধনীতে প্যারামিটার ও বডি। নিচেরটা একটা সংখ্যা নিয়ে তার দ্বিগুণ ফেরত দেয়।\n\nআউটপুট:\nResult: 14"
        ),
        LessonPage(
            title = "Parameters and return values",
            text = "Parameters are the inputs listed in the brackets of the definition. The values you pass when calling are called arguments. The return statement sends one answer back to the caller and ends the function.\n\nTrace add(4, 5):\n1. a gets 4 and b gets 5.\n2. The function calculates 4 + 5 = 9.\n3. return 9 sends the value back, and it replaces the call add(4, 5) in main.\n4. total becomes 9.\n\nOutput:\nTotal = 9\n\nA function that returns nothing uses void as its return type, for example a function that only prints.",
            code = """
            #include <stdio.h>

            int add(int a, int b) {
                return a + b;
            }

            int main(void) {
                int total = add(4, 5);
                printf("Total = %d\n", total);
                return 0;
            }
            """.trimIndent(),
            titleBn = "প্যারামিটার ও রিটার্ন মান",
            textBn = "প্যারামিটার (parameter) হলো সংজ্ঞার বন্ধনীতে লেখা ইনপুট। কল করার সময় যে মান পাঠাও, সেগুলোকে বলে আর্গুমেন্ট (argument)। return স্টেটমেন্ট একটা উত্তর কলারের কাছে ফেরত পাঠায় আর ফাংশন শেষ করে।\n\nadd(4, 5) ধাপে ধাপে:\n1. a পায় 4 আর b পায় 5।\n2. ফাংশন 4 + 5 = 9 হিসাব করে।\n3. return 9 মানটা ফেরত পাঠায়, আর main-এ add(4, 5)-এর জায়গায় সেটা বসে।\n4. total হয় 9।\n\nআউটপুট:\nTotal = 9\n\nযে ফাংশন কিছু ফেরত দেয় না তার রিটার্ন টাইপ void, যেমন যে ফাংশন শুধু প্রিন্ট করে।"
        ),
        LessonPage(
            title = "Pass by value and prototypes",
            text = "Important: C passes a copy of each argument. The function works on its own copy, so the original variable does not change. It is like giving a friend a photocopy of your page; they can scribble on it, but your page stays clean.\n\nAlso, C reads from top to bottom. If you call a function before it is defined, the compiler does not know it yet. Fix this with a prototype: a one-line announcement of the function placed near the top, ending with a semicolon.\n\nTrace: bump gets a copy of n (5) and changes the copy to 6. The original n stays 5.\n\nOutput:\n5",
            code = """
            #include <stdio.h>
            void bump(int x);
            int main(void) {
                int n = 5;
                bump(n);
                printf("%d\n", n);
                return 0;
            }
            void bump(int x) {
                x = x + 1;
            }
            """.trimIndent(),
            titleBn = "মান দিয়ে পাঠানো ও প্রোটোটাইপ",
            textBn = "গুরুত্বপূর্ণ: C প্রতিটা আর্গুমেন্টের একটা কপি পাঠায়। ফাংশন নিজের কপি নিয়ে কাজ করে, তাই আসল ভ্যারিয়েবল বদলায় না। ব্যাপারটা যেন বন্ধুকে তোমার পাতার ফটোকপি দেওয়া; সে তাতে আঁকিবুঁকি করতে পারে, কিন্তু তোমার পাতা পরিষ্কার থাকে।\n\nআরও, C উপর থেকে নিচে পড়ে। সংজ্ঞার আগে ফাংশন কল করলে কম্পাইলার তাকে চেনে না। সমাধান হলো প্রোটোটাইপ (prototype): ফাংশনের এক লাইনের ঘোষণা, উপরের দিকে বসানো, শেষে সেমিকোলনসহ।\n\nধাপে ধাপে: bump n-এর কপি (5) পায় আর কপিটা 6 করে। আসল n থেকে যায় 5।\n\nআউটপুট:\n5"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Common function mistakes:\n\n1. Forgetting return in a function that must return a value.\n2. Calling with the wrong number or order of arguments.\n3. Expecting a function to change your variable. It only gets a copy (pointers, coming soon, fix this).\n4. Using a function before declaring it, with no prototype.\n5. Using a variable of another function. Variables declared inside a function are visible only inside it.\n\nOrder of arguments matters. Here sub(10, 3) is 7, but sub(3, 10) would be -7.\n\nOutput:\n7\n\nRecap: a function has a type, name, parameters and body; return sends back a result; arguments are copied; prototypes announce functions early.",
            code = """
            #include <stdio.h>

            int sub(int a, int b) {
                return a - b;
            }

            int main(void) {
                printf("%d\n", sub(10, 3));
                return 0;
            }
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সারকথা",
            textBn = "ফাংশনের সাধারণ ভুল:\n\n1. যে ফাংশনের মান ফেরত দেওয়ার কথা, সেখানে return ভুলে যাওয়া।\n2. ভুল সংখ্যক বা ভুল ক্রমে আর্গুমেন্ট দিয়ে কল করা।\n3. ভাবা যে ফাংশন তোমার ভ্যারিয়েবল বদলাবে। সে শুধু কপি পায় (পয়েন্টার, শিগগিরই আসছে, এটা ঠিক করে)।\n4. প্রোটোটাইপ ছাড়া ডিক্লেয়ারের আগেই ফাংশন ব্যবহার করা।\n5. অন্য ফাংশনের ভ্যারিয়েবল ব্যবহার করা। ফাংশনের ভেতরে ডিক্লেয়ার করা ভ্যারিয়েবল শুধু ভেতরেই দেখা যায়।\n\nআর্গুমেন্টের ক্রম গুরুত্বপূর্ণ। এখানে sub(10, 3) হলো 7, কিন্তু sub(3, 10) হতো -7।\n\nআউটপুট:\n7\n\nসারকথা: ফাংশনের টাইপ, নাম, প্যারামিটার ও বডি থাকে; return ফল ফেরত পাঠায়; আর্গুমেন্ট কপি হয়; প্রোটোটাইপ আগেভাগে ফাংশন ঘোষণা করে।"
        )
    ),
    "Recursion" to listOf(
        LessonPage(
            title = "What is recursion?",
            text = "Recursion means a function that calls itself. It sounds strange, but you meet it in real life: stand between two mirrors and you see a mirror inside a mirror inside a mirror. Or think of Russian nesting dolls: open one doll and inside is a smaller copy of the same doll, until you reach the tiniest one that does not open.\n\nA recursive function solves a big problem by handing a smaller copy of the same problem to itself, and stops at a case so small that the answer is obvious.\n\nThis countdown prints a number, then asks itself to handle the smaller number.\n\nOutput:\n3\n2\n1\nLiftoff",
            code = """
            #include <stdio.h>

            void count(int n) {
                if (n == 0) { printf("Liftoff\n"); return; }
                printf("%d\n", n);
                count(n - 1);
            }

            int main(void) {
                count(3);
                return 0;
            }
            """.trimIndent(),
            titleBn = "রিকার্শন (recursion) কী?",
            textBn = "রিকার্শন মানে এমন ফাংশন, যে নিজেকেই কল করে। শুনতে অদ্ভুত, কিন্তু বাস্তবে দেখা যায়: দুটো আয়নার মাঝে দাঁড়ালে আয়নার ভেতরে আয়না, তার ভেতরে আরও আয়না দেখা যায়। অথবা রাশিয়ান পুতুল: একটা পুতুল খুললে ভেতরে একই রকম ছোট একটা পুতুল, যতক্ষণ না সবচেয়ে ছোটটায় পৌঁছাও, যেটা আর খোলে না।\n\nরিকার্সিভ ফাংশন বড় সমস্যা সমাধান করে একই সমস্যার ছোট একটা সংস্করণ নিজের হাতে দিয়ে, আর এমন ছোট অবস্থায় থামে যার উত্তর সবাই জানে।\n\nনিচের কাউন্টডাউন একটা সংখ্যা ছাপে, তারপর ছোট সংখ্যাটা সামলাতে নিজেকেই বলে।\n\nআউটপুট:\n3\n2\n1\nLiftoff"
        ),
        LessonPage(
            title = "The base case and the recursive case",
            text = "Every recursive function needs two parts:\n\n1. Base case: the simplest situation where the function stops and does not call itself. Without it the calls never end.\n2. Recursive case: the function calls itself with a smaller input, moving closer to the base case.\n\nIn count, n == 0 is the base case, and count(n - 1) is the recursive case. Each call brings n one step nearer to 0.\n\nThink of climbing down a ladder: the base case is the ground, and every call is one step down.\n\nRule of thumb: always ask \"what is the smallest input, and does every call get closer to it?\"",
            code = """
            #include <stdio.h>
            void down(int n) {
                if (n == 0) return;
                printf("%d ", n);
                down(n - 1);
            }
            int main(void) {
                down(4);
                printf("\n");
                return 0;
            }
            """.trimIndent(),
            titleBn = "বেস কেস ও রিকার্সিভ কেস",
            textBn = "প্রতিটা রিকার্সিভ ফাংশনের দুটো অংশ লাগে:\n\n1. বেস কেস (base case): সবচেয়ে সহজ অবস্থা, যেখানে ফাংশন থামে আর নিজেকে কল করে না। এটা না থাকলে কল কখনো শেষ হয় না।\n2. রিকার্সিভ কেস: ফাংশন ছোট ইনপুট দিয়ে নিজেকে কল করে, এতে বেস কেসের কাছাকাছি যায়।\n\ncount-এ n == 0 হলো বেস কেস, আর count(n - 1) হলো রিকার্সিভ কেস। প্রতিটা কল n-কে 0-এর এক ধাপ কাছে আনে।\n\nভাবো মই বেয়ে নামা: বেস কেস হলো মাটি, আর প্রতিটা কল এক ধাপ নিচে নামা।\n\nনিয়ম: সবসময় জিজ্ঞেস করো \"সবচেয়ে ছোট ইনপুট কোনটা, আর প্রতিটা কল কি তার কাছে যাচ্ছে?\""
        ),
        LessonPage(
            title = "Tracing a factorial",
            text = "Factorial of n (written n!) is n times every smaller number down to 1. So 4! = 4 * 3 * 2 * 1 = 24. Notice that 4! = 4 * 3!, which is the same problem, smaller. Perfect for recursion.\n\nTrace fact(3):\n1. fact(3) waits for 3 * fact(2)\n2. fact(2) waits for 2 * fact(1)\n3. fact(1) is the base case and returns 1\n4. fact(2) gets 1 and returns 2 * 1 = 2\n5. fact(3) gets 2 and returns 3 * 2 = 6\n\nThe waiting calls are stacked up like plates, and they finish in reverse order.\n\nOutput:\n6",
            code = """
            #include <stdio.h>

            int fact(int n) {
                if (n <= 1) return 1;
                return n * fact(n - 1);
            }

            int main(void) {
                printf("%d\n", fact(3));
                return 0;
            }
            """.trimIndent(),
            titleBn = "ফ্যাক্টরিয়াল ধাপে ধাপে",
            textBn = "n-এর ফ্যাক্টরিয়াল (লেখা হয় n!) হলো n গুণ তার চেয়ে ছোট প্রতিটা সংখ্যা, 1 পর্যন্ত। তাই 4! = 4 * 3 * 2 * 1 = 24। খেয়াল করো 4! = 4 * 3!, মানে একই সমস্যা, কিন্তু ছোট। রিকার্শনের জন্য একদম মানানসই।\n\nfact(3) ধাপে ধাপে:\n1. fact(3) অপেক্ষা করে 3 * fact(2)-এর জন্য\n2. fact(2) অপেক্ষা করে 2 * fact(1)-এর জন্য\n3. fact(1) বেস কেস, ফেরত দেয় 1\n4. fact(2) পায় 1, ফেরত দেয় 2 * 1 = 2\n5. fact(3) পায় 2, ফেরত দেয় 3 * 2 = 6\n\nঅপেক্ষারত কলগুলো প্লেটের মতো স্তূপ হয়ে থাকে, আর উল্টো ক্রমে শেষ হয়।\n\nআউটপুট:\n6"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Watch out:\n\n1. No base case, or a base case that is never reached. The calls pile up until memory runs out and the program crashes with a stack overflow.\n2. Calling with the same or a bigger value (like f(n + 1) when you count down), so you never get closer.\n3. Forgetting to return the result of the recursive call.\n4. Using recursion where a simple loop is easier and faster.\n\nA good use is adding 1 to n: sum(3) = 3 + sum(2) = 3 + 2 + sum(1) = 3 + 2 + 1.\n\nOutput:\n6\n\nRecap: a recursive function calls itself on a smaller problem and must have a base case that stops it.",
            code = """
            #include <stdio.h>

            int sum(int n) {
                if (n == 0) return 0;
                return n + sum(n - 1);
            }

            int main(void) {
                printf("%d\n", sum(3));
                return 0;
            }
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সারকথা",
            textBn = "সাবধান:\n\n1. বেস কেস না থাকা, বা বেস কেসে কখনো না পৌঁছানো। কল জমতে জমতে মেমরি শেষ হয় আর প্রোগ্রাম স্ট্যাক ওভারফ্লো (stack overflow) করে ক্র্যাশ করে।\n2. একই বা বড় মান দিয়ে কল করা (যেমন নিচে গুনছ অথচ f(n + 1) দিচ্ছ), ফলে কখনো কাছে যাওয়া হয় না।\n3. রিকার্সিভ কলের ফল return করতে ভুলে যাওয়া।\n4. যেখানে সাধারণ লুপ সহজ ও দ্রুত, সেখানেও রিকার্শন ব্যবহার করা।\n\nভালো উদাহরণ 1 থেকে n পর্যন্ত যোগ: sum(3) = 3 + sum(2) = 3 + 2 + sum(1) = 3 + 2 + 1।\n\nআউটপুট:\n6\n\nসারকথা: রিকার্সিভ ফাংশন ছোট সমস্যায় নিজেকে কল করে, আর তাকে থামানোর জন্য একটা বেস কেস থাকতেই হবে।"
        )
    ),
    "Pointers" to listOf(
        LessonPage(
            title = "What is a pointer?",
            text = "Every variable lives somewhere in memory, and every place in memory has an address, just like every house on a street has a house number. A pointer is a variable that stores such an address instead of an ordinary value.\n\nAnalogy: your friend's home address written on a slip of paper. The slip is not the house, but it tells you exactly where the house is. If you follow the slip you can walk in and change things inside.\n\nTwo operators matter:\n- &x means \"the address of x\"\n- *p means \"the value at the address stored in p\"\n\nHere p holds the address of age, and *p follows that address to read the value.\n\nOutput:\n20",
            code = """
            #include <stdio.h>

            int main(void) {
                int age = 20;
                int *p = &age;
                printf("%d\n", *p);
                return 0;
            }
            """.trimIndent(),
            titleBn = "পয়েন্টার (pointer) কী?",
            textBn = "প্রতিটা ভ্যারিয়েবল মেমরির কোনো এক জায়গায় থাকে, আর মেমরির প্রতিটা জায়গার একটা ঠিকানা (address) আছে, যেমন রাস্তার প্রতিটা বাড়ির নম্বর থাকে। পয়েন্টার হলো এমন ভ্যারিয়েবল, যা সাধারণ মানের বদলে এমন একটা ঠিকানা রাখে।\n\nউপমা: কাগজের টুকরোয় লেখা বন্ধুর বাড়ির ঠিকানা। টুকরোটা বাড়ি নয়, কিন্তু বাড়িটা ঠিক কোথায় তা বলে দেয়। টুকরো ধরে গেলে ভেতরে ঢুকে জিনিস বদলানো যায়।\n\nদুটো অপারেটর জরুরি:\n- &x মানে \"x-এর ঠিকানা\"\n- *p মানে \"p-তে রাখা ঠিকানায় যে মান আছে\"\n\nএখানে p-তে age-এর ঠিকানা আছে, আর *p সেই ঠিকানা ধরে মানটা পড়ে।\n\nআউটপুট:\n20"
        ),
        LessonPage(
            title = "Changing a variable through a pointer",
            text = "The real power of a pointer: you can change the original variable from somewhere else, by following its address.\n\nDeclaring a pointer: int *p; reads \"p is a pointer to an int\".\n\nTrace:\n1. n is 5.\n2. p = &n stores the address of n in p.\n3. *p = 9 follows the address and writes 9 into n's box.\n4. Printing n now shows 9, even though we never wrote n = 9.\n\nOutput:\nn = 9\n\nCompare this with the function lesson, where a function received only a copy. If you pass an address, the function can reach the original.",
            code = """
            #include <stdio.h>

            int main(void) {
                int n = 5;
                int *p = &n;
                *p = 9;
                printf("n = %d\n", n);
                return 0;
            }
            """.trimIndent(),
            titleBn = "পয়েন্টার দিয়ে ভ্যারিয়েবল বদলানো",
            textBn = "পয়েন্টারের আসল শক্তি: ঠিকানা ধরে অন্য কোথাও থেকে আসল ভ্যারিয়েবল বদলানো যায়।\n\nপয়েন্টার ডিক্লেয়ার: int *p; পড়ো \"p হলো int-এর পয়েন্টার\"।\n\nধাপে ধাপে:\n1. n হলো 5।\n2. p = &n করলে p-তে n-এর ঠিকানা থাকে।\n3. *p = 9 ঠিকানা ধরে n-এর বাক্সে 9 লিখে দেয়।\n4. এখন n প্রিন্ট করলে 9 দেখায়, যদিও আমরা n = 9 লিখিনি।\n\nআউটপুট:\nn = 9\n\nফাংশনের পাঠের সাথে মেলাও, যেখানে ফাংশন শুধু কপি পেত। ঠিকানা পাঠালে ফাংশন আসলটায় পৌঁছাতে পারে।"
        ),
        LessonPage(
            title = "Pointers and functions: the swap",
            text = "Now we can fix the problem from the functions lesson. To let a function change your variables, pass their addresses with &, and receive them as pointers.\n\nClassic example: swapping two numbers. Use a temporary box, like swapping two glasses of juice using an empty glass.\n\nTrace swap(&a, &b) with a = 1, b = 2:\n1. t = *x takes 1 (the value of a)\n2. *x = *y writes 2 into a\n3. *y = t writes 1 into b\n\nOutput:\na = 2, b = 1",
            code = """
            #include <stdio.h>
            void swap(int *x, int *y) {
                int t = *x;
                *x = *y;
                *y = t;
            }
            int main(void) {
                int a = 1, b = 2;
                swap(&a, &b);
                printf("a = %d, b = %d\n", a, b);
                return 0;
            }
            """.trimIndent(),
            titleBn = "পয়েন্টার ও ফাংশন: swap",
            textBn = "এবার ফাংশনের পাঠের সমস্যাটা মেটানো যাবে। ফাংশনকে তোমার ভ্যারিয়েবল বদলাতে দিতে হলে & দিয়ে ঠিকানা পাঠাও, আর পয়েন্টার হিসেবে গ্রহণ করো।\n\nক্লাসিক উদাহরণ: দুটো সংখ্যার অদলবদল (swap)। একটা অস্থায়ী বাক্স ব্যবহার করো, যেমন খালি গ্লাস দিয়ে দুই গ্লাস জুসের অদলবদল।\n\na = 1, b = 2 নিয়ে swap(&a, &b) ধাপে ধাপে:\n1. t = *x নেয় 1 (a-এর মান)\n2. *x = *y a-তে 2 লেখে\n3. *y = t b-তে 1 লেখে\n\nআউটপুট:\na = 2, b = 1"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Pointer traps:\n\n1. Using a pointer that points nowhere. int *p; with no address holds garbage, and *p = 5 may crash. Set it to a real address, or to NULL (meaning \"points to nothing\") and check before using it.\n2. Mixing up p and *p. p is the address, *p is the value there.\n3. Forgetting & when passing to a function that wants a pointer.\n4. The star in the declaration (int *p) is not the same job as the star in use (*p).\n\nSafe pattern with NULL check:\n\nOutput:\nNo target",
            code = """
            #include <stdio.h>

            int main(void) {
                int *p = NULL;
                if (p == NULL) {
                    printf("No target\n");
                }
                return 0;
            }
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সারকথা",
            textBn = "পয়েন্টারের ফাঁদ:\n\n1. কোথাও না ইঙ্গিত করা পয়েন্টার ব্যবহার। ঠিকানা না দিয়ে int *p; রাখলে আজেবাজে মান থাকে, আর *p = 5 ক্র্যাশ করাতে পারে। আসল ঠিকানা দাও, বা NULL (\"কোথাও নয়\") দাও আর ব্যবহারের আগে যাচাই করো।\n2. p আর *p গুলিয়ে ফেলা। p হলো ঠিকানা, *p হলো সেখানকার মান।\n3. যে ফাংশন পয়েন্টার চায় তাকে পাঠানোর সময় & ভুলে যাওয়া।\n4. ডিক্লেয়ারের তারা (int *p) আর ব্যবহারের তারা (*p) এক কাজ নয়।\n\nNULL যাচাইসহ নিরাপদ ধরন:\n\nআউটপুট:\nNo target\n\nসারকথা: পয়েন্টার ঠিকানা রাখে, & ঠিকানা দেয়, * ঠিকানা ধরে মানে পৌঁছায়।"
        )
    ),
    "Pointers & Arrays" to listOf(
        LessonPage(
            title = "An array name is an address",
            text = "Here is a beautiful link between two ideas. When you use an array's name in an expression, C treats it as the address of the first element. So an array and a pointer are close cousins.\n\nThink of a street where houses are numbered one after another. If you know the address of the first house, you can find every other house by walking forward.\n\nThat means a pointer can be set to an array without using &:\n\nint *p = arr;\n\nand then *p is the first element, arr[0].\n\nOutput:\n10 10",
            code = """
            #include <stdio.h>

            int main(void) {
                int arr[3] = {10, 20, 30};
                int *p = arr;
                printf("%d %d\n", *p, arr[0]);
                return 0;
            }
            """.trimIndent(),
            titleBn = "অ্যারের নাম একটা ঠিকানা",
            textBn = "দুটো ধারণার মধ্যে এখানে সুন্দর একটা সংযোগ আছে। এক্সপ্রেশনে অ্যারের নাম ব্যবহার করলে C সেটাকে প্রথম উপাদানের ঠিকানা হিসেবে ধরে। তাই অ্যারে আর পয়েন্টার ঘনিষ্ঠ আত্মীয়।\n\nভাবো একটা রাস্তা, যেখানে বাড়িগুলো পরপর নম্বর করা। প্রথম বাড়ির ঠিকানা জানলে সামনে হেঁটে বাকি সব বাড়ি খুঁজে পাওয়া যায়।\n\nঅর্থাৎ & ছাড়াই পয়েন্টারকে অ্যারেতে বসানো যায়:\n\nint *p = arr;\n\nতখন *p হলো প্রথম উপাদান, arr[0]।\n\nআউটপুট:\n10 10"
        ),
        LessonPage(
            title = "Pointer arithmetic",
            text = "You can add to a pointer. p + 1 does not move one byte; it moves to the next element of the same type. So if p points to arr[0], then p + 1 points to arr[1], p + 2 to arr[2], and so on.\n\nThis gives a deep fact: arr[i] is exactly the same as *(arr + i). The square brackets are just a friendly way of writing \"move i steps, then read\".\n\nTrace with arr = {10, 20, 30}:\n1. *(p + 0) is 10\n2. *(p + 1) is 20\n3. *(p + 2) is 30\n\nOutput:\n10 20 30",
            code = """
            #include <stdio.h>

            int main(void) {
                int arr[3] = {10, 20, 30};
                int *p = arr;
                for (int i = 0; i < 3; i++) {
                    printf("%d ", *(p + i));
                }
                printf("\n");
                return 0;
            }
            """.trimIndent(),
            titleBn = "পয়েন্টার অ্যারিথমেটিক",
            textBn = "পয়েন্টারের সাথে যোগ করা যায়। p + 1 এক বাইট সরে না; একই টাইপের পরের উপাদানে সরে। তাই p যদি arr[0]-কে ধরে থাকে, p + 1 ধরে arr[1], p + 2 ধরে arr[2], এভাবে।\n\nএ থেকে একটা গভীর তথ্য মেলে: arr[i] আর *(arr + i) ঠিক একই জিনিস। বর্গ বন্ধনী আসলে \"i ধাপ সরো, তারপর পড়ো\" লেখার একটা সহজ উপায়।\n\narr = {10, 20, 30} নিয়ে ধাপে ধাপে:\n1. *(p + 0) হলো 10\n2. *(p + 1) হলো 20\n3. *(p + 2) হলো 30\n\nআউটপুট:\n10 20 30"
        ),
        LessonPage(
            title = "Passing arrays to functions",
            text = "When you pass an array to a function, C does not copy all the items. It passes the address of the first one. So the function gets a pointer, and any change it makes affects the original array.\n\nBecause the function cannot tell how long the array is, you must pass the size as another parameter.\n\nIn this example, the function doubles every item in place.\n\nTrace with {1, 2, 3}: a[0] becomes 2, a[1] becomes 4, a[2] becomes 6. Since main's array was changed through the address, main prints the new values.\n\nOutput:\n2 4 6",
            code = """
            #include <stdio.h>
            void doubleAll(int *a, int n) {
                for (int i = 0; i < n; i++) {
                    a[i] = a[i] * 2;
                }
            }
            int main(void) {
                int x[3] = {1, 2, 3};
                doubleAll(x, 3);
                printf("%d %d %d\n", x[0], x[1], x[2]);
                return 0;
            }
            """.trimIndent(),
            titleBn = "ফাংশনে অ্যারে পাঠানো",
            textBn = "ফাংশনে অ্যারে পাঠালে C সব আইটেম কপি করে না। সে প্রথম আইটেমের ঠিকানা পাঠায়। তাই ফাংশন একটা পয়েন্টার পায়, আর সে যা বদলায় তা আসল অ্যারেকেই বদলায়।\n\nফাংশন অ্যারের দৈর্ঘ্য জানতে পারে না, তাই আকারটা আলাদা প্যারামিটার হিসেবে পাঠাতে হয়।\n\nএই উদাহরণে ফাংশন প্রতিটা আইটেমকে জায়গায় বসেই দ্বিগুণ করে।\n\n{1, 2, 3} নিয়ে ধাপে ধাপে: a[0] হয় 2, a[1] হয় 4, a[2] হয় 6। যেহেতু ঠিকানা ধরে main-এর অ্যারে বদলেছে, main নতুন মান ছাপে।\n\nআউটপুট:\n2 4 6"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Mistakes to avoid:\n\n1. Walking past the end of the array with p + i when i is too big. Nothing stops you, so be careful.\n2. Using sizeof(a) inside the function to find the length. There a is only a pointer, so sizeof gives the size of a pointer, not the array. Pass the length instead.\n3. Thinking an array name can be changed like a pointer. arr = arr + 1 is not allowed, but p = p + 1 is fine.\n4. Confusing p + 1 (address of the next item) with *p + 1 (the value plus one).\n\nOutput:\n20 11\n\nRecap: the array name is the address of the first element, arr[i] equals *(arr + i), and arrays are passed to functions by address.",
            code = """
            #include <stdio.h>

            int main(void) {
                int arr[2] = {10, 20};
                int *p = arr;
                printf("%d %d\n", *(p + 1), *p + 1);
                return 0;
            }
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সারকথা",
            textBn = "যেসব ভুল এড়াবে:\n\n1. i বেশি বড় হলে p + i দিয়ে অ্যারের শেষ ছাড়িয়ে যাওয়া। কিছুই আটকায় না, তাই সাবধান।\n2. ফাংশনের ভেতরে দৈর্ঘ্য পেতে sizeof(a) ব্যবহার। সেখানে a শুধু পয়েন্টার, তাই sizeof পয়েন্টারের আকার দেয়, অ্যারের নয়। দৈর্ঘ্য আলাদা পাঠাও।\n3. ভাবা যে অ্যারের নাম পয়েন্টারের মতো বদলানো যায়। arr = arr + 1 অনুমোদিত নয়, কিন্তু p = p + 1 ঠিক আছে।\n4. p + 1 (পরের আইটেমের ঠিকানা) আর *p + 1 (মান আর এক যোগ) গুলিয়ে ফেলা।\n\nআউটপুট:\n20 11\n\nসারকথা: অ্যারের নাম প্রথম উপাদানের ঠিকানা, arr[i] আর *(arr + i) সমান, আর অ্যারে ফাংশনে ঠিকানা হিসেবে যায়।"
        )
    )
)
