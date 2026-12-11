package com.cracked.app

internal val PAGES_RUST_3: Map<String, List<LessonPage>> = mapOf(
    "Generics & Trait Bounds" to listOf(
        LessonPage(
            title = "Why generics?",
            text = "Imagine you write a function that prints an i32, then another for f64, then another for text. Three nearly identical functions is boring and error-prone.\n\nGenerics solve this: you write the function once with a placeholder type name, usually T, and Rust makes the right version for each type you use.\n\nThink of a cookie cutter: one shape, any dough.\n\nOutput:\n5\nhello\n\nTrace: show(5) uses T as i32. show(\"hello\") uses T as &str. Same function, two types.",
            code = """
use std::fmt::Display;

fn show<T: Display>(item: T) {
    println!("{}", item);
}

fn main() {
    show(5);
    show("hello");
}
""".trimIndent(),
            titleBn = "Generics কেন দরকার?",
            textBn = "ভাবো তুমি i32 print করার একটি function লিখলে, তারপর f64 এর জন্য আরেকটি, তারপর লেখার জন্য আরও একটি। প্রায় একই তিনটি function বিরক্তিকর এবং ভুলের ঝুঁকিপূর্ণ।\n\nGenerics এর সমাধান: একটি জায়গা ধরা type নাম, সাধারণত T, দিয়ে function একবার লেখো, আর Rust প্রতিটি ব্যবহৃত type এর জন্য সঠিক সংস্করণ বানিয়ে নেয়।\n\nবিস্কুট কাটার ছাঁচের কথা ভাবো: একটি আকার, যেকোনো ময়দা।\n\nOutput:\n5\nhello\n\nTrace: show(5) এ T হয় i32। show(\"hello\") এ T হয় &str। function এক, type দুটি।"
        ),
        LessonPage(
            title = "Trait bounds: what must T be able to do",
            text = "A bare T is a mystery type. Rust cannot assume it can be printed, added or compared. A trait bound tells Rust what T must be able to do. It is like a job requirement: any applicant must hold a driving licence.\n\nT: Display means T can be printed with {}. T: PartialOrd means T can be compared.\n\nWithout a bound, the compiler rejects the code and tells you which ability is missing.\n\nYou can combine abilities with a plus sign: T: Display + Clone.",
            code = """
use std::fmt::Display;

fn bigger<T: PartialOrd + Display>(a: T, b: T) {
    if a > b {
        println!("{} is bigger", a);
    } else {
        println!("{} is bigger", b);
    }
}
""".trimIndent(),
            titleBn = "Trait bound: T কে কী পারতে হবে",
            textBn = "শুধু T একটি রহস্যময় type। Rust ধরে নিতে পারে না যে এটি print, যোগ বা তুলনা করা যায়। trait bound Rust কে বলে T কে কী করতে পারতে হবে। এটি চাকরির শর্তের মতো: আবেদনকারীর ড্রাইভিং লাইসেন্স থাকতেই হবে।\n\nT: Display মানে T কে {} দিয়ে print করা যায়। T: PartialOrd মানে T কে তুলনা করা যায়।\n\nbound ছাড়া compiler কোড বাতিল করে এবং বলে কোন ক্ষমতা নেই।\n\nplus চিহ্ন দিয়ে ক্ষমতা জোড়া যায়: T: Display + Clone।"
        ),
        LessonPage(
            title = "where clauses and generic structs",
            text = "When bounds get long, move them into a where clause for readability.\n\nStructs can be generic too. A Pair<T> holds two values of the same type.\n\nOutput:\n3 and 7\nA and B\n\nTrace: the first Pair holds numbers, so T is i32. The second holds chars, so T is char. The Pair definition was written only once.",
            code = """
struct Pair<T> {
    a: T,
    b: T,
}

impl<T> Pair<T>
where
    T: std::fmt::Display,
{
    fn show(&self) {
        println!("{} and {}", self.a, self.b);
    }
}

fn main() {
    Pair { a: 3, b: 7 }.show();
    Pair { a: 'A', b: 'B' }.show();
}
""".trimIndent(),
            titleBn = "where clause এবং generic struct",
            textBn = "bound বড় হয়ে গেলে পড়ার সুবিধার জন্য সেগুলো where clause এ সরাও।\n\nstruct ও generic হতে পারে। Pair<T> একই type এর দুটি মান ধরে রাখে।\n\nOutput:\n3 and 7\nA and B\n\nTrace: প্রথম Pair এ সংখ্যা আছে, তাই T হলো i32। দ্বিতীয়টিতে char আছে, তাই T হলো char। Pair এর সংজ্ঞা লেখা হয়েছে মাত্র একবার।"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Mistake 1: forgetting the bound and getting an error such as: binary operation > cannot be applied to type T.\n\nMistake 2: mixing types for a single T. Pair { a: 1, b: 'x' } fails because T cannot be two things.\n\nMistake 3: adding too many bounds. Only require what you actually use.\n\nMistake 4: forgetting <T> after impl.\n\nPractice idea: write a generic function smallest<T: PartialOrd + Copy>(a: T, b: T) -> T and test it with integers and decimals.",
            code = """
fn smallest<T: PartialOrd + Copy>(a: T, b: T) -> T {
    if a < b { a } else { b }
}

fn main() {
    println!("{}", smallest(4, 9));
    println!("{}", smallest(2.5, 1.5));
}
""".trimIndent(),
            titleBn = "সাধারণ ভুল এবং অনুশীলন",
            textBn = "ভুল ১: bound ভুলে যাওয়া, তখন error আসে: type T তে > operator প্রয়োগ করা যায় না।\n\nভুল ২: একটি T এর জন্য ভিন্ন type মেশানো। Pair { a: 1, b: 'x' } চলে না কারণ T একই সাথে দুটি হতে পারে না।\n\nভুল ৩: বেশি bound যোগ করা। শুধু যা সত্যিই ব্যবহার করো তাই চাও।\n\nভুল ৪: impl এর পরে <T> ভুলে যাওয়া।\n\nOutput (কোডটির):\n4\n1.5\n\nঅনুশীলন: smallest<T: PartialOrd + Copy>(a: T, b: T) -> T লেখো এবং পূর্ণসংখ্যা ও দশমিক সংখ্যা দিয়ে পরীক্ষা করো।"
        )
    ),
    "Lifetimes in Depth" to listOf(
        LessonPage(
            title = "The dangling reference problem",
            text = "A dangling reference points to data that no longer exists, like a note with the address of a house that was demolished. In other languages this causes crashes and security holes. Rust refuses to compile it.\n\nThe rule: a reference must not live longer than the data it points to.\n\nIn the code below, x lives only inside the inner braces. r tries to use it outside. The compiler says: x does not live long enough.",
            code = """
fn main() {
    let r;
    {
        let x = 5;
        r = &x;
    }
    // println!("{}", r); // error: x dropped
}
""".trimIndent(),
            titleBn = "Dangling reference সমস্যা",
            textBn = "dangling reference এমন ডেটার দিকে নির্দেশ করে যা আর নেই, যেমন ভেঙে ফেলা বাড়ির ঠিকানা লেখা চিরকুট। অন্য ভাষায় এতে crash আর নিরাপত্তা ত্রুটি হয়। Rust এটি compile করতেই দেয় না।\n\nনিয়ম: reference যার দিকে নির্দেশ করে তার চেয়ে বেশিক্ষণ বাঁচতে পারবে না।\n\nনিচের কোডে x শুধু ভেতরের braces এর মধ্যে বাঁচে। r সেটি বাইরে ব্যবহার করতে চায়। compiler বলে: x যথেষ্ট সময় বাঁচে না।"
        ),
        LessonPage(
            title = "Lifetime annotations",
            text = "When a function takes references and returns one, Rust must know which input the result is tied to. A lifetime annotation like 'a is just a label that connects them. It does not make anything live longer; it only describes the relationship.\n\nRead longest<'a> as: for some lifetime called a, both inputs and the output all live at least that long.\n\nOutput:\nbanana\n\nTrace: banana has 6 letters and kiwi has 4, so the first reference is returned.",
            code = """
fn longest<'a>(x: &'a str, y: &'a str) -> &'a str {
    if x.len() >= y.len() { x } else { y }
}

fn main() {
    let a = String::from("banana");
    let b = String::from("kiwi");
    println!("{}", longest(&a, &b));
}
""".trimIndent(),
            titleBn = "Lifetime annotation",
            textBn = "function reference নিয়ে reference ফেরত দিলে Rust কে জানতে হয় ফলাফল কোন ইনপুটের সাথে বাঁধা। 'a এর মতো lifetime annotation শুধু একটি লেবেল যা সম্পর্ক জুড়ে দেয়। এটি কিছুকে বেশিক্ষণ বাঁচায় না; শুধু সম্পর্কটি বর্ণনা করে।\n\nlongest<'a> পড়ো এভাবে: a নামের কোনো একটি সময়কালের জন্য দুই ইনপুট এবং আউটপুট অন্তত ততক্ষণ বাঁচে।\n\nOutput:\nbanana\n\nTrace: banana তে 6টি অক্ষর আর kiwi তে 4টি, তাই প্রথম reference ফেরত আসে।"
        ),
        LessonPage(
            title = "Lifetimes in structs",
            text = "A struct that holds a reference needs a lifetime too. It promises: the struct cannot outlive the text it borrows from.\n\nThink of a bookmark that points into a library book. The bookmark is useless if the book is returned.\n\nOutput:\nCall me Ishmael\n\nTrace: Quote borrows the first sentence from the longer text. Both stay alive until the end of main, so everything is fine.",
            code = """
struct Quote<'a> {
    part: &'a str,
}

fn main() {
    let book = String::from("Call me Ishmael. Some years ago");
    let first = book.split('.').next().unwrap();
    let q = Quote { part: first };
    println!("{}", q.part);
}
""".trimIndent(),
            titleBn = "struct এ lifetime",
            textBn = "যে struct এ reference থাকে তার lifetime ও লাগে। এটি প্রতিশ্রুতি দেয়: struct যে লেখা ধার করেছে তার চেয়ে বেশিক্ষণ বাঁচবে না।\n\nলাইব্রেরির বইয়ে ঢোকানো বুকমার্কের কথা ভাবো। বই ফেরত দিলে বুকমার্ক অর্থহীন।\n\nOutput:\nCall me Ishmael\n\nTrace: Quote লম্বা লেখা থেকে প্রথম বাক্যটি ধার নেয়। main শেষ পর্যন্ত দুটিই বেঁচে থাকে, তাই সব ঠিক।"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Mistake 1: returning a reference to a local variable. The variable dies at the end of the function.\n\nMistake 2: thinking annotations extend lifetimes. They never do.\n\nMistake 3: adding lifetimes when not needed. Rust has elision rules and often fills them in for you.\n\nMistake 4: fighting the compiler by adding clone everywhere. First ask: should this function return an owned String?\n\nSpecial lifetime 'static means the data lives for the whole program, like text written directly in the code.\n\nPractice idea: write first_of<'a>(a: &'a str, b: &'a str) -> &'a str that returns a.",
            code = """
fn first_of<'a>(a: &'a str, b: &'a str) -> &'a str {
    let _ = b;
    a
}

fn main() {
    let s: &'static str = "lives forever";
    println!("{}", first_of(s, "other"));
}
""".trimIndent(),
            titleBn = "সাধারণ ভুল এবং অনুশীলন",
            textBn = "ভুল ১: local variable এর reference ফেরত দেওয়া। function শেষে variable মুছে যায়।\n\nভুল ২: annotation lifetime বাড়ায় ভাবা। এটি কখনো বাড়ায় না।\n\nভুল ৩: দরকার না থাকলেও lifetime লেখা। Rust এর elision নিয়ম আছে এবং প্রায়ই নিজেই বসিয়ে নেয়।\n\nভুল ৪: সবখানে clone দিয়ে compiler এর সাথে লড়াই। আগে ভাবো: function কি owned String ফেরত দেওয়া উচিত নয়?\n\nবিশেষ lifetime 'static মানে ডেটা পুরো program জুড়ে বাঁচে, যেমন কোডে সরাসরি লেখা টেক্সট।\n\nOutput (কোডটির):\nlives forever\n\nঅনুশীলন: first_of<'a>(a: &'a str, b: &'a str) -> &'a str লেখো যা a ফেরত দেয়।"
        )
    ),
    "Modules & Cargo" to listOf(
        LessonPage(
            title = "Cargo: your project manager",
            text = "Cargo is Rust's build tool and package manager. Think of it as a project assistant that creates folders, compiles code, runs it and downloads libraries for you.\n\nThree commands you will use daily, typed in a terminal:\ncargo new hello (creates a project)\ncargo run (builds and runs)\ncargo build (only builds)\n\nA new project contains a Cargo.toml file, which is the project's ID card, and src/main.rs, which holds your code.\n\nAfter cargo run, you will see the output of your main function.",
            code = """
// Cargo.toml (project ID card)
// [package]
// name = "hello"
// version = "0.1.0"
// edition = "2021"

// src/main.rs
fn main() {
    println!("Built with Cargo");
}
""".trimIndent(),
            titleBn = "Cargo: তোমার প্রজেক্ট ম্যানেজার",
            textBn = "Cargo হলো Rust এর build tool এবং package manager। একে এমন সহকারী ভাবো যে ফোল্ডার বানায়, কোড compile করে, চালায় এবং library download করে দেয়।\n\nতিনটি কমান্ড প্রতিদিন লাগবে, terminal এ লেখো:\ncargo new hello (প্রজেক্ট তৈরি)\ncargo run (build করে চালানো)\ncargo build (শুধু build)\n\nনতুন প্রজেক্টে থাকে Cargo.toml ফাইল, যা প্রজেক্টের পরিচয়পত্র, আর src/main.rs, যেখানে তোমার কোড থাকে।\n\ncargo run এর পরে main function এর output দেখতে পাবে।"
        ),
        LessonPage(
            title = "Modules: rooms in a house",
            text = "A module groups related code under a name, like rooms in a house: kitchen things stay in the kitchen.\n\nWrite mod name { ... } and call things inside with the double colon path, such as math::add.\n\nOutput:\n7\n\nTrace: main calls math::add(3, 4). Rust enters the math module, finds add and returns 7.\n\nModules also help avoid name clashes, because two modules may each have a function called add.",
            code = """
mod math {
    pub fn add(a: i32, b: i32) -> i32 {
        a + b
    }
}

fn main() {
    println!("{}", math::add(3, 4));
}
""".trimIndent(),
            titleBn = "Module: বাড়ির ঘর",
            textBn = "module সম্পর্কিত কোডকে একটি নামের নিচে রাখে, বাড়ির ঘরের মতো: রান্নার জিনিস থাকে রান্নাঘরে।\n\nmod name { ... } লেখো এবং ভেতরের জিনিস double colon path দিয়ে ডাকো, যেমন math::add।\n\nOutput:\n7\n\nTrace: main, math::add(3, 4) ডাকে। Rust math module এ ঢোকে, add খুঁজে পায় এবং 7 ফেরত দেয়।\n\nmodule নামের সংঘাতও এড়ায়, কারণ দুটি module এর প্রত্যেকটিতে add নামের function থাকতে পারে।"
        ),
        LessonPage(
            title = "pub, use and crates",
            text = "By default everything inside a module is private, like a locked room. The keyword pub opens the door. Forgetting it is the number one beginner error here.\n\nuse brings a name closer so you write less: use math::add; then call add(3, 4) directly.\n\nTo use someone else's library (a crate), add one line under [dependencies] in Cargo.toml, for example rand = \"0.8\". Cargo downloads it on the next build.\n\nOutput:\n9",
            code = """
mod shapes {
    pub fn square(n: i32) -> i32 {
        n * n
    }
}

use shapes::square;

fn main() {
    println!("{}", square(3));
}
""".trimIndent(),
            titleBn = "pub, use এবং crate",
            textBn = "ডিফল্টভাবে module এর ভেতরের সবকিছু private, তালা দেওয়া ঘরের মতো। pub keyword দরজা খোলে। এটি ভুলে যাওয়াই এখানে নতুনদের সবচেয়ে বড় ভুল।\n\nuse একটি নামকে কাছে আনে যাতে কম লিখতে হয়: use math::add; লিখে সরাসরি add(3, 4) ডাকা যায়।\n\nঅন্যের library (crate) ব্যবহার করতে Cargo.toml এর [dependencies] এর নিচে একটি লাইন যোগ করো, যেমন rand = \"0.8\"। পরের build এ Cargo এটি download করে।\n\nOutput:\n9"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Mistake 1: forgetting pub, giving the error: function is private.\n\nMistake 2: running cargo commands outside the project folder, where Cargo.toml cannot be found.\n\nMistake 3: editing code but running an old build. Use cargo run, which rebuilds automatically.\n\nMistake 4: forgetting that a file src/utils.rs needs mod utils; in main.rs to be included.\n\nPractice idea: create a module greet with a pub function hello(name: &str) that prints a greeting, and call it from main.",
            code = """
mod greet {
    pub fn hello(name: &str) {
        println!("Hello, {}!", name);
    }
}

fn main() {
    greet::hello("Araf");
}
""".trimIndent(),
            titleBn = "সাধারণ ভুল এবং অনুশীলন",
            textBn = "ভুল ১: pub ভুলে যাওয়া, তখন error আসে: function private।\n\nভুল ২: প্রজেক্ট ফোল্ডারের বাইরে cargo কমান্ড চালানো, যেখানে Cargo.toml পাওয়া যায় না।\n\nভুল ৩: কোড বদলে পুরনো build চালানো। cargo run ব্যবহার করো, এটি নিজে থেকে নতুন করে build করে।\n\nভুল ৪: src/utils.rs ফাইল থাকলে main.rs এ mod utils; লিখে সেটি অন্তর্ভুক্ত করতে হয়, এটি ভুলে যাওয়া।\n\nOutput (কোডটির):\nHello, Araf!\n\nঅনুশীলন: greet নামের module বানাও যাতে pub function hello(name: &str) থাকে, এবং main থেকে ডাকো।"
        )
    ),
    "Smart Pointers" to listOf(
        LessonPage(
            title = "What is a smart pointer?",
            text = "A normal reference only borrows. A smart pointer is a value that also owns the data it points to and adds extra powers, such as cleaning up automatically.\n\nThink of a key card for a locker: the card is small, but it controls access to the bigger thing in the locker.\n\nThe three most common ones are:\nBox<T>: puts data on the heap.\nRc<T>: lets several owners share data.\nRefCell<T>: allows changing data even through a shared handle, with checks at run time.",
            code = """
fn main() {
    let b = Box::new(5);
    println!("{}", b);
    println!("{}", *b + 1);
}
""".trimIndent(),
            titleBn = "Smart pointer কী?",
            textBn = "সাধারণ reference শুধু ধার নেয়। smart pointer এমন মান যা যে ডেটার দিকে নির্দেশ করে তার মালিকও হয় এবং বাড়তি ক্ষমতা দেয়, যেমন নিজে নিজে পরিষ্কার করা।\n\nলকারের চাবির কার্ডের কথা ভাবো: কার্ডটি ছোট, কিন্তু লকারের ভেতরের বড় জিনিসটির নিয়ন্ত্রণ তার হাতে।\n\nসবচেয়ে চেনা তিনটি:\nBox<T>: ডেটা heap এ রাখে।\nRc<T>: কয়েকজন মালিককে ডেটা ভাগ করতে দেয়।\nRefCell<T>: shared হাতল দিয়েও ডেটা বদলাতে দেয়, run time এ পরীক্ষা সহ।\n\nOutput (কোডটির):\n5\n6"
        ),
        LessonPage(
            title = "Box: data on the heap",
            text = "Box::new(value) stores the value on the heap and keeps a small pointer on the stack. When the Box goes out of scope, the heap memory is freed automatically.\n\nWhy use it? The compiler must know the size of every type. A type that contains itself, like a linked list node, would have infinite size. A Box has a fixed size, so it solves this.\n\nOutput:\nCons(1, Cons(2, Nil))\n\nTrace: each Cons holds a number and a Box pointing to the next one, ending with Nil.",
            code = """
#[derive(Debug)]
enum List {
    Cons(i32, Box<List>),
    Nil,
}

fn main() {
    let list = List::Cons(1, Box::new(List::Cons(2, Box::new(List::Nil))));
    println!("{:?}", list);
}
""".trimIndent(),
            titleBn = "Box: heap এ ডেটা",
            textBn = "Box::new(value) মানটি heap এ রাখে এবং stack এ ছোট একটি pointer রাখে। Box scope ছাড়লে heap এর memory নিজে থেকেই মুছে যায়।\n\nকেন লাগে? compiler কে প্রতিটি type এর আকার জানতে হয়। যে type নিজেকেই ধারণ করে, যেমন linked list এর node, তার আকার অসীম হতো। Box এর আকার নির্দিষ্ট, তাই সমস্যা মেটে।\n\nOutput:\nCons(1, Cons(2, Nil))\n\nTrace: প্রতিটি Cons এ একটি সংখ্যা আর পরেরটির দিকে নির্দেশ করা একটি Box থাকে, শেষে Nil।"
        ),
        LessonPage(
            title = "Rc: shared ownership",
            text = "Normally a value has one owner. Rc (reference counted) allows many owners. It keeps a counter: each clone adds one, each drop removes one, and the data is freed when the counter reaches zero.\n\nThink of a shared classroom whiteboard: it stays until the last student leaves.\n\nRc::clone does not copy the data; it only bumps the counter.\n\nOutput:\ncount = 1\ncount = 2\ncount = 1\n\nTrace: a starts alone. Cloning gives a second owner. When b goes out of the inner braces, the count drops back.",
            code = """
use std::rc::Rc;

fn main() {
    let a = Rc::new(String::from("shared"));
    println!("count = {}", Rc::strong_count(&a));
    {
        let b = Rc::clone(&a);
        println!("count = {}", Rc::strong_count(&b));
    }
    println!("count = {}", Rc::strong_count(&a));
}
""".trimIndent(),
            titleBn = "Rc: ভাগ করা মালিকানা",
            textBn = "সাধারণত একটি মানের একজন owner থাকে। Rc (reference counted) অনেক owner এর অনুমতি দেয়। এটি একটি গণনা রাখে: প্রতিটি clone এ এক বাড়ে, প্রতিটি drop এ এক কমে, আর গণনা শূন্য হলে ডেটা মুছে যায়।\n\nক্লাসের ভাগ করা হোয়াইটবোর্ডের কথা ভাবো: শেষ ছাত্র বের না হওয়া পর্যন্ত এটি থাকে।\n\nRc::clone ডেটা কপি করে না; শুধু গণনা বাড়ায়।\n\nOutput:\ncount = 1\ncount = 2\ncount = 1\n\nTrace: a শুরুতে একা। clone করলে দ্বিতীয় owner হয়। b ভেতরের braces ছাড়লে গণনা আবার কমে যায়।"
        ),
        LessonPage(
            title = "RefCell, mistakes and practice",
            text = "RefCell moves the borrow checks from compile time to run time. This lets you change data even when you only hold a shared handle. Combine them as Rc<RefCell<T>> for shared and changeable data.\n\nOutput:\n[1, 2]\n\nTrace: both owners point to the same list. One pushes 2 using borrow_mut, and printing through the other shows the change.\n\nMistakes:\n1. Using Rc across threads (use Arc instead).\n2. Borrowing mutably twice at once in RefCell, which panics at run time.\n3. Creating cycles of Rc, which leak memory.",
            code = """
use std::cell::RefCell;
use std::rc::Rc;

fn main() {
    let list = Rc::new(RefCell::new(vec![1]));
    let other = Rc::clone(&list);
    other.borrow_mut().push(2);
    println!("{:?}", list.borrow());
}
""".trimIndent(),
            titleBn = "RefCell, ভুল এবং অনুশীলন",
            textBn = "RefCell borrow পরীক্ষা compile time থেকে run time এ সরিয়ে নেয়। এতে শুধু shared হাতল থাকলেও ডেটা বদলানো যায়। ভাগ করা ও বদলানো যায় এমন ডেটার জন্য Rc<RefCell<T>> আকারে একসাথে ব্যবহার হয়।\n\nOutput:\n[1, 2]\n\nTrace: দুই owner একই তালিকার দিকে নির্দেশ করে। একজন borrow_mut দিয়ে 2 push করে, আর অন্যজনের মাধ্যমে print করলে পরিবর্তন দেখা যায়।\n\nভুল:\n১. thread এর মধ্যে Rc ব্যবহার (এর বদলে Arc ব্যবহার করো)।\n২. RefCell এ একসাথে দুইবার mutable borrow, যা run time এ panic করে।\n৩. Rc এর চক্র বানানো, যাতে memory leak হয়।"
        )
    ),
    "Concurrency" to listOf(
        LessonPage(
            title = "Doing many things at once",
            text = "Concurrency means running several tasks at the same time. Imagine a kitchen: one cook chops vegetables while another boils rice. Together they finish faster.\n\nIn Rust, a thread is one such worker. std::thread::spawn starts a new thread that runs a closure.\n\nRust's special promise is fearless concurrency: ownership rules catch data race bugs at compile time instead of letting them crash your program at random moments.\n\nThe main thread must wait for helpers using join, otherwise the program may end before they finish.",
            code = """
use std::thread;

fn main() {
    let handle = thread::spawn(|| {
        println!("hello from thread");
    });
    handle.join().unwrap();
    println!("done");
}
""".trimIndent(),
            titleBn = "একসাথে অনেক কাজ",
            textBn = "concurrency মানে একই সময়ে কয়েকটি কাজ চালানো। রান্নাঘরের কথা ভাবো: একজন বাবুর্চি সবজি কাটছে, আরেকজন ভাত ফুটাচ্ছে। একসাথে কাজ দ্রুত শেষ হয়।\n\nRust এ thread হলো এমন একজন কর্মী। std::thread::spawn নতুন thread শুরু করে যা একটি closure চালায়।\n\nRust এর বিশেষ প্রতিশ্রুতি হলো নির্ভয় concurrency: ownership নিয়ম data race bug compile করার সময়ই ধরে ফেলে, যাতে program এলোমেলো সময়ে crash না করে।\n\nmain thread কে join দিয়ে সাহায্যকারীর জন্য অপেক্ষা করতে হয়, নইলে তারা শেষ হওয়ার আগেই program শেষ হয়ে যেতে পারে।"
        ),
        LessonPage(
            title = "Sharing data with move",
            text = "A thread may outlive the function that created it, so it cannot simply borrow local variables. The move keyword hands ownership of the variables into the closure.\n\nOutput:\nvalues: [1, 2, 3]\n\nTrace: data is moved into the thread. The thread prints it. After the move, main can no longer use data, which prevents two threads from fighting over it.\n\nIf you forget move, the compiler explains that the closure may outlive the borrowed value.",
            code = """
use std::thread;

fn main() {
    let data = vec![1, 2, 3];
    let handle = thread::spawn(move || {
        println!("values: {:?}", data);
    });
    handle.join().unwrap();
}
""".trimIndent(),
            titleBn = "move দিয়ে ডেটা পাঠানো",
            textBn = "thread যে function তাকে বানিয়েছে তার চেয়ে বেশিক্ষণ বাঁচতে পারে, তাই এটি সহজভাবে local variable ধার নিতে পারে না। move keyword variable এর মালিকানা closure এর ভেতরে দিয়ে দেয়।\n\nOutput:\nvalues: [1, 2, 3]\n\nTrace: data thread এ move হয়। thread সেটি print করে। move এর পরে main আর data ব্যবহার করতে পারে না, ফলে দুই thread একই ডেটা নিয়ে ঝগড়া করতে পারে না।\n\nmove ভুলে গেলে compiler বলে closure ধার নেওয়া মানের চেয়ে বেশিক্ষণ বাঁচতে পারে।"
        ),
        LessonPage(
            title = "Channels: passing messages",
            text = "A channel is like a postbox. One end sends messages, the other end receives them. Threads cooperate without sharing memory directly.\n\nmpsc stands for multiple producer, single consumer.\n\nOutput:\nreceived: hi\n\nTrace: tx is the sender and rx is the receiver. The new thread sends the text hi. The main thread calls recv, which waits until a message arrives, then prints it.",
            code = """
use std::sync::mpsc;
use std::thread;

fn main() {
    let (tx, rx) = mpsc::channel();
    thread::spawn(move || {
        tx.send(String::from("hi")).unwrap();
    });
    println!("received: {}", rx.recv().unwrap());
}
""".trimIndent(),
            titleBn = "Channel: বার্তা পাঠানো",
            textBn = "channel হলো ডাকবাক্সের মতো। এক প্রান্ত বার্তা পাঠায়, অন্য প্রান্ত গ্রহণ করে। thread গুলো সরাসরি memory ভাগ না করেই একসাথে কাজ করে।\n\nmpsc মানে multiple producer, single consumer (অনেক প্রেরক, একজন গ্রাহক)।\n\nOutput:\nreceived: hi\n\nTrace: tx হলো প্রেরক আর rx হলো গ্রাহক। নতুন thread hi লেখাটি পাঠায়। main thread recv ডাকে, যা বার্তা না আসা পর্যন্ত অপেক্ষা করে, তারপর print করে।"
        ),
        LessonPage(
            title = "Arc and Mutex, mistakes, practice",
            text = "To share one value among many threads, wrap it in Arc (a thread-safe Rc) and Mutex (a lock that lets one thread at a time inside).\n\nOutput:\ncounter = 2\n\nTrace: two threads each lock the counter, add one and unlock. Arc lets both hold it. The result is 2, never a wrong answer from a race.\n\nMistakes:\n1. Forgetting join, so results are missing.\n2. Using Rc in threads (the compiler refuses).\n3. Holding a lock too long.\n\nPractice idea: spawn 5 threads that each add 1 and check that the result is 5.",
            code = """
use std::sync::{Arc, Mutex};
use std::thread;

fn main() {
    let counter = Arc::new(Mutex::new(0));
    let mut hs = vec![];
    for _ in 0..2 {
        let c = Arc::clone(&counter);
        hs.push(thread::spawn(move || {
            *c.lock().unwrap() += 1;
        }));
    }
    for h in hs { h.join().unwrap(); }
    println!("counter = {}", *counter.lock().unwrap());
}
""".trimIndent(),
            titleBn = "Arc ও Mutex, ভুল, অনুশীলন",
            textBn = "একটি মান অনেক thread এর মধ্যে ভাগ করতে Arc (thread-নিরাপদ Rc) এবং Mutex (তালা, যা একবারে এক thread কে ভেতরে ঢুকতে দেয়) ব্যবহার করো।\n\nOutput:\ncounter = 2\n\nTrace: দুটি thread প্রত্যেকে counter এ তালা দেয়, এক যোগ করে, তালা খোলে। Arc দুজনকেই ধরে রাখতে দেয়। ফল 2, race এর কারণে ভুল উত্তর কখনো হয় না।\n\nভুল:\n১. join ভুলে যাওয়া, ফলে ফলাফল পাওয়া যায় না।\n২. thread এ Rc ব্যবহার (compiler মানে না)।\n৩. তালা অনেকক্ষণ ধরে রাখা।\n\nঅনুশীলন: 5টি thread চালাও যারা প্রত্যেকে 1 যোগ করে এবং ফল 5 হয় কিনা দেখো।"
        )
    ),
    "Testing & Derive" to listOf(
        LessonPage(
            title = "Why write tests?",
            text = "A test is a small program that checks your code gives the right answer. Think of a teacher's answer key: you run it after every change to be sure nothing broke.\n\nIn Rust you write tests in the same file. Mark a function with #[test] and use assert_eq!(left, right), which passes if both sides are equal and fails otherwise.\n\nRun them with the terminal command cargo test.\n\nOutput of cargo test (shortened):\ntest tests::adds_two ... ok\ntest result: ok. 1 passed",
            code = """
fn add(a: i32, b: i32) -> i32 {
    a + b
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn adds_two() {
        assert_eq!(add(2, 3), 5);
    }
}
""".trimIndent(),
            titleBn = "টেস্ট কেন লিখব?",
            textBn = "test হলো ছোট program যা পরীক্ষা করে তোমার কোড সঠিক উত্তর দিচ্ছে কিনা। শিক্ষকের উত্তরপত্রের মতো: প্রতিবার বদলানোর পর চালিয়ে দেখো কিছু ভাঙেনি তো।\n\nRust এ একই ফাইলে test লেখা যায়। function এ #[test] দাও এবং assert_eq!(left, right) ব্যবহার করো, যা দুই পাশ সমান হলে পাশ করে, নইলে ব্যর্থ হয়।\n\nterminal কমান্ড cargo test দিয়ে চালাও।\n\ncargo test এর Output (সংক্ষেপে):\ntest tests::adds_two ... ok\ntest result: ok. 1 passed"
        ),
        LessonPage(
            title = "More assertions and failing tests",
            text = "Useful macros:\nassert!(condition) passes when the condition is true.\nassert_eq!(a, b) passes when a equals b.\nassert_ne!(a, b) passes when they differ.\n\nWhen a test fails, Rust shows both values, which makes debugging easier.\n\nTrace of the failing test below: add(2, 2) gives 4 but we expected 5, so the output says left: 4, right: 5 and the test is marked FAILED.\n\nA test should be small and test one idea. Name it clearly, for example rejects_negative_numbers.",
            code = """
#[cfg(test)]
mod tests {
    #[test]
    fn is_even() {
        assert!(4 % 2 == 0);
    }

    #[test]
    fn wrong_on_purpose() {
        assert_eq!(2 + 2, 5);
    }
}
""".trimIndent(),
            titleBn = "আরও assertion এবং ব্যর্থ test",
            textBn = "দরকারি macro:\nassert!(condition) শর্ত true হলে পাশ করে।\nassert_eq!(a, b) a আর b সমান হলে পাশ করে।\nassert_ne!(a, b) ভিন্ন হলে পাশ করে।\n\ntest ব্যর্থ হলে Rust দুটি মানই দেখায়, ফলে debug করা সহজ হয়।\n\nনিচের ব্যর্থ test এর Trace: 2 + 2 হয় 4 কিন্তু আমরা আশা করেছিলাম 5, তাই output এ থাকে left: 4, right: 5 এবং test FAILED চিহ্নিত হয়।\n\nএকটি test ছোট হওয়া উচিত এবং একটি ধারণা পরীক্ষা করবে। পরিষ্কার নাম দাও, যেমন rejects_negative_numbers।"
        ),
        LessonPage(
            title = "derive: free abilities",
            text = "Writing common abilities by hand is repetitive. The #[derive(...)] attribute asks the compiler to write them for you.\n\nCommon ones:\nDebug: allows printing with {:?}.\nClone: allows .clone().\nPartialEq: allows == comparison.\n\nOutput:\nPoint { x: 1, y: 2 }\ntrue\n\nTrace: Debug lets us print the struct. Clone makes q a copy of p. PartialEq lets us compare p and q field by field, and they are equal.",
            code = """
#[derive(Debug, Clone, PartialEq)]
struct Point {
    x: i32,
    y: i32,
}

fn main() {
    let p = Point { x: 1, y: 2 };
    let q = p.clone();
    println!("{:?}", p);
    println!("{}", p == q);
}
""".trimIndent(),
            titleBn = "derive: বিনামূল্যে ক্ষমতা",
            textBn = "সাধারণ ক্ষমতাগুলো হাতে লেখা বিরক্তিকর পুনরাবৃত্তি। #[derive(...)] attribute compiler কে বলে সেগুলো তোমার জন্য লিখে দিতে।\n\nপরিচিত কয়েকটি:\nDebug: {:?} দিয়ে print করার সুযোগ।\nClone: .clone() ডাকার সুযোগ।\nPartialEq: == দিয়ে তুলনা।\n\nOutput:\nPoint { x: 1, y: 2 }\ntrue\n\nTrace: Debug এ struct print করা যায়। Clone, p এর কপি q বানায়। PartialEq দিয়ে p আর q কে field ধরে ধরে তুলনা করা হয় এবং তারা সমান।"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Mistake 1: printing a struct with {:?} without deriving Debug. The compiler says the trait is not implemented.\n\nMistake 2: comparing structs with == without PartialEq.\n\nMistake 3: running cargo test outside the project folder.\n\nMistake 4: writing tests that depend on each other. Tests may run in any order.\n\nMistake 5: testing only the happy path. Also test edge cases like zero and negative numbers.\n\nPractice idea: write a function is_adult(age: u32) -> bool and three tests: 17, 18 and 40.",
            code = """
fn is_adult(age: u32) -> bool {
    age >= 18
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn boundary() {
        assert!(!is_adult(17));
        assert!(is_adult(18));
    }
}
""".trimIndent(),
            titleBn = "সাধারণ ভুল এবং অনুশীলন",
            textBn = "ভুল ১: Debug derive না করে {:?} দিয়ে struct print করা। compiler বলে trait implement করা নেই।\n\nভুল ২: PartialEq ছাড়া == দিয়ে struct তুলনা করা।\n\nভুল ৩: প্রজেক্ট ফোল্ডারের বাইরে cargo test চালানো।\n\nভুল ৪: একে অপরের ওপর নির্ভরশীল test লেখা। test যেকোনো ক্রমে চলতে পারে।\n\nভুল ৫: শুধু স্বাভাবিক ক্ষেত্র পরীক্ষা করা। শূন্য আর ঋণাত্মক সংখ্যার মতো কঠিন ক্ষেত্রও পরীক্ষা করো।\n\nঅনুশীলন: is_adult(age: u32) -> bool লেখো এবং 17, 18 ও 40 এর জন্য তিনটি test লেখো।"
        )
    )
)
