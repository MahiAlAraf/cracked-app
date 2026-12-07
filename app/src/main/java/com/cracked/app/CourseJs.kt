package com.cracked.app

internal fun javascriptCourse() = Course(
    id = "javascript",
    name = "JavaScript",
    tagline = "The language of the web",
    lessons = listOf(
        Lesson(
            "Variables & Console", 5,
            "Use const for values that never get reassigned and let for ones that do. Avoid var.\n\nconsole.log prints to the console. Adding a string and a number joins them as text.",
            """
            const name = "Sam";
            let score = 10;
            score = score + 5;
            console.log(name, score);
            """.trimIndent(),
            listOf(
                mc("Which keyword declares a constant binding?", "const", "var", "final", "static", why = "const cannot be reassigned."),
                ty("What does this print?", "52", "'5' + 2 joins text, giving '52'.", """
                    let a = "5";
                    let b = 2;
                    console.log(a + b);
                """.trimIndent())
            )
        ),
        Lesson(
            "Control Flow & Loops", 5,
            "if / else, for and while work like in most languages. Prefer === over == because it checks the type too.",
            """
            for (let i = 0; i < 3; i++) {
              console.log(i % 2 === 0 ? "even" : "odd");
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "3", "n goes 0, 1, 2, 3 and then the loop stops.", """
                    let n = 0;
                    while (n < 3) { n++; }
                    console.log(n);
                """.trimIndent()),
                mc("Which operator checks value AND type?", "===", "==", "=", "!=", why = "=== is strict equality.")
            )
        ),
        Lesson(
            "Arrays & Objects", 10,
            "Arrays: push adds to the end, map builds a new array, filter keeps matches. Objects hold key-value pairs: user.name or user['name'].",
            """
            const nums = [1, 2, 3];
            nums.push(4);
            console.log(nums.map(n => n * 2));
            const user = { name: "Sam", age: 20 };
            console.log(user.name, user["age"]);
            """.trimIndent(),
            listOf(
                ty("What does this print?", "4", "push added a fourth item.", """
                    const a = [1, 2, 3];
                    a.push(4);
                    console.log(a.length);
                """.trimIndent()),
                mc("What does arr.map(fn) return?", "A new array", "The original array, changed", "A single value", "undefined",
                    why = "map never changes the original; it returns a new array.")
            )
        ),
        Lesson(
            "Functions & Arrows", 10,
            "Functions can be declared with function or written as arrow functions: (a, b) => a * b. Arrow functions are short and do not have their own this.",
            """
            function add(a, b) { return a + b; }
            const mul = (a, b) => a * b;
            console.log(add(2, 3), mul(2, 3));
            """.trimIndent(),
            listOf(
                ty("What does this print?", "12", "3 * 4.", """
                    const f = (a, b) => a * b;
                    console.log(f(3, 4));
                """.trimIndent()),
                mc("What do arrow functions NOT have of their own?", "this", "parameters", "a body", "a return value",
                    why = "They use the this of the surrounding code.")
            )
        ),
        Lesson(
            "Closures & Scope", 15,
            "A closure is a function that remembers the variables from the place where it was created, even after that place has finished running.",
            """
            function makeCounter() {
              let count = 0;
              return function () {
                count++;
                return count;
              };
            }
            const c = makeCounter();
            c();
            console.log(c());
            """.trimIndent(),
            listOf(
                ty("What does this print?", "2", "The counter remembers c between calls.", """
                    function counter() {
                      let c = 0;
                      return () => ++c;
                    }
                    const next = counter();
                    next();
                    console.log(next());
                """.trimIndent()),
                mc("A closure is...", "A function that remembers variables from where it was created", "A function with no name", "A loop that never ends", "A way to close a window",
                    why = "The inner function keeps access to the outer variables.")
            )
        ),
        Lesson(
            "Promises & async/await", 15,
            "A Promise stands for a value that arrives later. async functions return promises and await pauses inside them until the promise settles, without blocking the page.",
            """
            const wait = ms => new Promise(r => setTimeout(r, ms));
            async function main() {
              console.log("start");
              await wait(500);
              console.log("done");
            }
            main();
            """.trimIndent(),
            listOf(
                mc("What does await do inside an async function?", "Pauses it until the promise settles", "Blocks the whole browser", "Creates a new thread", "Cancels the promise",
                    why = "Only the async function pauses; the rest of the page keeps running."),
                ty("Type the three printed letters in order, with no spaces.", "ACB", "setTimeout callbacks run after the current code finishes, even with 0 ms.", """
                    console.log("A");
                    setTimeout(() => console.log("B"), 0);
                    console.log("C");
                """.trimIndent())
            )
        )
    ),
    extra = listOf(
        mc("What does typeof null return?", "object", "null", "undefined", "number", why = "A famous quirk of the language."),
        ty("What does this print?", "number", "typeof returns a string.", "console.log(typeof 5);"),
        mc("Which array method adds an item to the end?", "push", "pop", "shift", "unshift", why = "pop removes from the end; push adds."),
        ty("What does this print?", "abab", "repeat copies the string.", """console.log("ab".repeat(2));""")
    )
)
