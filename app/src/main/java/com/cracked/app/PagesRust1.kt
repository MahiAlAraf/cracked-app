package com.cracked.app

internal val PAGES_RUST_1: Map<String, List<LessonPage>> = mapOf(
    "Hello & Variables" to listOf(
        LessonPage(
            title = "What is Rust? Your first program",
            text = "Rust is a programming language that is fast like C but much safer. Think of it as a very strict teacher: it checks your work before you hand it in, so many bugs never reach the user.\n\nEvery Rust program starts at a function called main. Think of main as the front door of a house: the computer always walks in through it.\n\nThe line println! prints text on the screen. The exclamation mark means it is a macro (a special helper), not a normal function.\n\nOutput:\nHello, Rust!\n\nEach statement ends with a semicolon, just like a full stop ends a sentence.",
            code = """
fn main() {
    println!("Hello, Rust!");
}
""".trimIndent(),
            titleBn = "Rust কী? তোমার প্রথম প্রোগ্রাম",
            textBn = "Rust এমন একটি প্রোগ্রামিং ভাষা যা C এর মতো দ্রুত, কিন্তু অনেক বেশি নিরাপদ। একে একজন কড়া শিক্ষকের মতো ভাবো: কাজ জমা দেওয়ার আগেই সে ভুল ধরে ফেলে, তাই অনেক bug ব্যবহারকারীর কাছে পৌঁছায় না।\n\nপ্রতিটি Rust প্রোগ্রাম main নামের একটি function থেকে শুরু হয়। main হলো বাড়ির সদর দরজার মতো: কম্পিউটার সবসময় এই দরজা দিয়েই ঢোকে।\n\nprintln! screen এ লেখা দেখায়। শেষের ! চিহ্ন মানে এটি একটি macro (বিশেষ সহায়ক), সাধারণ function নয়।\n\nOutput:\nHello, Rust!\n\nপ্রতিটি statement এর শেষে semicolon দিতে হয়, যেমন বাক্যের শেষে দাঁড়ি দিই।"
        ),
        LessonPage(
            title = "Variables are labeled boxes",
            text = "A variable is a labeled box that holds a value. You create one with the keyword let.\n\nIn Rust, a box is locked by default. Once you put 5 inside, you cannot swap it for another number. This is called immutability, and it protects you from accidental changes.\n\nInside println!, the braces {} are a hole where the value is placed.\n\nOutput:\nAge is 20\n\nTry adding the line age = 21; after the let. The compiler will refuse and tell you that you cannot assign twice to an immutable variable.",
            code = """
fn main() {
    let age = 20;
    println!("Age is {}", age);
    // age = 21;  // error: age is locked
}
""".trimIndent(),
            titleBn = "Variable হলো লেবেল লাগানো বাক্স",
            textBn = "Variable হলো লেবেল লাগানো একটি বাক্স, যার ভেতরে একটি মান থাকে। let keyword দিয়ে এটি তৈরি করা হয়।\n\nRust এ বাক্স ডিফল্টভাবে তালা দেওয়া থাকে। একবার 5 রাখলে তুমি সেটি বদলে অন্য সংখ্যা দিতে পারবে না। একে বলে immutability, এটি ভুলে মান বদলে ফেলা থেকে তোমাকে বাঁচায়।\n\nprintln! এর ভেতরে {} হলো একটি ফাঁকা জায়গা, যেখানে মানটি বসে।\n\nOutput:\nAge is 20\n\nlet এর পরে age = 21; লাইনটি যোগ করে দেখো। compiler এটি মানবে না এবং বলবে immutable variable এ দুইবার মান দেওয়া যায় না।"
        ),
        LessonPage(
            title = "mut, shadowing and types",
            text = "If you want a box you can change, write let mut. The word mut means mutable.\n\nShadowing is different: you write let again with the same name and make a brand new box that hides the old one. You can even change its type this way.\n\nCommon types: i32 (whole numbers), f64 (decimals), bool (true or false), char (one letter) and &str (text).\n\nOutput:\n6\n3\n\nThe first line comes from the mutable counter. The second line is the shadowed value, which became a number from the length of the text.",
            code = """
fn main() {
    let mut count = 5;
    count = count + 1;
    println!("{}", count);

    let data = "abc";
    let data = data.len();
    println!("{}", data);
}
""".trimIndent(),
            titleBn = "mut, shadowing এবং type",
            textBn = "যদি এমন বাক্স চাও যা বদলানো যায়, তাহলে let mut লেখো। mut মানে mutable (পরিবর্তনযোগ্য)।\n\nShadowing আলাদা জিনিস: একই নামে আবার let লিখলে একটি নতুন বাক্স তৈরি হয়, যা পুরনোটিকে আড়াল করে দেয়। এভাবে type ও বদলানো যায়।\n\nপরিচিত type: i32 (পূর্ণসংখ্যা), f64 (দশমিক সংখ্যা), bool (true বা false), char (একটি অক্ষর) এবং &str (লেখা)।\n\nOutput:\n6\n3\n\nপ্রথম লাইন এসেছে mutable counter থেকে। দ্বিতীয় লাইন shadowing এর মান, যা লেখার দৈর্ঘ্য থেকে একটি সংখ্যা হয়ে গেছে।"
        ),
        LessonPage(
            title = "Common mistakes and a mini challenge",
            text = "Mistake 1: forgetting mut and then trying to change the variable. Fix: add mut.\n\nMistake 2: forgetting the semicolon at the end of a statement.\n\nMistake 3: mixing types, for example adding an i32 to an f64. Rust never converts silently; you must write 3 as f64.\n\nMistake 4: using a variable that has not been given a value.\n\nMini challenge: create two variables, width and height, multiply them and print the area. Then make one of them mut and change it before printing. Predict the output before you run it.",
            code = """
fn main() {
    let width = 4;
    let height = 3;
    let area = width * height;
    println!("Area = {}", area);
}
""".trimIndent(),
            titleBn = "সাধারণ ভুল এবং ছোট চ্যালেঞ্জ",
            textBn = "ভুল ১: mut লিখতে ভুলে যাওয়া, তারপর variable বদলাতে চাওয়া। সমাধান: mut যোগ করো।\n\nভুল ২: statement এর শেষে semicolon ভুলে যাওয়া।\n\nভুল ৩: type মিশিয়ে ফেলা, যেমন i32 এর সাথে f64 যোগ করা। Rust নিজে থেকে type বদলায় না; তোমাকে লিখতে হবে 3 as f64।\n\nভুল ৪: মান না দিয়েই variable ব্যবহার করা।\n\nছোট চ্যালেঞ্জ: width আর height নামে দুটি variable বানাও, গুণ করে ক্ষেত্রফল print করো। তারপর একটিকে mut করে print করার আগে বদলাও। চালানোর আগে output কী হবে অনুমান করো।"
        )
    ),
    "Control Flow" to listOf(
        LessonPage(
            title = "Programs that make decisions",
            text = "Control flow means choosing which lines of code run. Think of a traffic light: if it is green you go, otherwise you stop.\n\nIn Rust this is the if expression. The condition must be a bool, which means true or false. Rust does not treat the number 1 as true like some languages do.\n\nNo brackets are needed around the condition, but the curly braces are required.\n\nOutput:\nYou can vote\n\nBecause age is 18, the test age >= 18 is true, so the first block runs and the else block is skipped.",
            code = """
fn main() {
    let age = 18;
    if age >= 18 {
        println!("You can vote");
    } else {
        println!("Too young");
    }
}
""".trimIndent(),
            titleBn = "সিদ্ধান্ত নেওয়া প্রোগ্রাম",
            textBn = "Control flow মানে কোন লাইনগুলো চলবে তা বেছে নেওয়া। ট্রাফিক লাইটের কথা ভাবো: সবুজ হলে যাও, না হলে থামো।\n\nRust এ এটি করে if expression। শর্তটি অবশ্যই bool হতে হবে, অর্থাৎ true বা false। কিছু ভাষার মতো Rust 1 কে true ধরে না।\n\nশর্তের চারপাশে বন্ধনী লাগে না, কিন্তু curly braces অবশ্যই লাগে।\n\nOutput:\nYou can vote\n\nage 18 হওয়ায় age >= 18 শর্তটি true, তাই প্রথম block চলে আর else block বাদ পড়ে।"
        ),
        LessonPage(
            title = "if else if and if as a value",
            text = "You can chain tests with else if. Rust checks them from top to bottom and runs only the first one that is true.\n\nA special feature: if is an expression, so it can produce a value. Both branches must give the same type, and there is no semicolon after the value.\n\nOutput:\nB\n\nmarks is 75. The test marks >= 80 fails, then marks >= 70 passes, so grade becomes the letter B.",
            code = """
fn main() {
    let marks = 75;
    let grade = if marks >= 80 {
        "A"
    } else if marks >= 70 {
        "B"
    } else {
        "C"
    };
    println!("{}", grade);
}
""".trimIndent(),
            titleBn = "else if এবং মান হিসেবে if",
            textBn = "else if দিয়ে একাধিক শর্ত পরপর বসানো যায়। Rust উপর থেকে নিচে পরীক্ষা করে এবং প্রথম যেটি true হয় শুধু সেটিই চালায়।\n\nএকটি বিশেষ সুবিধা: if একটি expression, তাই এটি মান তৈরি করতে পারে। দুই শাখার type একই হতে হবে এবং মানের পরে semicolon দেওয়া যাবে না।\n\nOutput:\nB\n\nmarks হলো 75। marks >= 80 শর্ত ব্যর্থ হয়, তারপর marks >= 70 সফল হয়, তাই grade হয় অক্ষর B।"
        ),
        LessonPage(
            title = "Repeating work with loops",
            text = "Rust has three loops. loop repeats forever until you write break. while repeats as long as a condition is true. for walks through a range of values.\n\nThe range 1..4 means 1, 2, 3 (the end is not included). Use 1..=4 to include 4.\n\nThink of for as a teacher calling roll numbers one by one.\n\nOutput:\n1\n2\n3\n\nTrace: i starts at 1, prints it, moves to 2, prints, moves to 3, prints, then reaches 4 and stops.",
            code = """
fn main() {
    for i in 1..4 {
        println!("{}", i);
    }
    let mut n = 3;
    while n > 0 {
        n = n - 1;
    }
}
""".trimIndent(),
            titleBn = "loop দিয়ে কাজ পুনরাবৃত্তি",
            textBn = "Rust এ তিন রকম loop আছে। loop চলতেই থাকে যতক্ষণ না break লেখো। while চলে যতক্ষণ শর্ত true থাকে। for একটি range এর মানগুলোর ওপর দিয়ে হাঁটে।\n\n1..4 range মানে 1, 2, 3 (শেষ সংখ্যা ধরা হয় না)। 4 সহ চাইলে 1..=4 লেখো।\n\nfor কে ভাবো একজন শিক্ষক রোল নম্বর একে একে ডাকছেন।\n\nOutput:\n1\n2\n3\n\nTrace: i শুরু হয় 1 দিয়ে, print হয়, তারপর 2, print, তারপর 3, print, শেষে 4 এ পৌঁছে থেমে যায়।"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Mistake 1: using a number as a condition, like if x { }. Write if x != 0 instead.\n\nMistake 2: making the branches of an if expression return different types, such as a number in one and text in the other.\n\nMistake 3: an infinite while loop because you forgot to change the variable inside it.\n\nMistake 4: expecting 1..4 to include 4.\n\nPractice idea: print only the even numbers from 1 to 10. Hint: use for and the remainder operator, i % 2 == 0.",
            code = """
fn main() {
    for i in 1..=10 {
        if i % 2 == 0 {
            println!("{}", i);
        }
    }
}
""".trimIndent(),
            titleBn = "সাধারণ ভুল এবং অনুশীলন",
            textBn = "ভুল ১: সংখ্যাকে শর্ত হিসেবে ব্যবহার করা, যেমন if x { }। এর বদলে লেখো if x != 0।\n\nভুল ২: if expression এর দুই শাখা আলাদা type ফেরত দেওয়া, যেমন একটিতে সংখ্যা আরেকটিতে লেখা।\n\nভুল ৩: while loop এর ভেতরে variable বদলাতে ভুলে গিয়ে অসীম loop তৈরি করা।\n\nভুল ৪: 1..4 তে 4 ধরা হবে ভাবা।\n\nঅনুশীলন: 1 থেকে 10 পর্যন্ত শুধু জোড় সংখ্যা print করো। ইঙ্গিত: for এবং ভাগশেষ operator i % 2 == 0 ব্যবহার করো।"
        )
    ),
    "Ownership" to listOf(
        LessonPage(
            title = "Ownership: one owner at a time",
            text = "Ownership is Rust's most famous idea. Imagine a physical book: only one person can hold it at a time. If you give it to a friend, you no longer have it.\n\nRust uses this rule to manage memory without a garbage collector. Every value has exactly one owner, and when the owner goes out of scope, the value is cleaned up automatically.\n\nThe three rules:\n1. Each value has one owner.\n2. There can be only one owner at a time.\n3. When the owner leaves its scope, the value is dropped.\n\nThis sounds strict, but it prevents a whole class of crashes.",
            code = """
fn main() {
    {
        let s = String::from("hi");
        println!("{}", s);
    } // s is dropped here
}
""".trimIndent(),
            titleBn = "Ownership: একবারে একজন মালিক",
            textBn = "মালিকানা (ownership) Rust এর সবচেয়ে বিখ্যাত ধারণা। একটি বাস্তব বইয়ের কথা ভাবো: একবারে শুধু একজনই সেটি হাতে রাখতে পারে। বন্ধুকে দিয়ে দিলে তোমার কাছে আর থাকে না।\n\nRust এই নিয়মে garbage collector ছাড়াই memory সামলায়। প্রতিটি মানের ঠিক একজন owner থাকে, আর owner scope ছেড়ে গেলে মানটি নিজে থেকেই মুছে যায়।\n\nতিনটি নিয়ম:\n১. প্রতিটি মানের একজন owner আছে।\n২. একসাথে একজনের বেশি owner থাকতে পারে না।\n৩. owner scope থেকে বের হলে মানটি drop হয়।\n\nনিয়মগুলো কড়া মনে হলেও এগুলো অনেক ধরনের crash আটকায়।"
        ),
        LessonPage(
            title = "Move: giving the book away",
            text = "When you assign a String to another variable, ownership moves. The old variable becomes invalid, like a book you handed away.\n\nWhy? A String keeps its text on the heap. If both variables owned it, both would try to free it, which is a serious bug called a double free.\n\nSo Rust moves ownership and blocks the old name.\n\nTrace:\n1. a owns the text hello.\n2. let b = a; the text now belongs to b.\n3. Using a is an error: borrow of moved value.\n\nOutput of the code below:\nhello",
            code = """
fn main() {
    let a = String::from("hello");
    let b = a;
    // println!("{}", a); // error: a was moved
    println!("{}", b);
}
""".trimIndent(),
            titleBn = "Move: বই দিয়ে দেওয়া",
            textBn = "একটি String অন্য variable এ দিলে ownership সরে যায় (move হয়)। পুরনো variable আর বৈধ থাকে না, যেমন বই দিয়ে দিলে তোমার কাছে থাকে না।\n\nকেন? String এর লেখা heap এ থাকে। দুটি variable ই মালিক হলে দুজনেই সেটি মুছতে চাইত, যা double free নামের গুরুতর bug।\n\nতাই Rust ownership সরিয়ে দেয় এবং পুরনো নাম বন্ধ করে দেয়।\n\nTrace:\n১. a এর কাছে hello লেখাটি আছে।\n২. let b = a; এখন লেখাটি b এর।\n৩. a ব্যবহার করলে error হয়: moved মান ব্যবহার।\n\nনিচের কোডের Output:\nhello"
        ),
        LessonPage(
            title = "Clone and Copy",
            text = "If you really want two independent copies, call clone(). It duplicates the heap data, so both variables own their own text. This costs some time, so use it only when needed.\n\nSimple types like i32, bool and char are different. They are tiny and live on the stack, so assigning them just copies them. This is the Copy trait. A number is like a photo you can print twice, while a String is like the only copy of a book.\n\nOutput:\nhello hello\n5 5",
            code = """
fn main() {
    let a = String::from("hello");
    let b = a.clone();
    println!("{} {}", a, b);

    let x = 5;
    let y = x;
    println!("{} {}", x, y);
}
""".trimIndent(),
            titleBn = "Clone এবং Copy",
            textBn = "সত্যিই দুটি আলাদা কপি চাইলে clone() ডাকো। এটি heap এর ডেটা নকল করে, ফলে দুই variable এর নিজস্ব লেখা থাকে। এতে কিছু সময় লাগে, তাই দরকার হলেই ব্যবহার করো।\n\ni32, bool, char এর মতো সরল type আলাদা। এগুলো ছোট এবং stack এ থাকে, তাই assign করলে শুধু copy হয়। এটি Copy trait। সংখ্যা হলো ছবির মতো, যা দুইবার প্রিন্ট করা যায়; আর String হলো বইয়ের একমাত্র কপির মতো।\n\nOutput:\nhello hello\n5 5"
        ),
        LessonPage(
            title = "Ownership and functions",
            text = "Passing a value to a function moves it, just like assignment. The function becomes the new owner and drops the value when it ends.\n\nTrace:\n1. s owns the text.\n2. show(s) moves it into the parameter t.\n3. When show ends, t is dropped and the text is freed.\n4. Using s afterwards is an error.\n\nOutput:\nrust\n\nIf you still need the value later, you can clone it before passing, or borrow it instead (the next lesson on borrowing shows how).",
            code = """
fn show(t: String) {
    println!("{}", t);
}

fn main() {
    let s = String::from("rust");
    show(s);
    // println!("{}", s); // error: moved
}
""".trimIndent(),
            titleBn = "Ownership এবং function",
            textBn = "function এ মান পাঠালে assign করার মতোই সেটি move হয়। function নতুন মালিক হয় এবং শেষ হলে মানটি drop করে।\n\nTrace:\n১. s এর কাছে লেখাটি আছে।\n২. show(s) ডাকলে লেখাটি parameter t তে চলে যায়।\n৩. show শেষ হলে t drop হয় এবং লেখাটি মুছে যায়।\n৪. এরপর s ব্যবহার করলে error।\n\nOutput:\nrust\n\nমানটি পরে দরকার হলে পাঠানোর আগে clone করতে পারো, অথবা borrow করতে পারো (borrowing এর পরের পাঠে দেখানো হয়েছে)।"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Mistake 1: using a variable after it has been moved. Read the error message; it even points to where the move happened.\n\nMistake 2: cloning everywhere just to silence the compiler. It works but wastes memory.\n\nMistake 3: thinking numbers move. They are copied.\n\nRecap: one owner, move on assignment or function call, clone for a real copy, Copy for small simple types.\n\nPractice idea: write a function that takes a String and returns it back, so ownership goes in and comes out again.",
            code = """
fn give_back(s: String) -> String {
    s
}

fn main() {
    let a = String::from("book");
    let a = give_back(a);
    println!("{}", a);
}
""".trimIndent(),
            titleBn = "সাধারণ ভুল এবং সারসংক্ষেপ",
            textBn = "ভুল ১: move হয়ে যাওয়া variable আবার ব্যবহার করা। error message টি পড়ো; এটি কোথায় move হয়েছে তাও দেখিয়ে দেয়।\n\nভুল ২: compiler কে চুপ করাতে সবখানে clone করা। কাজ করে, কিন্তু memory নষ্ট হয়।\n\nভুল ৩: সংখ্যাও move হয় ভাবা। সংখ্যা copy হয়।\n\nসারসংক্ষেপ: একজন owner, assign বা function call এ move, আসল কপির জন্য clone, ছোট সরল type এর জন্য Copy।\n\nঅনুশীলন: এমন function লেখো যা একটি String নেয় এবং ফেরত দেয়, ফলে ownership ভেতরে যায় আবার বেরিয়ে আসে।"
        )
    ),
    "Structs & Enums" to listOf(
        LessonPage(
            title = "Structs: your own data type",
            text = "A struct groups related values under one name. Think of a student ID card: it has a name, an age and a roll number, all in one card.\n\nYou define the shape once with struct, then create as many cards as you like. Each piece of data is called a field, and you read it with a dot.\n\nOutput:\nAraf is 20\n\nTrace: we build a Student with two fields, then s.name and s.age pull them out one by one.",
            code = """
struct Student {
    name: String,
    age: u32,
}

fn main() {
    let s = Student { name: String::from("Araf"), age: 20 };
    println!("{} is {}", s.name, s.age);
}
""".trimIndent(),
            titleBn = "Struct: নিজের data type",
            textBn = "struct সম্পর্কিত মানগুলোকে এক নামের নিচে একসাথে রাখে। ছাত্রের আইডি কার্ডের কথা ভাবো: নাম, বয়স, রোল নম্বর সব এক কার্ডে।\n\nআকৃতিটি একবার struct দিয়ে ঠিক করো, তারপর যত খুশি কার্ড বানাও। প্রতিটি তথ্যকে বলে field, আর dot দিয়ে সেটি পড়া হয়।\n\nOutput:\nAraf is 20\n\nTrace: দুই field সহ একটি Student বানানো হয়, তারপর s.name আর s.age একে একে মান বের করে আনে।"
        ),
        LessonPage(
            title = "Methods with impl",
            text = "Methods are functions that belong to a struct. You write them inside an impl block. The first parameter &self means the method looks at the struct without taking it away.\n\nThink of a rectangle: the data is its width and height, and area is something the rectangle can tell you.\n\nCalling uses a dot: r.area().\n\nOutput:\n12\n\nTrace: r has width 4 and height 3. area multiplies self.width by self.height, giving 12.",
            code = """
struct Rect {
    width: u32,
    height: u32,
}

impl Rect {
    fn area(&self) -> u32 {
        self.width * self.height
    }
}

fn main() {
    let r = Rect { width: 4, height: 3 };
    println!("{}", r.area());
}
""".trimIndent(),
            titleBn = "impl দিয়ে method",
            textBn = "method হলো এমন function যা কোনো struct এর অংশ। এগুলো impl block এর ভেতরে লেখা হয়। প্রথম parameter &self মানে method struct টি দেখছে, কিন্তু সেটি নিয়ে নিচ্ছে না।\n\nআয়তক্ষেত্রের কথা ভাবো: তথ্য হলো প্রস্থ আর উচ্চতা, আর ক্ষেত্রফল এমন কিছু যা আয়তক্ষেত্র নিজেই বলে দিতে পারে।\n\nডাকার সময় dot লাগে: r.area()।\n\nOutput:\n12\n\nTrace: r এর width 4 আর height 3। area, self.width কে self.height দিয়ে গুণ করে 12 দেয়।"
        ),
        LessonPage(
            title = "Enums: one of several choices",
            text = "An enum is a type that can be exactly one of a few named options. Think of a traffic light: it is Red, Yellow or Green, never two at once.\n\nEach option is called a variant. You pick a variant with the double colon, like Light::Red.\n\nEnums are powerful because variants can carry data too. For example, a Shape can be a Circle with a radius or a Square with a side length.\n\nThe code shows the simple version. The next page shows how to act on each variant.",
            code = """
enum Light {
    Red,
    Yellow,
    Green,
}

fn main() {
    let now = Light::Green;
    let _ = now;
}
""".trimIndent(),
            titleBn = "Enum: কয়েকটির মধ্যে একটি",
            textBn = "enum এমন একটি type যা কয়েকটি নামকরা বিকল্পের ঠিক একটি হতে পারে। ট্রাফিক লাইটের কথা ভাবো: এটি Red, Yellow বা Green, একসাথে দুটি নয়।\n\nপ্রতিটি বিকল্পকে বলে variant। double colon দিয়ে variant বাছা হয়, যেমন Light::Red।\n\nenum শক্তিশালী কারণ variant এর সাথে ডেটাও থাকতে পারে। যেমন Shape হতে পারে radius সহ Circle অথবা বাহুর দৈর্ঘ্য সহ Square।\n\nকোডে সরল রূপ দেখানো হয়েছে। পরের পাতায় দেখবে প্রতিটি variant এর জন্য কী করতে হয়।"
        ),
        LessonPage(
            title = "match on enums and common mistakes",
            text = "To act on an enum, use match. Rust forces you to handle every variant, so you cannot forget one.\n\nOutput:\nStop\n\nTrace: now is Light::Red. match checks each arm from top; the first arm fits, so Stop is printed.\n\nCommon mistakes:\n1. Forgetting a variant in match (the compiler complains).\n2. Forgetting mut when you want to change a struct field.\n3. Writing a method without &self and then calling it with a dot.\n\nPractice idea: add a Light::Off variant and update the match.",
            code = """
enum Light { Red, Yellow, Green }

fn main() {
    let now = Light::Red;
    match now {
        Light::Red => println!("Stop"),
        Light::Yellow => println!("Wait"),
        Light::Green => println!("Go"),
    }
}
""".trimIndent(),
            titleBn = "enum এ match এবং সাধারণ ভুল",
            textBn = "enum এর ওপর কাজ করতে match ব্যবহার করো। Rust প্রতিটি variant সামলাতে বাধ্য করে, তাই কোনোটি ভুলে যাওয়ার উপায় নেই।\n\nOutput:\nStop\n\nTrace: now হলো Light::Red। match উপর থেকে প্রতিটি arm মিলিয়ে দেখে; প্রথমটি মিলে যায়, তাই Stop print হয়।\n\nসাধারণ ভুল:\n১. match এ কোনো variant বাদ দেওয়া (compiler আপত্তি করে)।\n২. struct এর field বদলাতে চাইলে mut ভুলে যাওয়া।\n৩. &self ছাড়া method লিখে dot দিয়ে ডাকা।\n\nঅনুশীলন: Light::Off variant যোগ করো এবং match আপডেট করো।"
        )
    ),
    "Traits & Generics" to listOf(
        LessonPage(
            title = "Traits: a promise of abilities",
            text = "A trait describes what something can do, without saying how. Think of a job description: a Driver must be able to drive, but a bus driver and a taxi driver do it differently.\n\nIn Rust you declare a trait with the method names. Then each type promises to follow it by writing impl Trait for Type.\n\nBelow, any type that implements Speak must have a speak method. Dog and Cat both keep the promise in their own way.",
            code = """
trait Speak {
    fn speak(&self) -> String;
}

struct Dog;
struct Cat;

impl Speak for Dog {
    fn speak(&self) -> String { String::from("Woof") }
}
impl Speak for Cat {
    fn speak(&self) -> String { String::from("Meow") }
}
""".trimIndent(),
            titleBn = "Trait: ক্ষমতার প্রতিশ্রুতি",
            textBn = "trait বলে দেয় কোনো কিছু কী করতে পারে, কীভাবে করবে তা নয়। চাকরির বিবরণের কথা ভাবো: Driver কে গাড়ি চালাতে পারতে হবে, কিন্তু বাসচালক আর ট্যাক্সিচালক আলাদাভাবে চালায়।\n\nRust এ trait এ শুধু method এর নাম ঘোষণা করা হয়। তারপর প্রতিটি type impl Trait for Type লিখে প্রতিশ্রুতি রাখে।\n\nনিচে যে type Speak implement করে তাকে speak method রাখতেই হবে। Dog আর Cat দুজনেই নিজের মতো করে প্রতিশ্রুতি রাখে।"
        ),
        LessonPage(
            title = "Using a trait",
            text = "Once a type implements a trait, you call its methods as usual.\n\nOutput:\nWoof\nMeow\n\nTrace: Dog.speak() runs the Dog version and returns Woof. Cat.speak() runs the Cat version and returns Meow. Same method name, different behaviour.\n\nThis idea is called polymorphism, which simply means many forms. Code that only needs the speak ability does not care whether it received a dog or a cat.",
            code = """
fn main() {
    let d = Dog;
    let c = Cat;
    println!("{}", d.speak());
    println!("{}", c.speak());
}
""".trimIndent(),
            titleBn = "Trait ব্যবহার করা",
            textBn = "কোনো type trait implement করলে তার method সাধারণভাবেই ডাকা যায়।\n\nOutput:\nWoof\nMeow\n\nTrace: Dog.speak() Dog এর সংস্করণ চালায় এবং Woof ফেরত দেয়। Cat.speak() Cat এর সংস্করণ চালায় এবং Meow ফেরত দেয়। method এর নাম এক, আচরণ আলাদা।\n\nএই ধারণাকে বলে polymorphism, মানে অনেক রূপ। যে কোড শুধু speak করার ক্ষমতা চায়, সে কুকুর পেল না বিড়াল তা নিয়ে মাথা ঘামায় না।"
        ),
        LessonPage(
            title = "Generics: one function, many types",
            text = "Generics let you write code once for many types. Imagine a lunch box: the box design is the same whether it holds rice or bread. T is a placeholder name for the type, like a blank to fill in.\n\nBelow, largest works for any list of numbers. The part T: PartialOrd means T must be comparable with greater-than.\n\nOutput:\n9\n\nTrace: start with first item 3, compare with 9 (bigger, so replace), then with 4 (not bigger). Result 9.",
            code = """
fn largest<T: PartialOrd + Copy>(items: &[T]) -> T {
    let mut big = items[0];
    for &x in items {
        if x > big { big = x; }
    }
    big
}

fn main() {
    println!("{}", largest(&[3, 9, 4]));
}
""".trimIndent(),
            titleBn = "Generics: এক function, অনেক type",
            textBn = "generics দিয়ে একবার কোড লিখে অনেক type এর জন্য ব্যবহার করা যায়। টিফিন বাক্সের কথা ভাবো: ভাত থাকুক বা রুটি, বাক্সের নকশা একই। T হলো type এর জন্য একটি জায়গা ধরা নাম, পূরণ করার ফাঁকা ঘরের মতো।\n\nনিচে largest যেকোনো সংখ্যার তালিকার জন্য কাজ করে। T: PartialOrd অংশের মানে T কে বড়-ছোট তুলনা করা যেতে হবে।\n\nOutput:\n9\n\nTrace: প্রথম মান 3 দিয়ে শুরু, 9 এর সাথে তুলনা (বড়, তাই বদলায়), তারপর 4 এর সাথে (বড় নয়)। ফলাফল 9।"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Mistake 1: using a generic type without a bound. If you compare with > but never say T: PartialOrd, the compiler stops you.\n\nMistake 2: forgetting to implement every method the trait requires.\n\nMistake 3: implementing a trait for a type but forgetting that the trait name must be in scope.\n\nMistake 4: using generics when one plain type would do. Keep it simple.\n\nPractice idea: write a trait Area with a method area, implement it for a Circle and a Square, and print both areas.",
            code = """
trait Area {
    fn area(&self) -> f64;
}

struct Square { side: f64 }

impl Area for Square {
    fn area(&self) -> f64 { self.side * self.side }
}
""".trimIndent(),
            titleBn = "সাধারণ ভুল এবং অনুশীলন",
            textBn = "ভুল ১: bound ছাড়া generic type ব্যবহার করা। > দিয়ে তুলনা করছ অথচ T: PartialOrd বলোনি, তাহলে compiler থামিয়ে দেবে।\n\nভুল ২: trait এর দাবি করা সব method implement করতে ভুলে যাওয়া।\n\nভুল ৩: trait implement করা, কিন্তু trait এর নাম scope এ আনতে ভুলে যাওয়া।\n\nভুল ৪: একটি সাধারণ type দিয়েই কাজ হলেও generics ব্যবহার করা। সহজ রাখো।\n\nঅনুশীলন: area method সহ Area নামের trait লেখো, Circle আর Square এর জন্য implement করো এবং দুটির ক্ষেত্রফল print করো।"
        )
    ),
    "Errors & Lifetimes" to listOf(
        LessonPage(
            title = "Errors are values: Result",
            text = "Rust has no hidden exceptions. When something can fail, the function returns a Result, which is either Ok with a value or Err with a reason. Think of a parcel delivery: it arrives (Ok) or you get a failed-delivery note (Err).\n\nThe compiler forces you to deal with both outcomes, so failures cannot be ignored by accident.\n\nBelow, divide refuses to divide by zero and returns an Err with a message instead of crashing.",
            code = """
fn divide(a: i32, b: i32) -> Result<i32, String> {
    if b == 0 {
        Err(String::from("cannot divide by zero"))
    } else {
        Ok(a / b)
    }
}
""".trimIndent(),
            titleBn = "Error হলো মান: Result",
            textBn = "Rust এ লুকানো exception নেই। কোনো কাজ ব্যর্থ হতে পারলে function একটি Result ফেরত দেয়, যা হয় Ok (মান সহ) নয় Err (কারণ সহ)। পার্সেল ডেলিভারির কথা ভাবো: হয় পৌঁছায় (Ok), নয়তো ব্যর্থ হওয়ার নোট পাও (Err)।\n\ncompiler দুই ফলাফলই সামলাতে বাধ্য করে, তাই ব্যর্থতা ভুলে এড়িয়ে যাওয়া যায় না।\n\nনিচে divide শূন্য দিয়ে ভাগ করতে রাজি হয় না; crash না করে বার্তা সহ Err ফেরত দেয়।"
        ),
        LessonPage(
            title = "Handling a Result",
            text = "Use match to open a Result and handle both sides.\n\nOutput:\n5\nError: cannot divide by zero\n\nTrace: divide(10, 2) gives Ok(5), so the Ok arm prints 5. divide(1, 0) gives Err, so the Err arm prints the message.\n\nShortcuts exist: unwrap() takes the value but crashes on Err, so use it only for quick experiments. The question mark operator ? passes the error up to the caller.",
            code = """
fn show(r: Result<i32, String>) {
    match r {
        Ok(v) => println!("{}", v),
        Err(e) => println!("Error: {}", e),
    }
}

fn main() {
    show(divide(10, 2));
    show(divide(1, 0));
}
""".trimIndent(),
            titleBn = "Result সামলানো",
            textBn = "Result খুলতে match ব্যবহার করো এবং দুই দিকই সামলাও।\n\nOutput:\n5\nError: cannot divide by zero\n\nTrace: divide(10, 2) দেয় Ok(5), তাই Ok arm 5 print করে। divide(1, 0) দেয় Err, তাই Err arm বার্তাটি print করে।\n\nসংক্ষিপ্ত উপায়ও আছে: unwrap() মান নেয় কিন্তু Err হলে crash করে, তাই শুধু দ্রুত পরীক্ষার জন্য ব্যবহার করো। question mark operator ? ত্রুটিটি কলারের কাছে পাঠিয়ে দেয়।"
        ),
        LessonPage(
            title = "Lifetimes: how long a borrow lives",
            text = "A reference points to data owned by someone else. A lifetime is how long that data stays alive. Imagine borrowing a library book: you must return it before the library closes, and you cannot keep a note saying the book is still in your hands after it is gone.\n\nRust checks that no reference outlives the thing it points to. This prevents dangling references.\n\nBelow, the tick-name 'a says: the returned reference lives no longer than the inputs. The compiler needs this hint when it cannot guess which input is returned.",
            code = """
fn longer<'a>(x: &'a str, y: &'a str) -> &'a str {
    if x.len() > y.len() { x } else { y }
}

fn main() {
    println!("{}", longer("apple", "fig"));
}
""".trimIndent(),
            titleBn = "Lifetime: borrow কতক্ষণ বাঁচে",
            textBn = "reference অন্যের মালিকানার ডেটার দিকে নির্দেশ করে। lifetime হলো সেই ডেটা কতক্ষণ বেঁচে থাকে। লাইব্রেরির বই ধার নেওয়ার কথা ভাবো: লাইব্রেরি বন্ধ হওয়ার আগে ফেরত দিতে হবে, আর বই চলে গেলে সেটি তোমার হাতে আছে এমন নোট রাখা যায় না।\n\nRust পরীক্ষা করে কোনো reference যেন যার দিকে নির্দেশ করছে তার চেয়ে বেশিক্ষণ না বাঁচে। এতে dangling reference আটকায়।\n\nনিচে 'a চিহ্ন বলছে: ফেরত আসা reference ইনপুটের চেয়ে বেশিক্ষণ বাঁচবে না। কোন ইনপুট ফেরত আসবে compiler অনুমান করতে না পারলে এই ইঙ্গিত লাগে।"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Output of the previous page:\napple\n\nMistake 1: calling unwrap() everywhere. One Err and the program panics.\n\nMistake 2: returning a reference to a variable created inside the function. That variable dies at the end, so the reference would dangle. Return an owned value such as String instead.\n\nMistake 3: panicking about lifetimes. Most of the time Rust works them out for you.\n\nRecap: Result for failures, match or ? to handle them, lifetimes to keep references safe.\n\nPractice idea: write safe_sqrt that returns Err for negative numbers.",
            code = """
fn safe_sqrt(x: f64) -> Result<f64, String> {
    if x < 0.0 {
        Err(String::from("negative number"))
    } else {
        Ok(x.sqrt())
    }
}
""".trimIndent(),
            titleBn = "সাধারণ ভুল এবং সারসংক্ষেপ",
            textBn = "আগের পাতার Output:\napple\n\nভুল ১: সবখানে unwrap() ডাকা। একটি Err এলেই program panic করে।\n\nভুল ২: function এর ভেতরে তৈরি variable এর reference ফেরত দেওয়া। function শেষে variable মুছে যায়, তাই reference ঝুলে থাকবে। এর বদলে String এর মতো owned মান ফেরত দাও।\n\nভুল ৩: lifetime নিয়ে ভয় পাওয়া। বেশিরভাগ সময় Rust নিজেই বুঝে নেয়।\n\nসারসংক্ষেপ: ব্যর্থতার জন্য Result, সামলাতে match বা ?, আর reference নিরাপদ রাখতে lifetime।\n\nঅনুশীলন: safe_sqrt লেখো যা ঋণাত্মক সংখ্যায় Err ফেরত দেয়।"
        )
    )
)
