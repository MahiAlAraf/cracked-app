package com.cracked.app

internal val PAGES_CPP_1: Map<String, List<LessonPage>> = mapOf(
    "Hello C++ & cout" to listOf(
        LessonPage(
            title = "What is a C++ program?",
            text = "Think of a program as a recipe. The computer is a very obedient cook that follows each line, in order, without ever guessing what you meant.\n\nEvery C++ recipe has one starting point called main. When you run the program, the computer jumps to int main() and starts reading the lines between the curly braces { }.\n\nThe first line, #include <iostream>, is like borrowing a toolbox. It gives you the tools for input and output, including the one that prints text on the screen.\n\nEach instruction ends with a semicolon. The program below prints one line and finishes.",
            code = """
            #include <iostream>

            int main() {
                std::cout << "Hi!" << std::endl;
                return 0;
            }
            // Output: Hi!
            """.trimIndent(),
            titleBn = "C++ প্রোগ্রাম কী?",
            textBn = "প্রোগ্রামকে একটা রান্নার রেসিপি ভাবো। কম্পিউটার হলো খুব বাধ্য একজন বাবুর্চি, যে প্রতিটি লাইন ক্রমানুসারে মেনে চলে, তুমি কী বোঝাতে চেয়েছ তা আন্দাজ করে না।\n\nপ্রতিটি C++ রেসিপির একটাই শুরুর জায়গা থাকে, নাম main। প্রোগ্রাম চালালে কম্পিউটার int main() থেকে শুরু করে কোঁকড়া বন্ধনী { } এর ভেতরের লাইনগুলো পড়ে।\n\nপ্রথম লাইন #include <iostream> যেন একটা টুলবক্স ধার করা। এতে ইনপুট-আউটপুটের টুল পাওয়া যায়, যার একটা দিয়ে পর্দায় লেখা ছাপা হয়।\n\nপ্রতিটি নির্দেশ সেমিকোলন (;) দিয়ে শেষ হয়। নিচের প্রোগ্রামটি একটা লাইন ছাপিয়ে শেষ হয়ে যায়।"
        ),
        LessonPage(
            title = "Printing with cout",
            text = "cout (say see-out) is the stream that leads to your screen. Picture a pipe: whatever you push into one end appears on the screen at the other end.\n\nThe arrows << do the pushing. Read them as 'send this into cout'. Text goes inside double quotes and is called a string.\n\ncout lives in a place called the namespace std. You can write std::cout every time, or put using namespace std; at the top once and then write just cout. Beginners usually choose the second way because it is shorter.",
            code = """
            #include <iostream>
            using namespace std;

            int main() {
                cout << "Hello, C++!" << endl;
                cout << "I am learning." << endl;
            }
            // Hello, C++!
            // I am learning.
            """.trimIndent(),
            titleBn = "cout দিয়ে ছাপানো",
            textBn = "cout (উচ্চারণ: সি-আউট) হলো এমন একটা স্ট্রিম, যা তোমার পর্দায় গিয়ে শেষ হয়। একটা পাইপ কল্পনা করো: এক মুখে যা ঢোকাবে, অন্য মুখে পর্দায় তা দেখা যাবে।\n\nতীর চিহ্ন << ঠিক এই ঠেলে দেওয়ার কাজটা করে। এটাকে পড়ো এভাবে: এটা cout-এ পাঠাও। লেখা থাকে ডাবল কোটেশনের ভেতরে, একে স্ট্রিং (string) বলে।\n\ncout থাকে std নামের নেমস্পেসে (namespace)। প্রতিবার std::cout লিখতে পারো, অথবা ওপরে একবার using namespace std; লিখে শুধু cout লিখতে পারো। ছোট বলে শুরুতে দ্বিতীয় উপায়টাই বেশি চলে।"
        ),
        LessonPage(
            title = "Chaining and new lines",
            text = "You can chain many << in one statement. Text, numbers and even calculations can sit side by side, and cout prints them in the order you wrote them.\n\nCalculations happen first, then the result is printed. So 4 + 5 becomes 9 before it reaches the screen.\n\nTo end a line you have two choices: endl or the escape code \\n. Both move to the next line. cout does not add a new line by itself, so without them everything sticks together on one line.\n\nLet us trace the code below: it prints Age: 20, moves down, prints Sum: 9, moves down.",
            code = """
            cout << "Age: " << 20 << "\n";
            cout << "Sum: " << 4 + 5 << endl;
            cout << "A" << "B" << "C";
            // Age: 20
            // Sum: 9
            // ABC
            """.trimIndent(),
            titleBn = "পরপর জোড়া লাগানো ও নতুন লাইন",
            textBn = "একটা স্টেটমেন্টে অনেকগুলো << জুড়ে দিতে পারো। লেখা, সংখ্যা, এমনকি হিসাবও পাশাপাশি বসতে পারে, আর cout তোমার লেখা ক্রমেই সেগুলো ছাপে।\n\nহিসাব আগে হয়, তারপর ফলাফল ছাপা হয়। তাই 4 + 5 পর্দায় পৌঁছানোর আগেই 9 হয়ে যায়।\n\nলাইন শেষ করতে দুটো উপায় আছে: endl অথবা এস্কেপ কোড \\n। দুটোই পরের লাইনে নিয়ে যায়। cout নিজে থেকে নতুন লাইন দেয় না, তাই এগুলো না দিলে সবকিছু এক লাইনে লেগে যায়।\n\nনিচের কোডটা ধাপে ধাপে দেখো: প্রথমে Age: 20 ছাপে, নিচে নামে, তারপর Sum: 9 ছাপে, আবার নিচে নামে।"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Beginners trip over the same few things:\n\n1. Forgetting the semicolon at the end of a statement.\n2. Using single quotes for text. 'A' is one character, while \"A\" is a string.\n3. Writing >> instead of <<. The cout arrows point toward cout.\n4. Forgetting #include <iostream>, which makes cout unknown.\n\nA comment starts with // and the computer ignores it, so use comments to leave notes for yourself.\n\nRecap: main is the start, #include brings tools, cout << prints, endl or \\n ends a line, and every statement ends with ;.",
            code = """
            // Correct version, every part in place
            #include <iostream>
            using namespace std;

            int main() {
                cout << "Line 1\n";
                cout << "Line 2" << endl;
            }
            // Line 1
            // Line 2
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সংক্ষিপ্ত রিক্যাপ",
            textBn = "নতুনরা সাধারণত একই কয়েকটা ভুল করে:\n\n১. স্টেটমেন্টের শেষে সেমিকোলন ভুলে যাওয়া।\n২. লেখার জন্য একক কোটেশন ব্যবহার করা। 'A' একটা অক্ষর (character), আর \"A\" একটা স্ট্রিং।\n৩. << এর জায়গায় >> লেখা। cout-এর তীরগুলো cout-এর দিকে মুখ করে থাকে।\n৪. #include <iostream> ভুলে যাওয়া, তখন cout অচেনা হয়ে যায়।\n\nমন্তব্য (comment) শুরু হয় // দিয়ে, কম্পিউটার তা উপেক্ষা করে, তাই নিজের জন্য নোট রাখতে কমেন্ট ব্যবহার করো।\n\nরিক্যাপ: main হলো শুরু, #include টুল আনে, cout << ছাপে, endl বা \\n লাইন শেষ করে, আর প্রতিটি স্টেটমেন্ট শেষ হয় ; দিয়ে।"
        )
    ),
    "Variables, Types & auto" to listOf(
        LessonPage(
            title = "What is a variable?",
            text = "A variable is a labelled box that remembers something. The label is the name, and the thing inside is the value. Programs need this because they must keep a score, a price or a name somewhere.\n\nC++ is strict about one thing: every box has a type. A box made for whole numbers cannot hold text. You choose the type when you create the box.\n\nThe pattern is: type, name, equals, value, semicolon. After that, the name stands for the value. The equals sign here means 'put the right side into the left box', not 'are they equal'.",
            code = """
            int age = 20;
            cout << age << "\n";
            age = 21;
            cout << age << "\n";
            // 20
            // 21
            """.trimIndent(),
            titleBn = "ভ্যারিয়েবল (variable) কী?",
            textBn = "ভ্যারিয়েবল হলো লেবেল লাগানো একটা বাক্স, যা কিছু মনে রাখে। লেবেলটা নাম, আর ভেতরের জিনিসটা মান (value)। প্রোগ্রামকে স্কোর, দাম বা নাম কোথাও রাখতে হয়, তাই এটা দরকার।\n\nC++ একটা বিষয়ে কড়া: প্রতিটি বাক্সের একটা টাইপ (type) থাকে। পূর্ণসংখ্যার বাক্সে লেখা রাখা যায় না। বাক্স বানানোর সময়ই টাইপ ঠিক করতে হয়।\n\nনিয়মটা হলো: টাইপ, নাম, সমান চিহ্ন, মান, সেমিকোলন। এরপর নামটাই মানের জায়গায় কাজ করে। এখানে সমান চিহ্নের মানে হলো ডানের মান বাঁয়ের বাক্সে রাখো, দুটো সমান কি না তা নয়।"
        ),
        LessonPage(
            title = "The basic types",
            text = "C++ gives you a few everyday types:\n\nint holds whole numbers like 7 or -3.\ndouble holds numbers with a decimal point, like 3.14.\nchar holds one single character in single quotes, like 'A'.\nbool holds true or false.\nstring holds text in double quotes. It needs #include <string>.\n\nChoose the type that fits the data. A price like 9.99 needs a double, because an int would throw away the .99 part.\n\nWhen you print a bool, C++ shows 1 for true and 0 for false.",
            code = """
            int apples = 3;
            double price = 9.5;
            char grade = 'A';
            bool passed = true;
            string name = "Mim";
            cout << name << " " << grade << " " << apples * price << " " << passed;
            // Mim A 28.5 1
            """.trimIndent(),
            titleBn = "মৌলিক টাইপগুলো",
            textBn = "C++ রোজকার কাজের জন্য কয়েকটা টাইপ দেয়:\n\nint পূর্ণসংখ্যা রাখে, যেমন 7 বা -3।\ndouble দশমিকসহ সংখ্যা রাখে, যেমন 3.14।\nchar একটামাত্র অক্ষর রাখে, একক কোটেশনে, যেমন 'A'।\nbool রাখে true বা false।\nstring লেখা রাখে ডাবল কোটেশনে। এর জন্য #include <string> লাগে।\n\nতথ্যের সঙ্গে মিলিয়ে টাইপ বেছে নাও। 9.99 এর মতো দামের জন্য double লাগবে, কারণ int হলে .99 অংশটা হারিয়ে যাবে।\n\nbool ছাপালে C++ true-এর জন্য 1 আর false-এর জন্য 0 দেখায়।"
        ),
        LessonPage(
            title = "auto and const",
            text = "Writing the type every time can feel repetitive. If you give the variable a value right away, the keyword auto lets the compiler work out the type for you.\n\nauto x = 5; makes an int. auto y = 2.5; makes a double. The type is still fixed afterwards, auto just saves typing.\n\nSometimes a value should never change, like the number of days in a week. Put const in front and the compiler will refuse any later change. It protects you from your own accidents.\n\nTip: name constants clearly, such as MAX_SCORE, so the reader sees they are special.",
            code = """
            auto count = 5;        // int
            auto ratio = 2.5;      // double
            const int DAYS = 7;
            cout << count + DAYS << " " << ratio * 2;
            // 12 5
            // DAYS = 8;  would be an error
            """.trimIndent(),
            titleBn = "auto এবং const",
            textBn = "প্রতিবার টাইপ লেখা একঘেয়ে লাগতে পারে। ভ্যারিয়েবল বানানোর সময়ই মান দিলে auto কিওয়ার্ড কম্পাইলারকে টাইপ বুঝে নিতে দেয়।\n\nauto x = 5; একটা int বানায়। auto y = 2.5; বানায় একটা double। পরে টাইপ আর বদলায় না, auto শুধু লেখার ঝামেলা কমায়।\n\nকিছু মান কখনো বদলানো উচিত নয়, যেমন সপ্তাহের দিন সংখ্যা। সামনে const বসালে কম্পাইলার পরে বদলানোর যেকোনো চেষ্টা আটকে দেয়। এটা তোমাকে নিজের ভুল থেকে বাঁচায়।\n\nপরামর্শ: ধ্রুবকের নাম স্পষ্ট রাখো, যেমন MAX_SCORE, যাতে পাঠক বুঝতে পারে এটা বিশেষ।"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Watch out for these:\n\n1. Integer division. When both numbers are int, the answer drops the decimal part. 7 / 2 gives 3, not 3.5. Make one side a double, as in 7.0 / 2, to get 3.5.\n2. Uninitialised variables. int x; without a value holds garbage. Always give a starting value.\n3. Storing a decimal in an int. int n = 3.9; keeps only 3.\n4. Using a name before creating it.\n\nRecap: a variable has a type, a name and a value. Pick int, double, char, bool or string, use auto to save typing, and const for values that must not change.",
            code = """
            cout << 7 / 2 << "\n";      // 3
            cout << 7.0 / 2 << "\n";    // 3.5
            int n = 3.9;
            cout << n << "\n";          // 3
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সংক্ষিপ্ত রিক্যাপ",
            textBn = "এগুলো থেকে সাবধান:\n\n১. পূর্ণসংখ্যার ভাগ। দুটো সংখ্যাই int হলে উত্তরের দশমিক অংশ বাদ পড়ে। 7 / 2 এর ফল 3, 3.5 নয়। 3.5 পেতে একটা দিক double করো, যেমন 7.0 / 2।\n২. মান না দেওয়া ভ্যারিয়েবল। মান ছাড়া int x; এর ভেতরে আবর্জনা থাকে। সবসময় শুরুর মান দাও।\n৩. int-এ দশমিক রাখা। int n = 3.9; শুধু 3 রাখে।\n৪. তৈরি করার আগে নাম ব্যবহার করা।\n\nরিক্যাপ: ভ্যারিয়েবলের টাইপ, নাম ও মান থাকে। int, double, char, bool বা string বেছে নাও, লেখা কমাতে auto ব্যবহার করো, আর যে মান বদলাবে না তার জন্য const দাও।"
        )
    ),
    "Input with cin & Strings" to listOf(
        LessonPage(
            title = "What is cin?",
            text = "So far the program only talks. cin (say see-in) lets it listen. It is the opposite of cout: a pipe that brings keyboard input into your variables.\n\nThe arrows flip direction: cin >> x; means 'take the next thing the user types and put it into x'. Think of >> as an arrow pointing into the box.\n\nFirst make the box, then fill it. Let us trace: the user types 12 and presses Enter. cin puts 12 into age. Then the program prints age + 1, which is 13.",
            code = """
            int age;
            cout << "Your age? ";
            cin >> age;
            cout << "Next year: " << age + 1;
            // Input: 12
            // Your age? Next year: 13
            """.trimIndent(),
            titleBn = "cin কী?",
            textBn = "এতক্ষণ প্রোগ্রাম শুধু কথা বলছিল। cin (সি-ইন) তাকে শুনতে দেয়। এটা cout-এর উল্টো: একটা পাইপ, যা কিবোর্ডের ইনপুট তোমার ভ্যারিয়েবলে নিয়ে আসে।\n\nতীরের দিক উল্টে যায়: cin >> x; মানে ব্যবহারকারী যা পরেরটা টাইপ করবে তা x-এ রাখো। >> কে বাক্সের দিকে মুখ করা তীর ভাবো।\n\nআগে বাক্স বানাও, তারপর ভরো। ধাপে ধাপে দেখি: ব্যবহারকারী 12 টাইপ করে Enter চাপল। cin 12 কে age-এ রাখল। তারপর প্রোগ্রাম age + 1 ছাপল, অর্থাৎ 13।"
        ),
        LessonPage(
            title = "Reading words and whole lines",
            text = "cin >> stops reading at the first space. If you type Ada Lovelace into a string, you only get Ada. The rest waits in the pipe.\n\nTo read a whole line with spaces, use getline(cin, text). It reads everything up to Enter.\n\nA classic trap: after cin >> number, the Enter key is still waiting in the pipe. A following getline sees that leftover Enter and returns an empty line. The fix is cin.ignore(); before getline, which throws the leftover away.",
            code = """
            string first, full;
            cin >> first;
            cin.ignore();
            getline(cin, full);
            cout << first << "|" << full;
            // Input: Ada
            //        Ada Lovelace
            // Output: Ada|Ada Lovelace
            """.trimIndent(),
            titleBn = "শব্দ ও পুরো লাইন পড়া",
            textBn = "cin >> প্রথম ফাঁকা জায়গায় (space) এসে থেমে যায়। স্ট্রিংয়ে Ada Lovelace টাইপ করলে শুধু Ada পাবে। বাকিটা পাইপেই পড়ে থাকে।\n\nফাঁকাসহ পুরো লাইন পড়তে getline(cin, text) ব্যবহার করো। এটা Enter পর্যন্ত সবকিছু পড়ে।\n\nএকটা পুরোনো ফাঁদ: cin >> number এর পরে Enter চাপটা পাইপে থেকে যায়। পরের getline সেই বাড়তি Enter দেখে ফাঁকা লাইন ফেরত দেয়। সমাধান হলো getline-এর আগে cin.ignore(); দেওয়া, যা বাড়তি অংশ ফেলে দেয়।"
        ),
        LessonPage(
            title = "Working with strings",
            text = "A string is a row of characters, numbered from 0. In \"Hello\", H is at position 0 and o is at position 4.\n\nUseful tools, written with a dot after the variable:\ns.length() gives the number of characters.\ns[0] gives the first character.\ns.substr(1, 3) gives 3 characters starting at position 1.\n\nYou can also glue strings with +. Strings can be compared with == too.\n\nTrace: word has 5 letters, word[0] is H, substr(1, 3) takes e, l, l. Then we add an exclamation mark at the end.",
            code = """
            string word = "Hello";
            cout << word.length() << "\n";
            cout << word[0] << "\n";
            cout << word.substr(1, 3) << "\n";
            cout << word + "!" << "\n";
            // 5
            // H
            // ell
            // Hello!
            """.trimIndent(),
            titleBn = "স্ট্রিং নিয়ে কাজ",
            textBn = "স্ট্রিং হলো অক্ষরের একটা সারি, যার গণনা শুরু হয় 0 থেকে। \"Hello\"-তে H আছে অবস্থান 0-তে আর o আছে অবস্থান 4-এ।\n\nকাজের কিছু টুল, ভ্যারিয়েবলের পরে ডট দিয়ে লেখা হয়:\ns.length() অক্ষরের সংখ্যা দেয়।\ns[0] প্রথম অক্ষর দেয়।\ns.substr(1, 3) অবস্থান 1 থেকে 3টি অক্ষর দেয়।\n\n+ দিয়ে স্ট্রিং জোড়াও লাগানো যায়। == দিয়ে স্ট্রিং তুলনাও করা যায়।\n\nধাপে ধাপে: word-এ 5টি অক্ষর, word[0] হলো H, substr(1, 3) নেয় e, l, l। শেষে আমরা একটা বিস্ময়বোধক চিহ্ন জুড়ে দিই।"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Common slips:\n\n1. Writing cin << x. The arrows for cin point into the variable: cin >> x.\n2. Reading a name with cin >> and wondering where the surname went. Use getline for text with spaces.\n3. Mixing cin >> number and getline without cin.ignore().\n4. Counting from 1. The first character of a string is s[0], not s[1].\n5. Using single quotes for words. 'Hi' is wrong, use \"Hi\".\n\nRecap: cin >> reads one word or number, getline reads a full line, strings are numbered from 0, and length, substr and + are your first tools.",
            code = """
            string s = "cat";
            cout << s[0] << s[2] << "\n";   // ct
            s[0] = 'b';
            cout << s << "\n";              // bat
            cout << (s == "bat") << "\n";   // 1
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সংক্ষিপ্ত রিক্যাপ",
            textBn = "সাধারণ কিছু ভুল:\n\n১. cin << x লেখা। cin-এর তীর ভ্যারিয়েবলের দিকে যায়: cin >> x।\n২. cin >> দিয়ে নাম পড়ে ভাবা, পদবি গেল কোথায়। ফাঁকাসহ লেখার জন্য getline ব্যবহার করো।\n৩. cin.ignore() ছাড়া cin >> number আর getline মেশানো।\n৪. 1 থেকে গোনা। স্ট্রিংয়ের প্রথম অক্ষর s[0], s[1] নয়।\n৫. শব্দের জন্য একক কোটেশন দেওয়া। 'Hi' ভুল, লেখো \"Hi\"।\n\nরিক্যাপ: cin >> একটা শব্দ বা সংখ্যা পড়ে, getline পুরো লাইন পড়ে, স্ট্রিংয়ের গণনা 0 থেকে, আর length, substr ও + হলো তোমার প্রথম টুল।"
        )
    ),
    "Decisions & Loops" to listOf(
        LessonPage(
            title = "What is a decision?",
            text = "Life is full of if-then rules: if it rains, take an umbrella, otherwise wear sunglasses. A program makes the same kind of choice with if and else.\n\nYou put a question in parentheses, called a condition. If the answer is true, the first block runs. If it is false, the else block runs instead. Only one of them ever runs.\n\nConditions use comparison signs: ==, !=, <, >, <=, >=. You can combine them with && (and), || (or) and ! (not).\n\nTrace: score is 72, so score >= 50 is true and the program prints Pass.",
            code = """
            int score = 72;
            if (score >= 50) {
                cout << "Pass";
            } else {
                cout << "Fail";
            }
            // Pass
            """.trimIndent(),
            titleBn = "সিদ্ধান্ত (decision) কী?",
            textBn = "জীবন if-then নিয়মে ভরা: বৃষ্টি হলে ছাতা নাও, নইলে সানগ্লাস পরো। প্রোগ্রামও if আর else দিয়ে এমন বাছাই করে।\n\nবন্ধনীর ভেতরে একটা প্রশ্ন বসাও, একে শর্ত (condition) বলে। উত্তর true হলে প্রথম ব্লক চলে। false হলে তার বদলে else ব্লক চলে। দুটোর একটাই চলে।\n\nশর্তে তুলনার চিহ্ন ব্যবহার হয়: ==, !=, <, >, <=, >=। এগুলো && (এবং), || (অথবা) আর ! (না) দিয়ে জোড়াও যায়।\n\nধাপে ধাপে: score 72, তাই score >= 50 সত্য, আর প্রোগ্রাম Pass ছাপে।"
        ),
        LessonPage(
            title = "Counting with a for loop",
            text = "A loop repeats work so you do not have to copy lines. Imagine writing lines on a board: 'I will not be late' ten times. A loop does the boring counting for you.\n\nA for loop has three parts inside the parentheses, separated by semicolons: where to start, when to keep going, and how to step.\n\nfor (int i = 0; i < 3; i++) means: start i at 0, repeat while i is less than 3, and add 1 to i after each round. So the body runs for i = 0, 1, 2, which is exactly 3 times.",
            code = """
            for (int i = 0; i < 3; i++) {
                cout << "Round " << i << "\n";
            }
            // Round 0
            // Round 1
            // Round 2
            """.trimIndent(),
            titleBn = "for লুপ দিয়ে গোনা",
            textBn = "লুপ (loop) কাজ বারবার করে, তাই লাইন কপি করতে হয় না। ভাবো বোর্ডে দশবার লিখতে হবে 'আমি দেরি করব না'। লুপ সেই বিরক্তিকর গোনার কাজটা তোমার হয়ে করে দেয়।\n\nfor লুপের বন্ধনীর ভেতরে সেমিকোলন দিয়ে আলাদা তিনটা অংশ থাকে: কোথা থেকে শুরু, কখন চলবে, আর কীভাবে এগোবে।\n\nfor (int i = 0; i < 3; i++) মানে: i কে 0 থেকে শুরু করো, i 3 এর ছোট থাকলে চালাও, আর প্রতি রাউন্ডের পরে i এ 1 যোগ করো। তাই i = 0, 1, 2 এর জন্য বডি চলে, অর্থাৎ ঠিক 3 বার।"
        ),
        LessonPage(
            title = "while loops and break",
            text = "Use a while loop when you do not know in advance how many rounds you need. It keeps running as long as its condition stays true, like 'keep stirring while the soup is cold'.\n\nInside the loop something must change, or the loop never ends. Here n halves each time until it reaches zero.\n\nbreak jumps out of the loop immediately. continue skips the rest of this round and starts the next.\n\nTrace: n = 8 prints 8, then 4, then 2, then 1. Then n becomes 0, the condition n > 0 is false, and the loop stops.",
            code = """
            int n = 8;
            while (n > 0) {
                cout << n << " ";
                n = n / 2;
            }
            // 8 4 2 1
            """.trimIndent(),
            titleBn = "while লুপ ও break",
            textBn = "কত রাউন্ড লাগবে আগে থেকে না জানলে while লুপ ব্যবহার করো। শর্ত সত্য থাকা পর্যন্ত এটা চলতেই থাকে, যেন 'স্যুপ ঠান্ডা থাকলে নাড়তে থাকো'।\n\nলুপের ভেতরে কিছু একটা বদলাতে হবে, নইলে লুপ কখনো থামবে না। এখানে n প্রতিবার অর্ধেক হয়ে শূন্যে পৌঁছায়।\n\nbreak সঙ্গে সঙ্গে লুপ থেকে বেরিয়ে যায়। continue এই রাউন্ডের বাকি অংশ বাদ দিয়ে পরের রাউন্ড শুরু করে।\n\nধাপে ধাপে: n = 8 ছাপে 8, তারপর 4, 2, 1। এরপর n হয় 0, শর্ত n > 0 মিথ্যা হয়, আর লুপ থেমে যায়।"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Classic bugs:\n\n1. Writing = instead of ==. if (x = 5) assigns 5 and is always true. To compare, write if (x == 5).\n2. A semicolon right after the condition: if (x > 3); ends the if with an empty body.\n3. Off-by-one errors. i <= 3 runs one more time than i < 3.\n4. An endless loop, because the counter never changes.\n5. Forgetting braces when the body has more than one line.\n\nRecap: if and else choose, for repeats a known number of times, while repeats until the condition fails, and break leaves early.",
            code = """
            int total = 0;
            for (int i = 1; i <= 4; i++) {
                total += i;
            }
            cout << total;
            // 1 + 2 + 3 + 4 = 10
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সংক্ষিপ্ত রিক্যাপ",
            textBn = "পুরোনো বাগগুলো:\n\n১. == এর জায়গায় = লেখা। if (x = 5) মান বসিয়ে দেয় আর সবসময় সত্য হয়। তুলনা করতে লেখো if (x == 5)।\n২. শর্তের ঠিক পরেই সেমিকোলন: if (x > 3); এতে if-এর বডি ফাঁকা হয়ে যায়।\n৩. এক ঘর ভুল (off-by-one)। i <= 3 লুপটা i < 3 এর চেয়ে একবার বেশি চালায়।\n৪. অন্তহীন লুপ, কারণ কাউন্টার বদলায় না।\n৫. বডিতে একাধিক লাইন থাকলে কোঁকড়া বন্ধনী ভুলে যাওয়া।\n\nরিক্যাপ: if ও else বাছাই করে, for জানা সংখ্যক বার চালায়, while শর্ত ভাঙা পর্যন্ত চালায়, আর break আগেভাগে বেরিয়ে আসে।"
        )
    ),
    "Functions & Overloading" to listOf(
        LessonPage(
            title = "What is a function?",
            text = "A function is a mini recipe with a name. Think of a juice machine: you put fruit in, press a button, and juice comes out. You do not rebuild the machine each time. You just use it.\n\nIn code, you write the steps once, give them a name, and then call that name whenever you need them. This avoids copying the same lines again and again, and fixes become easier because there is only one place to change.\n\nThe parts are: a return type, a name, parameters in parentheses (the inputs), and a body in braces. return sends the answer back to the caller.",
            code = """
            int square(int x) {
                return x * x;
            }

            int main() {
                cout << square(4) << " " << square(5);
            }
            // 16 25
            """.trimIndent(),
            titleBn = "ফাংশন (function) কী?",
            textBn = "ফাংশন হলো নামওয়ালা একটা ছোট রেসিপি। জুস মেশিনের কথা ভাবো: ফল ঢোকাও, বোতাম টেপো, জুস বের হয়। প্রতিবার মেশিন নতুন করে বানাতে হয় না, শুধু ব্যবহার করতে হয়।\n\nকোডে ধাপগুলো একবার লিখে একটা নাম দিই, তারপর দরকার হলেই সেই নাম ডাকি। এতে একই লাইন বারবার কপি করতে হয় না, আর ঠিক করার জায়গাও একটাই থাকে।\n\nঅংশগুলো হলো: রিটার্ন টাইপ, নাম, বন্ধনীর ভেতরে প্যারামিটার (ইনপুট), আর কোঁকড়া বন্ধনীতে বডি। return উত্তরটা ডাকা জায়গায় ফেরত পাঠায়।"
        ),
        LessonPage(
            title = "Parameters, return values and void",
            text = "Parameters are the empty slots a function fills when it is called. The values you pass in are called arguments. In add(2, 3), the numbers 2 and 3 are arguments.\n\nThe return type says what comes back. int means a whole number comes back. void means nothing comes back, which suits functions that only print.\n\nOrder matters: C++ reads top to bottom, so a function must be written above main, or you declare it first with a prototype, which is just the first line followed by a semicolon.\n\nTrace: add(2, 3) returns 5, and greet() prints a line but returns nothing.",
            code = """
            int add(int a, int b);     // prototype

            void greet() {
                cout << "Hi! ";
            }

            int main() {
                greet();
                cout << add(2, 3);
            }
            int add(int a, int b) { return a + b; }
            // Hi! 5
            """.trimIndent(),
            titleBn = "প্যারামিটার, রিটার্ন মান ও void",
            textBn = "প্যারামিটার হলো ফাঁকা ঘর, যা ফাংশন ডাকার সময় ভরা হয়। যে মান পাঠাও তাকে আর্গুমেন্ট (argument) বলে। add(2, 3) এ 2 আর 3 হলো আর্গুমেন্ট।\n\nরিটার্ন টাইপ বলে কী ফেরত আসবে। int মানে পূর্ণসংখ্যা ফেরত আসবে। void মানে কিছুই ফেরত আসবে না, যা শুধু ছাপার ফাংশনের জন্য ঠিক।\n\nক্রম গুরুত্বপূর্ণ: C++ ওপর থেকে নিচে পড়ে, তাই ফাংশন main-এর ওপরে লিখতে হয়, অথবা আগে প্রোটোটাইপ (prototype) দিতে হয়, যা শুধু প্রথম লাইনের পরে সেমিকোলন।\n\nধাপে ধাপে: add(2, 3) ফেরত দেয় 5, আর greet() একটা লাইন ছাপে কিন্তু কিছু ফেরত দেয় না।"
        ),
        LessonPage(
            title = "Overloading: same name, different inputs",
            text = "Overloading means giving several functions the same name, as long as their parameters differ. The compiler looks at what you pass in and picks the matching one.\n\nThink of a shop assistant who answers to the name 'Pack': give them one item and they pack it in a bag, give them a dozen and they pack a box. The name is the same, the job adapts to the input.\n\nTrace: show(5) matches the int version. show(2.5) matches the double version. show(\"hi\") matches the string version.\n\nThe return type alone cannot tell overloads apart. The parameters must differ in number or type.",
            code = """
            void show(int x)    { cout << "int " << x << "\n"; }
            void show(double x) { cout << "double " << x << "\n"; }
            void show(string x) { cout << "text " << x << "\n"; }

            int main() {
                show(5);
                show(2.5);
                show("hi");
            }
            // int 5
            // double 2.5
            // text hi
            """.trimIndent(),
            titleBn = "ওভারলোডিং: একই নাম, ভিন্ন ইনপুট",
            textBn = "ওভারলোডিং (overloading) মানে একাধিক ফাংশনকে একই নাম দেওয়া, যদি তাদের প্যারামিটার আলাদা হয়। তুমি যা পাঠাও কম্পাইলার তা দেখে মানানসই ফাংশনটা বেছে নেয়।\n\nএকজন দোকানের সহকারীর কথা ভাবো, যাকে সবাই 'প্যাক' নামে ডাকে: একটা জিনিস দিলে ব্যাগে ভরে, এক ডজন দিলে বাক্সে ভরে। নাম এক, কাজ ইনপুট অনুযায়ী বদলায়।\n\nধাপে ধাপে: show(5) মেলে int সংস্করণের সঙ্গে। show(2.5) মেলে double সংস্করণের সঙ্গে। show(\"hi\") মেলে string সংস্করণের সঙ্গে।\n\nশুধু রিটার্ন টাইপ দিয়ে ওভারলোড আলাদা করা যায় না। প্যারামিটারের সংখ্যা বা টাইপ আলাদা হতে হবে।"
        ),
        LessonPage(
            title = "Default values, mistakes and recap",
            text = "A parameter can have a default value, used when the caller leaves that argument out. Defaults go at the end of the parameter list.\n\nCommon mistakes:\n1. Forgetting return in a function that promises an int.\n2. Calling a function before it is declared.\n3. Passing the wrong number of arguments.\n4. Expecting a function to change your variable. By default the function gets a copy, so the original stays the same.\n\nRecap: a function has a return type, a name, parameters and a body. void returns nothing, overloads share a name but differ in parameters, and defaults fill missing arguments.",
            code = """
            double price(double base, double tax = 0.1) {
                return base + base * tax;
            }

            int main() {
                cout << price(100) << " " << price(100, 0.5);
            }
            // 110 150
            """.trimIndent(),
            titleBn = "ডিফল্ট মান, সাধারণ ভুল ও রিক্যাপ",
            textBn = "প্যারামিটারের একটা ডিফল্ট মান থাকতে পারে, যা তখন কাজে লাগে যখন ডাকার সময় ওই আর্গুমেন্ট দেওয়া হয় না। ডিফল্ট মান প্যারামিটার তালিকার শেষে বসে।\n\nসাধারণ ভুল:\n১. int ফেরত দেওয়ার কথা দিয়ে return ভুলে যাওয়া।\n২. ঘোষণার আগেই ফাংশন ডাকা।\n৩. ভুল সংখ্যক আর্গুমেন্ট পাঠানো।\n৪. ভাবা যে ফাংশন তোমার ভ্যারিয়েবল বদলে দেবে। সাধারণত ফাংশন একটা কপি পায়, তাই আসলটা অপরিবর্তিত থাকে।\n\nরিক্যাপ: ফাংশনের রিটার্ন টাইপ, নাম, প্যারামিটার ও বডি থাকে। void কিছু ফেরত দেয় না, ওভারলোডের নাম এক কিন্তু প্যারামিটার আলাদা, আর ডিফল্ট মান বাদ পড়া আর্গুমেন্ট ভরে দেয়।"
        )
    ),
    "References & Pointers" to listOf(
        LessonPage(
            title = "What is a reference?",
            text = "A reference is a second name for the same variable, like a nickname. If your friend Abdur Rahman is also called Rahim, then a haircut for Rahim is a haircut for Abdur Rahman. There is only one person.\n\nYou make one with & after the type. A reference must be attached to a variable the moment it is created, and it can never be re-attached later.\n\nTrace: a is 5. r is another name for a. Changing r to 9 changes a too, because they are the same box with two labels.",
            code = """
            int a = 5;
            int& r = a;
            r = 9;
            cout << a << " " << r;
            // 9 9
            """.trimIndent(),
            titleBn = "রেফারেন্স (reference) কী?",
            textBn = "রেফারেন্স হলো একই ভ্যারিয়েবলের দ্বিতীয় একটা নাম, ডাকনামের মতো। তোমার বন্ধু আব্দুর রহমানকে যদি সবাই রহিমও ডাকে, তাহলে রহিমের চুল কাটা মানে আব্দুর রহমানেরই চুল কাটা। মানুষ একজনই।\n\nটাইপের পরে & দিয়ে রেফারেন্স বানাতে হয়। বানানোর মুহূর্তেই একটা ভ্যারিয়েবলের সঙ্গে জুড়ে দিতে হয়, পরে আর অন্য কিছুর সঙ্গে জোড়া যায় না।\n\nধাপে ধাপে: a এর মান 5। r হলো a এর অন্য নাম। r কে 9 করলে a-ও 9 হয়ে যায়, কারণ এটা একই বাক্স, শুধু দুটো লেবেল।"
        ),
        LessonPage(
            title = "References in functions",
            text = "Normally a function receives a copy, so changes inside it do not reach the original. That is like photocopying a form: scribbling on the copy leaves your original clean.\n\nIf the parameter is a reference, the function works on the real thing. This is how you write a function that changes its inputs, such as swap.\n\nTrace: x and y become other names for a and b. The function swaps the contents through a temporary box t. Back in main, a is 2 and b is 1.\n\nA reference parameter also avoids copying large data, which saves time.",
            code = """
            void swapInts(int& x, int& y) {
                int t = x;
                x = y;
                y = t;
            }

            int main() {
                int a = 1, b = 2;
                swapInts(a, b);
                cout << a << " " << b;
            }
            // 2 1
            """.trimIndent(),
            titleBn = "ফাংশনে রেফারেন্স",
            textBn = "সাধারণত ফাংশন একটা কপি পায়, তাই ভেতরের পরিবর্তন আসলটায় পৌঁছায় না। যেন একটা ফরম ফটোকপি করা: কপিতে আঁকিবুকি কাটলে আসলটা পরিষ্কারই থাকে।\n\nপ্যারামিটার রেফারেন্স হলে ফাংশন আসল জিনিসটার ওপরেই কাজ করে। এভাবেই এমন ফাংশন লেখা যায়, যা ইনপুট বদলে দেয়, যেমন swap।\n\nধাপে ধাপে: x আর y হয়ে যায় a ও b এর অন্য নাম। ফাংশন একটা অস্থায়ী বাক্স t দিয়ে মান অদলবদল করে। main-এ ফিরে a হয় 2 আর b হয় 1।\n\nরেফারেন্স প্যারামিটার বড় ডেটা কপি করাও এড়ায়, ফলে সময় বাঁচে।"
        ),
        LessonPage(
            title = "What is a pointer?",
            text = "Every variable lives at an address in memory, like a house on a street. A pointer is a variable that stores an address instead of a normal value. It is a piece of paper with a house number written on it.\n\nTwo symbols matter:\n& before a variable means 'the address of it'.\n* before a pointer means 'go to that address and use what is there'.\n\nTrace: p holds the address of n. *p reads the value at that address, which is 7. Setting *p = 8 goes to the house and changes what is inside, so n becomes 8.",
            code = """
            int n = 7;
            int* p = &n;
            cout << *p << " ";
            *p = 8;
            cout << n;
            // 7 8
            """.trimIndent(),
            titleBn = "পয়েন্টার (pointer) কী?",
            textBn = "প্রতিটি ভ্যারিয়েবল মেমোরির একটা ঠিকানায় থাকে, যেন রাস্তার ধারের একটা বাড়ি। পয়েন্টার এমন একটা ভ্যারিয়েবল, যা সাধারণ মানের বদলে ঠিকানা রাখে। যেন কাগজের টুকরোয় লেখা বাড়ির নম্বর।\n\nদুটো চিহ্ন জরুরি:\nভ্যারিয়েবলের আগে & মানে তার ঠিকানা।\nপয়েন্টারের আগে * মানে ওই ঠিকানায় গিয়ে সেখানকার জিনিস ব্যবহার করো।\n\nধাপে ধাপে: p রাখে n এর ঠিকানা। *p ওই ঠিকানার মান পড়ে, যা 7। *p = 8 দিলে বাড়িতে গিয়ে ভেতরের জিনিস বদলে যায়, তাই n হয় 8।"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Pointers are powerful but easy to misuse:\n\n1. An uninitialised pointer points to a random place. Start with nullptr, which means 'points to nothing'.\n2. Using *p when p is nullptr crashes the program. Check first with if (p != nullptr).\n3. Dangling pointers: keeping an address after the variable is gone.\n4. Mixing up & (address of) with & in a type (reference).\n\nRule of thumb: prefer references when you just need another name or a way to change an argument, and use pointers when the target may be absent.\n\nRecap: a reference is an alias, a pointer holds an address, & gets an address, * follows it.",
            code = """
            int* p = nullptr;
            if (p != nullptr) {
                cout << *p;
            } else {
                cout << "points to nothing";
            }
            // points to nothing
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সংক্ষিপ্ত রিক্যাপ",
            textBn = "পয়েন্টার শক্তিশালী কিন্তু ভুল করা সহজ:\n\n১. মান না দেওয়া পয়েন্টার এলোমেলো জায়গার দিকে তাকিয়ে থাকে। শুরু করো nullptr দিয়ে, যার মানে কিছুর দিকে নির্দেশ করছে না।\n২. p যখন nullptr, তখন *p ব্যবহার করলে প্রোগ্রাম ক্র্যাশ করে। আগে if (p != nullptr) দিয়ে দেখে নাও।\n৩. ঝুলন্ত পয়েন্টার (dangling): ভ্যারিয়েবল চলে যাওয়ার পরও ঠিকানা ধরে রাখা।\n৪. ঠিকানা বোঝানো & আর টাইপের ভেতরের & (রেফারেন্স) গুলিয়ে ফেলা।\n\nসহজ নিয়ম: শুধু অন্য নাম বা আর্গুমেন্ট বদলানোর দরকার হলে রেফারেন্স ব্যবহার করো, আর লক্ষ্যটা না-ও থাকতে পারে এমন হলে পয়েন্টার।\n\nরিক্যাপ: রেফারেন্স হলো ডাকনাম, পয়েন্টার ঠিকানা রাখে, & ঠিকানা আনে, আর * ঠিকানা ধরে যায়।"
        )
    )
)
