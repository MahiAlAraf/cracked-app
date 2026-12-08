package com.cracked.app

internal fun rustCourse() = Course(
    id = "rust",
    name = "Rust",
    tagline = "Fast, safe, no garbage collector",
    lessons = listOf(
        Lesson(
            "Hello & Variables", 5,
            "Every program starts at fn main(). let creates a variable, and variables are immutable by default; add mut to allow changes.\n\nprintln! is a macro (note the !) that prints a line; {} is a placeholder.",
            """
            fn main() {
                let name = "Sam";
                let mut score = 10;
                score += 5;
                println!("{} has {}", name, score);
            }
            """.trimIndent(),
            listOf(
                mc("Variables in Rust are by default...", "Immutable", "Mutable", "Global", "Nullable", why = "You opt in to change with mut."),
                mc("Which macro prints a line to the screen?", "println!", "print()", "echo!", "puts", why = "Macros end with an exclamation mark.")
            ),
            simple = "Think of a variable as a labeled box that is sealed by default. In Rust, let puts something in the box and seals it, and adding mut gives the box a lid you can open to swap the contents. println! is like calling out what is inside the box.",
            quiz = listOf(
                ty("What does this print?", "10", "The second let shadows the first (5 * 2 = 10). The inner x lives only inside the braces.", """
                    let x = 5;
                    let x = x * 2;
                    {
                        let x = 100;
                    }
                    println!("{}", x);
                """.trimIndent()),
                mc("Does this compile?", "No, count is immutable", "Yes, it prints 2", "Yes, it prints 1", "Only with a warning", why = "Without mut you cannot assign to count again.", code = """
                    let count = 1;
                    count += 1;
                    println!("{}", count);
                """.trimIndent()),
                ty("What does this print?", "20", "a goes 3, then 5, then 5 * 4 = 20.", """
                    let mut a = 3;
                    a += 2;
                    a *= 4;
                    println!("{}", a);
                """.trimIndent()),
                mc("What does let x: u8 = 256; do?", "Compile error: literal out of range for u8", "Wraps around to 0", "Panics at runtime", "Becomes a u16 automatically", why = "u8 holds 0 to 255, and the compiler rejects an out-of-range literal.")
            )
        ),
        Lesson(
            "Control Flow", 5,
            "if is an expression and needs no parentheses. for loops walk over ranges: 1..4 means 1, 2, 3 and 1..=4 includes 4. loop repeats forever until you break.",
            """
            fn main() {
                for i in 1..4 {
                    if i % 2 == 0 {
                        println!("{} even", i);
                    } else {
                        println!("{} odd", i);
                    }
                }
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "6", "1..4 is 1, 2, 3.", """
                    let mut s = 0;
                    for i in 1..4 {
                        s += i;
                    }
                    println!("{}", s);
                """.trimIndent()),
                mc("Which keyword makes an infinite loop?", "loop", "forever", "repeat", "infinite", why = "loop runs until you break out of it.")
            ),
            simple = "Control flow is like a traffic officer at a crossing: if the light is green you go one way, otherwise another. Loops are like running laps on a track until the coach says stop. In Rust, if chooses a path, for walks through a range, and loop keeps going until break.",
            quiz = listOf(
                ty("What does this print?", "10", "1..=4 includes 4, so 1+2+3+4 = 10.", """
                    let mut n = 0;
                    for i in 1..=4 {
                        n += i;
                    }
                    println!("{}", n);
                """.trimIndent()),
                ty("What does this print?", "12", "c goes 3, 6, 9, 12; 12 > 10 so it breaks.", """
                    let mut c = 0;
                    loop {
                        c += 3;
                        if c > 10 {
                            break;
                        }
                    }
                    println!("{}", c);
                """.trimIndent()),
                mc("Does this compile?", "No, the if and else branches have different types", "Yes, kind is a string", "Yes, kind is a number", "Only when n is even", why = "Both branches of an if expression must produce the same type.", code = """
                    let n = 4;
                    let kind = if n % 2 == 0 { "even" } else { 1 };
                """.trimIndent()),
                ty("What does this print?", "7", "break can return a value out of a loop.", """
                    let v = loop {
                        break 7;
                    };
                    println!("{}", v);
                """.trimIndent())
            )
        ),
        Lesson(
            "Ownership", 10,
            "Each value has one owner. Assigning a String to another variable moves it, and the old name can no longer be used. Borrow with & to look at a value without taking it.",
            """
            fn main() {
                let a = String::from("hi");
                let b = a;              // a is moved into b
                println!("{}", b);
                let len = length(&b);   // borrow, no move
                println!("{} {}", b, len);
            }
            fn length(s: &String) -> usize { s.len() }
            """.trimIndent(),
            listOf(
                mc("After let b = a; for a String, what happens to a?", "It was moved and can't be used", "It still works", "It becomes an empty string", "Both are usable",
                    why = "Ownership moves to b; Rust prevents use-after-move at compile time."),
                mc("What does &x create?", "A reference (a borrow)", "A copy", "A new owner", "A new variable", why = "References let you use data without owning it.")
            ),
            simple = "Ownership is like having the only key to a locker. If you hand the key to a friend, the locker is theirs and your key no longer works. In Rust, assigning a String to a new variable hands over the key (a move), while & just lets someone peek inside without taking the key.",
            quiz = listOf(
                mc("Does this compile?", "No, a was moved into b", "Yes, prints x", "Yes, prints nothing", "Only in release mode", why = "String is not Copy, so let b = a moves it and a is unusable.", code = """
                    let a = String::from("x");
                    let b = a;
                    println!("{}", a);
                """.trimIndent()),
                ty("What does this print?", "10", "i32 is Copy, so a is still valid after let b = a.", """
                    let a = 5;
                    let b = a;
                    println!("{}", a + b);
                """.trimIndent()),
                mc("What does this program do?", "Compiles and prints hi", "Compile error: s was moved", "Prints nothing", "Panics at runtime", why = "take receives a clone, so the original s is still owned by main.", code = """
                    fn take(_s: String) {}
                    fn main() {
                        let s = String::from("hi");
                        take(s.clone());
                        println!("{}", s);
                    }
                """.trimIndent()),
                ty("What does this print?", "4", "clone makes an independent copy; 2 + 2 = 4.", """
                    let s1 = String::from("ab");
                    let s2 = s1.clone();
                    println!("{}", s1.len() + s2.len());
                """.trimIndent())
            )
        ),
        Lesson(
            "Structs & Enums", 10,
            "A struct groups named fields, and methods live in an impl block. An enum lists variants, each can carry data. match handles every variant and the compiler checks you covered them all.",
            """
            struct Point { x: i32, y: i32 }
            impl Point {
                fn sum(&self) -> i32 { self.x + self.y }
            }
            enum Shape { Circle(f64), Square(f64) }
            fn area(s: Shape) -> f64 {
                match s {
                    Shape::Circle(r) => 3.14 * r * r,
                    Shape::Square(w) => w * w,
                }
            }
            """.trimIndent(),
            listOf(
                mc("Which keyword picks behaviour based on an enum variant?", "match", "switch", "case", "select", why = "match must cover every variant."),
                mc("Where do you put methods for a struct?", "In an impl block", "Inside the struct braces", "In a class", "In a header file", why = "impl Point { ... } holds its methods.")
            ),
            simple = "A struct is like a form with named blanks, such as name and age. An enum is like a multiple-choice question where exactly one answer is picked, and some answers can carry extra details. In Rust, impl adds actions to the form and match reads which answer was picked.",
            quiz = listOf(
                ty("What does this print?", "12", "area multiplies w and h: 3 * 4.", """
                    struct Rect { w: u32, h: u32 }
                    impl Rect {
                        fn area(&self) -> u32 { self.w * self.h }
                    }
                    let r = Rect { w: 3, h: 4 };
                    println!("{}", r.area());
                """.trimIndent()),
                ty("What does this print?", "11", "Dime is 10 and Penny is 1.", """
                    enum Coin { Penny, Nickel, Dime }
                    fn value(c: Coin) -> u32 {
                        match c {
                            Coin::Penny => 1,
                            Coin::Nickel => 5,
                            Coin::Dime => 10,
                        }
                    }
                    println!("{}", value(Coin::Dime) + value(Coin::Penny));
                """.trimIndent()),
                mc("Does this match compile?", "No, the Yellow variant is not covered", "Yes, it returns a number", "Yes, missing arms default to 0", "Only with a warning", why = "match must be exhaustive; add Light::Yellow or a _ arm.", code = """
                    enum Light { Red, Green, Yellow }
                    fn code(l: Light) -> i32 {
                        match l {
                            Light::Red => 1,
                            Light::Green => 2,
                        }
                    }
                """.trimIndent()),
                mc("To call a method that takes &mut self, how must the struct variable be declared?", "let mut p = ...", "let p = ...", "const p = ...", "static p = ...", why = "Mutating through &mut self needs a mutable binding.")
            )
        ),
        Lesson(
            "Traits & Generics", 15,
            "A trait describes shared behaviour, much like an interface. Generics let one function work for many types; a trait bound such as T: PartialOrd limits which types are allowed.",
            """
            trait Speak { fn speak(&self) -> String; }
            struct Dog;
            impl Speak for Dog {
                fn speak(&self) -> String { String::from("Woof") }
            }
            fn largest<T: PartialOrd>(a: T, b: T) -> T {
                if a > b { a } else { b }
            }
            """.trimIndent(),
            listOf(
                mc("A trait is most similar to...", "An interface", "A class", "A macro", "A loop", why = "Types implement traits to promise behaviour."),
                mc("What does fn max<T: PartialOrd>(a: T, b: T) mean?", "It works for any type T that can be compared", "T must be a number", "T is a lifetime", "The function returns nothing",
                    why = "The bound restricts T to comparable types.")
            ),
            simple = "A trait is like a job description: anyone who can do the listed tasks may apply, whether they are a dog or a robot. Generics are a tool that works with any material, and a trait bound says the material must have a certain property. In code, T: PartialOrd means any type T that can be compared.",
            quiz = listOf(
                mc("Does this compile?", "No, T has no PartialOrd bound for >", "Yes, it works for any T", "Yes, but only for numbers", "Only with a lifetime", why = "Comparing with > needs T: PartialOrd.", code = """
                    fn largest<T>(a: T, b: T) -> T {
                        if a > b { a } else { b }
                    }
                """.trimIndent()),
                ty("What does this print?", "3", "hello uses the default method, which returns the length of name(), Tom = 3.", """
                    trait Animal {
                        fn name(&self) -> String;
                        fn hello(&self) -> usize { self.name().len() }
                    }
                    struct Cat;
                    impl Animal for Cat {
                        fn name(&self) -> String { String::from("Tom") }
                    }
                    println!("{}", Cat.hello());
                """.trimIndent()),
                ty("What does this print?", "16", "pick(3, 9) is 9 and pick(7, 2) is 7.", """
                    fn pick<T: PartialOrd>(a: T, b: T) -> T {
                        if a > b { a } else { b }
                    }
                    println!("{}", pick(3, 9) + pick(7, 2));
                """.trimIndent()),
                mc("A type implements a trait but leaves out a method that has no default body. What happens?", "Compile error: missing trait item", "The method returns a default value", "A runtime panic when called", "The method is skipped silently", why = "Every required method must be implemented.")
            )
        ),
        Lesson(
            "Errors & Lifetimes", 15,
            "Rust has no exceptions. Result<T, E> is either Ok(value) or Err(error). Option<T> is either Some(value) or None. The ? operator returns early with the error if there is one.",
            """
            use std::fs;
            fn read_name() -> Result<String, std::io::Error> {
                let text = fs::read_to_string("name.txt")?;
                Ok(text)
            }
            fn first(v: &Vec<i32>) -> Option<&i32> { v.get(0) }
            """.trimIndent(),
            listOf(
                mc("What does Result<T, E> represent?", "A success value T or an error E", "An optional value", "A loop result", "A thread", why = "It is Ok(T) or Err(E)."),
                ty("Which single-character operator returns early with the error inside a function that returns Result?", "?", "Writing ? after a call propagates the error.")
            ),
            simple = "Result is like a parcel that is either a gift or a note saying what went wrong, and Option is a box that may be empty. Rust makes you look inside instead of crashing. A lifetime is like the expiry date on a library book: a reference must never outlive the thing it points to.",
            quiz = listOf(
                ty("What does this print?", "4", "unwrap_or returns the Ok value when there is one.", """
                    let r: Result<i32, String> = Ok(4);
                    println!("{}", r.unwrap_or(0));
                """.trimIndent()),
                ty("What does this print?", "true", "Index 5 is out of range, so get returns None.", """
                    let v = vec![1, 2, 3];
                    println!("{}", v.get(5).is_none());
                """.trimIndent()),
                mc("Does this compile?", "No, missing lifetime specifier", "Yes, it returns the longer one", "Yes, it always returns a", "Only for String", why = "With two reference inputs, Rust cannot guess which one the output borrows from.", code = """
                    fn longest(a: &str, b: &str) -> &str {
                        if a.len() > b.len() { a } else { b }
                    }
                """.trimIndent()),
                mc("What happens if you use ? inside fn main() with no return type?", "Compile error: ? needs a Result or Option return type", "It is ignored", "It prints the error", "It panics", why = "The ? operator can only be used in functions that return Result or Option.")
            )
        ),
        Lesson(
            "Strings & Slices", 15,
            "Rust has two main string types. String is an owned, growable piece of text on the heap. &str is a borrowed view of text, such as a string literal.\n\nA slice borrows part of a collection: &s[0..2] is the first two bytes of s. A slice stores a pointer and a length, so creating one copies nothing.\n\nStrings are UTF-8, so you cannot index them with s[0]. Slice by byte ranges, or walk characters with .chars(). Slicing in the middle of a multi-byte character panics.\n\nUseful methods: push_str, len, to_uppercase, trim, split_whitespace, and format! to build a new String.",
            """
            fn first_word(s: &str) -> &str {
                match s.find(' ') {
                    Some(i) => &s[..i],
                    None => s,
                }
            }

            fn main() {
                let mut text = String::from("hello world");
                let word = first_word(&text);
                println!("{}", word);
                text.push_str("!!");
                println!("{} {}", text, text.len());
                let nums = [10, 20, 30, 40];
                let part = &nums[1..3];
                println!("{:?}", part);
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "rust", "0..4 takes the first four bytes.", """
                    let s = String::from("rustacean");
                    let t = &s[0..4];
                    println!("{}", t);
                """.trimIndent()),
                mc("Why can't you write s[0] on a String?", "Strings are UTF-8, so one character may take several bytes", "Strings are immutable", "Indexes must be negative", "s[0] only works on numbers", why = "Rust refuses to index strings by position to avoid splitting characters.")
            ),
            simple = "Imagine a long ribbon of letters. A String is a ribbon you own and can lengthen, while a &str is a window you hold up to look at part of a ribbon. In code, a slice like &s[0..2] is just a window over the first two letters, so nothing is copied.",
            quiz = listOf(
                ty("What does this print?", "6", "len counts bytes, and é takes 2 bytes in UTF-8: 1 + 2 + 3 = 6.", """
                    let s = "héllo";
                    println!("{}", s.len());
                """.trimIndent()),
                ty("What does this print?", "3", "split_whitespace skips runs of spaces and yields a, b, c.", """
                    let s = String::from("a b  c");
                    println!("{}", s.split_whitespace().count());
                """.trimIndent()),
                mc("Does this compile?", "No, s cannot be moved while r borrows it", "Yes, it prints el", "Yes, it prints hello", "Only in release mode", why = "r is a slice borrowed from s, and it is used after drop(s) tries to move s.", code = """
                    let s = String::from("hello");
                    let r = &s[1..3];
                    drop(s);
                    println!("{}", r);
                """.trimIndent()),
                mc("What does this print?", "abcde ABCDE", "ABCDE ABCDE", "ab ABCDE", "abcde abcde", why = "to_uppercase returns a new String and leaves s unchanged.", code = """
                    let mut s = String::from("ab");
                    s.push('c');
                    s.push_str("de");
                    let up = s.to_uppercase();
                    println!("{} {}", s, up);
                """.trimIndent())
            )
        ),
        Lesson(
            "Borrowing & References", 15,
            "A reference lets you use a value without owning it. &T is a shared (read-only) borrow and &mut T is an exclusive (writable) borrow.\n\nThe core rule: at any moment you may have either any number of & references or exactly one &mut reference, never both. This prevents data races at compile time.\n\nA borrow lasts only until its last use, so code like taking &mut after your final read of a & often compiles fine.\n\nUse * to follow a reference to the value it points to, as in *n += 1. References must never dangle: Rust will not let you return a reference to a local variable.",
            """
            fn add_one(n: &mut i32) {
                *n += 1;
            }

            fn total(v: &Vec<i32>) -> i32 {
                v.iter().sum()
            }

            fn main() {
                let mut x = 5;
                add_one(&mut x);
                add_one(&mut x);
                println!("{}", x);
                let v = vec![1, 2, 3];
                let a = &v;
                let b = &v;
                println!("{} {}", total(a), total(b));
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "15", "*r += 5 changes n through the mutable reference.", """
                    let mut n = 10;
                    let r = &mut n;
                    *r += 5;
                    println!("{}", n);
                """.trimIndent()),
                mc("Which of these is allowed?", "Many & references at once", "Two &mut references to the same value at once", "One &mut and one & alive together", "A reference that outlives its value", why = "Shared borrows can be many; a mutable borrow must be exclusive.")
            ),
            simple = "Borrowing is like lending a library book. Many people can read the same book at once, but if someone wants to write in it, nobody else may hold it. In Rust you can have many & borrows or exactly one &mut borrow at a time.",
            quiz = listOf(
                mc("Does this compile?", "No, s is borrowed immutably by r1 while r2 borrows it mutably", "Yes, it prints ab", "Yes, it prints a", "Only if r1 is mut", why = "r1 is still used after r2 is created, so the shared and mutable borrows overlap.", code = """
                    let mut s = String::from("a");
                    let r1 = &s;
                    let r2 = &mut s;
                    r2.push('b');
                    println!("{}", r1);
                """.trimIndent()),
                ty("What does this print?", "4", "first is a copied i32 (1), and v has 3 items after the push.", """
                    let mut v = vec![1, 2];
                    let first = v[0];
                    v.push(3);
                    println!("{}", first + v.len() as i32);
                """.trimIndent()),
                mc("Why does a function returning &String that points at a local String fail to compile?", "The local is dropped at the end, so the reference would dangle", "References cannot be returned at all", "Strings are not references", "The function needs mut", why = "Rust refuses to return references to data that no longer exists.", code = """
                    fn dangle() -> &String {
                        let s = String::from("x");
                        &s
                    }
                """.trimIndent()),
                ty("What does this print?", "10", "The vector becomes [7, 1, 2], and 7 + 1 + 2 = 10.", """
                    fn bump(v: &mut Vec<i32>) {
                        v.push(v.len() as i32);
                    }
                    let mut v = vec![7];
                    bump(&mut v);
                    bump(&mut v);
                    println!("{}", v.iter().sum::<i32>());
                """.trimIndent())
            )
        ),
        Lesson(
            "Pattern Matching", 15,
            "match compares a value against patterns in order and runs the first arm that fits. It must be exhaustive: every possible value needs an arm, and _ is the catch-all.\n\nPatterns can destructure enums, structs and tuples, match ranges like 1..=5, and bind a name with name @ pattern. A guard such as if x == y adds an extra condition to an arm.\n\nif let is shorthand for a match with just one interesting arm, and let ... else handles the failing case by diverging.\n\nwhile let repeats as long as a pattern keeps matching, a classic way to drain a stack with pop().",
            """
            enum Msg {
                Quit,
                Move { x: i32, y: i32 },
            }
            fn describe(m: Msg) -> String {
                match m {
                    Msg::Quit => String::from("quit"),
                    Msg::Move { x, y } if x == y => String::from("diagonal"),
                    Msg::Move { x, .. } => format!("move {}", x),
                }
            }

            fn main() {
                println!("{}", describe(Msg::Move { x: 3, y: 9 }));
                let mut stack = vec![1, 2, 3];
                while let Some(top) = stack.pop() {
                    print!("{} ", top);
                }
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "mid", "7 falls in 6..=9.", """
                    let n = 7;
                    let s = match n {
                        1..=5 => "low",
                        6..=9 => "mid",
                        _ => "high",
                    };
                    println!("{}", s);
                """.trimIndent()),
                mc("What does if let Some(x) = opt { ... } do?", "Runs the block only when opt is Some, binding x", "Always unwraps and panics on None", "Declares an optional x", "Loops while opt is Some", why = "It is a one-arm match.")
            ),
            simple = "Pattern matching is like sorting mail at a post office: each letter is checked against labeled slots and the first slot that fits gets it. match does this with your values, and if let is a quick check for just one slot.",
            quiz = listOf(
                mc("Does this compile?", "No, non-exhaustive patterns", "Yes, other numbers do nothing", "Yes, it prints one or two", "Only for n = 3", why = "i32 has many more values than 1 and 2, so a _ arm is required.", code = """
                    let n = 3;
                    match n {
                        1 => println!("one"),
                        2 => println!("two"),
                    }
                """.trimIndent()),
                ty("What does this print?", "zero", "x + y is 0, so the first guard passes.", """
                    let pair = (3, -3);
                    match pair {
                        (x, y) if x + y == 0 => println!("zero"),
                        (x, _) if x % 2 == 1 => println!("odd"),
                        _ => println!("other"),
                    }
                """.trimIndent()),
                ty("What does this print?", "7", "pop gives 4, then 3, then 2 which breaks: 4 + 3 = 7.", """
                    let mut v = vec![1, 2, 3, 4];
                    let mut sum = 0;
                    while let Some(x) = v.pop() {
                        if x == 2 {
                            break;
                        }
                        sum += x;
                    }
                    println!("{}", sum);
                """.trimIndent()),
                ty("What does this print?", "30", "k @ 10..=20 binds 15 to k, and 15 * 2 = 30.", """
                    let n = 15;
                    match n {
                        k @ 10..=20 => println!("{}", k * 2),
                        _ => println!("no"),
                    }
                """.trimIndent())
            )
        ),
        Lesson(
            "Option & Result in Depth", 20,
            "Option<T> is Some(value) or None, used when a value may be absent. Result<T, E> is Ok(value) or Err(error), used when an operation can fail.\n\nunwrap() gives the inner value but panics on None or Err, so prefer safer helpers: unwrap_or(default), unwrap_or_else, map to transform the inside, and and_then to chain steps that may fail.\n\nThe ? operator unwraps Ok or Some, and otherwise returns the Err or None from the current function. That function must itself return a compatible Result or Option.\n\nMany standard calls return Result, for example parse::<i32>(), which gives Err when the text is not a number.",
            """
            use std::num::ParseIntError;

            fn double(text: &str) -> Result<i32, ParseIntError> {
                let n = text.trim().parse::<i32>()?;
                Ok(n * 2)
            }

            fn main() {
                println!("{:?}", double("21"));
                println!("{}", double("abc").is_err());
                let name: Option<&str> = Some("Ana");
                println!("{}", name.map(|n| n.len()).unwrap_or(0));
                let none: Option<i32> = None;
                println!("{}", none.unwrap_or(-1));
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "14", "4 from Some, plus the default 10 for None.", """
                    let a: Option<i32> = Some(4);
                    let b: Option<i32> = None;
                    println!("{}", a.unwrap_or(0) + b.unwrap_or(10));
                """.trimIndent()),
                mc("What does ? do when it meets an Err value?", "Returns that Err from the current function early", "Panics", "Ignores the error and continues", "Converts the Err to None", why = "? propagates the error to the caller.")
            ),
            simple = "Option and Result are like a gift box that might be empty (Option) or might hold a sorry note (Result). Instead of crashing when something is missing, Rust makes you open the box and handle both cases. The ? operator is a shortcut that says: if it is a sorry note, pass it up to my caller.",
            quiz = listOf(
                ty("What does this print?", "false", "The value is an Err, so is_ok is false.", """
                    let x: Result<i32, String> = Err(String::from("bad"));
                    println!("{}", x.is_ok());
                """.trimIndent()),
                ty("What does this print?", "9", "map squares 3 to 9, filter keeps it since 9 > 5.", """
                    let v: Option<i32> = Some(3);
                    let w = v.map(|n| n * n).filter(|n| *n > 5);
                    println!("{}", w.unwrap_or(0));
                """.trimIndent()),
                mc("Does this compile?", "No, ? needs the function to return Result or Option", "Yes, it returns 5", "Yes, but it panics", "Only in main", why = "The function returns i32, which cannot carry an early error.", code = """
                    fn read() -> i32 {
                        let n: i32 = "5".parse()?;
                        n
                    }
                """.trimIndent()),
                mc("What does this print?", "None", "Some(3)", "Some(6)", "Compile error", why = "12 -> 6 -> 3, then half(3) is None, which stays None.", code = """
                    fn half(n: i32) -> Option<i32> {
                        if n % 2 == 0 { Some(n / 2) } else { None }
                    }
                    let r = half(12).and_then(half).and_then(half);
                    println!("{:?}", r);
                """.trimIndent())
            )
        ),
        Lesson(
            "Collections", 20,
            "Vec<T> is a growable list: push adds, pop removes the last item (as an Option), and v[i] indexes (panicking if out of range) while v.get(i) returns an Option.\n\nHashMap<K, V> stores key-value pairs. insert replaces an existing key, get returns an Option, and entry(key).or_insert(value) is the idiom for counting.\n\nHashSet<T> stores unique values, so inserting a duplicate changes nothing. Both HashMap and HashSet iterate in no guaranteed order.\n\nCollections own their data, so pushing a String into a Vec moves it in.",
            """
            use std::collections::{HashMap, HashSet};

            fn main() {
                let mut v = vec![3, 1, 2];
                v.push(4);
                v.sort();
                println!("{:?}", v);

                let mut counts: HashMap<char, i32> = HashMap::new();
                for c in "banana".chars() {
                    *counts.entry(c).or_insert(0) += 1;
                }
                println!("{}", counts[&'a']);

                let mut seen = HashSet::new();
                seen.insert(1);
                seen.insert(1);
                seen.insert(2);
                println!("{}", seen.len());
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "3", "pop removes 30 and push adds 5, so the length is 3.", """
                    let mut v = vec![10, 20, 30];
                    v.pop();
                    v.push(5);
                    println!("{}", v.len());
                """.trimIndent()),
                mc("Which collection stores only unique values?", "HashSet", "Vec", "Array", "HashMap values", why = "A HashSet ignores duplicates.")
            ),
            simple = "Collections are different kinds of containers. A Vec is a row of numbered lockers that can grow, a HashMap is a phone book where you look up a name to get a number, and a HashSet is a guest list where nobody appears twice.",
            quiz = listOf(
                ty("What does this print?", "5", "The second insert replaces the value for the same key.", """
                    let mut m = HashMap::new();
                    m.insert("a", 1);
                    m.insert("a", 5);
                    println!("{}", m["a"]);
                """.trimIndent()),
                ty("What does this print?", "7", "get(3) is None, so 0 + v[2] = 7.", """
                    let v = vec![5, 6, 7];
                    println!("{}", v.get(3).copied().unwrap_or(0) + v[2]);
                """.trimIndent()),
                mc("What happens when this runs?", "It compiles, then panics: index out of bounds", "Compile error", "Prints 0", "Prints a garbage value", why = "Indexing a Vec past its end panics at runtime.", code = """
                    let v = vec![1, 2, 3];
                    println!("{}", v[10]);
                """.trimIndent()),
                ty("What does this print?", "3", "Duplicates are ignored, leaving 1, 2, 3.", """
                    let mut s = HashSet::new();
                    for n in [1, 2, 2, 3, 3, 3] {
                        s.insert(n);
                    }
                    println!("{}", s.len());
                """.trimIndent())
            )
        ),
        Lesson(
            "Iterators & Closures", 20,
            "An iterator produces items one at a time through next(). Call .iter() to borrow items, .into_iter() to take ownership, and .iter_mut() to change them.\n\nAdapters like map, filter and take build a new iterator but are lazy: nothing runs until a consumer such as collect, sum, count or a for loop asks for values.\n\nA closure is an anonymous function written |x| x + 1. It can capture variables from its surroundings by reference, by mutable reference, or by value with the move keyword.\n\nIterator chains are as fast as hand-written loops and usually read more clearly.",
            """
            fn main() {
                let nums = vec![1, 2, 3, 4, 5, 6];
                let factor = 10;
                let scaled: Vec<i32> = nums
                    .iter()
                    .filter(|n| **n % 2 == 0)
                    .map(|n| n * factor)
                    .collect();
                println!("{:?}", scaled);
                let total: i32 = nums.iter().sum();
                println!("{}", total);
                let add = |a: i32, b: i32| a + b;
                println!("{}", add(2, 3));
                let big = nums.iter().any(|&n| n > 5);
                println!("{}", big);
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "30", "1 + 4 + 9 + 16 = 30.", """
                    let total: i32 = (1..=4).map(|x| x * x).sum();
                    println!("{}", total);
                """.trimIndent()),
                mc("Iterator adapters like map and filter are...", "Lazy: nothing runs until the iterator is consumed", "Run immediately", "Only usable on Vec", "Always parallel", why = "A consumer such as collect or sum drives the work.")
            ),
            simple = "An iterator is a conveyor belt in a factory: items ride along and each station (filter, map) does a small job. Nothing moves until someone at the end (collect, sum) asks for the finished items. A closure is a tiny worker who remembers things from the room where he was created.",
            quiz = listOf(
                ty("What does this print?", "3", "Only 2, 3 and 4 are greater than 1.", """
                    let v = vec![1, 2, 3, 4];
                    let n = v.iter().filter(|&&x| x > 1).count();
                    println!("{}", n);
                """.trimIndent()),
                ty("What does this print?", "4", "The closure captures count by mutable reference and runs twice.", """
                    let mut count = 0;
                    let mut inc = || count += 2;
                    inc();
                    inc();
                    println!("{}", count);
                """.trimIndent()),
                mc("What happens here?", "Compiles with a warning about an unused lazy iterator, and prints 3", "Prints 6", "Compile error", "Doubles every element of v", why = "map without a consumer never runs, and it does not change v anyway.", code = """
                    let v = vec![1, 2, 3];
                    v.iter().map(|x| x * 2);
                    println!("{}", v.len());
                """.trimIndent()),
                mc("Does this compile?", "No, s was moved into the closure", "Yes, it prints hi twice", "Yes, it prints hi once", "Only with clone", why = "move transfers s into the closure, so main can no longer use it.", code = """
                    let s = String::from("hi");
                    let f = move || println!("{}", s);
                    f();
                    println!("{}", s);
                """.trimIndent())
            )
        ),
        Lesson(
            "Generics & Trait Bounds", 15,
            "Generics let you write code once for many types: struct Pair<T>, fn show<T>(x: T). The compiler generates a specialised copy for each concrete type (monomorphization), so there is no runtime cost.\n\nA trait bound limits which types are accepted: T: Display means T can be printed with {}. Combine bounds with +, as in T: PartialOrd + Display.\n\nFor long bounds use a where clause, or write impl Trait in argument position as shorthand.\n\nYou can implement methods only for certain types by putting the bounds on the impl block.",
            """
            use std::fmt::Display;

            struct Pair<T> { a: T, b: T }

            impl<T: PartialOrd + Display> Pair<T> {
                fn largest(&self) -> &T {
                    if self.a > self.b { &self.a } else { &self.b }
                }
            }

            fn show<T: Display>(item: T) -> String { format!("<{}>", item) }

            fn main() {
                let p = Pair { a: 3, b: 8 };
                println!("{}", p.largest());
                println!("{}", show("hi"));
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "4", "pick returns the smaller of 4 and 9.", """
                    fn pick<T: PartialOrd>(a: T, b: T) -> T {
                        if a < b { a } else { b }
                    }
                    println!("{}", pick(4, 9));
                """.trimIndent()),
                mc("What does the bound T: Display + Clone mean?", "T must implement both Display and Clone", "T is either Display or Clone", "T is a Display of a Clone", "T must be a number", why = "The + requires all listed traits.")
            ),
            simple = "Generics are like a cookie cutter that works with any dough: the shape is written once and used for chocolate, vanilla, anything. A trait bound is a sign saying only dough that can be rolled flat is allowed. In code, <T: Display> means any type T, as long as it can be displayed.",
            quiz = listOf(
                mc("Does this compile?", "No, mismatched types: Wrapper of integer is not Wrapper of String", "Yes, T changes to String", "Yes, 5 is converted", "Only with a bound", why = "Wrapper<T> is a different type for each T.", code = """
                    struct Wrapper<T> { v: T }
                    let w = Wrapper { v: 5 };
                    let x: Wrapper<String> = w;
                """.trimIndent()),
                ty("What does this print?", "14", "x is cloned, then both copies of 7 are added.", """
                    fn twice<T: Clone>(x: T) -> (T, T) {
                        (x.clone(), x)
                    }
                    let (a, b) = twice(7);
                    println!("{}", a + b);
                """.trimIndent()),
                ty("What does this print?", "9", "3.0 * 3.0 is 9.0, which prints as 9.", """
                    trait Shape { fn area(&self) -> f64; }
                    struct Sq(f64);
                    impl Shape for Sq {
                        fn area(&self) -> f64 { self.0 * self.0 }
                    }
                    fn print_area(s: &impl Shape) { println!("{}", s.area()); }
                    print_area(&Sq(3.0));
                """.trimIndent()),
                mc("What is true of generic functions with trait bounds?", "The compiler generates specialised code per concrete type", "Types are checked at runtime", "Every value is boxed", "They only work with numbers", why = "This is monomorphization, so generics are zero-cost.")
            )
        ),
        Lesson(
            "Lifetimes in Depth", 15,
            "A lifetime is the span of code during which a reference is valid. Most of the time Rust infers them, but when a function returns a reference and has several reference inputs, you must say which input it borrows from.\n\nfn longest<'a>(a: &'a str, b: &'a str) -> &'a str means the result lives no longer than the shorter of the two inputs. The annotation does not change how long anything lives; it only describes the relationship.\n\nStructs that hold references need lifetime parameters too: struct Excerpt<'a> { part: &'a str }, so the struct cannot outlive the text it points into.\n\n'static means valid for the whole program, as with string literals.",
            """
            fn longest<'a>(a: &'a str, b: &'a str) -> &'a str {
                if a.len() >= b.len() { a } else { b }
            }

            struct Excerpt<'a> {
                part: &'a str,
            }

            fn main() {
                let novel = String::from("Call me Ishmael. Some years ago...");
                let first = novel.split('.').next().unwrap();
                let ex = Excerpt { part: first };
                println!("{}", ex.part);
                println!("{}", longest("abc", "de"));
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "hi", "The lengths are equal, so >= picks a.", """
                    fn longest<'a>(a: &'a str, b: &'a str) -> &'a str {
                        if a.len() >= b.len() { a } else { b }
                    }
                    println!("{}", longest("hi", "yo"));
                """.trimIndent()),
                mc("What does 'a in &'a str describe?", "How long the reference is valid, linking inputs to the output", "A type parameter", "A string prefix", "A heap size", why = "Lifetime parameters relate the validity of references.")
            ),
            simple = "A lifetime is like the expiry date on a library card: you cannot keep using a book after the library has thrown away its copy. Rust checks the dates so a reference never points at something already gone. Writing 'a just tells Rust which references share the same expiry date.",
            quiz = listOf(
                mc("Does this compile?", "No, x does not live long enough", "Yes, it prints 5", "Yes, it prints 0", "Only with 'static", why = "x is dropped at the closing brace while r still points to it.", code = """
                    let r;
                    {
                        let x = 5;
                        r = &x;
                    }
                    println!("{}", r);
                """.trimIndent()),
                mc("Does this compile?", "No, missing lifetime specifier", "Yes, it returns a", "Yes, it returns b", "Only for String", why = "Two reference inputs make elision ambiguous, so you must annotate.", code = """
                    fn pick(a: &str, b: &str) -> &str {
                        a
                    }
                """.trimIndent()),
                ty("What does this print?", "one", "The output is tied only to a (s1), which is still alive after the inner block.", """
                    fn first<'a>(a: &'a str, _b: &str) -> &'a str { a }
                    let s1 = String::from("one");
                    let out;
                    {
                        let s2 = String::from("two");
                        out = first(&s1, &s2);
                    }
                    println!("{}", out);
                """.trimIndent()),
                mc("What lifetime does a string literal have?", "'static", "'a", "'local", "It has no lifetime", why = "Literals are stored in the program binary and live for the whole run.")
            )
        ),
        Lesson(
            "Modules & Cargo", 15,
            "A module groups related items: mod shapes { ... }. Everything inside is private by default, and pub makes an item visible outside the module. Struct fields have their own pub.\n\nuse brings a path into scope, e.g. use shapes::Circle; and as renames it. super refers to the parent module and crate to the root.\n\nA crate is a compilation unit: a binary (with main) or a library. Cargo is the build tool and package manager.\n\nCargo.toml describes the project: the [package] section has name and version, and [dependencies] lists crates to download. cargo new, cargo build, cargo run and cargo test are the daily commands.",
            """
            mod shapes {
                pub struct Circle {
                    pub radius: f64,
                }

                impl Circle {
                    pub fn area(&self) -> f64 {
                        3.0 * self.radius * self.radius
                    }
                }

                fn secret() -> i32 { 42 }
                pub fn reveal() -> i32 { secret() }
            }

            use shapes::Circle;

            fn main() {
                let c = Circle { radius: 2.0 };
                println!("{} {}", c.area(), shapes::reveal());
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "5", "Calling a pub function through its module path.", """
                    mod math {
                        pub fn add(a: i32, b: i32) -> i32 { a + b }
                    }
                    println!("{}", math::add(2, 3));
                """.trimIndent()),
                mc("Items inside a module are ... by default.", "Private", "Public", "Global", "Static", why = "You must write pub to expose them.")
            ),
            simple = "A crate is like a whole house and modules are its rooms. By default every room's door is locked from outside, and writing pub unlocks a door so others can use what is inside. Cargo is the house manager: it reads Cargo.toml to fetch the tools you listed and builds the house.",
            quiz = listOf(
                mc("Does this compile?", "No, function vault is private", "Yes, it prints 1", "Yes, it prints 0", "Only with use", why = "Without pub, vault is hidden outside module bank.", code = """
                    mod bank {
                        fn vault() -> i32 { 1 }
                    }
                    fn main() {
                        println!("{}", bank::vault());
                    }
                """.trimIndent()),
                mc("In Cargo.toml, which section lists the crates your project depends on?", "[dependencies]", "[crates]", "[imports]", "[package]", why = "Each crate is listed under [dependencies] with its version."),
                ty("What does this print?", "8", "b::f() is 7, plus 1.", """
                    mod a {
                        pub mod b {
                            pub fn f() -> i32 { 7 }
                        }
                        pub fn g() -> i32 { b::f() + 1 }
                    }
                    println!("{}", a::g());
                """.trimIndent()),
                ty("What does this print?", "3", "inc is another name for next: 1 -> 2 -> 3.", """
                    mod counter {
                        pub fn next(n: i32) -> i32 { n + 1 }
                    }
                    use counter::next as inc;
                    println!("{}", inc(inc(1)));
                """.trimIndent())
            )
        ),
        Lesson(
            "Smart Pointers", 20,
            "A smart pointer is a struct that acts like a pointer and owns its data. Box<T> stores a value on the heap and is the simplest one; it is needed for recursive types like a linked list.\n\nRc<T> (reference counted) allows several owners of the same data in a single thread. Rc::clone only bumps the counter, and the data is freed when the count reaches zero. Rc gives read-only access.\n\nRefCell<T> moves the borrow rules from compile time to run time (interior mutability): borrow() and borrow_mut() check the rules as the program runs and panic if they are broken.\n\nRc<RefCell<T>> together gives shared, mutable data in one thread.",
            """
            use std::cell::RefCell;
            use std::rc::Rc;

            enum List { Cons(i32, Box<List>), Nil }

            fn sum(l: &List) -> i32 {
                match l {
                    List::Cons(v, rest) => v + sum(rest),
                    List::Nil => 0,
                }
            }

            fn main() {
                let list = List::Cons(1, Box::new(List::Cons(2, Box::new(List::Nil))));
                println!("{}", sum(&list));
                let shared = Rc::new(RefCell::new(10));
                let other = Rc::clone(&shared);
                *other.borrow_mut() += 5;
                println!("{} {}", shared.borrow(), Rc::strong_count(&shared));
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "6", "*b follows the Box to the value 5.", """
                    let b = Box::new(5);
                    println!("{}", *b + 1);
                """.trimIndent()),
                mc("Which type lets several owners share the same data in one thread?", "Rc<T>", "Box<T>", "&mut T", "String", why = "Rc counts its owners.")
            ),
            simple = "A Box is like putting a big item in a storage unit and keeping only the key: the item sits on the heap and you hold a small pointer. Rc is a shared storage unit with a visitor counter, cleaned out only when the last visitor leaves. RefCell lets you change things inside a shared unit while Rust checks the rules as the program runs.",
            quiz = listOf(
                ty("What does this print?", "2", "Three owners were made, drop(b) removes one, leaving a and c.", """
                    use std::rc::Rc;
                    let a = Rc::new(String::from("x"));
                    let b = Rc::clone(&a);
                    let c = Rc::clone(&a);
                    drop(b);
                    println!("{}", Rc::strong_count(&a));
                """.trimIndent()),
                mc("What happens when this runs?", "It compiles, then panics: already borrowed", "Compile error", "Both borrows succeed", "It prints 1", why = "RefCell checks at run time, and two borrow_mut guards cannot coexist.", code = """
                    use std::cell::RefCell;
                    let c = RefCell::new(1);
                    let a = c.borrow_mut();
                    let b = c.borrow_mut();
                """.trimIndent()),
                mc("Does this compile?", "No, you cannot assign through an Rc", "Yes, a becomes 6", "Yes, it prints 5", "Only with mut a", why = "Rc only gives shared access; use Rc<RefCell<T>> to mutate.", code = """
                    use std::rc::Rc;
                    let a = Rc::new(5);
                    *a += 1;
                """.trimIndent()),
                ty("What does this print?", "3", "Each borrow_mut guard is a temporary dropped at the end of its statement.", """
                    use std::cell::RefCell;
                    let v = RefCell::new(vec![1]);
                    v.borrow_mut().push(2);
                    v.borrow_mut().push(3);
                    println!("{}", v.borrow().len());
                """.trimIndent())
            )
        ),
        Lesson(
            "Concurrency", 20,
            "thread::spawn starts a new thread and returns a JoinHandle. Call .join() to wait for it and get its result. A spawned closure usually needs the move keyword so it owns the data it uses.\n\nA channel from std::sync::mpsc sends messages between threads: tx.send(value) on one end, rx.recv() on the other. tx can be cloned for many producers, and iterating rx ends when all senders are dropped.\n\nTo share data, use Arc<T> (atomic reference counting) to give each thread an owner, and Mutex<T> so only one thread changes the data at a time. lock() returns a guard that unlocks when dropped.\n\nRc and RefCell are not thread-safe, and the compiler enforces this through the Send and Sync traits.",
            """
            use std::sync::{mpsc, Arc, Mutex};
            use std::thread;

            fn main() {
                let counter = Arc::new(Mutex::new(0));
                let mut handles = vec![];
                for _ in 0..4 {
                    let c = Arc::clone(&counter);
                    handles.push(thread::spawn(move || {
                        *c.lock().unwrap() += 1;
                    }));
                }
                for h in handles { h.join().unwrap(); }
                println!("{}", *counter.lock().unwrap());

                let (tx, rx) = mpsc::channel();
                thread::spawn(move || tx.send(String::from("hi")).unwrap());
                println!("{}", rx.recv().unwrap());
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "5", "join returns the value the closure produced.", """
                    use std::thread;
                    let h = thread::spawn(|| 2 + 3);
                    println!("{}", h.join().unwrap());
                """.trimIndent()),
                mc("Which type shares a mutable counter across threads?", "Arc<Mutex<T>>", "Rc<RefCell<T>>", "Box<T>", "&mut T", why = "Arc shares ownership safely and Mutex guards mutation.")
            ),
            simple = "Threads are several cooks working in one kitchen. A Mutex is the single key to the spice cabinet, so only the cook holding it can open it. Arc is a shared key chain with a counter, and a channel is a delivery window where one cook passes finished plates to another.",
            quiz = listOf(
                mc("Does this compile?", "No, the closure may outlive v; it needs move", "Yes, it prints the vector", "Yes, but it prints nothing", "Only with Arc", why = "A spawned thread can outlive the current function, so it must own v.", code = """
                    let v = vec![1, 2, 3];
                    let h = thread::spawn(|| println!("{:?}", v));
                    h.join().unwrap();
                """.trimIndent()),
                ty("What does this print?", "60", "rx.iter() finishes once the only sender is dropped: 10 + 20 + 30.", """
                    use std::sync::mpsc;
                    let (tx, rx) = mpsc::channel();
                    for i in 1..=3 {
                        tx.send(i * 10).unwrap();
                    }
                    drop(tx);
                    let total: i32 = rx.iter().sum();
                    println!("{}", total);
                """.trimIndent()),
                ty("What does this print?", "15", "The guard in the inner block adds 10 to 5 and unlocks at the closing brace.", """
                    use std::sync::Mutex;
                    let m = Mutex::new(5);
                    {
                        let mut g = m.lock().unwrap();
                        *g += 10;
                    }
                    println!("{}", *m.lock().unwrap());
                """.trimIndent()),
                mc("Why can't an Rc<T> be sent to another thread?", "Its counter is not atomic, so it is not Send", "Rc is too large", "Threads cannot hold pointers", "It must be wrapped in Mutex first", why = "Arc uses atomic counting and is the thread-safe version.")
            )
        ),
        Lesson(
            "Testing & Derive", 15,
            "Rust has testing built in. Mark a function with #[test] and run cargo test. A test passes if it does not panic and fails if it does.\n\nassert!(cond), assert_eq!(left, right) and assert_ne! panic with a helpful message when the check fails. Tests often live in a mod tests marked #[cfg(test)], with use super::*; to reach the code above it.\n\nAttributes like #[derive(Debug, Clone, PartialEq)] ask the compiler to generate trait implementations for you. Debug enables printing with {:?}, Clone enables .clone(), and PartialEq enables == between two values.\n\nDerive works only when every field also implements the trait.",
            """
            #[derive(Debug, Clone, PartialEq)]
            struct Point { x: i32, y: i32 }

            fn add(a: i32, b: i32) -> i32 { a + b }

            fn main() {
                let p = Point { x: 1, y: 2 };
                let q = p.clone();
                println!("{:?} {}", p, p == q);
                println!("{}", add(2, 2));
            }

            #[cfg(test)]
            mod tests {
                use super::*;

                #[test]
                fn adds_numbers() {
                    assert_eq!(add(2, 2), 4);
                }
            }
            """.trimIndent(),
            listOf(
                ty("Which attribute above a function marks it as a test?", "#[test]", "cargo test runs every function marked #[test]."),
                mc("What does #[derive(Debug)] let you do?", "Print the value with {:?}", "Compare values with ==", "Copy the value with clone", "Run the value as a test", why = "Debug generates the formatting used by {:?}.")
            ),
            simple = "Tests are like a quality inspector checking each product before it leaves the factory: #[test] marks a checking function and assert_eq! says these two things must match. derive is like ordering a standard accessory kit, so writing #[derive(Debug, Clone)] makes Rust build the printing and copying code for you.",
            quiz = listOf(
                mc("What happens when this test runs?", "The test fails, reporting left 2 and right 3", "The test passes", "It does not compile", "It is skipped", why = "assert_eq! panics when the values differ and shows both sides.", code = """
                    #[test]
                    fn t() {
                        assert_eq!(1 + 1, 3);
                    }
                """.trimIndent()),
                mc("Does this compile?", "No, P does not implement Debug", "Yes, it prints P { x: 1 }", "Yes, it prints 1", "Only with clone", why = "{:?} needs Debug, for example via #[derive(Debug)].", code = """
                    struct P { x: i32 }
                    let p = P { x: 1 };
                    println!("{:?}", p);
                """.trimIndent()),
                ty("What does this print?", "5", "clone makes an independent Vec: a has 2 items and b has 3.", """
                    #[derive(Clone, Debug)]
                    struct Bag { items: Vec<i32> }
                    let a = Bag { items: vec![1, 2] };
                    let mut b = a.clone();
                    b.items.push(3);
                    println!("{}", a.items.len() + b.items.len());
                """.trimIndent()),
                ty("What does this print?", "true", "Derived PartialEq compares every field.", """
                    #[derive(PartialEq)]
                    struct P { x: i32 }
                    println!("{}", P { x: 1 } == P { x: 1 });
                """.trimIndent())
            )
        )
    ),
    extra = listOf(
        mc("Which tool builds and runs Rust projects?", "cargo", "npm", "pip", "maven", why = "cargo is Rust's build tool and package manager."),
        mc("What is Option<T> used for?", "A value that may be absent", "Command-line options", "A loop counter", "A thread handle", why = "It is Some(value) or None."),
        ty("What does this print?", "6", "The second let shadows the first.", """
            let x = 5;
            let x = x + 1;
            println!("{}", x);
        """.trimIndent()),
        mc("Which keyword makes a variable mutable?", "mut", "var", "change", "dyn", why = "let mut x = 1;"),
        mc("Which type is an owned, growable string?", "String", "&str", "char", "str[]", why = "&str is only a borrowed view."),
        mc("Which method returns an Option instead of panicking on a bad index?", "get", "index", "at", "peek", why = "v.get(i) gives Some or None."),
        mc("Which smart pointer allows multiple owners in one thread?", "Rc", "Box", "Mutex", "Cell", why = "Rc counts references."),
        ty("Which macro checks that two values are equal inside a test?", "assert_eq!", "assert_eq! panics if left and right differ."),
        mc("What does thread::spawn return?", "A JoinHandle", "A Mutex", "A channel", "A closure", why = "Call join on it to wait for the thread."),
        mc("What does the move keyword do on a closure?", "Moves captured variables into the closure", "Moves the closure to the heap", "Makes it run on another thread", "Makes variables mutable", why = "The closure takes ownership of what it uses.")
    )
)
