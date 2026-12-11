package com.cracked.app

internal fun cppCourse() = Course(
    id = "cpp",
    name = "C++",
    tagline = "C with classes and a big toolbox",
    lessons = listOf(
        Lesson(
            "Hello C++ & cout", 5,
            "A C++ program starts at int main(). The line #include <iostream> pulls in the input/output tools, and cout (pronounced see-out) is the stream that prints to the screen.\n\nThe operator << sends values into cout, and you can chain it: cout << \"Age: \" << 20. The name cout lives in the namespace std, so you write std::cout or add using namespace std; at the top.\n\nendl and the escape \\n both end a line. Every statement finishes with a semicolon, and // starts a comment. Returning 0 from main is optional in C++.",
            """
            #include <iostream>
            using namespace std;

            int main() {
                cout << "Hello, C++!" << endl;
                cout << "2 + 3 = " << 2 + 3 << "\n";
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "54", "The chain prints 2 + 3 = 5 first, then 4, so the digits join as 54.", """
                    cout << 2 + 3 << 4;
                """.trimIndent()),
                mc("Which operator sends data into cout?", "<<", ">>", "->", "::", why = "<< is the insertion operator used with cout. >> is used with cin.")
            ),
            simple = "Think of cout as a conveyor belt that ends at the screen. The << arrows push each item onto the belt, one after another, in the order you write them. endl is the worker who presses the new-line button.",
            quiz = listOf(
                ty("What does this print?", "A2B", "A is printed, then 1 + 1 = 2, then the character B.", """
                    cout << "A" << 1 + 1 << 'B';
                """.trimIndent()),
                mc("How many lines does this print?", "3", "2", "1", "4", why = "Both \\n and endl end a line, so a, b and c each sit on their own line.", code = """
                    cout << "a\n" << "b" << endl << "c";
                """.trimIndent()),
                mc("Does this compile?", "No, cout needs << and not >>", "Yes, it prints hi", "Yes, it prints nothing", "Only with using namespace std", why = ">> is the extraction operator for cin. Sending text to cout needs <<.", code = """
                    cout >> "hi";
                """.trimIndent()),
                mc("Which header must you include to use cout?", "<iostream>", "<stdio>", "<cout>", "<string>", why = "cout, cin and endl are declared in <iostream>.")
            )
        ),
        Lesson(
            "Variables, Types & auto", 5,
            "Main built-in types are int (whole numbers), double (decimals), char (one character in single quotes), bool (true or false) and std::string (text in double quotes).\n\nDividing two ints gives an int: 7 / 2 is 3, and the fraction is thrown away. Make one side a double (7 / 2.0) to get 3.5, or use static_cast<double>(x) to convert on purpose.\n\nauto lets the compiler deduce the type from the value: auto x = 3.14 is a double. const makes a variable read-only. Brace initialisation such as int n{5} refuses conversions that would lose information.",
            """
            #include <iostream>
            using namespace std;

            int main() {
                int age = 20;
                double price = 4.5;
                auto total = age * price;
                char grade = 'A';
                bool ok = true;
                cout << total << " " << grade << " " << ok << endl;
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "3", "Both operands are int, so this is integer division: 7 / 2 = 3.", """
                    int a = 7;
                    int b = 2;
                    cout << a / b;
                """.trimIndent()),
                mc("What type does auto deduce here?", "double", "float", "int", "string", why = "A decimal literal such as 3.14 is a double unless it ends in f.", code = """
                    auto x = 3.14;
                """.trimIndent())
            ),
            simple = "A variable is a box with a shape. An int box only fits whole numbers, a double box fits decimals, and a char box fits a single letter. When you say auto, you are telling the compiler: look at what I am putting in and choose the right box for me.",
            quiz = listOf(
                ty("What does this print?", "3", "7 / 2 is integer division and gives 3 before it is stored in the double, which holds 3.", """
                    double d = 7 / 2;
                    cout << d;
                """.trimIndent()),
                ty("What does this print?", "3.5", "The cast makes 7 a double first, so the division keeps its fraction.", """
                    cout << static_cast<double>(7) / 2;
                """.trimIndent()),
                mc("Does this compile?", "No, braces forbid the narrowing conversion from double to int", "Yes, n is 3", "Yes, n is 4", "Yes, but n is 0", why = "Brace initialisation rejects conversions that lose information. Writing int n = 3.5; would compile and truncate to 3.", code = """
                    int n{3.5};
                """.trimIndent()),
                ty("What does this print?", "c", "A char is a small number. 'a' + 2 is 'c', and it prints as a character.", """
                    char c = 'a';
                    c = c + 2;
                    cout << c;
                """.trimIndent())
            )
        ),
        Lesson(
            "Input with cin & Strings", 5,
            "cin reads from the keyboard with the extraction operator >>. It skips spaces and stops at the next whitespace, so cin >> name reads only one word.\n\nTo read a whole line with spaces use getline(cin, line). If you read a number with cin first, a newline is left behind, so call cin.ignore() before getline.\n\nstd::string is a smart text type: s.length() gives the size, s[0] is the first character, + joins strings, s.substr(start, count) cuts a piece, and s.find(x) returns the position or string::npos when nothing is found.",
            """
            #include <iostream>
            #include <string>
            using namespace std;

            int main() {
                string name;
                int age;
                cout << "Name: ";
                cin >> name;
                cout << "Age: ";
                cin >> age;
                cout << name << " is " << age << endl;
                string s = "hello";
                cout << s.length() << " " << s.substr(1, 3) << endl;
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "6", "banana has six letters.", """
                    string s = "banana";
                    cout << s.length();
                """.trimIndent()),
                mc("Which call reads a whole line including spaces?", "getline(cin, line)", "cin >> line", "cin.get(line)", "readline(line)", why = "getline reads until the end of the line. cin >> stops at the first space.")
            ),
            simple = "cin is like a cashier who only takes one item at a time and stops whenever she sees a gap. getline is a cashier who takes everything on the belt until the divider. A string is a train of letter wagons, numbered from 0.",
            quiz = listOf(
                ty("What does this print?", "od", "substr(1, 2) starts at index 1 and takes 2 characters: o and d.", """
                    string s = "code";
                    cout << s.substr(1, 2);
                """.trimIndent()),
                ty("What does this print?", "2", "find returns the first match, and the first c sits at index 2.", """
                    string s = "abcabc";
                    cout << s.find('c');
                """.trimIndent()),
                mc("The user types: Ana Lee. What does this print?", "Ana", "Ana Lee", "Lee", "Nothing", why = "cin >> stops at the first space, so only Ana is stored. Lee stays in the input buffer.", code = """
                    string n;
                    cin >> n;
                    cout << n;
                """.trimIndent()),
                ty("What does this print?", "1", "z is not in cat, so find returns string::npos and the comparison is true, which prints 1.", """
                    string s = "cat";
                    cout << (s.find('z') == string::npos);
                """.trimIndent())
            )
        ),
        Lesson(
            "Decisions & Loops", 8,
            "if / else if / else chooses a path. The condition must be a bool or something that converts to one, where 0 means false and every other number means true. Be careful: = assigns, == compares.\n\nswitch jumps to a matching case and keeps running into the next case until it meets break. This fall-through is a common source of bugs.\n\nfor (init; condition; step) is the counting loop, while checks first, and do { } while (cond); runs at least once. The range-based for, for (int x : v), visits every element of a container. break leaves a loop and continue skips to the next round.",
            """
            #include <iostream>
            using namespace std;

            int main() {
                int sum = 0;
                for (int i = 1; i <= 5; i++) {
                    if (i % 2 == 0) continue;
                    sum += i;
                }
                cout << sum << endl;
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "12", "n goes 0, 4, 8, 12 and the loop stops once n is no longer below 10.", """
                    int n = 0;
                    while (n < 10) n += 4;
                    cout << n;
                """.trimIndent()),
                mc("Which loop always runs its body at least once?", "do-while", "while", "for", "range-based for", why = "do-while checks its condition after the body.")
            ),
            simple = "A for loop is a turnstile counter: it counts people in, one at a time. A while loop is a guard who checks the ticket before every entry, a do-while guard lets you in once and then starts checking. A switch is a lift that drops you at a floor and keeps you walking down until you hit a break wall.",
            quiz = listOf(
                ty("What does this print?", "B", "x = 0 assigns zero and the value of the expression is 0, which is false, so the else branch runs.", """
                    int x = 5;
                    if (x = 0) cout << "A";
                    else cout << "B";
                """.trimIndent()),
                ty("What does this print?", "bc", "Case 2 prints b, there is no break so case 3 prints c, then break stops it.", """
                    int n = 2;
                    switch (n) {
                        case 1: cout << "a";
                        case 2: cout << "b";
                        case 3: cout << "c"; break;
                        default: cout << "d";
                    }
                """.trimIndent()),
                ty("What does this print?", "6", "The inner loop runs 3, 2 and 1 times for i = 0, 1, 2, so 3 + 2 + 1 = 6.", """
                    int c = 0;
                    for (int i = 0; i < 3; i++)
                        for (int j = i; j < 3; j++)
                            c++;
                    cout << c;
                """.trimIndent()),
                mc("What does this print?", "1", "2", "0", "It does not compile", why = "int x is a copy of each element, so doubling it does not change the vector. Use int& x to change the elements.", code = """
                    vector<int> v = {1, 2, 3};
                    for (int x : v) x *= 2;
                    cout << v[0];
                """.trimIndent())
            )
        ),
        Lesson(
            "Functions & Overloading", 8,
            "A function has a return type, a name and parameters: int add(int a, int b). Declare it (a prototype) before main if you define it afterwards. void means nothing is returned.\n\nParameters are passed by value, so the function works on a copy. Default arguments fill in missing values from the right: int f(int a, int b = 2).\n\nOverloading lets several functions share a name when their parameter lists differ in number or type. The compiler picks the best match. The return type alone is not enough to tell two overloads apart.",
            """
            #include <iostream>
            using namespace std;

            int square(int x) { return x * x; }
            double square(double x) { return x * x; }

            int main() {
                cout << square(3) << " " << square(1.5) << endl;
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "15", "add(5) uses the default b = 10, so the result is 15.", """
                    int add(int a, int b = 10) { return a + b; }

                    int main() {
                        cout << add(5);
                    }
                """.trimIndent()),
                mc("Overloaded functions must differ in", "their parameter lists", "their return type only", "their name", "nothing at all", why = "Same name, different parameters. The return type alone cannot separate overloads.")
            ),
            simple = "A function is a recipe card: give it ingredients (parameters) and it hands back a dish (the return value). Passing by value means you hand over a photocopy of the ingredient, so the cook can scribble on it without touching your original. Overloading is like one word, cut, meaning different jobs for a barber and a film director.",
            quiz = listOf(
                ty("What does this print?", "5", "bump changes its own copy of x, so n in main stays 5.", """
                    void bump(int x) { x++; }

                    int main() {
                        int n = 5;
                        bump(n);
                        cout << n;
                    }
                """.trimIndent()),
                ty("What does this print?", "idi", "3 is an int so f(int) runs, 3.0 is a double, and the char 'a' is promoted to int.", """
                    void f(int) { cout << "i"; }
                    void f(double) { cout << "d"; }

                    int main() {
                        f(3);
                        f(3.0);
                        f('a');
                    }
                """.trimIndent()),
                mc("Do these two functions compile together?", "No, they differ only in return type", "Yes, they are valid overloads", "Yes, the double one is used for doubles", "Only if both are inline", why = "Overloads must differ in their parameters. A different return type does not count.", code = """
                    int f() { return 1; }
                    double f() { return 2.0; }
                """.trimIndent()),
                ty("What does this print?", "23", "a = 4 and b = 5 are given, c uses its default 3, so 4 * 5 + 3 = 23.", """
                    int f(int a, int b = 2, int c = 3) { return a * b + c; }

                    int main() {
                        cout << f(4, 5);
                    }
                """.trimIndent())
            )
        ),
        Lesson(
            "References & Pointers", 8,
            "A reference is another name for an existing variable: int& r = x; makes r an alias, and it must be bound when it is created. Passing a parameter as int& lets a function change the caller's variable, and const string& avoids a copy without allowing changes.\n\nA pointer stores an address. &x gives the address of x, *p follows the address to the value, and nullptr means points to nothing. Pointers can be moved to other targets, while references cannot be re-bound.\n\nnew creates an object on the heap and returns a pointer to it, and delete frees it. For an array name, p + 1 moves by one element. Reading through a dangling or null pointer is undefined behaviour.",
            """
            #include <iostream>
            using namespace std;

            void swapInts(int& a, int& b) {
                int t = a;
                a = b;
                b = t;
            }

            int main() {
                int x = 1, y = 2;
                swapInts(x, y);
                cout << x << y << endl;
                int* p = &x;
                *p = 9;
                cout << x << endl;
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "10", "r is just another name for a, so writing 10 into r changes a.", """
                    int a = 4;
                    int& r = a;
                    r = 10;
                    cout << a;
                """.trimIndent()),
                mc("Which expression gives the address of x?", "&x", "*x", "x->", "#x", why = "The address-of operator is &. The * operator follows an address.")
            ),
            simple = "A reference is a nickname: calling someone Bob or Bobby reaches the same person. A pointer is a note with a house address on it. You can cross out the address and write a new one, or follow it with * to knock on the door and see who lives there. new builds a house, and delete knocks it down.",
            quiz = listOf(
                ty("What does this print?", "17", "p first points to a, then is re-aimed at b, so *p = 7 changes b only.", """
                    int a = 1, b = 2;
                    int* p = &a;
                    p = &b;
                    *p = 7;
                    cout << a << b;
                """.trimIndent()),
                ty("What does this print?", "20", "arr decays to a pointer to the first element, p++ moves to the second element, 20.", """
                    int arr[3] = {10, 20, 30};
                    int* p = arr;
                    p++;
                    cout << *p;
                """.trimIndent()),
                mc("Does this compile?", "No, a reference must be initialised when declared", "Yes, r is 0", "Yes, r is undefined but allowed", "Only inside a function", why = "A reference has to refer to something from the moment it exists.", code = """
                    int& r;
                """.trimIndent()),
                ty("What does this print?", "7", "The heap int becomes 7. The value is copied into v before delete frees the memory.", """
                    int* p = new int(5);
                    *p += 2;
                    int v = *p;
                    delete p;
                    cout << v;
                """.trimIndent())
            )
        ),
        Lesson(
            "Arrays & vector", 8,
            "A plain array such as int a[3] = {1, 2, 3}; has a fixed size and no bounds checking: a[5] is undefined behaviour. A 2D array is written int g[2][3], read as g[row][col].\n\nstd::vector is a resizable array from <vector>. push_back adds to the end, pop_back removes the last item, size() gives the count, back() the last element, and v[i] reads by index. v.at(i) checks the range and throws std::out_of_range if you go too far.\n\nvector<int> v(3, 7) makes three sevens, while vector<int> v = {4, 8, 15} lists the values. Use a range-based for to walk through it.",
            """
            #include <iostream>
            #include <vector>
            using namespace std;

            int main() {
                vector<int> v = {4, 8, 15};
                v.push_back(16);
                int total = 0;
                for (int x : v) total += x;
                cout << v.size() << " " << total << endl;
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "6", "Indexes start at 0, so v[1] is the second value, 6.", """
                    vector<int> v = {5, 6, 7};
                    cout << v[1];
                """.trimIndent()),
                mc("Which call adds an element to the end of a vector?", "push_back", "append", "add", "insert_end", why = "std::vector uses push_back.")
            ),
            simple = "An array is an egg carton: a fixed number of slots, numbered from 0, and nobody stops you from reaching for slot 12 that does not exist. A vector is a magic carton that grows another slot whenever you push_back an egg, and it remembers how many eggs it holds.",
            quiz = listOf(
                ty("What does this print?", "10", "The vector holds 7, 7, 7. size() is 3 and v[2] is 7, so 3 + 7 = 10.", """
                    vector<int> v(3, 7);
                    cout << v.size() + v[2];
                """.trimIndent()),
                ty("What does this print?", "93", "The vector goes {1, 2, 3} then {1, 2} then {1, 2, 9}. back() is 9 and size() is 3.", """
                    vector<int> v = {1, 2, 3};
                    v.pop_back();
                    v.push_back(9);
                    cout << v.back() << v.size();
                """.trimIndent()),
                mc("What does this print?", "caught", "3", "0", "Undefined behaviour with no guaranteed output", why = "at() checks the index and throws std::out_of_range. Plain v[5] would be undefined behaviour.", code = """
                    vector<int> v = {1, 2, 3};
                    try {
                        v.at(5);
                    } catch (const out_of_range&) {
                        cout << "caught";
                    }
                """.trimIndent()),
                ty("What does this print?", "7", "g[1][0] is 4 and g[0][2] is 3, so the sum is 7.", """
                    int g[2][3] = {{1, 2, 3}, {4, 5, 6}};
                    cout << g[1][0] + g[0][2];
                """.trimIndent())
            )
        ),
        Lesson(
            "Classes & Objects", 8,
            "A class bundles data (member variables) and behaviour (member functions) into one new type. An object is one instance of it: Dog d; creates one, and d.name or d.bark() uses the dot operator.\n\nMembers of a class are private by default, so outside code cannot touch them unless you write public:. A struct is the same thing but its members are public by default.\n\nInside a member function the hidden pointer this points to the current object. Returning *this as a reference lets you chain calls. Copying an object copies all its members, so each copy lives its own life.",
            """
            #include <iostream>
            #include <string>
            using namespace std;

            class Dog {
            public:
                string name;
                int age;
                void bark() {
                    cout << name << " says woof" << endl;
                }
            };

            int main() {
                Dog d;
                d.name = "Rex";
                d.age = 3;
                d.bark();
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "2", "Each inc() adds one, and n started at 0.", """
                    class Counter {
                    public:
                        int n = 0;
                        void inc() { n++; }
                    };

                    int main() {
                        Counter c;
                        c.inc();
                        c.inc();
                        cout << c.n;
                    }
                """.trimIndent()),
                mc("In a class, members are by default", "private", "public", "protected", "static", why = "A class hides members unless you write public. A struct does the opposite.")
            ),
            simple = "A class is a blueprint for a house and an object is a real house built from it. The blueprint says every house has a door and a light switch; each real house has its own light that is on or off. The dot is how you walk up to a particular house and flip its switch.",
            quiz = listOf(
                ty("What does this print?", "12", "b is an independent copy of a made when a.n was 1. Only b gets the second inc().", """
                    class Counter {
                    public:
                        int n = 0;
                        void inc() { n++; }
                    };

                    int main() {
                        Counter a;
                        a.inc();
                        Counter b = a;
                        b.inc();
                        cout << a.n << b.n;
                    }
                """.trimIndent()),
                mc("Does this compile?", "No, x is private by default", "Yes, it prints 1", "Yes, it prints 0", "Yes, but only with a warning", why = "A class starts private, so main cannot read a.x.", code = """
                    class A {
                        int x = 1;
                    };

                    int main() {
                        A a;
                        cout << a.x;
                    }
                """.trimIndent()),
                ty("What does this print?", "12", "A struct has public members and brace initialisation fills x and y in order: 3 * 4.", """
                    struct P {
                        int x;
                        int y;
                    };

                    int main() {
                        P p{3, 4};
                        cout << p.x * p.y;
                    }
                """.trimIndent()),
                ty("What does this print?", "8", "grow returns a reference to the same object, so both calls act on b: 2 + 3 + 3.", """
                    class Box {
                    public:
                        int w = 2;
                        Box& grow() { w += 3; return *this; }
                    };

                    int main() {
                        Box b;
                        b.grow().grow();
                        cout << b.w;
                    }
                """.trimIndent())
            )
        ),
        Lesson(
            "Constructors & Destructors", 8,
            "A constructor has the same name as the class and no return type. It runs automatically when an object is created and sets up its members. A member initialiser list, Point(int a, int b) : x(a), y(b) {}, initialises members before the body runs.\n\nIf you write no constructor, the compiler supplies a default one. As soon as you write any constructor, that free default one disappears.\n\nA destructor, written ~Name(), runs when the object dies, at the closing brace of its scope. Objects are destroyed in the reverse order of creation. The copy constructor, Name(const Name& other), runs when an object is built as a copy of another.",
            """
            #include <iostream>
            using namespace std;

            class Temp {
            public:
                Temp()  { cout << "build "; }
                ~Temp() { cout << "destroy "; }
            };

            int main() {
                Temp t;
                cout << "work ";
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "Aa", "The constructor prints A at creation and the destructor prints a when x goes out of scope.", """
                    class A {
                    public:
                        A() { cout << "A"; }
                        ~A() { cout << "a"; }
                    };

                    int main() {
                        A x;
                    }
                """.trimIndent()),
                mc("How is the destructor of class Dog written?", "~Dog()", "Dog~()", "delete Dog()", "Dog.end()", why = "A destructor is the class name with a tilde in front, no parameters, no return type.")
            ),
            simple = "A constructor is the moving-in day: boxes are unpacked and the lights are turned on before anyone uses the flat. The destructor is the moving-out day: the last one to move in is the first one to leave, and the lights go off. The copy constructor is the photocopier that makes a twin of the flat.",
            quiz = listOf(
                ty("What does this print?", "+1+2-2-1", "a is built first and b second, and destruction runs in reverse: b dies before a.", """
                    class N {
                    public:
                        string id;
                        N(string s) : id(s) { cout << "+" << id; }
                        ~N() { cout << "-" << id; }
                    };

                    int main() {
                        N a("1");
                        N b("2");
                    }
                """.trimIndent()),
                ty("What does this print?", "6", "P(1) uses the default for b, so x = 1 and y = 5, which sums to 6.", """
                    class P {
                    public:
                        int x;
                        int y;
                        P(int a, int b = 5) : x(a), y(b) {}
                    };

                    int main() {
                        P p(1);
                        cout << p.x + p.y;
                    }
                """.trimIndent()),
                mc("Does this compile?", "No, there is no default constructor", "Yes, a is built with 0", "Yes, a is built with garbage", "Yes, with a warning only", why = "Once you declare any constructor, the compiler stops generating the default one.", code = """
                    class A {
                    public:
                        A(int) {}
                    };

                    int main() {
                        A a;
                    }
                """.trimIndent()),
                ty("What does this print?", "dcc", "C a runs the default constructor, then b and c are both built as copies of existing objects.", """
                    class C {
                    public:
                        C() { cout << "d"; }
                        C(const C&) { cout << "c"; }
                    };

                    int main() {
                        C a;
                        C b = a;
                        C c(b);
                    }
                """.trimIndent())
            )
        ),
        Lesson(
            "Encapsulation & const", 8,
            "Encapsulation means keeping data private and giving the outside world a small, safe set of public functions. A setter can check its input, for example refusing a negative deposit, while a getter only returns a value.\n\nA const member function, double get() const, promises not to change the object, and only such functions can be called on a const object. Pass big objects as const T& to avoid a copy and forbid changes.\n\nA static member belongs to the class, not to any object, and is shared by all. For pointers, const int* p means you cannot change the value through p, while int* const p means p cannot be re-aimed.",
            """
            #include <iostream>
            using namespace std;

            class Account {
            private:
                double balance = 0;
            public:
                void deposit(double amt) {
                    if (amt > 0) balance += amt;
                }
                double getBalance() const { return balance; }
            };

            int main() {
                Account a;
                a.deposit(50);
                a.deposit(-20);
                cout << a.getBalance() << endl;
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "50", "The negative deposit is rejected by the check, so the balance stays 50.", """
                    class Account {
                    private:
                        double balance = 0;
                    public:
                        void deposit(double amt) { if (amt > 0) balance += amt; }
                        double getBalance() const { return balance; }
                    };

                    int main() {
                        Account a;
                        a.deposit(50);
                        a.deposit(-20);
                        cout << a.getBalance();
                    }
                """.trimIndent()),
                mc("What does const after a member function's parameter list promise?", "The function will not modify the object", "The function returns a constant", "The function cannot be called", "The function is static", why = "A const member function may read members but not change them.")
            ),
            simple = "Encapsulation is a cash machine: you cannot reach into the vault, you only press the buttons the bank allows, and the machine refuses silly requests like withdrawing minus fifty. const is a museum sign: look but do not touch.",
            quiz = listOf(
                mc("Does this compile?", "No, a const member function cannot change members", "Yes, it returns 2", "Yes, but n stays 1", "Yes, with a warning", why = "Inside a const member function, this is a pointer to const, so n++ is rejected.", code = """
                    class T {
                    public:
                        int n = 1;
                        int next() const { n++; return n; }
                    };
                """.trimIndent()),
                mc("Does this compile?", "No, set is not a const member function", "Yes, v becomes 5", "Yes, v stays 1", "Yes, with a warning", why = "A const object may only call const member functions.", code = """
                    class T {
                    public:
                        int v = 1;
                        void set(int x) { v = x; }
                    };

                    int main() {
                        const T t;
                        t.set(5);
                    }
                """.trimIndent()),
                ty("What does this print?", "3", "The static counter is shared, so three objects add three times.", """
                    class Cnt {
                    public:
                        static int total;
                        Cnt() { total++; }
                    };
                    int Cnt::total = 0;

                    int main() {
                        Cnt a, b, c;
                        cout << Cnt::total;
                    }
                """.trimIndent()),
                mc("Which declaration lets you change *p but never re-aim p?", "int* const p = &x;", "const int* p = &x;", "const int* const p = &x;", "int& const p = x;", why = "int* const p is a constant pointer to a changeable int. const int* p is the opposite.")
            )
        ),
        Lesson(
            "Inheritance", 10,
            "Inheritance lets a new class reuse an existing one: class Dog : public Animal gives Dog everything public in Animal, and it models an is-a relationship. The existing class is the base, the new one is the derived class.\n\nBase members that are private stay hidden even from the derived class. Use protected for members that only derived classes may touch.\n\nThe base part is built first, then the derived part, and destruction runs the other way round. Pass arguments to a base constructor in the initialiser list: Dog() : Animal(4) {}. If the derived class defines a function with the same name, it hides the base version, but without virtual the pointer type decides which one runs.",
            """
            #include <iostream>
            using namespace std;

            class Animal {
            public:
                void eat() { cout << "eating "; }
            };

            class Dog : public Animal {
            public:
                void bark() { cout << "woof "; }
            };

            int main() {
                Dog d;
                d.eat();
                d.bark();
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "BD", "The base constructor runs first, then the derived one.", """
                    class B {
                    public:
                        B() { cout << "B"; }
                    };
                    class D : public B {
                    public:
                        D() { cout << "D"; }
                    };

                    int main() {
                        D d;
                    }
                """.trimIndent()),
                mc("Which line makes Dog inherit publicly from Animal?", "class Dog : public Animal", "class Dog extends Animal", "class Dog inherits Animal", "class Dog -> Animal", why = "C++ uses a colon, an access keyword and the base class name.")
            ),
            simple = "Inheritance is a family recipe book. A child gets all the recipes from the parent book and can add new ones of its own. When the child is born, the parent is already there, and when the child leaves, the child goes first and the parent last.",
            quiz = listOf(
                ty("What does this print?", "BDdb", "Construction is base then derived, destruction is derived then base.", """
                    class B {
                    public:
                        B() { cout << "B"; }
                        ~B() { cout << "b"; }
                    };
                    class D : public B {
                    public:
                        D() { cout << "D"; }
                        ~D() { cout << "d"; }
                    };

                    int main() {
                        D x;
                    }
                """.trimIndent()),
                ty("What does this print?", "AB", "hi is not virtual, so the pointer type A* picks A::hi. The object b itself uses B::hi.", """
                    class A {
                    public:
                        void hi() { cout << "A"; }
                    };
                    class B : public A {
                    public:
                        void hi() { cout << "B"; }
                    };

                    int main() {
                        B b;
                        A* p = &b;
                        p->hi();
                        b.hi();
                    }
                """.trimIndent()),
                mc("Does this compile?", "No, x is private in A", "Yes, get returns 1", "Yes, get returns 0", "Yes, but only with a warning", why = "A derived class cannot see private members of its base. Make x protected to allow it.", code = """
                    class A {
                        int x = 1;
                    };
                    class B : public A {
                    public:
                        int get() { return x; }
                    };
                """.trimIndent()),
                ty("What does this print?", "5", "P(4) sets v to 4 first, then the body of C adds 1.", """
                    class P {
                    public:
                        int v;
                        P(int x) : v(x) {}
                    };
                    class C : public P {
                    public:
                        C() : P(4) { v += 1; }
                    };

                    int main() {
                        C c;
                        cout << c.v;
                    }
                """.trimIndent())
            )
        ),
        Lesson(
            "Polymorphism & virtual", 10,
            "Polymorphism means one call, many behaviours. Mark a base function virtual and override it in a derived class; then a call through a base pointer or reference runs the version that matches the real object. Add override after the derived function so the compiler catches typos.\n\nA function declared = 0, such as virtual double area() const = 0;, is pure virtual. A class with one is abstract and cannot be instantiated; derived classes must implement it.\n\nA base class meant to be used through pointers needs a virtual destructor, otherwise delete base_ptr skips the derived destructor. Copying a derived object into a base variable slices off the extra parts and loses the polymorphism.",
            """
            #include <iostream>
            using namespace std;

            class Shape {
            public:
                virtual double area() const { return 0; }
                virtual ~Shape() {}
            };

            class Square : public Shape {
                double s;
            public:
                Square(double side) : s(side) {}
                double area() const override { return s * s; }
            };

            int main() {
                Shape* p = new Square(3);
                cout << p->area() << endl;
                delete p;
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "B", "f is virtual, so the call through the base pointer runs the version of the real object, B.", """
                    class A {
                    public:
                        virtual void f() { cout << "A"; }
                    };
                    class B : public A {
                    public:
                        void f() override { cout << "B"; }
                    };

                    int main() {
                        B b;
                        A* p = &b;
                        p->f();
                    }
                """.trimIndent()),
                mc("What does = 0 after a virtual function declaration make it?", "A pure virtual function, so the class is abstract", "An inline function", "A deleted function", "A static function", why = "Pure virtual functions have no body in the base and force derived classes to provide one.")
            ),
            simple = "Imagine a TV remote with one Play button. Press it on a DVD player, a music box or a streaming stick and each device does its own thing. virtual is the wiring that makes the button reach the real device, not just the label on the remote.",
            quiz = listOf(
                ty("What does this print?", "aB", "f is not virtual so the base reference uses A::f, while g is virtual so B::g runs.", """
                    class A {
                    public:
                        void f() { cout << "a"; }
                        virtual void g() { cout << "A"; }
                    };
                    class B : public A {
                    public:
                        void f() { cout << "b"; }
                        void g() override { cout << "B"; }
                    };

                    int main() {
                        B b;
                        A& r = b;
                        r.f();
                        r.g();
                    }
                """.trimIndent()),
                mc("Does this compile?", "No, S is abstract and cannot be instantiated", "Yes, s is created", "Yes, but calling f crashes", "Only with a virtual destructor", why = "A class with a pure virtual function cannot make objects.", code = """
                    class S {
                    public:
                        virtual void f() = 0;
                    };

                    int main() {
                        S s;
                    }
                """.trimIndent()),
                mc("Why give a base class a virtual destructor?", "So deleting through a base pointer also destroys the derived part", "So the class can be copied", "So the constructor runs twice", "So the class becomes abstract", why = "Without it, delete on a base pointer skips the derived destructor, which is undefined behaviour."),
                ty("What does this print?", "5", "Two B objects return 2 each and the C object uses the inherited base value 1.", """
                    class A {
                    public:
                        virtual int v() { return 1; }
                    };
                    class B : public A {
                    public:
                        int v() override { return 2; }
                    };
                    class C : public A {};

                    int main() {
                        B b;
                        C c;
                        A* arr[3] = {&b, &c, &b};
                        int s = 0;
                        for (A* p : arr) s += p->v();
                        cout << s;
                    }
                """.trimIndent())
            )
        ),
        Lesson(
            "Operator Overloading", 10,
            "Operator overloading lets your own classes use familiar symbols. You write a function named operator followed by the symbol: Vec operator+(const Vec& o) const adds two vectors with a + b.\n\nPrinting an object needs a free function ostream& operator<<(ostream& os, const Vec& v) that writes to os and returns it, so chains keep working. operator== compares, operator[] gives indexing (return a reference to allow writes), and the prefix and postfix ++ are told apart by a dummy int parameter in the postfix one.\n\nKeep the meaning natural. Operators :: and . and ?: cannot be overloaded.",
            """
            #include <iostream>
            using namespace std;

            class Vec {
            public:
                int x, y;
                Vec(int a, int b) : x(a), y(b) {}
                Vec operator+(const Vec& o) const {
                    return Vec(x + o.x, y + o.y);
                }
            };

            ostream& operator<<(ostream& os, const Vec& v) {
                return os << "(" << v.x << "," << v.y << ")";
            }

            int main() {
                Vec a(1, 2), b(3, 4);
                cout << a + b << endl;
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "24", "a + b is (4, 6) and 4 * 6 = 24.", """
                    class Vec {
                    public:
                        int x, y;
                        Vec(int a, int b) : x(a), y(b) {}
                        Vec operator+(const Vec& o) const { return Vec(x + o.x, y + o.y); }
                    };

                    int main() {
                        Vec a(1, 2), b(3, 4);
                        Vec c = a + b;
                        cout << c.x * c.y;
                    }
                """.trimIndent()),
                mc("Which function name overloads the + operator?", "operator+", "plus", "add+", "__add__", why = "In C++ you write the word operator followed by the symbol.")
            ),
            simple = "Operators are just functions with a pretty costume. When you write a + b for two vectors, you are teaching the plus sign a new trick for your own type, like teaching a parrot to say a new word. The rule: only teach it words that still make sense.",
            quiz = listOf(
                ty("What does this print?", "20", "c++ returns the old copy (n = 0) and then n becomes 1, ++c makes it 2. d holds the old 0.", """
                    class C {
                    public:
                        int n = 0;
                        C& operator++() { ++n; return *this; }
                        C operator++(int) { C old = *this; ++n; return old; }
                    };

                    int main() {
                        C c;
                        C d = c++;
                        ++c;
                        cout << c.n << d.n;
                    }
                """.trimIndent()),
                mc("Which operator can NOT be overloaded?", "::", "[]", "()", "==", why = "The scope resolution operator, along with . and ?:, is fixed by the language."),
                ty("What does this print?", "11", "x == y is true so 1 prints, and x.a != 4 is also true.", """
                    class P {
                    public:
                        int a;
                        P(int v) : a(v) {}
                        bool operator==(const P& o) const { return a == o.a; }
                    };

                    int main() {
                        P x(3), y(3);
                        cout << (x == y) << (x.a != 4);
                    }
                """.trimIndent()),
                ty("What does this print?", "14", "operator[] returns a reference, so r[1] = 9 changes the array. Then 5 + 9 = 14.", """
                    class Row {
                    public:
                        int d[3] = {5, 6, 7};
                        int& operator[](int i) { return d[i]; }
                    };

                    int main() {
                        Row r;
                        r[1] = 9;
                        cout << r[0] + r[1];
                    }
                """.trimIndent())
            )
        ),
        Lesson(
            "Templates", 10,
            "A template is a recipe for code that works with any type. template <typename T> T biggest(T a, T b) defines one function pattern, and the compiler generates a real version for each type you use. This happens at compile time, so there is no speed penalty.\n\nThe compiler usually deduces T from the arguments: biggest(3, 7) uses int. If the two arguments disagree (3 and 4.5), deduction fails, so write biggest<double>(3, 4.5) to choose T yourself.\n\nClasses can be templates too: template <typename T> class Box makes Box<int> and Box<string>. Vector, map and the rest of the standard library are class templates. A non-type parameter such as template <int N> takes a constant number.",
            """
            #include <iostream>
            using namespace std;

            template <typename T>
            T biggest(T a, T b) {
                return (a > b) ? a : b;
            }

            int main() {
                cout << biggest(3, 7) << " "
                     << biggest(2.5, 1.5) << " "
                     << biggest('a', 'z') << endl;
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "10", "T is deduced as int and the bigger value is 10.", """
                    template <typename T>
                    T biggest(T a, T b) { return (a > b) ? a : b; }

                    int main() {
                        cout << biggest(10, 4);
                    }
                """.trimIndent()),
                mc("In template <typename T>, what is T?", "A placeholder for a type", "A variable", "A macro", "A runtime object", why = "T stands for a type that the compiler fills in.")
            ),
            simple = "A template is a cookie cutter factory. You make one cutter shape, and the factory presses it into any dough you give it: sugar, chocolate or ginger. You do not write three recipes. The compiler bakes a separate tray for each dough you actually use.",
            quiz = listOf(
                mc("Does this call compile?", "No, T would have to be both int and double", "Yes, it returns 4.5", "Yes, it returns 4", "Yes, it returns 3", why = "Deduction sees int for a and double for b, which conflict. Write biggest<double>(3, 4.5) to fix it.", code = """
                    template <typename T>
                    T biggest(T a, T b) { return (a > b) ? a : b; }

                    int main() {
                        cout << biggest(3, 4.5);
                    }
                """.trimIndent()),
                ty("What does this print?", "4hi", "Box<int> holds 4 and Box<string> holds hi, so the two values print one after another.", """
                    template <typename T>
                    class Box {
                        T v;
                    public:
                        Box(T value) : v(value) {}
                        T get() const { return v; }
                    };

                    int main() {
                        Box<int> a(4);
                        Box<string> b("hi");
                        cout << a.get() << b.get();
                    }
                """.trimIndent()),
                ty("What does this print?", "4.5", "T is chosen as double, so 3 is converted and the bigger value is 4.5.", """
                    template <typename T>
                    T biggest(T a, T b) { return (a > b) ? a : b; }

                    int main() {
                        cout << biggest<double>(3, 4.5);
                    }
                """.trimIndent()),
                ty("What does this print?", "12", "N is the constant 3 fixed at compile time, so times<3>(4) is 4 * 3.", """
                    template <int N>
                    int times(int x) { return x * N; }

                    int main() {
                        cout << times<3>(4);
                    }
                """.trimIndent())
            )
        ),
        Lesson(
            "STL: map, set & algorithms", 10,
            "The Standard Template Library gives ready-made containers and algorithms. std::map<K, V> stores key-value pairs sorted by key. m[key] inserts a default value (0 for int) if the key is missing, while m.count(key) and m.find(key) look without inserting. Each element is a pair with first (the key) and second (the value).\n\nstd::set keeps unique values in sorted order, so inserting a duplicate does nothing.\n\n<algorithm> works on iterator ranges: sort(v.begin(), v.end()), reverse, find, count, max_element and more. Pass a comparison such as greater<int>() or a lambda to change the order. accumulate lives in <numeric>.",
            """
            #include <iostream>
            #include <map>
            #include <string>
            using namespace std;

            int main() {
                map<string, int> votes;
                votes["ann"]++;
                votes["bob"] += 2;
                votes["ann"]++;
                for (auto& p : votes)
                    cout << p.first << "=" << p.second << " ";
                cout << endl;
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "3", "A set keeps each value once, so the values are 1, 2 and 3.", """
                    set<int> s = {3, 1, 3, 2, 1};
                    cout << s.size();
                """.trimIndent()),
                mc("Which header declares sort?", "<algorithm>", "<vector>", "<sort>", "<utility>", why = "sort, find, count, reverse and friends live in <algorithm>.")
            ),
            simple = "A map is a phone book: look up a name (key) and get a number (value), and the pages are always in alphabetical order. A set is a guest list that refuses to write the same name twice. The algorithms are tools in a shared toolbox that work on any container: just tell them where the list starts and ends.",
            quiz = listOf(
                ty("What does this print?", "01", "m[x] inserts x with value 0 and returns it, so a is 0 and the map ends with size 1.", """
                    map<string, int> m;
                    int a = m["x"];
                    cout << a << m.size();
                """.trimIndent()),
                ty("What does this print?", "14", "After sorting the vector is 1, 3, 4, so the first element is 1 and the last is 4.", """
                    vector<int> v = {4, 1, 3};
                    sort(v.begin(), v.end());
                    cout << v[0] << v[2];
                """.trimIndent()),
                mc("In what order does a loop over a std::map visit its elements?", "Sorted by key", "In insertion order", "In random order", "Sorted by value", why = "std::map is an ordered container, so it iterates in ascending key order."),
                ty("What does this print?", "431", "greater<int>() makes sort put the biggest first.", """
                    vector<int> v = {4, 1, 3};
                    sort(v.begin(), v.end(), greater<int>());
                    cout << v[0] << v[1] << v[2];
                """.trimIndent())
            )
        ),
        Lesson(
            "Exceptions", 10,
            "Exceptions separate error handling from normal code. You throw a value when something goes wrong, and a try block followed by catch handlers decides what to do. Code between the throw and the end of the try block is skipped.\n\nThe standard library offers std::exception and children such as runtime_error, invalid_argument and out_of_range, all with a what() function that returns the message. Catch them by const reference: catch (const exception& e).\n\nHandlers are tried from top to bottom and the first match wins, so list specific types before general ones. catch (...) catches anything. While an exception travels up, local objects are destroyed on the way (stack unwinding). An exception that nobody catches ends the program.",
            """
            #include <iostream>
            #include <stdexcept>
            using namespace std;

            double divide(int a, int b) {
                if (b == 0) throw runtime_error("divide by zero");
                return (double)a / b;
            }

            int main() {
                try {
                    cout << divide(6, 3) << endl;
                    cout << divide(1, 0) << endl;
                } catch (const exception& e) {
                    cout << "Error: " << e.what() << endl;
                }
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "6", "The thrown int 5 is caught by catch (int e) and 5 + 1 is printed.", """
                    try {
                        throw 5;
                    } catch (int e) {
                        cout << e + 1;
                    }
                """.trimIndent()),
                mc("Which keyword raises an exception?", "throw", "raise", "error", "throws", why = "C++ uses throw to raise and catch to handle.")
            ),
            simple = "An exception is a fire alarm. Instead of every room checking for smoke, one person pulls the alarm and the whole building jumps to the emergency plan (the catch). Everything that was half finished is dropped, but the lights in each room get switched off properly on the way out.",
            quiz = listOf(
                ty("What does this print?", "acd", "b is skipped because the throw jumps straight to the catch, and d runs after the try block.", """
                    try {
                        cout << "a";
                        throw 1;
                        cout << "b";
                    } catch (int) {
                        cout << "c";
                    }
                    cout << "d";
                """.trimIndent()),
                ty("What does this print?", "E", "runtime_error is a kind of exception, and the first matching handler wins.", """
                    try {
                        throw runtime_error("x");
                    } catch (const exception&) {
                        cout << "E";
                    } catch (const runtime_error&) {
                        cout << "R";
                    }
                """.trimIndent()),
                ty("What does this print?", "gc", "While the exception leaves f, the local g is destroyed (prints g), then the handler prints c.", """
                    class G {
                    public:
                        ~G() { cout << "g"; }
                    };

                    void f() {
                        G g;
                        throw 1;
                    }

                    int main() {
                        try {
                            f();
                        } catch (int) {
                            cout << "c";
                        }
                    }
                """.trimIndent()),
                mc("What does catch (...) do?", "It catches an exception of any type", "It catches only int", "It rethrows the exception", "It is a syntax error", why = "The ellipsis handler is the catch-all, and it belongs at the end of the list.")
            )
        ),
        Lesson(
            "File Streams", 10,
            "With #include <fstream> you get ofstream (write to a file), ifstream (read from a file) and fstream (both). They work just like cout and cin: out << x writes and in >> x reads.\n\nCheck that a file opened with in.is_open() because a missing file does not throw by default. Use getline(in, line) to read line by line, or while (in >> x) to read values until the stream fails.\n\nBy default an ofstream erases the old content. Open it with ios::app to append instead. A stream closes itself when it goes out of scope, but calling close() makes sure everything is flushed first.",
            """
            #include <iostream>
            #include <fstream>
            #include <string>
            using namespace std;

            int main() {
                ofstream out("notes.txt");
                out << "alpha\nbeta\n";
                out.close();

                ifstream in("notes.txt");
                string line;
                int count = 0;
                while (getline(in, line)) {
                    cout << line << endl;
                    count++;
                }
                cout << count << " lines" << endl;
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "60", "Three numbers are written and read back: 10 + 20 + 30.", """
                    ofstream out("n.txt");
                    out << 10 << " " << 20 << " " << 30;
                    out.close();
                    ifstream in("n.txt");
                    int a, b, c;
                    in >> a >> b >> c;
                    cout << a + b + c;
                """.trimIndent()),
                mc("Which class is used to read from a file?", "ifstream", "ofstream", "cout", "ostringstream", why = "ifstream is the input file stream. ofstream writes.")
            ),
            simple = "A file stream is a pipe to a notebook on disk. ofstream is a pen that writes into the notebook, ifstream is your eyes reading it back. Opening for write normally wipes the page clean first, append mode keeps the old text and writes after it.",
            quiz = listOf(
                ty("What does this print?", "11", "The loop reads 5 and 6, then fails on the letter x, so 7 is never read.", """
                    ofstream out("s.txt");
                    out << "5 6 x 7";
                    out.close();
                    ifstream in("s.txt");
                    int x, sum = 0;
                    while (in >> x) sum += x;
                    cout << sum;
                """.trimIndent()),
                ty("What does this print?", "abcd", "ios::app adds cd after the existing ab.", """
                    ofstream o1("t.txt");
                    o1 << "ab";
                    o1.close();
                    ofstream o2("t.txt", ios::app);
                    o2 << "cd";
                    o2.close();
                    ifstream in("t.txt");
                    string s;
                    in >> s;
                    cout << s;
                """.trimIndent()),
                mc("missing.txt does not exist. What does this print?", "closed", "open", "It throws an exception", "It does not compile", why = "A failed open does not throw by default. The stream just reports that it is not open.", code = """
                    ifstream in("missing.txt");
                    cout << (in.is_open() ? "open" : "closed");
                """.trimIndent()),
                ty("What does this print?", "hi", "Opening without ios::app erases the old content, so only hi remains.", """
                    ofstream o1("w.txt");
                    o1 << "long text";
                    o1.close();
                    ofstream o2("w.txt");
                    o2 << "hi";
                    o2.close();
                    ifstream in("w.txt");
                    string s;
                    getline(in, s);
                    cout << s;
                """.trimIndent())
            )
        ),
        Lesson(
            "Lambdas & Smart Pointers", 12,
            "A lambda is a small unnamed function you write on the spot: [capture](parameters) { body }. The capture list decides what outside variables it may use: [x] copies x, [&x] refers to the original, [=] copies everything and [&] references everything. A copy is read-only unless the lambda is marked mutable. Lambdas shine with algorithms such as sort and count_if.\n\nSmart pointers from <memory> manage heap objects for you, so you never write delete. unique_ptr has exactly one owner and cannot be copied, only moved with std::move. shared_ptr lets several owners share an object and frees it when the last owner is gone, and use_count() tells how many there are. Create them with make_unique and make_shared.",
            """
            #include <iostream>
            #include <vector>
            #include <algorithm>
            #include <memory>
            using namespace std;

            int main() {
                vector<int> v = {5, 2, 8, 1};
                sort(v.begin(), v.end(), [](int a, int b) { return a > b; });
                int limit = 3;
                int big = count_if(v.begin(), v.end(), [limit](int x) { return x > limit; });
                cout << v[0] << " " << big << endl;

                auto p = make_unique<int>(42);
                cout << *p << endl;
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "36", "The lambda squares its argument, and 6 * 6 = 36.", """
                    auto sq = [](int x) { return x * x; };
                    cout << sq(6);
                """.trimIndent()),
                mc("Which smart pointer has exactly one owner?", "unique_ptr", "shared_ptr", "weak_ptr", "int*", why = "unique_ptr cannot be copied, so only one owner exists at a time.")
            ),
            simple = "A lambda is a sticky note with a tiny instruction on it that you hand straight to a helper, such as sort this way. The capture list is the pocket where you decide whether to hand over a photocopy of a value or the real thing. A unique_ptr is a single house key, a shared_ptr is a key shared with housemates, and the house is demolished when the last key is returned.",
            quiz = listOf(
                ty("What does this print?", "1", "[n] copied n when the lambda was created, so changing n later has no effect.", """
                    int n = 1;
                    auto f = [n]() { return n; };
                    n = 5;
                    cout << f();
                """.trimIndent()),
                ty("What does this print?", "6", "[&total] refers to the real variable, so each call adds to it: 1 + 2 + 3.", """
                    int total = 0;
                    vector<int> v = {1, 2, 3};
                    for_each(v.begin(), v.end(), [&total](int x) { total += x; });
                    cout << total;
                """.trimIndent()),
                ty("What does this print?", "2", "a and b own the object. c lived only inside the inner block, so two owners remain.", """
                    auto a = make_shared<int>(7);
                    auto b = a;
                    {
                        auto c = a;
                    }
                    cout << a.use_count();
                """.trimIndent()),
                mc("Does this compile?", "No, a unique_ptr cannot be copied", "Yes, both own the int", "Yes, b is null", "Yes, a is null", why = "unique_ptr has one owner. Use std::move(a) to transfer ownership.", code = """
                    unique_ptr<int> a = make_unique<int>(1);
                    unique_ptr<int> b = a;
                """.trimIndent())
            )
        )
    ),
    extra = emptyList()
)
