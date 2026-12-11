package com.cracked.app

internal val PAGES_CPP_3: Map<String, List<LessonPage>> = mapOf(
    "Operator Overloading" to listOf(
        LessonPage(
            title = "What is operator overloading?",
            text = "You already know that + adds numbers. But what should + mean for two arrows on a map, or two amounts of money? Operator overloading lets you teach C++ what an operator means for your own types.\n\nThink of the word 'run'. It means different things for a person, a program and a tap. The word stays the same, and the meaning depends on who it is applied to.\n\nYou write a function named operator+ (or operator==, and so on). Then a + b becomes a friendly way to call it.\n\nTrace: adding (1,2) and (3,4) adds x with x and y with y, giving (4,6).",
            code = """
            struct Vec { int x, y; };

            Vec operator+(Vec a, Vec b) {
                return {a.x + b.x, a.y + b.y};
            }

            int main() {
                Vec c = Vec{1, 2} + Vec{3, 4};
                cout << c.x << "," << c.y;
            }
            // 4,6
            """.trimIndent(),
            titleBn = "অপারেটর ওভারলোডিং কী?",
            textBn = "তুমি জানো + সংখ্যা যোগ করে। কিন্তু মানচিত্রে দুটো তীর বা দুই পরিমাণ টাকার জন্য + এর মানে কী হবে? অপারেটর ওভারলোডিং (operator overloading) তোমার নিজের টাইপের জন্য অপারেটরের মানে C++ কে শেখাতে দেয়।\n\n'দৌড়ানো' শব্দটা ভাবো। মানুষ, প্রোগ্রাম আর কলের জন্য এর মানে আলাদা। শব্দ একই থাকে, মানে নির্ভর করে কার ওপর প্রয়োগ হচ্ছে।\n\nতুমি operator+ (বা operator==, ইত্যাদি) নামে একটা ফাংশন লেখো। তারপর a + b ওই ফাংশন ডাকার সহজ উপায় হয়ে যায়।\n\nধাপে ধাপে: (1,2) ও (3,4) যোগ করলে x এর সঙ্গে x আর y এর সঙ্গে y যোগ হয়ে (4,6) পাওয়া যায়।"
        ),
        LessonPage(
            title = "Printing with operator<<",
            text = "Wouldn't it be nice to write cout << v and see your object printed? You can, by overloading <<.\n\nThe function takes the output stream and your object. It writes into the stream, then returns the stream itself, so that chains like cout << a << b keep working. That is why the stream is taken and returned by reference (ostream&).\n\nTrace: cout << Vec{1, 2} calls our function with o being cout. It writes the parts one after another, producing (1, 2), and hands cout back.",
            code = """
            struct Vec { int x, y; };

            ostream& operator<<(ostream& o, const Vec& v) {
                return o << "(" << v.x << ", " << v.y << ")";
            }

            int main() {
                cout << Vec{1, 2} << " and " << Vec{5, 6};
            }
            // (1, 2) and (5, 6)
            """.trimIndent(),
            titleBn = "operator<< দিয়ে ছাপানো",
            textBn = "cout << v লিখলেই যদি তোমার অবজেক্ট ছাপা হয়ে যেত, কত ভালো হতো! << ওভারলোড করে সেটা সম্ভব।\n\nফাংশন আউটপুট স্ট্রিম আর তোমার অবজেক্ট নেয়। স্ট্রিমে লিখে সে স্ট্রিমটাই ফেরত দেয়, যাতে cout << a << b এর মতো শিকল কাজ করে। এ কারণেই স্ট্রিম রেফারেন্সে (ostream&) নেওয়া ও ফেরত দেওয়া হয়।\n\nধাপে ধাপে: cout << Vec{1, 2} আমাদের ফাংশন ডাকে, যেখানে o হলো cout। সে অংশগুলো একে একে লিখে (1, 2) ছাপে এবং cout ফেরত দেয়।"
        ),
        LessonPage(
            title = "Comparing and member operators",
            text = "Comparison operators like == follow the same recipe: return a bool. Two vectors are equal when both x and y match.\n\nOperators can also be written inside the class as members. Then the left-hand object is the one the operator works on, available as this. A classic example is ++, which changes the object itself and returns a reference to it.\n\nTrace: ++c is called twice and n goes from 0 to 2. The == test of two equal vectors gives true (we print it with boolalpha).",
            code = """
            struct Vec { int x, y; };
            bool operator==(Vec a, Vec b) {
                return a.x == b.x && a.y == b.y;
            }
            struct Counter {
                int n = 0;
                Counter& operator++() { ++n; return *this; }
            };

            int main() {
                Counter c; ++c; ++c;
                cout << boolalpha << (Vec{1, 2} == Vec{1, 2}) << " " << c.n;
            }
            // true 2
            """.trimIndent(),
            titleBn = "তুলনা ও মেম্বার অপারেটর",
            textBn = "== এর মতো তুলনার অপারেটরও একই রেসিপি মানে: bool ফেরত দাও। দুটো ভেক্টর সমান হয় যখন x ও y দুটোই মেলে।\n\nঅপারেটর ক্লাসের ভেতরে মেম্বার হিসেবেও লেখা যায়। তখন বাঁ দিকের অবজেক্টটাই সেই অবজেক্ট যার ওপর অপারেটর কাজ করে, আর সেটা this নামে পাওয়া যায়। একটা চেনা উদাহরণ ++, যা অবজেক্টকেই বদলায় এবং তার রেফারেন্স ফেরত দেয়।\n\nধাপে ধাপে: ++c দুবার ডাকা হয় আর n 0 থেকে 2 হয়। দুটো সমান ভেক্টরের == পরীক্ষা true দেয় (boolalpha দিয়ে আমরা তা লিখে দেখাই)।"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Handy rules:\n\n1. Keep the meaning natural. + should add, not subtract. Surprising operators confuse everyone, including future you.\n2. Return a reference from << so chaining works. If you return nothing, cout << a << b fails.\n3. Take big objects as const references to avoid copies.\n4. You cannot invent new operators, such as **, and some operators cannot be overloaded at all, such as ::.\n5. Do not overload things just because you can. A plain named method like add() is sometimes clearer.\n\nRecap: operator+ and friends are just functions with special names, which make your types feel built in.",
            code = """
            struct Money { int taka; };

            Money operator+(Money a, Money b) {
                return {a.taka + b.taka};
            }

            int main() {
                Money m = Money{50} + Money{25};
                cout << m.taka;
            }
            // 75
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সংক্ষিপ্ত রিক্যাপ",
            textBn = "কাজের কিছু নিয়ম:\n\n১. মানে স্বাভাবিক রাখো। + যোগ করবে, বিয়োগ নয়। অদ্ভুত অপারেটর সবাইকে, ভবিষ্যতের তোমাকেও, বিভ্রান্ত করে।\n২. << থেকে রেফারেন্স ফেরত দাও, যাতে শিকল কাজ করে। কিছু ফেরত না দিলে cout << a << b ব্যর্থ হয়।\n৩. বড় অবজেক্ট const রেফারেন্সে নাও, কপি এড়াতে।\n৪. ** এর মতো নতুন অপারেটর বানানো যায় না, আর :: এর মতো কিছু অপারেটর একেবারেই ওভারলোড করা যায় না।\n৫. পারো বলেই ওভারলোড কোরো না। কখনো add() এর মতো সাধারণ নামের মেথডই বেশি স্পষ্ট।\n\nরিক্যাপ: operator+ ও তার সঙ্গীরা বিশেষ নামের ফাংশন মাত্র, যা তোমার টাইপকে বিল্ট-ইন টাইপের মতো অনুভূত করায়।"
        )
    ),
    "Templates" to listOf(
        LessonPage(
            title = "What is a template?",
            text = "Imagine a cookie cutter. The shape is fixed, but you can use it on chocolate dough or ginger dough. A template is a cookie cutter for code: one function that works for many types.\n\nWithout it, you would write biggest for int, again for double, again for string. With it, you write once and use T as a stand-in for 'some type'.\n\nTrace: biggest(3, 7) makes the compiler build an int version and returns 7. biggest(2.5, 1.5) builds a double version and returns 2.5.",
            code = """
            template <typename T>
            T biggest(T a, T b) {
                return a > b ? a : b;
            }

            int main() {
                cout << biggest(3, 7) << " " << biggest(2.5, 1.5);
            }
            // 7 2.5
            """.trimIndent(),
            titleBn = "টেমপ্লেট (template) কী?",
            textBn = "একটা কুকি কাটারের কথা ভাবো। আকার স্থির, কিন্তু চকলেট ময়দা বা আদা ময়দা, দুটোতেই ব্যবহার করা যায়। টেমপ্লেট কোডের কুকি কাটার: একটা ফাংশন, যা অনেক টাইপের জন্য কাজ করে।\n\nএটা ছাড়া biggest int-এর জন্য, আবার double-এর জন্য, আবার string-এর জন্য লিখতে হতো। টেমপ্লেটে একবার লিখলেই হয়, আর T হয় 'কোনো একটা টাইপ' এর বদলি নাম।\n\nধাপে ধাপে: biggest(3, 7) কম্পাইলারকে int সংস্করণ বানাতে বলে এবং 7 ফেরত দেয়। biggest(2.5, 1.5) double সংস্করণ বানিয়ে 2.5 ফেরত দেয়।"
        ),
        LessonPage(
            title = "How T gets decided",
            text = "The compiler works out T from the arguments you pass. Both must agree. biggest(3, 2.5) is a problem, because 3 is an int and 2.5 is a double, so T cannot be both.\n\nYou can settle the argument by naming the type yourself inside angle brackets: biggest<double>(3, 2.5). The 3 is then converted to 3.0 and the comparison works.\n\nTrace: T is double, 3 becomes 3.0, 3.0 > 2.5 is true, so the answer is 3.\n\nThe compiler actually writes a separate real function for each type you use. This costs you nothing when the program runs.",
            code = """
            template <typename T>
            T biggest(T a, T b) {
                return a > b ? a : b;
            }

            int main() {
                cout << biggest<double>(3, 2.5) << " ";
                cout << biggest<string>("apple", "pear");
            }
            // 3 pear
            """.trimIndent(),
            titleBn = "T কীভাবে ঠিক হয়",
            textBn = "তুমি যে আর্গুমেন্ট পাঠাও তা দেখে কম্পাইলার T বুঝে নেয়। দুটোকে একমত হতে হয়। biggest(3, 2.5) সমস্যার, কারণ 3 একটা int আর 2.5 একটা double, T একসঙ্গে দুটো হতে পারে না।\n\nকোণা বন্ধনীতে নিজে টাইপের নাম দিয়ে ঝগড়া মিটিয়ে দিতে পারো: biggest<double>(3, 2.5)। তখন 3 রূপান্তরিত হয়ে 3.0 হয় আর তুলনা কাজ করে।\n\nধাপে ধাপে: T হলো double, 3 হয় 3.0, 3.0 > 2.5 সত্য, তাই উত্তর 3।\n\nকম্পাইলার আসলে ব্যবহৃত প্রতিটি টাইপের জন্য আলাদা আসল ফাংশন লিখে নেয়। প্রোগ্রাম চালানোর সময় এতে কোনো বাড়তি খরচ নেই।"
        ),
        LessonPage(
            title = "Class templates",
            text = "Classes can be templates too. You have already used one: vector<int> is the vector class template with T set to int.\n\nYou write template <typename T> above the class, and use T for the member types. When you create an object, you fill in the type in angle brackets.\n\nTrace: Box<int> a{5} is a box holding an int. Box<string> b{\"hi\"} is a different box type holding text. Each show() prints its own value.",
            code = """
            template <typename T>
            struct Box {
                T value;
                void show() { cout << "Box: " << value << "\n"; }
            };

            int main() {
                Box<int> a{5};
                Box<string> b{"hi"};
                a.show();
                b.show();
            }
            // Box: 5
            // Box: hi
            """.trimIndent(),
            titleBn = "ক্লাস টেমপ্লেট",
            textBn = "ক্লাসও টেমপ্লেট হতে পারে। তুমি আগেই একটা ব্যবহার করেছ: vector<int> হলো vector ক্লাস টেমপ্লেট, যেখানে T কে int ধরা হয়েছে।\n\nক্লাসের ওপরে template <typename T> লেখো আর মেম্বারের টাইপের জায়গায় T ব্যবহার করো। অবজেক্ট বানানোর সময় কোণা বন্ধনীতে টাইপ বসিয়ে দাও।\n\nধাপে ধাপে: Box<int> a{5} হলো int রাখা একটা বাক্স। Box<string> b{\"hi\"} আলাদা টাইপের বাক্স, যা লেখা রাখে। প্রতিটি show() নিজের মান ছাপে।"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Things that trip people up:\n\n1. Mixed argument types, like biggest(3, 2.5), without naming T.\n2. Using an operation the type does not have. biggest on a type without > fails to compile, and the error message can look long and scary. Read the first line, it usually tells the story.\n3. Forgetting the angle brackets for class templates: write Box<int>, not Box.\n4. Putting template code in a .cpp file instead of a header. The compiler needs to see the whole template to build copies.\n\nRecap: a template is a cookie cutter, T stands for a type, the compiler builds a real version per type, and pair, vector and map are all templates.",
            code = """
            pair<string, int> p{"age", 20};
            cout << p.first << " " << p.second << "\n";

            vector<double> v = {1.5, 2.5};
            cout << v[1];
            // age 20
            // 2.5
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সংক্ষিপ্ত রিক্যাপ",
            textBn = "যেসব জায়গায় লোকে হোঁচট খায়:\n\n১. T না বলে biggest(3, 2.5) এর মতো মিশ্র আর্গুমেন্ট টাইপ দেওয়া।\n২. টাইপে নেই এমন কাজ ব্যবহার করা। > না থাকা টাইপে biggest কম্পাইল হয় না, আর ত্রুটির বার্তা লম্বা ও ভয়ানক দেখাতে পারে। প্রথম লাইনটা পড়ো, সেখানেই সাধারণত গল্পটা থাকে।\n৩. ক্লাস টেমপ্লেটে কোণা বন্ধনী ভুলে যাওয়া: লেখো Box<int>, Box নয়।\n৪. টেমপ্লেটের কোড .cpp ফাইলে রাখা, হেডারে নয়। কপি বানাতে কম্পাইলারকে পুরো টেমপ্লেট দেখতে হয়।\n\nরিক্যাপ: টেমপ্লেট কুকি কাটার, T একটা টাইপের প্রতিনিধি, কম্পাইলার প্রতি টাইপের জন্য আসল সংস্করণ বানায়, আর pair, vector ও map সবই টেমপ্লেট।"
        )
    ),
    "STL: map, set & algorithms" to listOf(
        LessonPage(
            title = "What is the STL?",
            text = "The Standard Template Library (STL) is a free toolbox that comes with C++. Instead of building common data structures yourself, you pick a ready-made one. You have met vector already. Now meet two more.\n\nA map is like a dictionary or a phone book: you look up a key (a name) and get a value (a number). Keys are kept in sorted order.\n\nYou need #include <map>. The type is written map<KeyType, ValueType>. Square brackets read or write an entry.\n\nTrace: we store Ana's age 20 and Bo's age 25. Looking up age[\"Ana\"] gives 20, and size() says there are 2 entries.",
            code = """
            map<string, int> age;
            age["Ana"] = 20;
            age["Bo"] = 25;
            cout << age["Ana"] << " " << age.size();
            // 20 2
            """.trimIndent(),
            titleBn = "STL কী?",
            textBn = "স্ট্যান্ডার্ড টেমপ্লেট লাইব্রেরি (STL) C++ এর সঙ্গে আসা একটা বিনা মূল্যের টুলবক্স। চেনা ডেটা স্ট্রাকচার নিজে বানানোর বদলে তৈরি একটা তুলে নাও। vector তো আগেই দেখেছ। এবার আরও দুটো দেখো।\n\nmap হলো অভিধান বা ফোনবইয়ের মতো: একটা কী (key, যেমন নাম) দিয়ে খুঁজলে মান (value, যেমন নম্বর) পাওয়া যায়। কী গুলো সাজানো ক্রমে থাকে।\n\nএর জন্য #include <map> লাগে। টাইপ লেখা হয় map<KeyType, ValueType> ভাবে। বর্গ বন্ধনী দিয়ে এন্ট্রি পড়া বা লেখা হয়।\n\nধাপে ধাপে: আমরা Ana-র বয়স 20 আর Bo-র 25 রাখি। age[\"Ana\"] খুঁজলে 20 মেলে, আর size() বলে এন্ট্রি আছে 2টি।"
        ),
        LessonPage(
            title = "Walking through a map",
            text = "A range-based for loop visits every entry. Each entry is a pair with two parts: first is the key and second is the value. auto saves you from typing the long pair type.\n\nBecause a map keeps keys sorted, the order you see is alphabetical, not the order you inserted.\n\nTrace: we insert Zed first and Amy second. The loop still prints Amy before Zed, because A comes before Z.",
            code = """
            map<string, int> m = {{"Zed", 1}, {"Amy", 2}};
            for (auto& p : m) {
                cout << p.first << "=" << p.second << "\n";
            }
            // Amy=2
            // Zed=1
            """.trimIndent(),
            titleBn = "map-এর ভেতর দিয়ে হাঁটা",
            textBn = "রেঞ্জ-ভিত্তিক for লুপ প্রতিটি এন্ট্রি দেখে। প্রতিটি এন্ট্রি একটা জোড় (pair), যার দুই অংশ: first হলো কী আর second হলো মান। লম্বা pair টাইপ লেখার ঝামেলা auto বাঁচিয়ে দেয়।\n\nmap কী গুলো সাজিয়ে রাখে বলে যে ক্রম দেখো তা বর্ণানুক্রমিক, যে ক্রমে ঢুকিয়েছ সে ক্রম নয়।\n\nধাপে ধাপে: আমরা আগে Zed আর পরে Amy ঢোকাই। তবু লুপ Zed-এর আগে Amy ছাপে, কারণ A আসে Z-এর আগে।"
        ),
        LessonPage(
            title = "set: unique and sorted",
            text = "A set is a bag that keeps each value only once, and keeps them sorted. It is perfect for removing duplicates or asking 'have I seen this before?'.\n\nYou need #include <set>. Insert with insert(x) or give a starting list. Duplicates are quietly ignored.\n\nTrace: the starting list is 3, 1, 3, 2. The second 3 is dropped, leaving three values, printed in sorted order: 1 2 3. count(x) tells whether x is inside, giving 1 for yes and 0 for no.",
            code = """
            set<int> s = {3, 1, 3, 2};
            cout << s.size() << ": ";
            for (int x : s) cout << x << " ";
            cout << s.count(2) << s.count(9);
            // 3: 1 2 3 10
            """.trimIndent(),
            titleBn = "set: অনন্য ও সাজানো",
            textBn = "set হলো এমন একটা থলি, যা প্রতিটি মান একবারই রাখে এবং সাজিয়ে রাখে। ডুপ্লিকেট বাদ দিতে বা 'এটা আগে দেখেছি কি?' জানতে একদম উপযুক্ত।\n\nএর জন্য #include <set> লাগে। insert(x) দিয়ে ঢোকাও বা শুরুর তালিকা দাও। ডুপ্লিকেট চুপচাপ উপেক্ষা করা হয়।\n\nধাপে ধাপে: শুরুর তালিকা 3, 1, 3, 2। দ্বিতীয় 3 বাদ পড়ে, থাকে তিনটা মান, যা সাজানো ক্রমে ছাপা হয়: 1 2 3। count(x) বলে x ভেতরে আছে কি না, থাকলে 1 আর না থাকলে 0।"
        ),
        LessonPage(
            title = "Algorithms: sort, count, find",
            text = "The <algorithm> header holds ready-made actions that work on any container. They take a start and an end position, written v.begin() and v.end().\n\nsort(first, last) puts items in ascending order.\ncount(first, last, x) counts how many items equal x.\nfind(first, last, x) looks for x and returns its position, or v.end() if it is missing.\nreverse(first, last) flips the order.\n\nTrace: v is 4, 1, 3, 3. After sort it is 1 3 3 4. Counting the 3s gives 2.",
            code = """
            vector<int> v = {4, 1, 3, 3};
            sort(v.begin(), v.end());
            for (int x : v) cout << x << " ";
            cout << "| " << count(v.begin(), v.end(), 3);
            // 1 3 3 4 | 2
            """.trimIndent(),
            titleBn = "অ্যালগরিদম: sort, count, find",
            textBn = "<algorithm> হেডারে তৈরি কাজ আছে, যা যেকোনো কন্টেইনারে চলে। এগুলো শুরু আর শেষের অবস্থান নেয়, যা লেখা হয় v.begin() ও v.end() দিয়ে।\n\nsort(first, last) আইটেম ছোট থেকে বড় সাজায়।\ncount(first, last, x) কয়টা আইটেম x এর সমান তা গোনে।\nfind(first, last, x) x খোঁজে এবং তার অবস্থান ফেরত দেয়, না পেলে v.end()।\nreverse(first, last) ক্রম উল্টে দেয়।\n\nধাপে ধাপে: v হলো 4, 1, 3, 3। sort-এর পরে হয় 1 3 3 4। 3 গুনলে পাওয়া যায় 2।"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Beware of these:\n\n1. map[] inserts. Reading m[\"x\"] for a missing key quietly creates it with value 0. Use m.count(\"x\") or m.find(\"x\") to check without adding.\n2. Expecting a set or map to keep insertion order. They sort.\n3. Passing only the container to sort, like sort(v). Give two positions: sort(v.begin(), v.end()).\n4. Forgetting #include <algorithm>.\n\nRecap: map pairs keys with values, set keeps unique sorted values, and algorithms like sort, count and find work on begin and end positions.",
            code = """
            map<string, int> m;
            cout << m["x"] << " " << m.size() << " ";
            cout << m.count("y") << " " << m.size();
            // 0 1 0 1
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সংক্ষিপ্ত রিক্যাপ",
            textBn = "এগুলো থেকে সাবধান:\n\n১. map[] এন্ট্রি ঢোকায়। না থাকা কী m[\"x\"] পড়লেই চুপচাপ সেটা মান 0 দিয়ে তৈরি হয়ে যায়। যোগ না করে দেখতে m.count(\"x\") বা m.find(\"x\") ব্যবহার করো।\n২. set বা map ঢোকানোর ক্রম রাখবে ভাবা। এরা সাজায়।\n৩. sort-এ শুধু কন্টেইনার দেওয়া, যেমন sort(v)। দুটো অবস্থান দাও: sort(v.begin(), v.end())।\n৪. #include <algorithm> ভুলে যাওয়া।\n\nরিক্যাপ: map কী ও মান জোড়া লাগায়, set অনন্য সাজানো মান রাখে, আর sort, count ও find এর মতো অ্যালগরিদম begin ও end অবস্থান নিয়ে কাজ করে।"
        )
    ),
    "Exceptions" to listOf(
        LessonPage(
            title = "What is an exception?",
            text = "Sometimes something goes wrong that the code cannot fix on the spot, like dividing by zero or opening a missing file. An exception is a way to raise a flag and jump straight to code that knows how to handle it.\n\nThink of a fire alarm. Whoever notices the fire pulls the alarm (throw), and the people in charge (catch) take over, without everyone in between having to pass the message along.\n\nYou wrap risky code in a try block. throw raises the problem. A catch block right after it handles it.\n\nTrace: start prints, throw 1 jumps out at once, never is skipped, and the catch prints caught 1.",
            code = """
            try {
                cout << "start\n";
                throw 1;
                cout << "never\n";
            } catch (int code) {
                cout << "caught " << code << "\n";
            }
            // start
            // caught 1
            """.trimIndent(),
            titleBn = "এক্সসেপশন (exception) কী?",
            textBn = "কখনো এমন কিছু ভুল হয়, যা কোড সঙ্গে সঙ্গে ঠিক করতে পারে না, যেমন শূন্য দিয়ে ভাগ বা না থাকা ফাইল খোলা। এক্সসেপশন হলো একটা পতাকা তুলে সোজা সেই কোডে লাফ দেওয়ার উপায়, যে জানে কীভাবে সামলাতে হয়।\n\nফায়ার অ্যালার্মের কথা ভাবো। যে আগুন দেখল সে অ্যালার্ম বাজায় (throw), আর দায়িত্বে থাকা লোকেরা (catch) সামলে নেয়। মাঝের সবাইকে খবর এগিয়ে দিতে হয় না।\n\nঝুঁকিপূর্ণ কোড try ব্লকে রাখো। throw সমস্যা তোলে। ঠিক পরের catch ব্লক তা সামলায়।\n\nধাপে ধাপে: start ছাপা হয়, throw 1 সঙ্গে সঙ্গে বেরিয়ে যায়, never বাদ পড়ে, আর catch ছাপে caught 1।"
        ),
        LessonPage(
            title = "Throwing real errors",
            text = "Throwing a plain number works, but a descriptive error is friendlier. The standard library offers runtime_error, which carries a message you can read later with what().\n\nA function can throw when its input makes no sense, and the caller decides what to do about it.\n\nTrace: divide(6, 0) sees b is 0 and throws before doing any division. The catch receives the error as e and prints its message.\n\nCatch by const reference (const exception& e). It avoids a copy and also catches all the standard error types in one go.",
            code = """
            double divide(int a, int b) {
                if (b == 0) throw runtime_error("divide by zero");
                return (double)a / b;
            }

            int main() {
                try { cout << divide(6, 0); }
                catch (const exception& e) { cout << "Error: " << e.what(); }
            }
            // Error: divide by zero
            """.trimIndent(),
            titleBn = "আসল ত্রুটি ছোঁড়া",
            textBn = "একটা সাধারণ সংখ্যা ছুঁড়লেও কাজ হয়, কিন্তু বর্ণনামূলক ত্রুটি অনেক বেশি বন্ধুসুলভ। স্ট্যান্ডার্ড লাইব্রেরি runtime_error দেয়, যা একটা বার্তা বহন করে, পরে what() দিয়ে যা পড়া যায়।\n\nইনপুট অর্থহীন হলে ফাংশন throw করতে পারে, আর কী করা হবে তা ঠিক করে যে ডেকেছে সে।\n\nধাপে ধাপে: divide(6, 0) দেখে b হলো 0, তাই ভাগ করার আগেই throw করে। catch ত্রুটিটা e নামে পায় আর তার বার্তা ছাপে।\n\nconst রেফারেন্সে ধরো (const exception& e)। এতে কপি এড়ানো যায়, আবার এক ধাক্কায় সব স্ট্যান্ডার্ড ত্রুটির ধরনও ধরা পড়ে।"
        ),
        LessonPage(
            title = "Several catches and catch-all",
            text = "You can stack several catch blocks after one try. C++ checks them from top to bottom and runs the first one that matches. Put the specific ones first and the general ones last.\n\ncatch (...) with three dots matches anything at all. It is a last-resort safety net.\n\nMany library tools throw by themselves. vector's at() throws out_of_range when the index is bad.\n\nTrace: v has two items, so v.at(5) throws out_of_range. The first catch matches it, the catch-all is skipped.",
            code = """
            try {
                vector<int> v(2);
                v.at(5);
            } catch (const out_of_range& e) {
                cout << "out of range";
            } catch (...) {
                cout << "something else";
            }
            // out of range
            """.trimIndent(),
            titleBn = "একাধিক catch ও সব-ধরা catch",
            textBn = "একটা try-এর পরে কয়েকটা catch ব্লক সাজানো যায়। C++ ওপর থেকে নিচে দেখে এবং প্রথম যেটা মেলে সেটা চালায়। নির্দিষ্টগুলো আগে আর সাধারণগুলো শেষে রাখো।\n\nতিন ডটের catch (...) সবকিছুর সঙ্গে মেলে। এটা শেষ ভরসার নিরাপত্তা জাল।\n\nলাইব্রেরির অনেক টুল নিজেই throw করে। ইনডেক্স খারাপ হলে vector-এর at() out_of_range ছোঁড়ে।\n\nধাপে ধাপে: v-তে দুটো আইটেম, তাই v.at(5) out_of_range ছোঁড়ে। প্রথম catch মেলে, আর সব-ধরা catch বাদ পড়ে।"
        ),
        LessonPage(
            title = "Cleanup, mistakes and recap",
            text = "When an exception flies out of a function, C++ unwinds the stack: it leaves each function in turn and destroys local objects on the way, so their destructors still run. That is how cleanup stays safe.\n\nTrace: risky() creates a Guard, then throws. While leaving, the Guard is destroyed and prints cleanup. Then main's catch prints boom.\n\nMistakes: catching by value, using exceptions for normal flow such as ending a loop, and writing an empty catch block that hides real problems.\n\nRecap: try holds risky code, throw raises the problem, catch handles it, catch by const reference, and order catches from specific to general.",
            code = """
            struct Guard { ~Guard() { cout << "cleanup\n"; } };

            void risky() {
                Guard g;
                throw runtime_error("boom");
            }

            int main() {
                try { risky(); }
                catch (const exception& e) { cout << e.what() << "\n"; }
            }
            // cleanup
            // boom
            """.trimIndent(),
            titleBn = "পরিষ্কার-পরিচ্ছন্নতা, ভুল ও রিক্যাপ",
            textBn = "ফাংশন থেকে এক্সসেপশন বেরিয়ে গেলে C++ স্ট্যাক গুটিয়ে আনে: একটা একটা করে ফাংশন ছেড়ে যায় আর পথে লোকাল অবজেক্ট ধ্বংস করে, ফলে তাদের ডেস্ট্রাক্টর চলে। এভাবেই পরিষ্কার-পরিচ্ছন্নতা নিরাপদ থাকে।\n\nধাপে ধাপে: risky() একটা Guard বানায়, তারপর throw করে। বেরোনোর সময় Guard ধ্বংস হয় আর cleanup ছাপে। তারপর main-এর catch ছাপে boom।\n\nসাধারণ ভুল: মান দিয়ে ধরা, লুপ শেষ করার মতো স্বাভাবিক কাজে এক্সসেপশন ব্যবহার, আর ফাঁকা catch ব্লক লেখা যা আসল সমস্যা লুকায়।\n\nরিক্যাপ: try-এ ঝুঁকিপূর্ণ কোড, throw সমস্যা তোলে, catch সামলায়, const রেফারেন্সে ধরো, আর catch সাজাও নির্দিষ্ট থেকে সাধারণের দিকে।"
        )
    ),
    "File Streams" to listOf(
        LessonPage(
            title = "What is a file stream?",
            text = "Variables vanish when a program ends. A file keeps data on disk, like writing in a notebook that is still there tomorrow. A file stream is a pipe, just like cout, but connected to a file instead of the screen.\n\nYou need #include <fstream>. ofstream (output file stream) is used to write, and ifstream (input file stream) is used to read.\n\nWriting looks just like cout: out << text. When finished, close the file so everything is saved.\n\nTrace: the program creates note.txt, writes one line into it and closes it. The screen shows only saved.",
            code = """
            ofstream out("note.txt");
            out << "Hello file\n";
            out.close();
            cout << "saved";
            // saved   (note.txt now contains: Hello file)
            """.trimIndent(),
            titleBn = "ফাইল স্ট্রিম কী?",
            textBn = "প্রোগ্রাম শেষ হলে ভ্যারিয়েবল হারিয়ে যায়। ফাইল ডিস্কে তথ্য ধরে রাখে, যেন এমন একটা খাতা যা কাল পর্যন্তও থাকে। ফাইল স্ট্রিম হলো cout-এর মতোই একটা পাইপ, তবে পর্দার বদলে ফাইলের সঙ্গে জোড়া।\n\nএর জন্য #include <fstream> লাগে। লেখার জন্য ofstream (output file stream) আর পড়ার জন্য ifstream (input file stream) ব্যবহার হয়।\n\nলেখা দেখতে cout-এর মতোই: out << text। শেষ হলে ফাইল বন্ধ করো, যাতে সব সংরক্ষিত হয়।\n\nধাপে ধাপে: প্রোগ্রাম note.txt বানায়, তাতে একটা লাইন লেখে এবং বন্ধ করে। পর্দায় শুধু saved দেখা যায়।"
        ),
        LessonPage(
            title = "Reading from a file",
            text = "Reading uses an ifstream and works like cin. To read a whole line with spaces, use getline(in, line), just as with cin.\n\nOnly the first part writes the file here so that the example is complete. Normally the file already exists.\n\nTrace: we write the words Hello file into data.txt, then reopen the same file for reading. getline copies the first line into the variable line, and cout prints it.",
            code = """
            ofstream out("data.txt");
            out << "Hello file\n";
            out.close();

            ifstream in("data.txt");
            string line;
            getline(in, line);
            cout << line;
            // Hello file
            """.trimIndent(),
            titleBn = "ফাইল থেকে পড়া",
            textBn = "পড়ার জন্য ifstream লাগে, যা cin-এর মতো কাজ করে। ফাঁকাসহ পুরো লাইন পড়তে cin-এর মতোই getline(in, line) ব্যবহার করো।\n\nউদাহরণটা সম্পূর্ণ রাখতে এখানে প্রথম অংশে ফাইল লেখা হচ্ছে। সাধারণত ফাইল আগে থেকেই থাকে।\n\nধাপে ধাপে: আমরা data.txt-তে Hello file লিখি, তারপর একই ফাইল পড়ার জন্য আবার খুলি। getline প্রথম লাইন line ভ্যারিয়েবলে কপি করে, আর cout তা ছাপে।"
        ),
        LessonPage(
            title = "Reading every line",
            text = "To read all lines you do not need to know how many there are. while (getline(in, line)) reads one line per round and stops by itself when the file runs out. The getline call is the condition: it gives true while it succeeded.\n\nTrace: the file has three lines: red, green, blue. A counter n starts at 1 and goes up after each line. Round one prints 1: red, round two prints 2: green, round three prints 3: blue. Then getline fails, and the loop ends.",
            code = """
            ofstream out("colors.txt");
            out << "red\ngreen\nblue\n";
            out.close();

            ifstream in("colors.txt");
            string line;
            int n = 1;
            while (getline(in, line)) cout << n++ << ": " << line << "\n";
            // 1: red
            // 2: green
            // 3: blue
            """.trimIndent(),
            titleBn = "প্রতিটি লাইন পড়া",
            textBn = "সব লাইন পড়তে কয়টা লাইন আছে তা জানার দরকার নেই। while (getline(in, line)) প্রতি রাউন্ডে একটা লাইন পড়ে আর ফাইল ফুরালে নিজেই থামে। getline ডাকটাই শর্ত: সফল হলে এটা সত্য দেয়।\n\nধাপে ধাপে: ফাইলে তিন লাইন: red, green, blue। কাউন্টার n শুরু হয় 1 থেকে আর প্রতি লাইনের পরে বাড়ে। প্রথম রাউন্ডে ছাপে 1: red, দ্বিতীয়তে 2: green, তৃতীয়তে 3: blue। তারপর getline ব্যর্থ হয় আর লুপ শেষ হয়।"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "File work has a few classic traps:\n\n1. Not checking that the file opened. If it is missing, reading silently gives nothing. Test with if (!in) before using it.\n2. Overwriting by accident. Opening an ofstream normally erases the old content. To add at the end instead, use ofstream out(\"log.txt\", ios::app).\n3. Wrong folder. A relative name like data.txt is searched in the program's current folder.\n4. Forgetting #include <fstream>.\n\nRecap: ofstream writes, ifstream reads, check that the open worked, getline in a while loop reads everything, and close when done.",
            code = """
            ifstream in("missing.txt");
            if (!in) {
                cout << "cannot open file";
            }
            ofstream log("log.txt", ios::app);
            log << "one more line\n";
            // cannot open file
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সংক্ষিপ্ত রিক্যাপ",
            textBn = "ফাইলের কাজে কয়েকটা পুরোনো ফাঁদ আছে:\n\n১. ফাইল খুলল কি না না দেখা। ফাইল না থাকলে পড়লে চুপচাপ কিছুই আসে না। ব্যবহারের আগে if (!in) দিয়ে পরীক্ষা করো।\n২. অসাবধানে মুছে ফেলা। সাধারণভাবে ofstream খুললে পুরোনো বিষয়বস্তু মুছে যায়। শেষে যোগ করতে চাইলে ofstream out(\"log.txt\", ios::app) ব্যবহার করো।\n৩. ভুল ফোল্ডার। data.txt এর মতো আপেক্ষিক নাম প্রোগ্রামের বর্তমান ফোল্ডারে খোঁজা হয়।\n৪. #include <fstream> ভুলে যাওয়া।\n\nরিক্যাপ: ofstream লেখে, ifstream পড়ে, খোলা সফল হলো কি না দেখো, while লুপে getline সব পড়ে, আর শেষে close করো।"
        )
    ),
    "Lambdas & Smart Pointers" to listOf(
        LessonPage(
            title = "What is a lambda?",
            text = "A lambda is a tiny nameless function you write right where you need it. Think of a sticky note with a quick instruction, instead of writing a whole formal letter.\n\nThe shape is [capture](parameters) { body }. The square brackets start it, then parameters like a normal function, then the body. You can store it in a variable with auto and call it like any function.\n\nTrace: sq is a lambda that multiplies its input by itself. sq(5) gives 25.",
            code = """
            auto sq = [](int x) {
                return x * x;
            };
            cout << sq(5) << " " << sq(3);
            // 25 9
            """.trimIndent(),
            titleBn = "ল্যাম্বডা (lambda) কী?",
            textBn = "ল্যাম্বডা হলো নামহীন একটা ছোট্ট ফাংশন, যা ঠিক যেখানে দরকার সেখানেই লেখা যায়। পুরো আনুষ্ঠানিক চিঠির বদলে ছোট একটা স্টিকি নোটে দ্রুত নির্দেশ লেখার মতো।\n\nগঠনটা হলো [capture](parameters) { body }। বর্গ বন্ধনী দিয়ে শুরু, তারপর সাধারণ ফাংশনের মতো প্যারামিটার, তারপর বডি। auto দিয়ে ভ্যারিয়েবলে রেখে যেকোনো ফাংশনের মতো ডাকা যায়।\n\nধাপে ধাপে: sq একটা ল্যাম্বডা, যা ইনপুটকে নিজের সঙ্গে গুণ করে। sq(5) দেয় 25।"
        ),
        LessonPage(
            title = "Lambdas with algorithms and captures",
            text = "Lambdas shine as small instructions handed to algorithms. sort accepts a comparison rule as a third argument. Writing a > b makes the order descending.\n\nThe square brackets let the lambda borrow variables from the surrounding code. [bonus] copies bonus into the lambda. [&bonus] borrows the real variable instead of copying it.\n\nTrace: v is 1, 3, 2. The rule puts bigger numbers first, so we get 3 2 1. The second lambda adds the captured bonus 10 to 5, giving 15.",
            code = """
            vector<int> v = {1, 3, 2};
            sort(v.begin(), v.end(), [](int a, int b) { return a > b; });
            for (int x : v) cout << x << " ";

            int bonus = 10;
            auto add = [bonus](int x) { return x + bonus; };
            cout << "| " << add(5);
            // 3 2 1 | 15
            """.trimIndent(),
            titleBn = "অ্যালগরিদম ও ক্যাপচারসহ ল্যাম্বডা",
            textBn = "অ্যালগরিদমকে ছোট নির্দেশ দিতে ল্যাম্বডা দারুণ। sort তৃতীয় আর্গুমেন্ট হিসেবে তুলনার নিয়ম নেয়। a > b লিখলে ক্রম বড় থেকে ছোট হয়।\n\nবর্গ বন্ধনী ল্যাম্বডাকে আশপাশের কোড থেকে ভ্যারিয়েবল ধার করতে দেয়। [bonus] bonus-কে ল্যাম্বডায় কপি করে। [&bonus] কপি না করে আসল ভ্যারিয়েবলটাই ধার নেয়।\n\nধাপে ধাপে: v হলো 1, 3, 2। নিয়মটা বড় সংখ্যা আগে বসায়, তাই পাই 3 2 1। দ্বিতীয় ল্যাম্বডা ধরে রাখা bonus 10 কে 5 এর সঙ্গে যোগ করে 15 দেয়।"
        ),
        LessonPage(
            title = "unique_ptr: one owner",
            text = "With a raw pointer you must remember to delete what you created with new. Forget, and memory leaks. Smart pointers handle it automatically, like a rental that returns itself on time.\n\nunique_ptr is a pointer with exactly one owner. When the owner goes out of scope, the object is deleted for you. It lives in <memory>, and make_unique creates it.\n\nUse it like a normal pointer: * reads the value, -> reaches members.\n\nTrace: p owns an int holding 42. *p prints 42. At the closing brace p vanishes and the memory is freed automatically, with no delete written.",
            code = """
            auto p = make_unique<int>(42);
            cout << *p << "\n";
            *p = 43;
            cout << *p;
            // 42
            // 43   (memory freed automatically)
            """.trimIndent(),
            titleBn = "unique_ptr: একজন মালিক",
            textBn = "সাধারণ পয়েন্টারে new দিয়ে বানানো জিনিস delete করতে মনে রাখতে হয়। ভুলে গেলে মেমোরি লিক হয়। স্মার্ট পয়েন্টার এটা নিজে সামলায়, যেন ভাড়ার জিনিস যা সময়মতো নিজেই ফেরত চলে যায়।\n\nunique_ptr এমন পয়েন্টার, যার ঠিক একজনই মালিক। মালিক স্কোপের বাইরে গেলে অবজেক্ট নিজে থেকে মুছে যায়। এটা থাকে <memory>-তে, আর make_unique দিয়ে বানানো হয়।\n\nসাধারণ পয়েন্টারের মতোই ব্যবহার করো: * মান পড়ে, -> মেম্বারে পৌঁছায়।\n\nধাপে ধাপে: p একটা int-এর মালিক, মান 42। *p ছাপে 42। শেষ বন্ধনীতে p হারিয়ে যায় আর মেমোরি নিজে থেকেই মুক্ত হয়, কোনো delete লিখতে হয়নি।"
        ),
        LessonPage(
            title = "shared_ptr: many owners",
            text = "Sometimes several parts of a program need the same object. shared_ptr allows many owners and keeps a count. The object is deleted only when the last owner lets go.\n\nThink of a shared flat: the lights are switched off only when the last person leaves.\n\nuse_count() tells how many owners there are.\n\nTrace: a owns a string. Writing b = a makes a second owner of the same string, so the count becomes 2. Both a and b see the same text.",
            code = """
            auto a = make_shared<string>("hi");
            auto b = a;
            cout << a.use_count() << " " << *b;
            // 2 hi
            """.trimIndent(),
            titleBn = "shared_ptr: অনেক মালিক",
            textBn = "কখনো প্রোগ্রামের কয়েকটা অংশের একই অবজেক্ট লাগে। shared_ptr অনেক মালিক রাখতে দেয় এবং গণনা রাখে। শেষ মালিক ছাড়লে তবেই অবজেক্ট মুছে যায়।\n\nভাগের ফ্ল্যাটের কথা ভাবো: শেষ মানুষটা বেরোলে তবেই বাতি নেভে।\n\nuse_count() বলে কয়জন মালিক আছে।\n\nধাপে ধাপে: a একটা স্ট্রিংয়ের মালিক। b = a লিখলে একই স্ট্রিংয়ের দ্বিতীয় মালিক তৈরি হয়, তাই গণনা হয় 2। a ও b দুজনেই একই লেখা দেখে।"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Watch out:\n\n1. Copying a unique_ptr. It has one owner, so copying is an error. Transfer ownership with move() instead. The old pointer becomes empty.\n2. Mixing raw new and delete with smart pointers. Prefer make_unique and make_shared and skip new entirely.\n3. Capturing a local variable by reference [&x] in a lambda that outlives it. The reference then points to something gone.\n4. Using a lambda's captured copy and expecting changes to reach the original.\n\nRecap: a lambda is a small unnamed function, captures borrow outside variables, unique_ptr has one owner, shared_ptr counts owners, and both free memory for you.",
            code = """
            auto p = make_unique<int>(7);
            auto q = move(p);
            cout << boolalpha << (p == nullptr) << " " << *q;
            // true 7
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সংক্ষিপ্ত রিক্যাপ",
            textBn = "সাবধান:\n\n১. unique_ptr কপি করা। এর একজনই মালিক, তাই কপি করা ভুল। তার বদলে move() দিয়ে মালিকানা হস্তান্তর করো। পুরোনো পয়েন্টার ফাঁকা হয়ে যায়।\n২. স্মার্ট পয়েন্টারের সঙ্গে কাঁচা new ও delete মেশানো। make_unique ও make_shared ব্যবহার করো আর new একেবারে এড়িয়ে চলো।\n৩. ল্যাম্বডার চেয়ে বেশি টিকে থাকা লোকাল ভ্যারিয়েবল রেফারেন্সে [&x] ক্যাপচার করা। তখন রেফারেন্স হারিয়ে যাওয়া কিছুর দিকে থাকে।\n৪. ল্যাম্বডার ধরা কপি বদলে আসলটা বদলাবে ভাবা।\n\nরিক্যাপ: ল্যাম্বডা ছোট নামহীন ফাংশন, ক্যাপচার বাইরের ভ্যারিয়েবল ধার করে, unique_ptr-এর একজন মালিক, shared_ptr মালিক গোনে, আর দুটোই তোমার হয়ে মেমোরি মুক্ত করে।"
        )
    )
)
