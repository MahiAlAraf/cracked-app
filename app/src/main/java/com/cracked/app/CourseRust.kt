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
        mc("Which keyword makes a variable mutable?", "mut", "var", "change", "dyn", why = "let mut x = 1;")
    )
)
