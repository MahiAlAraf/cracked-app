package com.cracked.app

internal val PAGES_CPP_2: Map<String, List<LessonPage>> = mapOf(
    "Arrays & vector" to listOf(
        LessonPage(
            title = "What is an array?",
            text = "Imagine a row of lockers in a school corridor. Each locker has a number, and each holds one item. An array is exactly that: a row of boxes of the same type, sitting side by side under one name.\n\nWhy use it? Without arrays, storing 30 marks would need 30 separate variable names. With an array you have one name and 30 numbered slots.\n\nThe numbers (called indexes) start at 0, not 1. In an array of size 3 the valid indexes are 0, 1 and 2.\n\nTrace: scores[0] is the first slot, 90. scores[2] is the last slot, 70.",
            code = """
            int scores[3] = {90, 80, 70};
            cout << scores[0] << " " << scores[2];
            scores[1] = 85;
            cout << " " << scores[1];
            // 90 70 85
            """.trimIndent(),
            titleBn = "অ্যারে (array) কী?",
            textBn = "স্কুলের বারান্দার একসারি লকারের কথা ভাবো। প্রতিটি লকারের নম্বর আছে আর প্রতিটিতে একটা জিনিস থাকে। অ্যারে ঠিক তাই: একই টাইপের বাক্সের একটা সারি, এক নামের নিচে পাশাপাশি বসানো।\n\nকেন দরকার? অ্যারে ছাড়া 30টি নম্বর রাখতে 30টি আলাদা নাম লাগত। অ্যারেতে একটাই নাম আর 30টি নম্বর দেওয়া ঘর।\n\nএই নম্বরগুলো (ইনডেক্স, index) শুরু হয় 0 থেকে, 1 থেকে নয়। আকার 3 হলে বৈধ ইনডেক্স 0, 1 ও 2।\n\nধাপে ধাপে: scores[0] প্রথম ঘর, 90। scores[2] শেষ ঘর, 70।"
        ),
        LessonPage(
            title = "vector: an array that can grow",
            text = "A plain array has a fixed size. If you need more room later, you are stuck. A vector is a smarter array that grows and shrinks as you add or remove items. It is like an expandable bookshelf.\n\nYou need #include <vector> and you write the item type in angle brackets: vector<int>.\n\nUseful tools:\npush_back(x) adds x at the end.\nsize() tells how many items it holds.\nv[i] reads the item at index i.\n\nTrace: v starts with 1, 2, 3. push_back(4) adds a fourth item, so size is 4 and v[3] is 4.",
            code = """
            vector<int> v = {1, 2, 3};
            v.push_back(4);
            cout << v.size() << " " << v[3];
            // 4 4
            """.trimIndent(),
            titleBn = "vector: বেড়ে ওঠা অ্যারে",
            textBn = "সাধারণ অ্যারের আকার স্থির। পরে জায়গা বেশি লাগলে উপায় থাকে না। vector হলো একটা চালাক অ্যারে, যা জিনিস যোগ বা বাদ দিলে বাড়ে-কমে। অনেকটা বাড়ানো যায় এমন বইয়ের তাকের মতো।\n\nএর জন্য #include <vector> লাগে, আর কোণা বন্ধনীতে আইটেমের টাইপ লিখতে হয়: vector<int>।\n\nকাজের টুল:\npush_back(x) শেষে x যোগ করে।\nsize() কয়টা আইটেম আছে তা বলে।\nv[i] ইনডেক্স i এর আইটেম পড়ে।\n\nধাপে ধাপে: v শুরুতে 1, 2, 3। push_back(4) চতুর্থ আইটেম যোগ করে, তাই size হয় 4 আর v[3] হয় 4।"
        ),
        LessonPage(
            title = "Looping over items",
            text = "The most common job with a collection is visiting every item. The range-based for loop does this without any index bookkeeping. Read it as 'for each x in v'.\n\nfor (int x : v) copies each item into x, one at a time, from first to last.\n\nTrace: v holds 5, 10, 15 and sum starts at 0. Round one adds 5, round two adds 10 (15 so far), round three adds 15, giving 30.\n\nWhen you want to change items while looping, write int& x so that x is a reference to the real item instead of a copy.",
            code = """
            vector<int> v = {5, 10, 15};
            int sum = 0;
            for (int x : v) {
                sum += x;
            }
            cout << sum;
            // 30
            """.trimIndent(),
            titleBn = "আইটেমগুলোর ওপর দিয়ে লুপ",
            textBn = "কালেকশন নিয়ে সবচেয়ে সাধারণ কাজ হলো প্রতিটি আইটেম একবার দেখা। রেঞ্জ-ভিত্তিক for লুপ ইনডেক্স হিসাব না রেখেই তা করে। এটাকে পড়ো: v-এর প্রতিটি x এর জন্য।\n\nfor (int x : v) একটা একটা করে আইটেম প্রথম থেকে শেষ পর্যন্ত x-এ কপি করে।\n\nধাপে ধাপে: v-তে 5, 10, 15 আর sum শুরুতে 0। প্রথম রাউন্ডে 5 যোগ হয়, দ্বিতীয়ে 10 (এ পর্যন্ত 15), তৃতীয়ে 15, ফল 30।\n\nলুপ চলাকালে আইটেম বদলাতে চাইলে int& x লেখো, তাহলে x কপি না হয়ে আসল আইটেমের রেফারেন্স হয়।"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Typical array bugs:\n\n1. Off-by-one: an array of size 3 has no index 3. Reading it gives garbage or a crash, and C++ will not warn you.\n2. Forgetting indexes start at 0.\n3. Using v[5] on a vector that holds only 3 items. v.at(5) is safer because it throws an error you can catch.\n4. Calling v.back() on an empty vector.\n\nRecap: arrays are fixed-size rows, vectors can grow with push_back, size() counts items, indexes start at 0, and for (int x : v) visits everything.",
            code = """
            vector<int> v = {4, 8, 12};
            cout << v.front() << " " << v.back() << " ";
            cout << v[v.size() - 1];
            // 4 12 12
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সংক্ষিপ্ত রিক্যাপ",
            textBn = "অ্যারের সাধারণ বাগ:\n\n১. এক ঘর ভুল: আকার 3 হলে ইনডেক্স 3 নেই। পড়লে আবর্জনা আসে বা ক্র্যাশ হয়, C++ সতর্কও করে না।\n২. ইনডেক্স 0 থেকে শুরু, এটা ভুলে যাওয়া।\n৩. মাত্র 3 আইটেমের vector-এ v[5] ব্যবহার করা। v.at(5) বেশি নিরাপদ, কারণ এটা ত্রুটি ছোঁড়ে যা ধরা যায়।\n৪. খালি vector-এ v.back() ডাকা।\n\nরিক্যাপ: অ্যারে স্থির আকারের সারি, vector push_back দিয়ে বাড়তে পারে, size() আইটেম গোনে, ইনডেক্স শুরু 0 থেকে, আর for (int x : v) সবকিছু একবার দেখে।"
        )
    ),
    "Classes & Objects" to listOf(
        LessonPage(
            title = "What is a class?",
            text = "A class is a blueprint. An architect draws one plan, and from that plan many houses can be built. The plan is the class, and each house is an object.\n\nWhy bother? Real things have both data and actions. A dog has a name and can bark. A class lets you bundle the data and the actions in one package instead of scattering them around.\n\nInside the class, the variables are called members. The word public: says outsiders may touch them. You make an object by writing the class name and a variable name, and you reach a member with a dot.",
            code = """
            class Dog {
            public:
                string name;
            };

            int main() {
                Dog d;
                d.name = "Rex";
                cout << d.name;
            }
            // Rex
            """.trimIndent(),
            titleBn = "ক্লাস (class) কী?",
            textBn = "ক্লাস হলো একটা ব্লুপ্রিন্ট। একজন স্থপতি একটা নকশা আঁকেন, আর সেই নকশা থেকে অনেক বাড়ি বানানো যায়। নকশাটা ক্লাস, প্রতিটি বাড়ি একটা অবজেক্ট (object)।\n\nকেন দরকার? বাস্তব জিনিসের তথ্যও থাকে, কাজও থাকে। কুকুরের নাম আছে আর সে ডাকতেও পারে। ক্লাস তথ্য ও কাজ একটা প্যাকেজে বেঁধে রাখে, ছড়িয়ে-ছিটিয়ে রাখে না।\n\nক্লাসের ভেতরের ভ্যারিয়েবলগুলোকে মেম্বার (member) বলে। public: মানে বাইরের কেউ এগুলো ছুঁতে পারে। ক্লাসের নাম আর একটা ভ্যারিয়েবলের নাম লিখে অবজেক্ট বানাও, আর ডট দিয়ে মেম্বারে পৌঁছাও।"
        ),
        LessonPage(
            title = "Adding methods",
            text = "Data alone is a bit lifeless. A method is a function that lives inside a class and works on that object's own data. Think of a remote control: the buttons (methods) change the TV's state (data).\n\nInside a method you can use the members directly, without any dot, because the method already belongs to the object.\n\nTrace: c starts with count 0. The first add() makes it 1, the second add() makes it 2. Printing c.count shows 2.",
            code = """
            class Counter {
            public:
                int count = 0;
                void add() { count++; }
            };

            int main() {
                Counter c;
                c.add();
                c.add();
                cout << c.count;
            }
            // 2
            """.trimIndent(),
            titleBn = "মেথড (method) যোগ করা",
            textBn = "শুধু তথ্য একটু নিষ্প্রাণ। মেথড হলো ক্লাসের ভেতরে থাকা ফাংশন, যা ওই অবজেক্টের নিজের তথ্য নিয়ে কাজ করে। রিমোট কন্ট্রোলের কথা ভাবো: বোতামগুলো (মেথড) টিভির অবস্থা (তথ্য) বদলায়।\n\nমেথডের ভেতরে ডট ছাড়াই সরাসরি মেম্বার ব্যবহার করা যায়, কারণ মেথডটা ইতিমধ্যেই অবজেক্টের অংশ।\n\nধাপে ধাপে: c-এর count শুরুতে 0। প্রথম add() একে 1 করে, দ্বিতীয় add() একে 2 করে। c.count ছাপালে 2 দেখা যায়।"
        ),
        LessonPage(
            title = "Many objects from one class",
            text = "The real power shows when you make several objects from one class. Each object gets its own private copy of the data. Changing one does not touch the others, just like painting one house leaves its neighbours alone.\n\nTrace: two players are created, both with hp 100. p1.hit(30) lowers only p1's hp to 70. p2 is untouched and still has 100.\n\nA struct is almost the same as a class. The only difference is that its members are public by default, so beginners often use struct for simple bundles of data.",
            code = """
            class Player {
            public:
                int hp = 100;
                void hit(int d) { hp -= d; }
            };

            int main() {
                Player p1, p2;
                p1.hit(30);
                cout << p1.hp << " " << p2.hp;
            }
            // 70 100
            """.trimIndent(),
            titleBn = "এক ক্লাস থেকে অনেক অবজেক্ট",
            textBn = "আসল শক্তি বোঝা যায় যখন এক ক্লাস থেকে কয়েকটা অবজেক্ট বানাই। প্রতিটি অবজেক্ট তথ্যের নিজস্ব আলাদা কপি পায়। একটা বদলালে অন্যগুলো প্রভাবিত হয় না, যেমন একটা বাড়িতে রং করলে প্রতিবেশীর বাড়ি অপরিবর্তিত থাকে।\n\nধাপে ধাপে: দুটো প্লেয়ার বানানো হলো, দুজনেরই hp 100। p1.hit(30) শুধু p1-এর hp কমিয়ে 70 করে। p2 অক্ষত, এখনো 100।\n\nstruct প্রায় ক্লাসের মতোই। একমাত্র পার্থক্য হলো এর মেম্বার ডিফল্টভাবে public, তাই সাধারণ তথ্যের বান্ডিলের জন্য নতুনরা প্রায়ই struct ব্যবহার করে।"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Watch for these slips:\n\n1. Forgetting the semicolon after the closing brace of a class. It is required: };\n2. Forgetting public:. Members of a class are private by default, so main cannot touch them and the compiler complains.\n3. Using the class name instead of an object. You write d.name, not Dog.name.\n4. Expecting objects to share data. Each object has its own.\n\nRecap: a class is a blueprint, an object is one thing built from it, members hold data, methods hold actions, and the dot reaches inside.",
            code = """
            class Box {
            public:
                int w = 5;
            };

            int main() {
                Box a, b;
                b.w = 9;
                cout << a.w << " " << b.w;
            }
            // 5 9
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সংক্ষিপ্ত রিক্যাপ",
            textBn = "এই ভুলগুলোর দিকে নজর রাখো:\n\n১. ক্লাসের শেষ বন্ধনীর পরে সেমিকোলন ভুলে যাওয়া। এটা বাধ্যতামূলক: };\n২. public: ভুলে যাওয়া। ক্লাসের মেম্বার ডিফল্টভাবে private, তাই main ছুঁতে পারে না আর কম্পাইলার অভিযোগ করে।\n৩. অবজেক্টের বদলে ক্লাসের নাম ব্যবহার। লিখতে হয় d.name, Dog.name নয়।\n৪. ভাবা যে অবজেক্টরা তথ্য ভাগ করে। প্রতিটির নিজস্ব তথ্য আছে।\n\nরিক্যাপ: ক্লাস একটা ব্লুপ্রিন্ট, অবজেক্ট তা থেকে বানানো একটা জিনিস, মেম্বার তথ্য রাখে, মেথড কাজ রাখে, আর ডট ভেতরে পৌঁছে দেয়।"
        )
    ),
    "Constructors & Destructors" to listOf(
        LessonPage(
            title = "What is a constructor?",
            text = "When a new phone comes out of the factory it already has a battery level and a language set. Nobody needs to set it up from nothing. A constructor does the same for objects: it is a special method that runs automatically the moment an object is created.\n\nA constructor has the same name as the class and no return type, not even void.\n\nTrace: Car c(\"Kia\") creates a car and runs the constructor with \"Kia\". The constructor stores it in brand. Printing c.brand shows Kia.",
            code = """
            class Car {
            public:
                string brand;
                Car(string b) { brand = b; }
            };

            int main() {
                Car c("Kia");
                cout << c.brand;
            }
            // Kia
            """.trimIndent(),
            titleBn = "কনস্ট্রাক্টর (constructor) কী?",
            textBn = "কারখানা থেকে নতুন ফোন বের হলেই তাতে ব্যাটারির মাত্রা আর ভাষা ঠিক করা থাকে। কাউকে শূন্য থেকে সাজাতে হয় না। কনস্ট্রাক্টর অবজেক্টের জন্য একই কাজ করে: এটা একটা বিশেষ মেথড, যা অবজেক্ট তৈরি হওয়ার মুহূর্তেই নিজে থেকে চলে।\n\nকনস্ট্রাক্টরের নাম ক্লাসের নামের সমান, আর কোনো রিটার্ন টাইপ থাকে না, void-ও না।\n\nধাপে ধাপে: Car c(\"Kia\") একটা গাড়ি বানায় আর \"Kia\" দিয়ে কনস্ট্রাক্টর চালায়। কনস্ট্রাক্টর তা brand-এ রাখে। c.brand ছাপালে Kia দেখা যায়।"
        ),
        LessonPage(
            title = "Initializer lists",
            text = "There is a neater way to fill members: the initializer list. It sits between the constructor's parentheses and its body, after a colon.\n\nPoint(int a, int b) : x(a), y(b) {} reads as 'build x from a, build y from b, then run the body (which is empty here)'.\n\nThis sets the members at the moment they are born, instead of creating them empty and assigning afterwards. For some members, such as const ones, it is the only way.\n\nTrace: Point p(3, 4) makes x 3 and y 4, so the output is 3,4.",
            code = """
            class Point {
            public:
                int x, y;
                Point(int a, int b) : x(a), y(b) {}
            };

            int main() {
                Point p(3, 4);
                cout << p.x << "," << p.y;
            }
            // 3,4
            """.trimIndent(),
            titleBn = "ইনিশিয়ালাইজার লিস্ট",
            textBn = "মেম্বার ভরার একটা পরিপাটি উপায় আছে: ইনিশিয়ালাইজার লিস্ট (initializer list)। এটা কনস্ট্রাক্টরের বন্ধনী ও বডির মাঝখানে কোলনের পরে বসে।\n\nPoint(int a, int b) : x(a), y(b) {} এর অর্থ: x কে a থেকে বানাও, y কে b থেকে বানাও, তারপর বডি চালাও (এখানে বডি ফাঁকা)।\n\nএতে মেম্বার জন্মের মুহূর্তেই মান পায়, আগে খালি বানিয়ে পরে মান বসাতে হয় না। const এর মতো কিছু মেম্বারের জন্য এটাই একমাত্র উপায়।\n\nধাপে ধাপে: Point p(3, 4) x কে 3 আর y কে 4 করে, তাই আউটপুট 3,4।"
        ),
        LessonPage(
            title = "What is a destructor?",
            text = "The opposite of building is cleaning up. A destructor is a special method that runs automatically when an object is destroyed, for example when it goes out of scope at the closing brace. Think of switching off the lights as you leave a room.\n\nIts name is a tilde followed by the class name, like ~Demo(). It takes no parameters and has no return type.\n\nTrace of the program: d is created, so hello prints. Then inside prints. At the closing brace of main, d is destroyed, so bye prints.",
            code = """
            class Demo {
            public:
                Demo()  { cout << "hello\n"; }
                ~Demo() { cout << "bye\n"; }
            };

            int main() {
                Demo d;
                cout << "inside\n";
            }
            // hello
            // inside
            // bye
            """.trimIndent(),
            titleBn = "ডেস্ট্রাক্টর (destructor) কী?",
            textBn = "তৈরির উল্টো কাজ হলো গোছানো। ডেস্ট্রাক্টর এমন বিশেষ মেথড, যা অবজেক্ট ধ্বংস হওয়ার সময় নিজে থেকে চলে, যেমন বন্ধনী শেষ হয়ে স্কোপের বাইরে গেলে। ঘর ছাড়ার সময় বাতি নিভিয়ে দেওয়ার মতো।\n\nএর নাম টিল্ড (~) এবং ক্লাসের নাম, যেমন ~Demo()। এর কোনো প্যারামিটার বা রিটার্ন টাইপ থাকে না।\n\nপ্রোগ্রামটি ধাপে ধাপে: d তৈরি হলো, তাই hello ছাপা হলো। তারপর inside ছাপা হলো। main-এর শেষ বন্ধনীতে d ধ্বংস হয়, তাই bye ছাপা হয়।"
        ),
        LessonPage(
            title = "Order of destruction and recap",
            text = "When several objects live in the same block, they are destroyed in the reverse order of creation, like unstacking plates: the last one placed is the first one removed.\n\nCommon mistakes:\n1. Giving a constructor a return type.\n2. Defining your own constructor and then writing Tag t; with no arguments. Once you write one constructor, the automatic empty one disappears.\n3. Writing ~Tag(int x), because destructors never take parameters.\n\nRecap: the constructor runs at birth, the destructor at the end, use an initializer list to set members, and remember that destruction happens in reverse.",
            code = """
            class Tag {
            public:
                string n;
                Tag(string s) : n(s) { cout << "make " << n << "\n"; }
                ~Tag() { cout << "gone " << n << "\n"; }
            };

            int main() {
                Tag a("A");
                Tag b("B");
            }
            // make A
            // make B
            // gone B
            // gone A
            """.trimIndent(),
            titleBn = "ধ্বংসের ক্রম ও রিক্যাপ",
            textBn = "একই ব্লকে কয়েকটা অবজেক্ট থাকলে সেগুলো তৈরির উল্টো ক্রমে ধ্বংস হয়, যেমন থালা স্তূপ করে রাখলে সবার ওপরেরটা আগে তোলা হয়।\n\nসাধারণ ভুল:\n১. কনস্ট্রাক্টরে রিটার্ন টাইপ দেওয়া।\n২. নিজে একটা কনস্ট্রাক্টর লিখে তারপর আর্গুমেন্ট ছাড়া Tag t; লেখা। একটা কনস্ট্রাক্টর লিখলে স্বয়ংক্রিয় ফাঁকা কনস্ট্রাক্টরটা আর থাকে না।\n৩. ~Tag(int x) লেখা, কারণ ডেস্ট্রাক্টর কোনো প্যারামিটার নেয় না।\n\nরিক্যাপ: কনস্ট্রাক্টর জন্মের সময় চলে, ডেস্ট্রাক্টর শেষে, মেম্বারে মান বসাতে ইনিশিয়ালাইজার লিস্ট ব্যবহার করো, আর মনে রাখো ধ্বংস হয় উল্টো ক্রমে।"
        )
    ),
    "Encapsulation & const" to listOf(
        LessonPage(
            title = "What is encapsulation?",
            text = "Think of an ATM. You can press buttons to deposit or withdraw, but you cannot reach inside and grab the cash. The machine hides the dangerous parts and shows only safe buttons. That is encapsulation: keep the data private and offer controlled public methods.\n\nIn a class, private: members can only be used by the class's own methods. public: members can be used by anyone.\n\nWhy? It stops outside code from putting your object into a broken state, such as a negative balance.\n\nHere balance is private. Outsiders must go through deposit() and getBalance().",
            code = """
            class Account {
            private:
                int balance = 0;
            public:
                void deposit(int a) { balance += a; }
                int getBalance() const { return balance; }
            };
            """.trimIndent(),
            titleBn = "এনক্যাপসুলেশন (encapsulation) কী?",
            textBn = "একটা এটিএম মেশিনের কথা ভাবো। বোতাম টিপে টাকা জমা বা তোলা যায়, কিন্তু ভেতরে হাত ঢুকিয়ে নগদ তুলে নেওয়া যায় না। মেশিন ঝুঁকিপূর্ণ অংশ লুকিয়ে শুধু নিরাপদ বোতাম দেখায়। এটাই এনক্যাপসুলেশন: তথ্য private রাখো আর নিয়ন্ত্রিত public মেথড দাও।\n\nক্লাসে private: মেম্বার শুধু ক্লাসের নিজের মেথড ব্যবহার করতে পারে। public: মেম্বার যে কেউ ব্যবহার করতে পারে।\n\nকেন? এতে বাইরের কোড তোমার অবজেক্টকে ভাঙা অবস্থায় ফেলতে পারে না, যেমন ঋণাত্মক ব্যালেন্স।\n\nএখানে balance private। বাইরের কোডকে deposit() ও getBalance() দিয়েই যেতে হবে।"
        ),
        LessonPage(
            title = "Guarding data with methods",
            text = "Because outsiders must call your methods, the methods can check the rules first. A setter that rejects bad values is like a security guard at the door.\n\nTrace: a starts at 0. deposit(50) passes the check (50 > 0), so the balance becomes 50. deposit(-5) fails the check, so nothing happens. The final balance is 50.\n\nThe methods that read a value, like getBalance, are called getters. The ones that change it carefully are called setters. Together they are the public face of the class.",
            code = """
            class Account {
                int balance = 0;
            public:
                void deposit(int a) {
                    if (a > 0) balance += a;
                }
                int getBalance() const { return balance; }
            };

            int main() {
                Account a;
                a.deposit(50);
                a.deposit(-5);
                cout << a.getBalance();
            }
            // 50
            """.trimIndent(),
            titleBn = "মেথড দিয়ে তথ্য পাহারা দেওয়া",
            textBn = "বাইরের কোডকে যেহেতু তোমার মেথড ডাকতেই হয়, মেথড আগে নিয়ম যাচাই করে নিতে পারে। খারাপ মান ফিরিয়ে দেওয়া সেটার (setter) দরজার নিরাপত্তারক্ষীর মতো।\n\nধাপে ধাপে: a শুরুতে 0। deposit(50) যাচাই পার করে (50 > 0), তাই ব্যালেন্স হয় 50। deposit(-5) যাচাইয়ে আটকে যায়, তাই কিছুই হয় না। শেষ ব্যালেন্স 50।\n\nযে মেথড মান পড়ে, যেমন getBalance, তাদের বলে গেটার (getter)। যারা সাবধানে মান বদলায় তাদের বলে সেটার। দুটো মিলে ক্লাসের সর্বজনীন মুখ।"
        ),
        LessonPage(
            title = "The const keyword",
            text = "const means 'this will not change', and the compiler enforces the promise. It shows up in three handy places.\n\n1. const int MAX = 10; a value that is fixed.\n2. A const method, written with const after the parentheses, promises not to modify the object. Only such methods can be called on a read-only object.\n3. const string& s as a parameter: the function reads the original without copying it and cannot change it.\n\nTrace: print takes the account as a read-only reference. It can call getBalance() because that method is marked const.",
            code = """
            class Account {
                int balance = 20;
            public:
                int getBalance() const { return balance; }
            };

            void print(const Account& a) {
                cout << "Balance: " << a.getBalance();
            }

            int main() { Account x; print(x); }
            // Balance: 20
            """.trimIndent(),
            titleBn = "const কিওয়ার্ড",
            textBn = "const মানে এটা বদলাবে না, আর কম্পাইলার এই প্রতিশ্রুতি জোর করে মানায়। তিনটা সুবিধাজনক জায়গায় এটা দেখা যায়।\n\n১. const int MAX = 10; একটা স্থির মান।\n২. const মেথড, যেখানে বন্ধনীর পরে const লেখা হয়, প্রতিশ্রুতি দেয় অবজেক্ট বদলাবে না। শুধু এমন মেথডই শুধু-পড়া অবজেক্টে ডাকা যায়।\n৩. প্যারামিটার হিসেবে const string& s: ফাংশন কপি না করেই আসলটা পড়ে, কিন্তু বদলাতে পারে না।\n\nধাপে ধাপে: print অ্যাকাউন্টকে শুধু-পড়া রেফারেন্স হিসেবে নেয়। এটা getBalance() ডাকতে পারে কারণ ওই মেথড const চিহ্নিত।"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Typical problems:\n\n1. Reading a private member from main. The compiler says it is private. Add a getter instead of making the data public.\n2. Forgetting const on a getter. Then it cannot be called on a const object or through a const reference.\n3. Writing a setter that does no checking, which defeats the purpose.\n4. Trying to change a const variable.\n\nRecap: private hides data, public methods control access, getters read, setters validate, and const makes promises that the compiler checks for you.",
            code = """
            const int LIMIT = 3;
            cout << LIMIT * 2 << "\n";   // 6
            // LIMIT = 5;   error: LIMIT is const

            string name = "Ana";
            const string& ref = name;
            cout << ref.length();        // 3
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সংক্ষিপ্ত রিক্যাপ",
            textBn = "সাধারণ সমস্যা:\n\n১. main থেকে private মেম্বার পড়া। কম্পাইলার বলে এটা private। তথ্য public না করে একটা গেটার যোগ করো।\n২. গেটারে const ভুলে যাওয়া। তখন const অবজেক্টে বা const রেফারেন্সে এটা ডাকা যায় না।\n৩. এমন সেটার লেখা যা কোনো যাচাই করে না, তাতে আসল উদ্দেশ্যই নষ্ট।\n৪. const ভ্যারিয়েবল বদলানোর চেষ্টা।\n\nরিক্যাপ: private তথ্য লুকায়, public মেথড প্রবেশ নিয়ন্ত্রণ করে, গেটার পড়ে, সেটার যাচাই করে, আর const এমন প্রতিশ্রুতি দেয় যা কম্পাইলার তোমার জন্য পরীক্ষা করে।"
        )
    ),
    "Inheritance" to listOf(
        LessonPage(
            title = "What is inheritance?",
            text = "Children inherit features from their parents, such as eye colour, and then add their own. Classes can do the same. A child class (derived class) automatically gets everything from its parent class (base class) and may add new things.\n\nWhy? To avoid repeating yourself. Dogs and cats both eat, so write eat() once in Animal and let both inherit it.\n\nThe syntax is class Dog : public Animal. Read the colon as 'is a kind of'.\n\nTrace: d is a Dog. d.eat() works even though Dog has no eat of its own, because it came from Animal.",
            code = """
            class Animal {
            public:
                void eat() { cout << "eating\n"; }
            };
            class Dog : public Animal {
            public:
                void bark() { cout << "woof\n"; }
            };

            int main() { Dog d; d.eat(); d.bark(); }
            // eating
            // woof
            """.trimIndent(),
            titleBn = "ইনহেরিটেন্স (inheritance) কী?",
            textBn = "সন্তান বাবা-মায়ের কাছ থেকে চোখের রঙের মতো বৈশিষ্ট্য পায়, আবার নিজের কিছু যোগও করে। ক্লাসও তাই করতে পারে। চাইল্ড ক্লাস (derived class) তার প্যারেন্ট ক্লাস (base class) থেকে সবকিছু নিজে নিজেই পায় এবং নতুন কিছু যোগ করতে পারে।\n\nকেন? নিজেকে পুনরাবৃত্তি এড়াতে। কুকুর ও বিড়াল দুজনেই খায়, তাই eat() একবার Animal-এ লিখে দুজনকেই উত্তরাধিকার দাও।\n\nগঠনটা হলো class Dog : public Animal। কোলনকে পড়ো এভাবে: এক ধরনের।\n\nধাপে ধাপে: d একটা Dog। Dog-এর নিজের eat না থাকলেও d.eat() চলে, কারণ এটা Animal থেকে এসেছে।"
        ),
        LessonPage(
            title = "Constructors in a family",
            text = "When you build a child object, the parent part must be built first, because the child sits on top of it. Like building a house, the foundation comes before the roof.\n\nSo constructors run from the top of the family down: Base first, then Derived. Destructors run in the opposite order.\n\nTrace: creating one Derived object prints Base, then Derived.\n\nIf the parent constructor needs arguments, pass them from the child's initializer list, for example Derived() : Base(5) {}.",
            code = """
            class Base {
            public:
                Base() { cout << "Base\n"; }
            };
            class Derived : public Base {
            public:
                Derived() { cout << "Derived\n"; }
            };

            int main() { Derived d; }
            // Base
            // Derived
            """.trimIndent(),
            titleBn = "পরিবারে কনস্ট্রাক্টর",
            textBn = "চাইল্ড অবজেক্ট বানাতে হলে আগে প্যারেন্ট অংশ তৈরি হতে হয়, কারণ চাইল্ড তার ওপরেই দাঁড়িয়ে। বাড়ি বানানোর মতো: ছাদের আগে ভিত।\n\nতাই কনস্ট্রাক্টর পরিবারের ওপর থেকে নিচে চলে: আগে Base, তারপর Derived। ডেস্ট্রাক্টর চলে উল্টো ক্রমে।\n\nধাপে ধাপে: একটা Derived অবজেক্ট বানালে ছাপা হয় Base, তারপর Derived।\n\nপ্যারেন্টের কনস্ট্রাক্টরে আর্গুমেন্ট লাগলে চাইল্ডের ইনিশিয়ালাইজার লিস্ট থেকে পাঠাও, যেমন Derived() : Base(5) {}।"
        ),
        LessonPage(
            title = "Redefining a method",
            text = "A child can write its own version of a method that the parent already has. The child's version takes priority when you call it on a child object.\n\nYou can still reach the parent's version by writing its name with ::, like c.Animal::speak().\n\nTrace: c.speak() uses the Cat version and prints meow. c.Animal::speak() deliberately asks for the parent's version and prints the dots.\n\nNote that without the virtual keyword (next lessons), this choice is made by the variable's type, not by the real object.",
            code = """
            class Animal {
            public:
                void speak() { cout << "...\n"; }
            };
            class Cat : public Animal {
            public:
                void speak() { cout << "meow\n"; }
            };

            int main() { Cat c; c.speak(); c.Animal::speak(); }
            // meow
            // ...
            """.trimIndent(),
            titleBn = "মেথড নতুন করে লেখা",
            textBn = "প্যারেন্টের মেথড চাইল্ড নিজের মতো করে আবার লিখতে পারে। চাইল্ড অবজেক্টে ডাকলে চাইল্ডের সংস্করণই অগ্রাধিকার পায়।\n\nতবু প্যারেন্টের সংস্করণে পৌঁছাতে পারো নামের সঙ্গে :: লিখে, যেমন c.Animal::speak()।\n\nধাপে ধাপে: c.speak() Cat সংস্করণ ব্যবহার করে আর meow ছাপে। c.Animal::speak() ইচ্ছা করেই প্যারেন্টেরটা চায়, তাই তিনটা ডট ছাপে।\n\nমনে রাখো, virtual কিওয়ার্ড ছাড়া (পরের পাঠে আসছে) এই বাছাই হয় ভ্যারিয়েবলের টাইপ দেখে, আসল অবজেক্ট দেখে নয়।"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Slip-ups to avoid:\n\n1. Forgetting public in class Dog : public Animal. For a class, the default is private inheritance and outsiders cannot use the parent's methods.\n2. Using inheritance when the relation is not 'is a'. A Car has an Engine, it is not an Engine. Use a member variable instead.\n3. Expecting the child to see the parent's private members. Use protected: for members that children may use but outsiders may not.\n\nRecap: a child class inherits from a parent, the parent is built first, a child can redefine methods, and public after the colon keeps access open.",
            code = """
            class Animal {
            public:
                void eat() { cout << "eating"; }
            };
            class Dog : public Animal {};

            int main() {
                Dog d;
                d.eat();
            }
            // eating
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সংক্ষিপ্ত রিক্যাপ",
            textBn = "যেসব ভুল এড়াবে:\n\n১. class Dog : public Animal-এ public ভুলে যাওয়া। ক্লাসের ডিফল্ট হলো private ইনহেরিটেন্স, ফলে বাইরের কোড প্যারেন্টের মেথড ব্যবহার করতে পারে না।\n২. সম্পর্কটা এক ধরনের না হলেও ইনহেরিটেন্স ব্যবহার করা। Car-এর একটা Engine আছে, Car নিজে Engine নয়। তখন মেম্বার ভ্যারিয়েবল ব্যবহার করো।\n৩. চাইল্ড প্যারেন্টের private মেম্বার দেখতে পাবে ভাবা। চাইল্ড ব্যবহার করতে পারবে কিন্তু বাইরের কেউ পারবে না, এমন মেম্বারের জন্য protected: ব্যবহার করো।\n\nরিক্যাপ: চাইল্ড ক্লাস প্যারেন্ট থেকে উত্তরাধিকার পায়, প্যারেন্ট আগে তৈরি হয়, চাইল্ড মেথড নতুন করে লিখতে পারে, আর কোলনের পরে public প্রবেশ খোলা রাখে।"
        )
    ),
    "Polymorphism & virtual" to listOf(
        LessonPage(
            title = "What is polymorphism?",
            text = "Polymorphism means 'many forms'. Picture a TV remote with a Play button. The same button starts a movie on one device and a song on another. You press one button and each device does the right thing for itself.\n\nIn C++ this works with base-class pointers. A pointer of type Animal* can point to a Cat or a Dog. If the method is marked virtual, C++ looks at the real object at run time and calls the right version.\n\nTrace: a points to a Cat. Because speak is virtual, a->speak() runs the Cat version and prints meow, even though a is an Animal pointer.",
            code = """
            class Animal {
            public:
                virtual void speak() { cout << "...\n"; }
            };
            class Cat : public Animal {
            public:
                void speak() override { cout << "meow\n"; }
            };

            int main() { Cat c; Animal* a = &c; a->speak(); }
            // meow
            """.trimIndent(),
            titleBn = "পলিমরফিজম (polymorphism) কী?",
            textBn = "পলিমরফিজম মানে 'বহু রূপ'। টিভি রিমোটের Play বোতামের কথা ভাবো। একই বোতাম এক যন্ত্রে সিনেমা চালায়, আরেক যন্ত্রে গান। তুমি একটা বোতাম টেপো, আর প্রতিটি যন্ত্র নিজের মতো ঠিক কাজটা করে।\n\nC++-এ এটা কাজ করে বেস ক্লাসের পয়েন্টার দিয়ে। Animal* টাইপের পয়েন্টার Cat বা Dog-এর দিকে নির্দেশ করতে পারে। মেথড virtual হলে C++ চালানোর সময় আসল অবজেক্ট দেখে সঠিক সংস্করণ ডাকে।\n\nধাপে ধাপে: a একটা Cat-এর দিকে নির্দেশ করে। speak virtual, তাই a->speak() Cat সংস্করণ চালায় ও meow ছাপে, যদিও a একটা Animal পয়েন্টার।"
        ),
        LessonPage(
            title = "One loop, many behaviours",
            text = "The real payoff comes when you keep different objects in one list of base pointers. You can treat them all the same way, and each one behaves in its own style.\n\nTrace: zoo holds the addresses of a Cat and a Dog. The loop visits each pointer and calls speak(). The first call runs Cat::speak and the second runs Dog::speak.\n\nThe loop code never mentions Cat or Dog. You can add a Cow class tomorrow and this loop will work with it unchanged. That is why polymorphism makes programs easy to extend.\n\nThe word override after a method is optional but wise: the compiler warns you if it does not match a virtual method.",
            code = """
            class Animal { public: virtual void speak() { cout << "...\n"; } };
            class Cat : public Animal { public: void speak() override { cout << "meow\n"; } };
            class Dog : public Animal { public: void speak() override { cout << "woof\n"; } };

            int main() {
                Cat c; Dog d;
                Animal* zoo[2] = {&c, &d};
                for (Animal* a : zoo) a->speak();
            }
            // meow
            // woof
            """.trimIndent(),
            titleBn = "একটা লুপ, অনেক আচরণ",
            textBn = "আসল লাভ বোঝা যায় যখন ভিন্ন ভিন্ন অবজেক্ট বেস পয়েন্টারের একটা তালিকায় রাখি। সবাইকে একইভাবে সামলানো যায়, আর প্রত্যেকে নিজের ঢঙে আচরণ করে।\n\nধাপে ধাপে: zoo-তে একটা Cat ও একটা Dog-এর ঠিকানা আছে। লুপ প্রতিটি পয়েন্টারে গিয়ে speak() ডাকে। প্রথম ডাকে Cat::speak চলে আর দ্বিতীয়বার Dog::speak।\n\nলুপের কোডে Cat বা Dog-এর নাম একবারও নেই। কাল একটা Cow ক্লাস যোগ করলেও এই লুপ না বদলেই কাজ করবে। এ কারণেই পলিমরফিজম প্রোগ্রাম বাড়ানো সহজ করে।\n\nমেথডের পরে override লেখা ঐচ্ছিক কিন্তু বুদ্ধিমানের কাজ: virtual মেথডের সঙ্গে না মিললে কম্পাইলার সতর্ক করে।"
        ),
        LessonPage(
            title = "Abstract classes",
            text = "Sometimes the base class is only an idea. 'Shape' is not a real thing you can draw, but circles and squares are. You can force children to supply the details by writing = 0 after a virtual method. That makes it a pure virtual method, and the class becomes abstract.\n\nYou cannot create an object of an abstract class. It is a contract: every child must fill in the missing method.\n\nTrace: Square(3) stores side 3. Through a Shape pointer, p->area() runs the Square version and returns 3 * 3 = 9.",
            code = """
            class Shape {
            public:
                virtual double area() = 0;
            };
            class Square : public Shape {
            public:
                double s;
                Square(double x) : s(x) {}
                double area() override { return s * s; }
            };

            int main() { Square sq(3); Shape* p = &sq; cout << p->area(); }
            // 9
            """.trimIndent(),
            titleBn = "অ্যাবস্ট্রাক্ট ক্লাস",
            textBn = "কখনো বেস ক্লাস শুধুই একটা ধারণা। 'Shape' এমন কোনো বাস্তব জিনিস নয় যা আঁকা যায়, কিন্তু বৃত্ত আর বর্গ আঁকা যায়। virtual মেথডের পরে = 0 লিখে চাইল্ডদের খুঁটিনাটি দিতে বাধ্য করা যায়। একে বলে pure virtual মেথড, আর ক্লাসটি হয়ে যায় অ্যাবস্ট্রাক্ট (abstract)।\n\nঅ্যাবস্ট্রাক্ট ক্লাসের অবজেক্ট বানানো যায় না। এটা একটা চুক্তি: প্রতিটি চাইল্ডকে বাদ পড়া মেথড পূরণ করতে হবে।\n\nধাপে ধাপে: Square(3) বাহু রাখে 3। Shape পয়েন্টারের মধ্য দিয়ে p->area() Square সংস্করণ চালায় এবং 3 * 3 = 9 ফেরত দেয়।"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Typical errors:\n\n1. Forgetting virtual. Without it, a base pointer always calls the base version and you silently get the wrong behaviour.\n2. Forgetting a virtual destructor. If you delete a child through a base pointer and the destructor is not virtual, the child's cleanup is skipped.\n3. Passing objects by value. A Cat copied into an Animal loses its cat parts (called slicing). Pass pointers or references.\n4. Trying to create an object of an abstract class.\n\nRecap: virtual lets the real object decide, base pointers hold different children, = 0 makes an abstract class, and a base class should have a virtual destructor.",
            code = """
            class Base {
            public:
                virtual ~Base() { cout << "~Base\n"; }
            };
            class Derived : public Base {
            public:
                ~Derived() { cout << "~Derived\n"; }
            };

            int main() { Base* p = new Derived; delete p; }
            // ~Derived
            // ~Base
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সংক্ষিপ্ত রিক্যাপ",
            textBn = "সাধারণ ভুল:\n\n১. virtual ভুলে যাওয়া। এটা না থাকলে বেস পয়েন্টার সবসময় বেসের সংস্করণ ডাকে, আর চুপচাপ ভুল আচরণ পাও।\n২. virtual ডেস্ট্রাক্টর ভুলে যাওয়া। বেস পয়েন্টার দিয়ে চাইল্ড delete করার সময় ডেস্ট্রাক্টর virtual না হলে চাইল্ডের পরিষ্কার-পরিচ্ছন্নতা বাদ পড়ে।\n৩. অবজেক্ট মান দিয়ে পাঠানো। Cat কে Animal-এ কপি করলে বিড়ালের অংশগুলো হারায় (একে বলে slicing)। পয়েন্টার বা রেফারেন্স পাঠাও।\n৪. অ্যাবস্ট্রাক্ট ক্লাসের অবজেক্ট বানাতে চাওয়া।\n\nরিক্যাপ: virtual আসল অবজেক্টকে সিদ্ধান্ত নিতে দেয়, বেস পয়েন্টার ভিন্ন ভিন্ন চাইল্ড ধরে, = 0 অ্যাবস্ট্রাক্ট ক্লাস বানায়, আর বেস ক্লাসের ডেস্ট্রাক্টর virtual হওয়া উচিত।"
        )
    )
)
