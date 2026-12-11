package com.cracked.app

internal val PAGES_RUST_2: Map<String, List<LessonPage>> = mapOf(
    "Strings & Slices" to listOf(
        LessonPage(
            title = "Two kinds of text: String and &str",
            text = "Rust has two main text types. &str (say string slice) is a fixed piece of text, like a sentence printed in a book: you can read it but not edit it. String is text you own and can grow, like a notebook page where you can keep writing.\n\nA text written directly in code, like \"hello\", is a &str. To get an owned String, use String::from or .to_string().\n\nOutput:\nhello\nhello world\n\nTrace: push_str adds a piece to the end of the String, so it grows from hello to hello world.",
            code = """
fn main() {
    let fixed = "hello";
    let mut owned = String::from(fixed);
    println!("{}", owned);
    owned.push_str(" world");
    println!("{}", owned);
}
""".trimIndent(),
            titleBn = "দুই ধরনের লেখা: String এবং &str",
            textBn = "Rust এ লেখার প্রধান দুটি type আছে। &str (string slice) হলো নির্দিষ্ট লেখার টুকরো, বইয়ে ছাপা বাক্যের মতো: পড়া যায় কিন্তু বদলানো যায় না। String হলো এমন লেখা যার মালিক তুমি এবং যা বাড়ানো যায়, খাতার পাতার মতো যেখানে লিখে যেতে পারো।\n\nকোডে সরাসরি লেখা \"hello\" হলো &str। owned String পেতে String::from বা .to_string() ব্যবহার করো।\n\nOutput:\nhello\nhello world\n\nTrace: push_str String এর শেষে একটি অংশ যোগ করে, তাই hello থেকে হয় hello world।"
        ),
        LessonPage(
            title = "Useful String methods",
            text = "Strings come with many helpers. len() gives the number of bytes, to_uppercase() makes a loud copy, contains() answers true or false, and chars() lets you walk letter by letter.\n\nOutput:\n5\nRUST\ntrue\n\nImportant: len() counts bytes, not letters. Plain English letters take one byte each, but Bangla letters take three bytes each. So a Bangla word can show a bigger length than you expect.\n\nThe methods do not change the original; they return a new value.",
            code = """
fn main() {
    let s = String::from("rust");
    println!("{}", s.len());
    println!("{}", s.to_uppercase());
    println!("{}", s.contains("us"));
}
""".trimIndent(),
            titleBn = "String এর দরকারি method",
            textBn = "String এর সাথে অনেক সহায়ক method আসে। len() byte সংখ্যা দেয়, to_uppercase() বড় হাতের অক্ষরে নতুন কপি বানায়, contains() true বা false বলে, আর chars() দিয়ে অক্ষরে অক্ষরে হাঁটা যায়।\n\nOutput:\n5\nRUST\ntrue\n\nগুরুত্বপূর্ণ: len() অক্ষর নয়, byte গোনে। ইংরেজি অক্ষর প্রতিটি এক byte, কিন্তু বাংলা অক্ষর প্রতিটি তিন byte। তাই বাংলা শব্দের দৈর্ঘ্য তুমি যা ভাবো তার চেয়ে বেশি দেখাতে পারে।\n\nএই method গুলো আসল লেখা বদলায় না; নতুন মান ফেরত দেয়।"
        ),
        LessonPage(
            title = "Slices: a window into text",
            text = "A slice is a view of part of a string. Imagine a window cut into a wall: you can see a part of the room, but the room still belongs to the house.\n\nWrite &text[start..end]. The start is included and the end is not, just like ranges in loops.\n\nOutput:\nHello\nWorld\n\nTrace: indexes of Hello World are H0 e1 l2 l3 o4 space5 W6 o7 r8 l9 d10. So 0..5 gives Hello and 6..11 gives World.\n\nA slice copies nothing; it only points at the original text.",
            code = """
fn main() {
    let text = String::from("Hello World");
    let first = &text[0..5];
    let second = &text[6..11];
    println!("{}", first);
    println!("{}", second);
}
""".trimIndent(),
            titleBn = "Slice: লেখার ভেতরে একটি জানালা",
            textBn = "slice হলো string এর একটি অংশের দৃশ্য। দেয়ালে কাটা জানালার কথা ভাবো: ঘরের একটি অংশ দেখা যায়, কিন্তু ঘরটি বাড়িরই থাকে।\n\nলেখো &text[start..end]। শুরুর index ধরা হয়, শেষেরটি ধরা হয় না, loop এর range এর মতোই।\n\nOutput:\nHello\nWorld\n\nTrace: Hello World এর index: H0 e1 l2 l3 o4 space5 W6 o7 r8 l9 d10। তাই 0..5 দেয় Hello আর 6..11 দেয় World।\n\nslice কিছু কপি করে না; শুধু আসল লেখার দিকে নির্দেশ করে।"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Mistake 1: slicing outside the length, like &text[0..50]. The program panics.\n\nMistake 2: slicing in the middle of a multi-byte letter (for example a Bangla character). It panics too. Use chars() for such text.\n\nMistake 3: indexing with text[0]. Rust does not allow this because a letter may be more than one byte.\n\nMistake 4: using + with two &str values. The left side must be a String.\n\nPractice idea: write a function that returns the first word of a sentence by finding the first space.",
            code = """
fn first_word(s: &str) -> &str {
    for (i, c) in s.chars().enumerate() {
        if c == ' ' {
            return &s[0..i];
        }
    }
    s
}
""".trimIndent(),
            titleBn = "সাধারণ ভুল এবং অনুশীলন",
            textBn = "ভুল ১: দৈর্ঘ্যের বাইরে slice করা, যেমন &text[0..50]। program panic করে।\n\nভুল ২: একাধিক byte এর অক্ষরের (যেমন বাংলা অক্ষর) মাঝখানে slice করা। এতেও panic হয়। এমন লেখার জন্য chars() ব্যবহার করো।\n\nভুল ৩: text[0] দিয়ে index করা। Rust এটি অনুমতি দেয় না, কারণ একটি অক্ষর এক byte এর বেশি হতে পারে।\n\nভুল ৪: দুটি &str কে + দিয়ে জোড়া। বাম পাশে অবশ্যই String থাকতে হবে।\n\nঅনুশীলন: প্রথম space খুঁজে বাক্যের প্রথম শব্দ ফেরত দেয় এমন function লেখো।"
        )
    ),
    "Borrowing & References" to listOf(
        LessonPage(
            title = "Borrowing: use without owning",
            text = "Moving ownership around is tiring. Often you only want to look at a value. Borrowing lets you do that: you take a reference with &, use the value, and the owner keeps it.\n\nThink of lending a pen to a friend: they use it and give it back, and you are still the owner.\n\nOutput:\n5\nhello\n\nTrace: length takes &String, so s is only borrowed. After the call, main still owns s and can print it.",
            code = """
fn length(t: &String) -> usize {
    t.len()
}

fn main() {
    let s = String::from("hello");
    println!("{}", length(&s));
    println!("{}", s);
}
""".trimIndent(),
            titleBn = "Borrowing: মালিক না হয়ে ব্যবহার",
            textBn = "ownership বারবার সরানো ঝামেলার। অনেক সময় তুমি শুধু মানটি দেখতে চাও। borrowing এ সেটাই হয়: & দিয়ে reference নাও, মান ব্যবহার করো, আর মালিক মালিকই থাকে।\n\nবন্ধুকে কলম ধার দেওয়ার কথা ভাবো: সে ব্যবহার করে ফেরত দেয়, মালিক তুমিই থাকো।\n\nOutput:\n5\nhello\n\nTrace: length নেয় &String, তাই s শুধু ধার নেওয়া হয়। call এর পরেও main এ s এর মালিকানা থাকে এবং print করা যায়।"
        ),
        LessonPage(
            title = "Mutable references",
            text = "A normal reference &T is read-only. To change the borrowed value, use &mut T, and the owner must be declared with let mut.\n\nOutput:\nhello world\n\nTrace: add_world gets permission to edit s. It appends the text, and main sees the changed value afterwards.\n\nThe big rule: you can have either many readers (&) or exactly one writer (&mut) at a time, never both. Think of a shared document: many can read, but only one person edits.",
            code = """
fn add_world(t: &mut String) {
    t.push_str(" world");
}

fn main() {
    let mut s = String::from("hello");
    add_world(&mut s);
    println!("{}", s);
}
""".trimIndent(),
            titleBn = "Mutable reference",
            textBn = "সাধারণ reference &T শুধু পড়ার জন্য। ধার করা মান বদলাতে চাইলে &mut T ব্যবহার করো, আর owner কে let mut দিয়ে ঘোষণা করতে হবে।\n\nOutput:\nhello world\n\nTrace: add_world, s সম্পাদনার অনুমতি পায়। এটি লেখা যোগ করে, আর পরে main বদলানো মানটি দেখতে পায়।\n\nবড় নিয়ম: একসময়ে হয় অনেক পাঠক (&) থাকতে পারে, নয়তো ঠিক একজন লেখক (&mut), দুটি একসাথে নয়। শেয়ার করা ডকুমেন্টের মতো: অনেকে পড়তে পারে, কিন্তু সম্পাদনা করে একজনই।"
        ),
        LessonPage(
            title = "Why the rules exist",
            text = "Why only one writer at a time? Imagine two people editing the same sentence at once: one deletes a word while the other is reading it. Chaos. Rust stops this problem at compile time, before the program ever runs.\n\nAlso, a reference can never outlive its owner. The compiler checks this, so you never get a pointer to freed memory.\n\nThe code below does not compile. The error message says you cannot borrow s as mutable because it is already borrowed as immutable.",
            code = """
fn main() {
    let mut s = String::from("hi");
    let a = &s;
    let b = &mut s; // error here
    println!("{} {}", a, b);
}
""".trimIndent(),
            titleBn = "নিয়মগুলো কেন আছে",
            textBn = "একসময়ে কেন একজনই লেখক? ভাবো দুজন একই বাক্য একসাথে সম্পাদনা করছে: একজন একটি শব্দ মুছছে আর অন্যজন সেটি পড়ছে। বিশৃঙ্খলা। Rust এই সমস্যা compile করার সময়ই আটকে দেয়, program চলার আগেই।\n\nআরও, reference কখনো তার owner এর চেয়ে বেশিক্ষণ বাঁচতে পারে না। compiler এটি পরীক্ষা করে, তাই মুছে যাওয়া memory এর দিকে pointer কখনো পাও না।\n\nনিচের কোড compile হয় না। error বলে s কে mutable হিসেবে borrow করা যাবে না কারণ এটি আগেই immutable হিসেবে borrow করা আছে।"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Mistake 1: forgetting mut on the variable when you create a &mut reference.\n\nMistake 2: holding a read reference while trying to change the value. Finish using the reader first, then write.\n\nMistake 3: returning a reference to a local variable.\n\nMistake 4: writing &s when the function wants &mut s.\n\nFix for the previous page: use a before creating b, or let a's last use happen before b appears.\n\nPractice idea: write a function that takes &mut Vec of numbers and doubles each one.",
            code = """
fn main() {
    let mut s = String::from("hi");
    let a = &s;
    println!("{}", a);
    let b = &mut s;
    b.push('!');
    println!("{}", b);
}
""".trimIndent(),
            titleBn = "সাধারণ ভুল এবং অনুশীলন",
            textBn = "ভুল ১: &mut reference বানানোর সময় variable এ mut দিতে ভুলে যাওয়া।\n\nভুল ২: পড়ার reference ধরে রেখে মান বদলাতে চাওয়া। আগে পাঠকের ব্যবহার শেষ করো, তারপর লেখো।\n\nভুল ৩: local variable এর reference ফেরত দেওয়া।\n\nভুল ৪: function যেখানে &mut s চায় সেখানে &s লেখা।\n\nআগের পাতার সমাধান: b বানানোর আগে a ব্যবহার শেষ করো।\n\nOutput (কোডটির):\nhi\nhi!\n\nঅনুশীলন: &mut Vec নেয় এমন function লেখো যা প্রতিটি সংখ্যাকে দ্বিগুণ করে।"
        )
    ),
    "Pattern Matching" to listOf(
        LessonPage(
            title = "match: a smart switch",
            text = "match compares a value against a list of patterns and runs the first one that fits. Think of a post office sorting letters into boxes by area code.\n\nEach line is an arm: pattern => result. The underscore _ is the catch-all, like a box labelled other.\n\nOutput:\nTwo\n\nTrace: n is 2. The arm 1 does not fit, the arm 2 fits, so Two is printed and the rest are skipped.\n\nRust demands that match covers every possible value, so you cannot forget a case.",
            code = """
fn main() {
    let n = 2;
    match n {
        1 => println!("One"),
        2 => println!("Two"),
        _ => println!("Many"),
    }
}
""".trimIndent(),
            titleBn = "match: চালাক switch",
            textBn = "match একটি মানকে একের পর এক pattern এর সাথে মিলিয়ে দেখে এবং প্রথম যেটি মেলে সেটি চালায়। ডাকঘরে এলাকার কোড অনুযায়ী চিঠি আলাদা বাক্সে রাখার মতো।\n\nপ্রতিটি লাইনকে বলে arm: pattern => ফলাফল। underscore _ হলো সবকিছু ধরার ঘর, \"অন্যান্য\" লেখা বাক্সের মতো।\n\nOutput:\nTwo\n\nTrace: n হলো 2। arm 1 মেলে না, arm 2 মেলে, তাই Two print হয় এবং বাকিগুলো বাদ।\n\nRust দাবি করে match যেন সব সম্ভাব্য মান ঢেকে দেয়, তাই কোনো ক্ষেত্র ভুলে যাওয়ার উপায় নেই।"
        ),
        LessonPage(
            title = "Ranges, guards and match as a value",
            text = "Patterns can be more than single values. 1..=5 matches a range. A pipe | means or. An if after the pattern is a guard, an extra condition.\n\nLike if, match is an expression, so it can give a value to a variable.\n\nOutput:\nteen\n\nTrace: age is 15. The arm 0..=12 fails, the arm 13..=19 fits, so label becomes teen.\n\nAll arms must produce the same type, here text.",
            code = """
fn main() {
    let age = 15;
    let label = match age {
        0..=12 => "child",
        13..=19 => "teen",
        _ => "adult",
    };
    println!("{}", label);
}
""".trimIndent(),
            titleBn = "Range, guard এবং মান হিসেবে match",
            textBn = "pattern শুধু একক মান নয়, আরও কিছু হতে পারে। 1..=5 একটি range মেলায়। pipe | মানে অথবা। pattern এর পরে if দিলে সেটি guard, অর্থাৎ বাড়তি শর্ত।\n\nif এর মতোই match একটি expression, তাই variable কে মান দিতে পারে।\n\nOutput:\nteen\n\nTrace: age হলো 15। 0..=12 arm মেলে না, 13..=19 arm মেলে, তাই label হয় teen।\n\nসব arm কে একই type দিতে হবে, এখানে লেখা।"
        ),
        LessonPage(
            title = "Destructuring: unpacking data",
            text = "Patterns can unpack data. Think of opening a parcel and naming each item inside.\n\nTuples, structs and enum variants can all be taken apart in a pattern. The names you write become new variables.\n\nOutput:\nx=3 y=0\non the x axis\n\nTrace: p is the pair (3, 0). The let line unpacks it into x and y. In match, the first arm needs y equal to 0, which is true, so the message prints.",
            code = """
fn main() {
    let p = (3, 0);
    let (x, y) = p;
    println!("x={} y={}", x, y);
    match p {
        (_, 0) => println!("on the x axis"),
        (0, _) => println!("on the y axis"),
        _ => println!("elsewhere"),
    }
}
""".trimIndent(),
            titleBn = "Destructuring: ডেটা খুলে দেখা",
            textBn = "pattern দিয়ে ডেটা খুলে নেওয়া যায়। পার্সেল খুলে ভেতরের প্রতিটি জিনিসের নাম দেওয়ার মতো।\n\ntuple, struct আর enum variant সবই pattern এ খুলে ফেলা যায়। তুমি যে নাম লেখো সেগুলো নতুন variable হয়ে যায়।\n\nOutput:\nx=3 y=0\non the x axis\n\nTrace: p হলো জোড়া (3, 0)। let লাইন এটিকে x আর y এ খোলে। match এ প্রথম arm এ y কে 0 হতে হবে, যা সত্য, তাই বার্তা print হয়।"
        ),
        LessonPage(
            title = "if let, mistakes and practice",
            text = "When you care about only one pattern, if let is shorter than match.\n\nOutput:\nGot 7\n\nTrace: Some(7) fits the pattern Some(v), so v becomes 7 and the block runs. If the value were None, nothing would happen.\n\nCommon mistakes:\n1. Forgetting the _ catch-all arm, so the compiler says not all patterns are covered.\n2. Putting a general arm before specific ones, so the specific ones never run.\n3. Using = instead of => in an arm.\n\nPractice idea: write a match that turns numbers 1 to 7 into weekday names.",
            code = """
fn main() {
    let value = Some(7);
    if let Some(v) = value {
        println!("Got {}", v);
    }
}
""".trimIndent(),
            titleBn = "if let, ভুল এবং অনুশীলন",
            textBn = "শুধু একটি pattern নিয়ে আগ্রহ থাকলে match এর চেয়ে if let ছোট হয়।\n\nOutput:\nGot 7\n\nTrace: Some(7) pattern Some(v) এর সাথে মিলে, তাই v হয় 7 এবং block চলে। মানটি None হলে কিছুই হতো না।\n\nসাধারণ ভুল:\n১. _ arm ভুলে যাওয়া, তখন compiler বলে সব pattern ঢাকা হয়নি।\n২. সাধারণ arm আগে আর নির্দিষ্টগুলো পরে রাখা, ফলে নির্দিষ্টগুলো কখনো চলে না।\n৩. arm এ => এর বদলে = লেখা।\n\nঅনুশীলন: 1 থেকে 7 সংখ্যাকে সপ্তাহের দিনের নামে বদলায় এমন match লেখো।"
        )
    ),
    "Option & Result in Depth" to listOf(
        LessonPage(
            title = "Option: maybe there is a value",
            text = "Many languages have a special null value that crashes programs. Rust has none. Instead it has Option, which is either Some(value) or None.\n\nThink of a gift box: it may contain a gift (Some) or be empty (None). You must open it carefully before using what is inside.\n\nOutput:\nSome(30)\nNone\n\nTrace: finding the position of 30 in the list succeeds. Searching for 99 fails, so you get None instead of a crash.",
            code = """
fn main() {
    let nums = vec![10, 20, 30];
    let a = nums.iter().position(|&x| x == 30);
    let b = nums.iter().position(|&x| x == 99);
    println!("{:?}", a);
    println!("{:?}", b);
}
""".trimIndent(),
            titleBn = "Option: হয়তো মান আছে",
            textBn = "অনেক ভাষায় null নামে বিশেষ মান আছে যা program crash করায়। Rust এ তা নেই। এর বদলে আছে Option, যা হয় Some(মান) নয় None।\n\nউপহারের বাক্সের কথা ভাবো: ভেতরে উপহার থাকতে পারে (Some) অথবা খালি (None)। ভেতরের জিনিস ব্যবহারের আগে সাবধানে খুলতে হয়।\n\nOutput:\nSome(30)\nNone\n\nTrace: তালিকায় 30 এর অবস্থান খোঁজা সফল হয়। 99 খুঁজলে ব্যর্থ হয়, তাই crash না করে None পাওয়া যায়।"
        ),
        LessonPage(
            title = "Getting the value out of an Option",
            text = "There are several safe ways to open an Option.\n\nmatch: handle both Some and None.\nunwrap_or(default): use a fallback when empty.\nif let: act only when there is a value.\nunwrap(): take the value but panic on None, so avoid it in real code.\n\nOutput:\n30\n0\n\nTrace: the first Option holds 30, so unwrap_or returns 30. The second is None, so the fallback 0 is returned.",
            code = """
fn main() {
    let some: Option<i32> = Some(30);
    let none: Option<i32> = None;
    println!("{}", some.unwrap_or(0));
    println!("{}", none.unwrap_or(0));
}
""".trimIndent(),
            titleBn = "Option থেকে মান বের করা",
            textBn = "Option কে নিরাপদে খোলার কয়েকটি উপায় আছে।\n\nmatch: Some আর None দুটিই সামলানো।\nunwrap_or(default): খালি হলে বিকল্প মান ব্যবহার।\nif let: শুধু মান থাকলে কাজ করা।\nunwrap(): মান নেয় কিন্তু None হলে panic করে, তাই আসল কোডে এড়িয়ে চলো।\n\nOutput:\n30\n0\n\nTrace: প্রথম Option এ 30 আছে, তাই unwrap_or 30 ফেরত দেয়। দ্বিতীয়টি None, তাই বিকল্প 0 ফেরত আসে।"
        ),
        LessonPage(
            title = "Result and the question mark",
            text = "Result is the sibling of Option. It says either Ok(value) or Err(reason). Parsing text into a number is a classic example, because the text might not be a number.\n\nThe ? operator is a shortcut: if the result is Ok, take the value; if it is Err, return that error from the current function immediately.\n\nOutput:\nOk(42)\nErr\n\nTrace: 42 parses fine. The word abc cannot be a number, so parse gives an Err and we print only the word Err.",
            code = """
fn main() {
    let good: Result<i32, _> = "42".parse::<i32>();
    let bad: Result<i32, _> = "abc".parse::<i32>();
    println!("{:?}", good);
    if bad.is_err() {
        println!("Err");
    }
}
""".trimIndent(),
            titleBn = "Result এবং question mark",
            textBn = "Result হলো Option এর ভাইবোন। এটি বলে Ok(মান) অথবা Err(কারণ)। লেখাকে সংখ্যায় বদলানো একটি চেনা উদাহরণ, কারণ লেখাটি সংখ্যা নাও হতে পারে।\n\n? operator একটি শর্টকাট: ফলাফল Ok হলে মান নাও; Err হলে সেই error সাথে সাথে বর্তমান function থেকে ফেরত দাও।\n\nOutput:\nOk(42)\nErr\n\nTrace: 42 ঠিকভাবে parse হয়। abc সংখ্যা হতে পারে না, তাই parse Err দেয় এবং আমরা শুধু Err শব্দটি print করি।"
        ),
        LessonPage(
            title = "Combining, mistakes and practice",
            text = "You can transform the value inside without opening the box by using map. If the box is empty, nothing happens.\n\nOutput:\nSome(10)\nNone\n\nTrace: Some(5) mapped with times two becomes Some(10). None stays None.\n\nCommon mistakes:\n1. Using unwrap on user input; it crashes on bad data.\n2. Using ? in a function that does not return Result or Option.\n3. Ignoring the Err case.\n\nPractice idea: read a number from the text 7x with parse and use unwrap_or(0) to get a safe default.",
            code = """
fn main() {
    let a = Some(5).map(|x| x * 2);
    let b: Option<i32> = None;
    let c = b.map(|x| x * 2);
    println!("{:?}", a);
    println!("{:?}", c);
}
""".trimIndent(),
            titleBn = "একত্রে ব্যবহার, ভুল ও অনুশীলন",
            textBn = "map ব্যবহার করে বাক্স না খুলেই ভেতরের মান বদলানো যায়। বাক্স খালি থাকলে কিছুই হয় না।\n\nOutput:\nSome(10)\nNone\n\nTrace: Some(5) কে দুই দিয়ে গুণ করলে হয় Some(10)। None, None ই থাকে।\n\nসাধারণ ভুল:\n১. ব্যবহারকারীর ইনপুটে unwrap ব্যবহার; খারাপ ডেটায় crash করে।\n২. Result বা Option ফেরত দেয় না এমন function এ ? ব্যবহার।\n৩. Err ক্ষেত্র উপেক্ষা করা।\n\nঅনুশীলন: 7x লেখাটি parse করো এবং unwrap_or(0) দিয়ে নিরাপদ ডিফল্ট মান নাও।"
        )
    ),
    "Collections" to listOf(
        LessonPage(
            title = "Vec: a growing list",
            text = "A Vec (vector) is a list that can grow, like a train where you can add more coaches. All items must be the same type.\n\nCreate one with vec![...] and add items with push. Read by index, starting from 0.\n\nOutput:\n3\n10\n\nTrace: we start with 10 and 20, push 30 to make three items, so len is 3, and index 0 holds 10.\n\nUsing v[10] on a short list would crash. The safer v.get(10) returns an Option instead.",
            code = """
fn main() {
    let mut v = vec![10, 20];
    v.push(30);
    println!("{}", v.len());
    println!("{}", v[0]);
}
""".trimIndent(),
            titleBn = "Vec: বাড়তে পারা তালিকা",
            textBn = "Vec (vector) হলো এমন তালিকা যা বাড়তে পারে, ট্রেনে আরও বগি জোড়ার মতো। সব উপাদানের type এক হতে হবে।\n\nvec![...] দিয়ে বানাও এবং push দিয়ে যোগ করো। index 0 থেকে শুরু করে পড়ো।\n\nOutput:\n3\n10\n\nTrace: 10 আর 20 দিয়ে শুরু, 30 push করে তিনটি উপাদান হয়, তাই len হয় 3, আর index 0 তে আছে 10।\n\nছোট তালিকায় v[10] ব্যবহার করলে crash হয়। নিরাপদ v.get(10) এর বদলে Option ফেরত দেয়।"
        ),
        LessonPage(
            title = "Looping over a Vec",
            text = "Use for to visit every item. Writing &v borrows the list, so you can still use it afterwards. Writing just v would move it.\n\nOutput:\n10\n20\n30\nsum = 60\n\nTrace: total starts at 0. Each loop adds the current number: 10, then 30, then 60. The final sum is printed once, after the loop.",
            code = """
fn main() {
    let v = vec![10, 20, 30];
    let mut total = 0;
    for n in &v {
        println!("{}", n);
        total += n;
    }
    println!("sum = {}", total);
}
""".trimIndent(),
            titleBn = "Vec এর ওপর loop",
            textBn = "প্রতিটি উপাদান দেখতে for ব্যবহার করো। &v লিখলে তালিকাটি borrow হয়, তাই পরেও ব্যবহার করা যায়। শুধু v লিখলে এটি move হয়ে যেত।\n\nOutput:\n10\n20\n30\nsum = 60\n\nTrace: total শুরু হয় 0 দিয়ে। প্রতি পাকে বর্তমান সংখ্যা যোগ হয়: 10, তারপর 30, তারপর 60। loop শেষে চূড়ান্ত sum একবার print হয়।"
        ),
        LessonPage(
            title = "HashMap: a dictionary",
            text = "A HashMap stores key and value pairs, like a phone book: look up a name (key) to get a number (value).\n\nYou need to bring it in with use std::collections::HashMap. Add with insert and look up with get, which returns an Option because the key may be missing.\n\nOutput:\nSome(90)\nNone\n\nTrace: Rafi was inserted with 90, so get finds it. Nadia was never inserted, so get gives None.",
            code = """
use std::collections::HashMap;

fn main() {
    let mut marks = HashMap::new();
    marks.insert("Rafi", 90);
    marks.insert("Mim", 85);
    println!("{:?}", marks.get("Rafi"));
    println!("{:?}", marks.get("Nadia"));
}
""".trimIndent(),
            titleBn = "HashMap: অভিধান",
            textBn = "HashMap key আর value এর জোড়া জমা রাখে, ফোনবুকের মতো: নাম (key) খুঁজলে নম্বর (value) পাওয়া যায়।\n\nএটি ব্যবহারের আগে use std::collections::HashMap লিখে আনতে হয়। insert দিয়ে যোগ করো এবং get দিয়ে খোঁজো; key না থাকতে পারে বলে get Option ফেরত দেয়।\n\nOutput:\nSome(90)\nNone\n\nTrace: Rafi কে 90 সহ insert করা হয়েছে, তাই get পায়। Nadia কখনো insert হয়নি, তাই get দেয় None।"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Mistake 1: forgetting mut before adding to a Vec or HashMap.\n\nMistake 2: indexing past the end with v[i]. Use get for safety.\n\nMistake 3: mixing types in one Vec, like numbers and text.\n\nMistake 4: forgetting the use line for HashMap.\n\nMistake 5: assuming a HashMap keeps insertion order. It does not.\n\nPractice idea: count how many times each letter appears in a word using HashMap and the entry method: *map.entry(ch).or_insert(0) += 1.",
            code = """
use std::collections::HashMap;

fn main() {
    let mut counts = HashMap::new();
    for ch in "banana".chars() {
        *counts.entry(ch).or_insert(0) += 1;
    }
    println!("{:?}", counts.get(&'a'));
}
""".trimIndent(),
            titleBn = "সাধারণ ভুল এবং অনুশীলন",
            textBn = "ভুল ১: Vec বা HashMap এ যোগ করার আগে mut ভুলে যাওয়া।\n\nভুল ২: v[i] দিয়ে শেষের বাইরে index করা। নিরাপত্তার জন্য get ব্যবহার করো।\n\nভুল ৩: এক Vec এ ভিন্ন type মেশানো, যেমন সংখ্যা আর লেখা।\n\nভুল ৪: HashMap এর জন্য use লাইন ভুলে যাওয়া।\n\nভুল ৫: HashMap insert করার ক্রম মনে রাখে ভাবা। রাখে না।\n\nOutput (কোডটির):\nSome(3)\n\nঅনুশীলন: HashMap আর entry method দিয়ে একটি শব্দে প্রতিটি অক্ষর কতবার আছে গুনো।"
        )
    ),
    "Iterators & Closures" to listOf(
        LessonPage(
            title = "Iterators: one item at a time",
            text = "An iterator hands out items one by one, like a vending machine that gives one snack each time you press the button. You never need to track the position yourself.\n\nCall .iter() on a list to get one. The for loop uses iterators behind the scenes.\n\nIterators are lazy: nothing happens until something asks for the items, such as a for loop or sum().\n\nOutput:\n60\n\nTrace: sum asks for each item in turn: 10, 20, 30, and adds them up.",
            code = """
fn main() {
    let v = vec![10, 20, 30];
    let total: i32 = v.iter().sum();
    println!("{}", total);
}
""".trimIndent(),
            titleBn = "Iterator: একবারে একটি করে",
            textBn = "iterator একটি একটি করে উপাদান দেয়, ভেন্ডিং মেশিনের মতো যেখানে বোতাম চাপলেই একটি স্ন্যাক আসে। অবস্থান নিজে মনে রাখতে হয় না।\n\nতালিকায় .iter() ডাকলে iterator পাওয়া যায়। for loop পর্দার আড়ালে iterator ই ব্যবহার করে।\n\niterator অলস (lazy): for loop বা sum() এর মতো কিছু উপাদান না চাওয়া পর্যন্ত কিছুই ঘটে না।\n\nOutput:\n60\n\nTrace: sum পরপর প্রতিটি উপাদান চায়: 10, 20, 30, এবং যোগ করে।"
        ),
        LessonPage(
            title = "Closures: tiny anonymous functions",
            text = "A closure is a small function without a name, written between pipes: |x| x + 1. Think of a sticky note with a quick instruction.\n\nClosures can also remember variables from the place where they were written.\n\nOutput:\n8\n13\n\nTrace: add_five adds 5 to whatever you give it, so 3 becomes 8. add_n remembers n which is 10, so 3 becomes 13.",
            code = """
fn main() {
    let add_five = |x| x + 5;
    let n = 10;
    let add_n = |x| x + n;
    println!("{}", add_five(3));
    println!("{}", add_n(3));
}
""".trimIndent(),
            titleBn = "Closure: নামহীন ছোট function",
            textBn = "closure হলো নামহীন ছোট function, pipe এর মাঝে লেখা: |x| x + 1। এটি যেন একটি দ্রুত নির্দেশ লেখা স্টিকি নোট।\n\nclosure যেখানে লেখা হয়েছে সেখানকার variable ও মনে রাখতে পারে।\n\nOutput:\n8\n13\n\nTrace: add_five যা দাও তার সাথে 5 যোগ করে, তাই 3 হয় 8। add_n মনে রাখে n এর মান 10, তাই 3 হয় 13।"
        ),
        LessonPage(
            title = "map, filter and collect",
            text = "Iterator adapters let you build a pipeline, like a factory line. map changes each item, filter keeps only items that pass a test, and collect gathers the results into a new Vec.\n\nOutput:\n[4, 8]\n\nTrace on the list 1, 2, 3, 4:\nfilter keeps even numbers: 2, 4.\nmap doubles them: 4, 8.\ncollect packs them into a Vec.\n\nThe original list is not changed.",
            code = """
fn main() {
    let v = vec![1, 2, 3, 4];
    let result: Vec<i32> = v.iter()
        .filter(|&&x| x % 2 == 0)
        .map(|&x| x * 2)
        .collect();
    println!("{:?}", result);
}
""".trimIndent(),
            titleBn = "map, filter এবং collect",
            textBn = "iterator adapter দিয়ে কারখানার সারির মতো pipeline বানানো যায়। map প্রতিটি উপাদান বদলায়, filter শুধু পরীক্ষায় পাশ করা উপাদান রাখে, আর collect ফলাফল নতুন Vec এ জমা করে।\n\nOutput:\n[4, 8]\n\n1, 2, 3, 4 তালিকার Trace:\nfilter জোড় সংখ্যা রাখে: 2, 4।\nmap দ্বিগুণ করে: 4, 8।\ncollect এগুলো Vec এ ভরে।\n\nআসল তালিকা বদলায় না।"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Mistake 1: forgetting collect or sum. Because iterators are lazy, nothing runs and the compiler warns you.\n\nMistake 2: confusing iter() (borrows) with into_iter() (takes ownership).\n\nMistake 3: not annotating the result type for collect, such as Vec<i32>. Rust cannot guess what you want to collect into.\n\nMistake 4: writing a long closure. Move it to a named function when it grows.\n\nPractice idea: from the numbers 1 to 10, keep those above 5 and sum them. Expected answer: 40.",
            code = """
fn main() {
    let total: i32 = (1..=10)
        .filter(|x| *x > 5)
        .sum();
    println!("{}", total);
}
""".trimIndent(),
            titleBn = "সাধারণ ভুল এবং অনুশীলন",
            textBn = "ভুল ১: collect বা sum ভুলে যাওয়া। iterator অলস বলে কিছুই চলে না এবং compiler সতর্ক করে।\n\nভুল ২: iter() (borrow করে) আর into_iter() (মালিকানা নেয়) গুলিয়ে ফেলা।\n\nভুল ৩: collect এর ফলাফলের type, যেমন Vec<i32>, না লেখা। Rust অনুমান করতে পারে না কিসে জমা করতে চাও।\n\nভুল ৪: লম্বা closure লেখা। বড় হয়ে গেলে নামওয়ালা function এ সরাও।\n\nOutput (কোডটির):\n40\n\nঅনুশীলন: 1 থেকে 10 এর মধ্যে 5 এর বেশি সংখ্যাগুলো রেখে যোগ করো। উত্তর হবে 40।"
        )
    )
)
