package com.cracked.app

internal fun rustExam(): List<Question> = listOf(
    mc("What happens here?", "It does not compile: s1 was moved", "It prints a", "It prints an empty line", "It panics at runtime",
        why = "String is moved on assignment. Using s1 afterwards is a compile error.", code = """
            let s1 = String::from("a");
            let s2 = s1;
            println!("{}", s1);
        """.trimIndent()),
    ty("What does this print?", "12", "Each item is doubled: 2 + 4 + 6.", """
        let v = vec![1, 2, 3];
        let total: i32 = v.iter().map(|x| x * 2).sum();
        println!("{}", total);
    """.trimIndent()),
    mc("Why does this fail to compile?", "x does not live long enough", "r is immutable", "5 is not an integer", "println! cannot print references",
        why = "r would point to x after x has been dropped at the end of the inner block.", code = """
            let r;
            {
                let x = 5;
                r = &x;
            }
            println!("{}", r);
        """.trimIndent()),
    ty("What does this print?", "0", "wrapping_add wraps around: 255 + 1 becomes 0 for a u8.", """
        let x: u8 = 255;
        let y = x.wrapping_add(1);
        println!("{}", y);
    """.trimIndent()),
    mc("How many mutable references to one value can be alive at the same time?", "One", "Two", "Any number", "None",
        why = "This rule prevents data races at compile time."),
    ty("What does this print?", "two", "t.1 is the second tuple element.", """
        let t = (1, "two", 3.0);
        println!("{}", t.1);
    """.trimIndent()),
    mc("What does unwrap() do on a None value?", "Panics", "Returns 0", "Returns an empty string", "Returns Err",
        why = "Use unwrap_or or match to handle None safely."),
    ty("What does this print?", "4", "len counts bytes: ab + cd.", """
        let mut s = String::from("ab");
        s.push_str("cd");
        println!("{}", s.len());
    """.trimIndent()),
    mc("Which trait must a type implement to be printed with {}?", "Display", "Debug", "Clone", "Copy", why = "{:?} uses Debug, {} uses Display."),
    ty("What does this print?", "2", "The slice 1..3 holds the elements at index 1 and 2.", """
        let a = [1, 2, 3, 4, 5];
        let s = &a[1..3];
        println!("{}", s.len());
    """.trimIndent()),
    mc("What does match require of its arms?", "They must cover every possible value", "At least one arm must be a default", "All arms must return nothing", "Arms must be sorted",
        why = "The compiler checks exhaustiveness."),
    ty("What does this print?", "10", "The inner x only shadows inside its braces. After that the outer x is 10 again.", """
        let x = 5;
        let x = x * 2;
        {
            let x = x + 1;
        }
        println!("{}", x);
    """.trimIndent()),
    mc("Which smart pointer allows several owners of one value in single-threaded code?", "Rc<T>", "Box<T>", "RefCell<T>", "Cow<T>", why = "Rc counts its owners. Use Arc across threads."),
    mc("What does a lifetime annotation like 'a on a function tell the compiler?", "How the lifetimes of the references relate to each other", "How long the function runs", "Which thread owns the data", "That the value lives forever",
        why = "It describes relationships, it does not change how long values live.")
)
