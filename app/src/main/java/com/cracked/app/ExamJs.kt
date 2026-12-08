package com.cracked.app

internal fun javascriptExam(): List<Question> = listOf(
    ty("What does this print?", "number", "NaN stands for Not-a-Number, but its type is number.", "console.log(typeof NaN);"),
    ty("What does this print?", "false", "Floating point rounding makes the sum slightly bigger than 0.3.", "console.log(0.1 + 0.2 === 0.3);"),
    ty("What does this print?", "1,2,3", "Adding to a string converts the array with join(\",\").", """console.log([1, 2, 3] + "");"""),
    ty("What does this print?", "undefined", "var a inside the function is hoisted, but still has no value at the log.", """
        var a = 1;
        (function () {
          console.log(a);
          var a = 2;
        })();
    """.trimIndent()),
    ty("What does this print? (two values)", "3 52", "- converts to numbers, + joins strings.", """console.log("5" - 2, "5" + 2);"""),
    ty("What does this print? (three numbers, no commas)", "333", "var is shared by all callbacks, and the loop has finished when they run.", """
        for (var i = 0; i < 3; i++) {
          setTimeout(() => console.log(i), 0);
        }
    """.trimIndent()),
    ty("What does this print? (three numbers, no commas)", "012", "let creates a fresh i for every loop turn.", """
        for (let i = 0; i < 3; i++) {
          setTimeout(() => console.log(i), 0);
        }
    """.trimIndent()),
    ty("What does this print?", "16", "The reduce starts at 10 and adds 1, 2, 3.", "console.log([1, 2, 3].reduce((a, b) => a + b, 10));"),
    mc("Which of these values is falsy?", "NaN", "\"0\"", "[]", "{}", why = "An empty array and an empty object are truthy, and so is the string \"0\"."),
    ty("What does this print? (two words)", "true false", "== treats null and undefined as equal, === also compares the type.", "console.log(null == undefined, null === undefined);"),
    ty("What does this print?", "5", "Objects are passed by reference. p and o are the same object.", """
        const o = { a: 1 };
        const p = o;
        p.a = 5;
        console.log(o.a);
    """.trimIndent()),
    mc("What is this inside a plain function call in non-strict mode?", "The global object", "undefined", "The function itself", "null",
        why = "In strict mode it would be undefined."),
    ty("What does this print?", "1,10,9", "sort() compares as text by default, so \"10\" comes before \"9\".", """console.log([10, 9, 1].sort().join(","));"""),
    mc("What does Promise.all do if one of the promises rejects?", "It rejects right away with that error", "It waits for all, then resolves", "It ignores the rejection", "It retries the promise",
        why = "Use Promise.allSettled to wait for every result.")
)
