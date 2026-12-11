package com.cracked.app

internal val PAGES_JAVA_2: Map<String, List<LessonPage>> = mapOf(
    "Strings & StringBuilder" to listOf(
        LessonPage(
            title = "Strings Cannot Change",
            text = "In Java a String is immutable: once created, its characters can never be changed. Think of a printed photo. You cannot edit the photo itself; to 'change' it you must print a new one.\n\nMethods like toUpperCase() or replace() do not touch the original. They return a brand new String.\n\nThat is why the line word.toUpperCase(); alone seems to do nothing. You must save the result: word = word.toUpperCase();",
            code = """
                String word = "java";
                word.toUpperCase();
                System.out.println(word);
                word = word.toUpperCase();
                System.out.println(word);
                // Output:
                // java
                // JAVA
            """.trimIndent(),
            titleBn = "String বদলানো যায় না",
            textBn = "Java তে String হলো immutable: একবার তৈরি হলে তার অক্ষর আর বদলানো যায় না। প্রিন্ট করা ছবির কথা ভাবো। ছবিটি এডিট করা যায় না; 'বদলাতে' হলে নতুন ছবি প্রিন্ট করতে হয়।\n\ntoUpperCase() বা replace() এর মতো method মূল String ছোঁয় না। এরা একদম নতুন String ফেরত দেয়।\n\nতাই শুধু word.toUpperCase(); লিখলে মনে হয় কিছুই হয়নি। ফল সংরক্ষণ করতে হবে: word = word.toUpperCase();"
        ),
        LessonPage(
            title = "Useful String Methods",
            text = "Strings come with many helpers. Here are the ones you will use most.\n\n- trim(): removes spaces at both ends\n- replace(a, b): swaps text a for text b\n- indexOf(x): position of x, or -1 if not found\n- contains(x): true if x is inside\n- split(\",\"): cuts a String into an array of pieces\n\nYou can chain them: each method returns a new String that the next method works on.",
            code = """
                String s = "  red,green,blue  ";
                String t = s.trim();
                System.out.println(t.indexOf("green"));
                System.out.println(t.contains("pink"));
                String[] parts = t.split(",");
                System.out.println(parts[2]);
                // Output:
                // 4
                // false
                // blue
            """.trimIndent(),
            titleBn = "কাজের String method",
            textBn = "String এর সঙ্গে অনেক সহায়ক method আসে। সবচেয়ে বেশি ব্যবহৃত কয়েকটি:\n\n- trim(): দুই প্রান্তের ফাঁকা জায়গা মোছে\n- replace(a, b): লেখা a এর বদলে b বসায়\n- indexOf(x): x এর অবস্থান, না পেলে -1\n- contains(x): x ভেতরে থাকলে true\n- split(\",\"): String কে টুকরো করে অ্যারে বানায়\n\nএগুলো একটার পর একটা জুড়ে ব্যবহার করা যায়: প্রতিটি method নতুন String ফেরত দেয় যা পরেরটি ব্যবহার করে।"
        ),
        LessonPage(
            title = "StringBuilder",
            text = "Joining Strings with + inside a loop creates a new String every single time. With thousands of steps that is slow and wasteful, like rewriting a whole page just to add one word.\n\nStringBuilder is a notebook you can edit in place. append() adds text at the end, insert() adds in the middle, reverse() flips it, and toString() gives you a normal String.\n\nTrace: start empty, append A, append B, append C, and you hold 'ABC'.",
            code = """
                StringBuilder sb = new StringBuilder();
                for (char c = 'A'; c <= 'C'; c++) {
                    sb.append(c);
                }
                sb.append("!");
                System.out.println(sb.toString());
                System.out.println(sb.reverse());
                // Output:
                // ABC!
                // !CBA
            """.trimIndent(),
            titleBn = "StringBuilder",
            textBn = "লুপের ভেতরে + দিয়ে String জোড়া দিলে প্রতিবার নতুন String তৈরি হয়। হাজার ধাপে এটি ধীর ও অপচয়ী, যেন একটি শব্দ যোগ করতে পুরো পাতা আবার লেখা।\n\nStringBuilder হলো এমন খাতা যা জায়গায় বসে এডিট করা যায়। append() শেষে লেখা যোগ করে, insert() মাঝখানে বসায়, reverse() উল্টে দেয়, আর toString() সাধারণ String দেয়।\n\nট্রেস: খালি থেকে শুরু, A যোগ, B যোগ, C যোগ, ফলে আছে 'ABC'।"
        ),
        LessonPage(
            title = "Comparing and Common Mistakes",
            text = "Remember: compare Strings with equals(), not ==. Use compareTo() when you need alphabetical order. It returns a negative number if the first comes earlier, zero if equal, and a positive number if later.\n\nCommon mistakes:\n- Using == on Strings.\n- Ignoring the returned String from methods like trim().\n- Using + in a big loop instead of StringBuilder.\n- Calling split with a symbol like \".\" without care, since some symbols have special meaning.\n\nPractice idea: reverse a word using StringBuilder and check if it is a palindrome.",
            code = """
                String a = "apple";
                String b = "banana";
                System.out.println(a.compareTo(b) < 0);
                String w = "level";
                String r = new StringBuilder(w).reverse().toString();
                System.out.println(w.equals(r));
                // Output:
                // true
                // true
            """.trimIndent(),
            titleBn = "তুলনা ও সাধারণ ভুল",
            textBn = "মনে রাখো: String তুলনা করো equals() দিয়ে, == দিয়ে নয়। বর্ণানুক্রম জানতে compareTo() ব্যবহার করো। প্রথমটি আগে এলে ঋণাত্মক সংখ্যা, সমান হলে শূন্য, পরে এলে ধনাত্মক সংখ্যা দেয়।\n\nসাধারণ ভুল:\n- String এ == ব্যবহার।\n- trim() এর মতো method এর ফেরত আসা String উপেক্ষা করা।\n- বড় লুপে StringBuilder এর বদলে + ব্যবহার।\n- \".\" এর মতো চিহ্ন দিয়ে সাবধানতা ছাড়া split করা, কারণ কিছু চিহ্নের বিশেষ অর্থ আছে।\n\nঅনুশীলনের আইডিয়া: StringBuilder দিয়ে একটি শব্দ উল্টে দেখো সেটি palindrome কি না।"
        )
    ),
    "Objects: Encapsulation & static" to listOf(
        LessonPage(
            title = "Why Hide Data?",
            text = "Imagine a bank account where anyone could type any number into the balance. Chaos! Encapsulation means protecting an object's data and allowing access only through controlled doors.\n\nA TV remote is a good analogy: you press buttons, but you cannot touch the circuits inside.\n\nIn Java we mark fields private, so only code inside the class can touch them. Outside code must use public methods.\n\nThis keeps data safe and lets you add rules, like 'balance can never go below zero'.",
            code = """
                class Account {
                    private int balance = 100;
                }

                Account a = new Account();
                // a.balance = 5000;  // Error: balance is private
            """.trimIndent(),
            titleBn = "ডেটা লুকানো কেন?",
            textBn = "ভাবো এমন ব্যাংক অ্যাকাউন্ট যেখানে যে কেউ ব্যালেন্সে যেকোনো সংখ্যা লিখতে পারে। বিশৃঙ্খলা! Encapsulation মানে object এর ডেটা রক্ষা করা এবং শুধু নিয়ন্ত্রিত দরজা দিয়ে প্রবেশ দেওয়া।\n\nটিভি রিমোট ভালো উদাহরণ: তুমি বোতাম টেপো, কিন্তু ভেতরের সার্কিট ছুঁতে পারো না।\n\nJava তে field কে private করি, ফলে শুধু class এর ভেতরের কোড সেটি ছুঁতে পারে। বাইরের কোডকে public method ব্যবহার করতে হয়।\n\nএতে ডেটা নিরাপদ থাকে এবং নিয়ম যোগ করা যায়, যেমন 'ব্যালেন্স শূন্যের নিচে যাবে না'।"
        ),
        LessonPage(
            title = "Getters and Setters",
            text = "A getter is a public method that reads a private field. A setter is a public method that changes it, and it can check the new value first.\n\nBy convention they are named getBalance() and setBalance(). Here deposit() refuses a negative amount, so the balance stays valid.\n\nTrace: balance is 100, deposit(50) passes the check, balance becomes 150. Then deposit(-20) is rejected and the balance stays 150.",
            code = """
                class Account {
                    private int balance = 100;

                    int getBalance() { return balance; }

                    void deposit(int amount) {
                        if (amount > 0) {
                            balance = balance + amount;
                        }
                    }
                }
                // a.deposit(50); a.deposit(-20);
                // a.getBalance() -> 150
            """.trimIndent(),
            titleBn = "Getter ও Setter",
            textBn = "getter হলো public method যা private field পড়ে। setter হলো public method যা সেটি বদলায়, এবং নতুন মান আগে পরীক্ষা করে নিতে পারে।\n\nরীতি অনুযায়ী নাম হয় getBalance() ও setBalance()। এখানে deposit() ঋণাত্মক পরিমাণ নেয় না, তাই ব্যালেন্স সবসময় বৈধ থাকে।\n\nট্রেস: balance 100, deposit(50) পরীক্ষায় পাস, balance হয় 150। তারপর deposit(-20) প্রত্যাখ্যাত হয়, balance থাকে 150।"
        ),
        LessonPage(
            title = "The static Keyword",
            text = "Normally each object has its own copy of every field. A static member belongs to the class itself, not to any single object. All objects share one copy.\n\nThink of a school: each student has their own roll number (normal field), but the school name is shared by everyone (static field).\n\nYou reach it through the class name: Student.count. A static method can be called without creating an object, like Math.max(3, 7).\n\nA static method cannot use normal fields directly, because it has no particular object.",
            code = """
                class Student {
                    static int count = 0;

                    Student() {
                        count++;
                    }
                }

                new Student();
                new Student();
                System.out.println(Student.count);
                // Output: 2
            """.trimIndent(),
            titleBn = "static কীওয়ার্ড",
            textBn = "সাধারণত প্রতিটি object এর প্রতিটি field এর নিজস্ব কপি থাকে। static সদস্য কোনো একক object এর নয়, class এরই। সব object একটি কপি ভাগ করে।\n\nস্কুলের কথা ভাবো: প্রতিটি ছাত্রের নিজের রোল নম্বর (সাধারণ field), কিন্তু স্কুলের নাম সবার জন্য এক (static field)।\n\nএটি class এর নাম দিয়ে ধরা হয়: Student.count। static method object না বানিয়েই call করা যায়, যেমন Math.max(3, 7)।\n\nstatic method সরাসরি সাধারণ field ব্যবহার করতে পারে না, কারণ তার কাছে নির্দিষ্ট কোনো object নেই।"
        ),
        LessonPage(
            title = "toString, equals and Mistakes",
            text = "Printing an object normally shows something like Dog@1b6d3586, which is useless. Override toString() to print something readable.\n\nSimilarly, == on objects checks if they are the very same object. Override equals() to compare by content.\n\nCommon mistakes:\n- Making fields public 'to save time'.\n- Using a non-static field inside a static method.\n- Forgetting that two new objects with identical data are still different for ==.\n\nPractice idea: build a Person class with a private age and a setter that rejects ages below 0.",
            code = """
                class Point {
                    int x, y;
                    Point(int x, int y) { this.x = x; this.y = y; }

                    @Override
                    public String toString() {
                        return "(" + x + ", " + y + ")";
                    }
                }

                System.out.println(new Point(2, 5));
                // Output: (2, 5)
            """.trimIndent(),
            titleBn = "toString, equals ও সাধারণ ভুল",
            textBn = "object প্রিন্ট করলে সাধারণত Dog@1b6d3586 এর মতো অর্থহীন কিছু আসে। পড়ার মতো কিছু পেতে toString() override করো।\n\nতেমনি object এ == দেখে দুটি ঠিক একই object কি না। বিষয়বস্তু দিয়ে তুলনা করতে equals() override করো।\n\nসাধারণ ভুল:\n- 'সময় বাঁচাতে' field public করে দেওয়া।\n- static method এর ভেতরে non-static field ব্যবহার।\n- ভুলে যাওয়া যে একই ডেটার দুটি আলাদা new object == এর কাছে ভিন্ন।\n\nঅনুশীলনের আইডিয়া: Person class বানাও যাতে private age আছে এবং setter 0 এর কম বয়স প্রত্যাখ্যান করে।"
        )
    ),
    "Inheritance & Polymorphism" to listOf(
        LessonPage(
            title = "A Quick Look Back at Inheritance",
            text = "Inheritance lets a subclass reuse a superclass using extends. A Car is a Vehicle, so Car gets everything Vehicle has.\n\nThe subclass can also override a method to behave differently. Imagine a family recipe: the child keeps the base recipe but changes the spice.\n\nIn the example, both classes have move(). A Car object uses its own version because the subclass version wins.\n\nThe word protected lets subclasses (but not outsiders) use a field.",
            code = """
                class Vehicle {
                    void move() { System.out.println("Moving"); }
                }

                class Car extends Vehicle {
                    @Override
                    void move() { System.out.println("Driving"); }
                }

                new Car().move();
                // Output: Driving
            """.trimIndent(),
            titleBn = "Inheritance এর দ্রুত পুনরালোচনা",
            textBn = "Inheritance এ subclass, extends দিয়ে superclass পুনরায় ব্যবহার করে। Car একটি Vehicle, তাই Car, Vehicle এর সবকিছু পায়।\n\nsubclass ভিন্নভাবে আচরণ করতে method override করতেও পারে। পারিবারিক রেসিপির কথা ভাবো: সন্তান মূল রেসিপি রাখে কিন্তু মশলা বদলায়।\n\nউদাহরণে দুই class এই move() আছে। Car object নিজের সংস্করণ ব্যবহার করে, কারণ subclass এর সংস্করণই জেতে।\n\nprotected শব্দ subclass কে (বাইরের কাউকে নয়) field ব্যবহার করতে দেয়।"
        ),
        LessonPage(
            title = "What is Polymorphism?",
            text = "Polymorphism means 'many forms'. A superclass variable can hold any subclass object. A remote control with one 'play' button works for a TV, a speaker or a DVD player, each doing its own thing.\n\nHere the variable type is Animal, but the real objects are Dog and Cat. When we call speak(), Java looks at the real object and runs its version. This choice happens while the program runs.\n\nThe benefit: one piece of code handles many types.",
            code = """
                class Animal { void speak() { System.out.println("..."); } }
                class Dog extends Animal { void speak() { System.out.println("Woof"); } }
                class Cat extends Animal { void speak() { System.out.println("Meow"); } }

                Animal a = new Dog();
                Animal b = new Cat();
                a.speak();
                b.speak();
                // Output:
                // Woof
                // Meow
            """.trimIndent(),
            titleBn = "Polymorphism কী?",
            textBn = "Polymorphism মানে 'বহু রূপ'। superclass ভ্যারিয়েবল যেকোনো subclass object ধরে রাখতে পারে। একটি 'play' বোতামওয়ালা রিমোট টিভি, স্পিকার বা ডিভিডি প্লেয়ারে কাজ করে, প্রত্যেকে নিজের মতো করে।\n\nএখানে ভ্যারিয়েবলের টাইপ Animal, কিন্তু আসল object হলো Dog ও Cat। speak() call করলে Java আসল object দেখে তার সংস্করণ চালায়। এই সিদ্ধান্ত প্রোগ্রাম চলার সময় হয়।\n\nসুবিধা: একটি কোড অনেক টাইপ সামলায়।"
        ),
        LessonPage(
            title = "Polymorphism in Action",
            text = "The real power appears with arrays or lists of the parent type. You can loop through them and call the same method; each object responds in its own way.\n\nTrace: i = 0 holds a Dog, so Woof; i = 1 holds a Cat, so Meow. The loop code never needs to know which animal it has.\n\nIf you add a new class Cow later, this loop still works without any change.\n\nYou can check a real type with instanceof, and cast down when needed, but try to avoid it.",
            code = """
                Animal[] zoo = { new Dog(), new Cat(), new Dog() };
                for (Animal an : zoo) {
                    an.speak();
                }
                // Output:
                // Woof
                // Meow
                // Woof
            """.trimIndent(),
            titleBn = "Polymorphism এর প্রয়োগ",
            textBn = "আসল শক্তি দেখা যায় প্যারেন্ট টাইপের অ্যারে বা তালিকায়। লুপ চালিয়ে একই method call করলে প্রতিটি object নিজের মতো সাড়া দেয়।\n\nট্রেস: i = 0 তে Dog, তাই Woof; i = 1 এ Cat, তাই Meow। লুপের কোডকে জানতে হয় না কোন প্রাণী আছে।\n\nপরে Cow class যোগ করলেও এই লুপ কোনো বদল ছাড়াই কাজ করবে।\n\ninstanceof দিয়ে আসল টাইপ পরীক্ষা এবং দরকারে কাস্ট করা যায়, তবে যথাসম্ভব এড়িয়ে চলো।"
        ),
        LessonPage(
            title = "Common Mistakes",
            text = "Watch out for these traps.\n\n- Overloading is not overriding. Overloading uses the same name with different parameters. Overriding repeats the exact same signature in a subclass.\n- Fields are not polymorphic. Only methods are chosen by the real object.\n- A superclass variable can only call methods the superclass declares, even if the real object has more.\n- Marking a method final stops it from being overridden.\n- Forgetting @Override hides spelling mistakes.\n\nPractice idea: create Shape with area(), then Circle and Square that override it, and print areas in a loop.",
            code = """
                class Shape {
                    double area() { return 0; }
                }

                class Square extends Shape {
                    double side = 3;
                    @Override
                    double area() { return side * side; }
                }

                Shape s = new Square();
                System.out.println(s.area());
                // Output: 9.0
            """.trimIndent(),
            titleBn = "সাধারণ ভুল",
            textBn = "এই ফাঁদগুলো থেকে সাবধান।\n\n- Overloading আর overriding এক নয়। Overloading এ নাম এক কিন্তু প্যারামিটার আলাদা। Overriding এ subclass এ হুবহু একই signature আবার লেখা হয়।\n- field polymorphic নয়। শুধু method আসল object দেখে বাছা হয়।\n- superclass ভ্যারিয়েবল শুধু সেই method call করতে পারে যা superclass এ আছে, আসল object এ বেশি থাকলেও।\n- method কে final করলে তা override করা যায় না।\n- @Override ভুলে গেলে বানান ভুল ধরা পড়ে না।\n\nঅনুশীলনের আইডিয়া: area() সহ Shape বানাও, তারপর Circle ও Square এ override করো এবং লুপে ক্ষেত্রফল প্রিন্ট করো।"
        )
    ),
    "Abstract Classes & Interfaces" to listOf(
        LessonPage(
            title = "Why Abstract?",
            text = "Sometimes a class is only an idea. 'Shape' is a good example: you can draw a circle or a square, but you cannot draw just 'a shape'.\n\nAn abstract class is a half-finished blueprint. You cannot create objects from it with new, but other classes can extend it.\n\nIt can contain normal methods, and also abstract methods: promises with no body. Every non-abstract subclass must fill in those promises.\n\nThink of a job description that says 'must be able to cook', leaving each chef to decide how.",
            code = """
                abstract class Shape {
                    abstract double area();
                }

                // Shape s = new Shape();  // Error: abstract
            """.trimIndent(),
            titleBn = "Abstract কেন?",
            textBn = "কখনো class শুধু একটি ধারণা। 'Shape' ভালো উদাহরণ: বৃত্ত বা বর্গ আঁকা যায়, কিন্তু শুধু 'একটি আকৃতি' আঁকা যায় না।\n\nabstract class হলো আধা-সমাপ্ত নকশা। new দিয়ে এর object বানানো যায় না, কিন্তু অন্য class এটি extend করতে পারে।\n\nএতে সাধারণ method থাকতে পারে, আর abstract method ও থাকতে পারে: বডি ছাড়া প্রতিশ্রুতি। প্রতিটি non-abstract subclass কে সেই প্রতিশ্রুতি পূরণ করতে হয়।\n\nভাবো একটি চাকরির বিবরণ 'রান্না জানতে হবে', কীভাবে রাঁধবে তা প্রতিটি বাবুর্চির ওপর।"
        ),
        LessonPage(
            title = "Using an Abstract Class",
            text = "A subclass uses extends and must implement every abstract method, or it must itself be abstract.\n\nHere Circle fills in area(). The abstract parent can also hold shared code, like describe(), that calls the abstract method. Each shape then prints its own result.\n\nTrace: new Circle(2) creates the object; describe() runs from the parent, calls area(), which runs Circle's version: 3.14 * 2 * 2 = 12.56.",
            code = """
                abstract class Shape {
                    abstract double area();
                    void describe() {
                        System.out.println("Area = " + area());
                    }
                }

                class Circle extends Shape {
                    double r;
                    Circle(double r) { this.r = r; }
                    double area() { return 3.14 * r * r; }
                }

                new Circle(2).describe();
                // Output: Area = 12.56
            """.trimIndent(),
            titleBn = "Abstract class ব্যবহার",
            textBn = "subclass, extends ব্যবহার করে এবং প্রতিটি abstract method বাস্তবায়ন করতে হয়, নইলে সেটিকেও abstract হতে হয়।\n\nএখানে Circle, area() পূরণ করেছে। abstract প্যারেন্ট শেয়ার্ড কোডও রাখতে পারে, যেমন describe(), যা abstract method ডাকে। তখন প্রতিটি আকৃতি নিজের ফল প্রিন্ট করে।\n\nট্রেস: new Circle(2) object বানায়; describe() প্যারেন্ট থেকে চলে, area() ডাকে, যা Circle এর সংস্করণ চালায়: 3.14 * 2 * 2 = 12.56।"
        ),
        LessonPage(
            title = "Interfaces",
            text = "An interface is a pure contract: a list of methods a class promises to have, with no data. Think of a power socket: any device with the right plug works, no matter what the device is.\n\nA class signs the contract with implements. Unlike extends, a class can implement many interfaces.\n\nInterface methods are public automatically. Use an interface when unrelated classes share an ability, like Flyable for both Bird and Airplane.",
            code = """
                interface Flyable {
                    void fly();
                }

                class Bird implements Flyable {
                    public void fly() {
                        System.out.println("Flapping wings");
                    }
                }

                Flyable f = new Bird();
                f.fly();
                // Output: Flapping wings
            """.trimIndent(),
            titleBn = "Interface",
            textBn = "interface হলো খাঁটি চুক্তি: কিছু method এর তালিকা যা class রাখার প্রতিশ্রুতি দেয়, কোনো ডেটা নেই। পাওয়ার সকেটের কথা ভাবো: সঠিক প্লাগ থাকলেই যেকোনো যন্ত্র চলে, যন্ত্র যা-ই হোক।\n\nclass, implements দিয়ে চুক্তিতে সই করে। extends এর বিপরীতে একটি class অনেক interface implement করতে পারে।\n\ninterface এর method স্বয়ংক্রিয়ভাবে public। সম্পর্কহীন class এর সমান ক্ষমতা থাকলে interface ব্যবহার করো, যেমন Bird ও Airplane উভয়ের জন্য Flyable।"
        ),
        LessonPage(
            title = "Abstract Class vs Interface",
            text = "How do you choose?\n\n- Abstract class: use it for closely related classes that share code and data. A class can extend only one.\n- Interface: use it for a shared ability across different classes. A class can implement many.\n\nCommon mistakes:\n- Trying to create an object with new on an abstract class or interface.\n- Forgetting to make the implementing method public.\n- Not implementing every abstract method.\n\nPractice idea: write an interface Drawable with draw(), implement it in two classes, store them in one array and call draw() on each.",
            code = """
                interface Swimmer { void swim(); }
                interface Walker { void walk(); }

                class Duck implements Swimmer, Walker {
                    public void swim() { System.out.println("Paddle"); }
                    public void walk() { System.out.println("Waddle"); }
                }

                Duck d = new Duck();
                d.swim();
                d.walk();
                // Output:
                // Paddle
                // Waddle
            """.trimIndent(),
            titleBn = "Abstract class বনাম Interface",
            textBn = "কীভাবে বাছবে?\n\n- Abstract class: ঘনিষ্ঠভাবে সম্পর্কিত class যারা কোড ও ডেটা ভাগ করে, তাদের জন্য। একটি class কেবল একটিই extend করতে পারে।\n- Interface: ভিন্ন ভিন্ন class এর সাধারণ ক্ষমতার জন্য। একটি class অনেকগুলো implement করতে পারে।\n\nসাধারণ ভুল:\n- abstract class বা interface এ new দিয়ে object বানানোর চেষ্টা।\n- বাস্তবায়নকারী method কে public করতে ভুলে যাওয়া।\n- সব abstract method বাস্তবায়ন না করা।\n\nঅনুশীলনের আইডিয়া: draw() সহ Drawable interface লেখো, দুটি class এ implement করো, একটি অ্যারেতে রেখে প্রতিটিতে draw() call করো।"
        )
    ),
    "Enums & Records" to listOf(
        LessonPage(
            title = "What is an Enum?",
            text = "An enum is a type with a small, fixed set of allowed values. Days of the week, traffic light colors or game levels are perfect examples.\n\nWithout enums you might store a day as a number or String, and then typos like \"Mnday\" slip through. With an enum, only the listed names are allowed and Java catches mistakes while you write.\n\nBy convention the values are written in CAPITAL letters.",
            code = """
                enum Light { RED, YELLOW, GREEN }

                Light now = Light.GREEN;
                System.out.println(now);
                // Output: GREEN
                // Light bad = Light.PURPLE;  // Error
            """.trimIndent(),
            titleBn = "Enum কী?",
            textBn = "enum হলো এমন টাইপ যার অনুমোদিত মানের একটি ছোট, নির্দিষ্ট সেট থাকে। সপ্তাহের দিন, ট্রাফিক লাইটের রং বা গেমের লেভেল ভালো উদাহরণ।\n\nenum ছাড়া দিনকে সংখ্যা বা String এ রাখলে \"Mnday\" এর মতো টাইপো ঢুকে পড়তে পারে। enum এ শুধু তালিকার নামগুলোই চলে, আর লেখার সময়ই Java ভুল ধরে।\n\nরীতি অনুযায়ী মানগুলো বড় হাতের অক্ষরে লেখা হয়।"
        ),
        LessonPage(
            title = "Enums with switch and Fields",
            text = "Enums work beautifully with switch. Each case matches one value.\n\nEnums can also carry data. Add fields and a constructor, and each constant passes its values in parentheses. Useful built-ins: values() returns all constants as an array, and ordinal() gives the position starting at 0.\n\nTrace: size is MEDIUM, so the matching case prints 'Regular'. The break stops it from falling into the next case.",
            code = """
                enum Size { SMALL, MEDIUM, LARGE }

                Size size = Size.MEDIUM;
                switch (size) {
                    case SMALL: System.out.println("Tiny"); break;
                    case MEDIUM: System.out.println("Regular"); break;
                    case LARGE: System.out.println("Huge"); break;
                }
                System.out.println(Size.values().length);
                // Output:
                // Regular
                // 3
            """.trimIndent(),
            titleBn = "switch ও Field সহ Enum",
            textBn = "enum, switch এর সঙ্গে চমৎকার কাজ করে। প্রতিটি case একটি মানের সঙ্গে মেলে।\n\nenum ডেটাও বহন করতে পারে। field ও constructor যোগ করো, তখন প্রতিটি ধ্রুবক বন্ধনীতে নিজের মান দেয়। দরকারি বিল্ট-ইন: values() সব ধ্রুবকের অ্যারে দেয়, আর ordinal() 0 থেকে শুরু করে অবস্থান দেয়।\n\nট্রেস: size হলো MEDIUM, তাই মিলে যাওয়া case 'Regular' প্রিন্ট করে। break পরের case এ গড়িয়ে পড়া থামায়।"
        ),
        LessonPage(
            title = "Records: Compact Data Classes",
            text = "Often you need a class that just holds data, like a Point with x and y. Writing the fields, constructor, getters, toString and equals by hand is long and boring.\n\nA record (Java 16 and newer) does all of that in one line. You list the components, and Java builds everything for you.\n\nThe fields are final, so a record is immutable. Getters are named after the component: p.x(), not getX().",
            code = """
                record Point(int x, int y) { }

                Point p = new Point(3, 4);
                System.out.println(p.x());
                System.out.println(p);
                System.out.println(p.equals(new Point(3, 4)));
                // Output:
                // 3
                // Point[x=3, y=4]
                // true
            """.trimIndent(),
            titleBn = "Record: ছোট ডেটা class",
            textBn = "প্রায়ই এমন class লাগে যা শুধু ডেটা রাখে, যেমন x ও y সহ Point। field, constructor, getter, toString ও equals হাতে লেখা লম্বা ও একঘেয়ে।\n\nrecord (Java 16 ও নতুন) এক লাইনে সব করে দেয়। তুমি শুধু উপাদানগুলো লেখো, বাকি সব Java বানিয়ে দেয়।\n\nfield গুলো final, তাই record অপরিবর্তনীয়। getter এর নাম উপাদানের নামেই: p.x(), getX() নয়।"
        ),
        LessonPage(
            title = "Choosing and Common Mistakes",
            text = "Use an enum when a value must be one of a few fixed options. Use a record when you need a simple, unchangeable bundle of data. Use a normal class when behavior and changing state matter.\n\nCommon mistakes:\n- Comparing enums with equals on Strings instead of ==. Enums are compared safely with ==.\n- Forgetting a break in switch, so cases run together.\n- Trying to change a record field. There are no setters.\n- Writing getX() on a record instead of x().\n\nPractice idea: make an enum Day and a record Task(String title, Day day), then print a few tasks.",
            code = """
                enum Day { MON, TUE }
                record Task(String title, Day day) { }

                Task t = new Task("Study", Day.TUE);
                System.out.println(t.title() + " on " + t.day());
                System.out.println(t.day() == Day.TUE);
                // Output:
                // Study on TUE
                // true
            """.trimIndent(),
            titleBn = "কোনটি বাছবে ও সাধারণ ভুল",
            textBn = "মান যখন কয়েকটি নির্দিষ্ট বিকল্পের একটি হতে হবে তখন enum ব্যবহার করো। সহজ, অপরিবর্তনীয় ডেটার গুচ্ছ লাগলে record ব্যবহার করো। আচরণ ও পরিবর্তনশীল অবস্থা জরুরি হলে সাধারণ class ব্যবহার করো।\n\nসাধারণ ভুল:\n- enum তুলনায় == এর বদলে String এর equals ভাবা। enum নিরাপদে == দিয়ে তুলনা করা যায়।\n- switch এ break ভুলে যাওয়া, ফলে case গুলো একসঙ্গে চলে।\n- record এর field বদলানোর চেষ্টা। কোনো setter নেই।\n- record এ x() এর বদলে getX() লেখা।\n\nঅনুশীলনের আইডিয়া: enum Day ও record Task(String title, Day day) বানিয়ে কয়েকটি task প্রিন্ট করো।"
        )
    ),
    "Generics" to listOf(
        LessonPage(
            title = "The Problem Generics Solve",
            text = "Imagine a box that can hold anything. You put in a String, but when you take it out, Java only knows it is 'an Object'. You must guess the type and cast, and a wrong guess crashes the program while it runs.\n\nGenerics let you label the box: 'this box holds Strings only'. Java then checks at compile time, before the program even runs.\n\nYou have already used generics: ArrayList<String> means a list of Strings only.",
            code = """
                ArrayList<String> names = new ArrayList<>();
                names.add("Araf");
                // names.add(42);  // Error: not a String
                String first = names.get(0);
                System.out.println(first);
                // Output: Araf
            """.trimIndent(),
            titleBn = "Generics কোন সমস্যা সমাধান করে",
            textBn = "ভাবো এমন বাক্স যাতে সবকিছু রাখা যায়। String রাখলে, বের করার সময় Java জানে শুধু 'এটি একটি Object'। টাইপ আন্দাজ করে কাস্ট করতে হয়, ভুল আন্দাজে প্রোগ্রাম চলার সময় ক্র্যাশ করে।\n\nGenerics বাক্সে লেবেল লাগায়: 'এই বাক্সে শুধু String'। তখন Java প্রোগ্রাম চলার আগেই, কম্পাইল টাইমে পরীক্ষা করে।\n\nতুমি আগেই generics ব্যবহার করেছ: ArrayList<String> মানে শুধু String এর তালিকা।"
        ),
        LessonPage(
            title = "Writing a Generic Class",
            text = "You can write your own. A type parameter, usually named T for 'Type', is a placeholder that gets replaced when someone uses the class.\n\nWrite class Box<T>. Inside, T works like a real type. When you create Box<Integer>, every T becomes Integer.\n\nOne class now serves many types, with no copy-pasting and full type safety.\n\nTrace: Box<String> holds \"Hi\", so get() returns a String without any cast.",
            code = """
                class Box<T> {
                    private T item;
                    void set(T item) { this.item = item; }
                    T get() { return item; }
                }

                Box<String> b = new Box<>();
                b.set("Hi");
                System.out.println(b.get());
                // Output: Hi
            """.trimIndent(),
            titleBn = "Generic class লেখা",
            textBn = "তুমি নিজেও লিখতে পারো। টাইপ প্যারামিটার, সাধারণত 'Type' এর জন্য T নাম দেওয়া হয়, একটি জায়গা-ধারক যা কেউ class ব্যবহার করলে আসল টাইপ দিয়ে বদলে যায়।\n\nclass Box<T> লেখো। ভেতরে T আসল টাইপের মতো কাজ করে। Box<Integer> বানালে প্রতিটি T হয়ে যায় Integer।\n\nএখন একটি class অনেক টাইপে কাজ করে, কপি-পেস্ট ছাড়াই এবং পূর্ণ টাইপ নিরাপত্তাসহ।\n\nট্রেস: Box<String> এ \"Hi\" আছে, তাই get() কাস্ট ছাড়াই String ফেরত দেয়।"
        ),
        LessonPage(
            title = "Generic Methods",
            text = "Methods can be generic too. Put <T> before the return type. Java works out T from the arguments you pass.\n\nThis method prints any array, whether of Strings, Integers or anything else. One method, many types.\n\nYou can also limit T. The form <T extends Comparable<T>> says 'T must be something that can be compared', which lets you use compareTo inside.\n\nNote: generics work only with objects, so write Integer, not int, inside angle brackets.",
            code = """
                static <T> void printAll(T[] items) {
                    for (T x : items) {
                        System.out.println(x);
                    }
                }

                printAll(new String[] {"a", "b"});
                printAll(new Integer[] {1, 2});
                // Output:
                // a
                // b
                // 1
                // 2
            """.trimIndent(),
            titleBn = "Generic method",
            textBn = "method ও generic হতে পারে। return type এর আগে <T> লেখো। তুমি যে আর্গুমেন্ট দাও তা থেকে Java নিজেই T বুঝে নেয়।\n\nএই method যেকোনো অ্যারে প্রিন্ট করে, String, Integer বা অন্য যাই হোক। একটি method, অনেক টাইপ।\n\nT কে সীমিতও করা যায়। <T extends Comparable<T>> বলে 'T অবশ্যই তুলনাযোগ্য কিছু হতে হবে', ফলে ভেতরে compareTo ব্যবহার করা যায়।\n\nমনে রাখো: generics শুধু object এর সঙ্গে কাজ করে, তাই অ্যাঙ্গেল ব্র্যাকেটে int নয়, Integer লেখো।"
        ),
        LessonPage(
            title = "Common Mistakes and Practice",
            text = "Watch out for these.\n\n- Using primitives: ArrayList<int> is an error. Use ArrayList<Integer>.\n- Mixing types: a Box<String> cannot hold a number.\n- Forgetting the diamond <> when creating: new Box<>().\n- Trying new T(); inside a generic class. Java does not allow it.\n- Using the raw type (ArrayList with no <>), which turns off the safety checks.\n\nPractice idea: write a generic class Pair<A, B> with two fields and getters, then make a Pair<String, Integer> for a name and an age.",
            code = """
                class Pair<A, B> {
                    A first;
                    B second;
                    Pair(A first, B second) {
                        this.first = first;
                        this.second = second;
                    }
                }

                Pair<String, Integer> p = new Pair<>("Araf", 19);
                System.out.println(p.first + " " + p.second);
                // Output: Araf 19
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলন",
            textBn = "এগুলো থেকে সাবধান।\n\n- primitive ব্যবহার: ArrayList<int> ভুল। ArrayList<Integer> ব্যবহার করো।\n- টাইপ মেশানো: Box<String> এ সংখ্যা রাখা যায় না।\n- তৈরির সময় diamond <> ভুলে যাওয়া: new Box<>()।\n- generic class এর ভেতরে new T(); করার চেষ্টা। Java এটা অনুমতি দেয় না।\n- raw type ব্যবহার (<> ছাড়া ArrayList), যা নিরাপত্তা পরীক্ষা বন্ধ করে দেয়।\n\nঅনুশীলনের আইডিয়া: দুটি field ও getter সহ generic class Pair<A, B> লেখো, তারপর নাম ও বয়সের জন্য Pair<String, Integer> বানাও।"
        )
    )
)
