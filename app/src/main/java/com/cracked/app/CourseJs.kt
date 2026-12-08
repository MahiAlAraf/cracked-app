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
            ),
            simple = "Think of const as a label glued permanently onto a jar, and let as a sticky label you can peel off and move to another jar. In code, a const name can never point to a new value, a let name can, and console.log is how you peek inside the jar.",
            quiz = listOf(
                mc("What does this print?", "5 6", "6 6", "5 5", "6 5", why = "Numbers are copied by value, so changing y leaves x alone.", code = """
                    let x = 5;
                    let y = x;
                    y = y + 1;
                    console.log(x, y);
                """.trimIndent()),
                ty("What does this print?", "345", "Left to right: '3' + 4 gives '34', then '34' + 5 gives '345'.", """console.log("3" + 4 + 5);"""),
                ty("What does this print?", "12", "The * operator converts both strings to numbers.", """console.log("3" * "4");"""),
                mc("What happens here?", "It prints 2, because push changes the array and not the const binding", "TypeError: const cannot be changed", "It prints 1", "It prints undefined",
                    why = "const only stops reassigning the name. The array contents can still change.", code = """
                    const arr = [1];
                    arr.push(2);
                    console.log(arr.length);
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
            ),
            simple = "A loop is like a washing machine cycle: it repeats the same steps until the timer says stop. In code, for and while repeat a block of code while a condition stays true, and if / else picks which path to take.",
            quiz = listOf(
                ty("What does this print?", "7", "When i is 3, continue skips the addition. 1 + 2 + 4 = 7.", """
                    let s = 0;
                    for (let i = 1; i <= 4; i++) {
                      if (i === 3) continue;
                      s += i;
                    }
                    console.log(s);
                """.trimIndent()),
                mc("What does this print?", "true false", "true true", "false false", "false true",
                    why = "== converts types so 0 equals an empty string, but === also compares types.", code = """console.log(0 == "", 0 === "");"""),
                mc("Which list contains only falsy values?", "0, empty string, null, NaN", "'0', [], {}", "'false', -1, 1", "[], {}, 'a'",
                    why = "The string '0', empty arrays and empty objects are all truthy."),
                ty("What does this print?", "6", "A do-while always runs once: i goes 2, 4, 6 and then 6 < 5 is false.", """
                    let i = 0;
                    do { i += 2; } while (i < 5);
                    console.log(i);
                """.trimIndent())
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
            ),
            simple = "An array is a row of numbered lockers, and an object is a set of labelled drawers. In code, you open an array locker by its number (a[0]) and an object drawer by its label (user.name).",
            quiz = listOf(
                ty("What does this print?", "2", "slice(1, 3) copies the items at positions 1 and 2, so [2, 3].", """
                    const a = [1, 2, 3, 4];
                    console.log(a.slice(1, 3).length);
                """.trimIndent()),
                ty("What does this print?", "4", "b is not a copy. It is the same array, so a sees the push too.", """
                    const a = [1, 2, 3];
                    const b = a;
                    b.push(4);
                    console.log(a.length);
                """.trimIndent()),
                mc("What does this print?", "undefined", "An error", "null", "0",
                    why = "Reading a property that does not exist gives undefined.", code = """
                    const user = { name: "Ann" };
                    console.log(user.age);
                """.trimIndent()),
                ty("What does this print?", "1", "pop removes 2, giving [3, 1]. shift removes 3, giving [1].", """
                    const a = [3, 1, 2];
                    a.pop();
                    a.shift();
                    console.log(a[0]);
                """.trimIndent())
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
            ),
            simple = "A function is a recipe card: you write the steps once and cook it again whenever you hand over new ingredients. In code, a function takes parameters, does its work, and gives a value back with return. An arrow function is just a shorter way to write the card.",
            quiz = listOf(
                ty("What does this print?", "11", "b falls back to its default value 10 when no second argument is given.", """
                    function f(a, b = 10) { return a + b; }
                    console.log(f(1));
                """.trimIndent()),
                ty("What does this print?", "undefined", "A function with no returned value gives back undefined.", """
                    function f() { return; }
                    console.log(f());
                """.trimIndent()),
                mc("What happens when this runs?", "An error, because add is used before it is defined", "It prints 5", "It prints undefined", "It prints NaN",
                    why = "const variables cannot be used before their line runs, unlike function declarations.", code = """
                    console.log(add(2, 3));
                    const add = (a, b) => a + b;
                """.trimIndent()),
                ty("What does this print?", "7", "twice(f) returns a function that applies f two times: 1 + 3 + 3 = 7.", """
                    const twice = f => x => f(f(x));
                    console.log(twice(n => n + 3)(1));
                """.trimIndent())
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
            ),
            simple = "A closure is a backpack a function carries: when it leaves the house where it was made, it still has the variables from that house inside the pack. In code, an inner function keeps using the outer function's variables even after the outer function has finished.",
            quiz = listOf(
                mc("What does this print?", "0 2", "3 3", "0 3", "2 2",
                    why = "let makes a fresh i for every loop turn, and each arrow function remembers its own copy.", code = """
                    const fns = [];
                    for (let i = 0; i < 3; i++) {
                      fns.push(() => i);
                    }
                    console.log(fns[0](), fns[2]());
                """.trimIndent()),
                ty("What does this print?", "3", "var shares one i for the whole loop, and it ends at 3.", """
                    const fns = [];
                    for (var i = 0; i < 3; i++) {
                      fns.push(() => i);
                    }
                    console.log(fns[0]());
                """.trimIndent()),
                mc("What does this print?", "12 10", "12 12", "10 10", "2 0",
                    why = "Each call to make creates its own private n, so a and b do not share it.", code = """
                    function make() {
                      let n = 10;
                      return { inc: () => ++n, get: () => n };
                    }
                    const a = make();
                    a.inc();
                    a.inc();
                    const b = make();
                    console.log(a.get(), b.get());
                """.trimIndent()),
                ty("What does this print?", "undefined", "A let inside a block is gone outside it, and typeof on an unknown name gives 'undefined'.", """
                    {
                      let x = 1;
                    }
                    console.log(typeof x);
                """.trimIndent())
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
            ),
            simple = "A promise is like the buzzer you get at a busy restaurant: the food is not ready yet, but you hold a token that will tell you when it is. In code, a Promise is a value that arrives later, and await lets your function wait for the buzzer without freezing the rest of the page.",
            quiz = listOf(
                ty("Type the three numbers in order, with no spaces.", "132", "The then callback runs after the current code finishes.", """
                    console.log(1);
                    Promise.resolve().then(() => console.log(2));
                    console.log(3);
                """.trimIndent()),
                ty("Type the four letters in order, with no spaces.", "ADCB", "Promise callbacks (microtasks) run before setTimeout callbacks, even with 0 ms.", """
                    console.log("A");
                    setTimeout(() => console.log("B"), 0);
                    Promise.resolve().then(() => console.log("C"));
                    console.log("D");
                """.trimIndent()),
                mc("Promise.all([p1, p2]) and p2 rejects. What happens to the combined promise?", "It rejects", "It waits for p1 only", "It resolves with undefined", "It retries p2",
                    why = "Promise.all fails as soon as any of its promises fails."),
                ty("What does this print?", "caught", "await turns a rejected promise into a thrown error that catch handles.", """
                    async function g() {
                      try {
                        await Promise.reject(new Error("x"));
                      } catch (e) {
                        console.log("caught");
                      }
                    }
                    g();
                """.trimIndent())
            )
        )
        ,
        Lesson(
            "Strings & Template Literals", 15,
            "A string is a row of characters counted from 0. Strings are immutable: methods like trim, slice, toUpperCase and replace never change the original, they return a new string.\n\nUseful methods: includes (is it inside?), indexOf (where?), split (cut into an array), join (array back to string), padStart (fill the front), repeat.\n\nTemplate literals use backticks instead of quotes. They can span several lines and can hold placeholders (a dollar sign followed by curly braces around an expression) that insert values into the text.\n\nNumbers: Number('42') and parseInt('42px') convert text. toFixed(2) rounds to 2 decimals and returns a string. Decimal math is not exact, so 0.1 + 0.2 is not 0.3. Invalid math gives NaN.",
            """
            const s = "  Hello, World  ";
            const t = s.trim();
            console.log(t.length);
            console.log(t.toUpperCase());
            console.log(t.slice(0, 5));
            console.log(t.split(", "));
            console.log(t.includes("World"));
            console.log("7".padStart(3, "0"));
            const price = 4.5678;
            console.log(price.toFixed(2));
            console.log(parseInt("42px"));
            console.log(0.1 + 0.2 === 0.3);
            """.trimIndent(),
            listOf(
                ty("What does this print?", "Script", "slice(4) starts at position 4 and goes to the end.", """console.log("JavaScript".slice(4));"""),
                mc("What do backticks create in JavaScript?", "A template literal that can span lines and hold placeholders", "A regular expression", "A comment", "A constant number",
                    why = "Backtick strings are template literals.")
            ),
            simple = "A string is like a necklace of beads: you can look at any bead by its position, but to change the necklace you have to make a new one. In code, string methods such as slice and toUpperCase hand you a new string and leave the original untouched.",
            quiz = listOf(
                ty("What does this print?", "3", "split cuts at every dash, giving 3 pieces.", """console.log("a-b-c".split("-").length);"""),
                ty("What does this print?", "c", "at(-1) counts from the end.", """console.log("abc".at(-1));"""),
                mc("What does this print?", "0.30000000000000004", "0.3", "0", "NaN",
                    why = "Decimal fractions cannot be stored exactly in binary floating point.", code = "console.log(0.1 + 0.2);"),
                mc("What does this print?", "3 52", "3 7", "52 3", "7 7",
                    why = "Minus converts to numbers, but plus with a string joins text.", code = """console.log("5" - 2, "5" + 2);""")
            )
        )
        ,
        Lesson(
            "Array Methods", 20,
            "Modern JavaScript loops with array methods instead of manual for loops. map transforms every item into a new array of the same length. filter keeps only the items that pass a test. reduce folds the whole array into one value.\n\nfind returns the first match (or undefined), some asks whether any item passes, every asks whether all items pass. forEach just runs code for each item and returns nothing.\n\nsort changes the array in place and by default compares items as TEXT, so 10 comes before 2. Pass a compare function such as (a, b) => a - b for numbers. Use slice() first if you need to keep the original order.\n\nThese methods can be chained: nums.filter(...).map(...).reduce(...).",
            """
            const nums = [5, 1, 10, 3];
            console.log(nums.map(n => n * 2));
            console.log(nums.filter(n => n > 2));
            console.log(nums.reduce((sum, n) => sum + n, 0));
            console.log(nums.find(n => n > 4));
            console.log(nums.some(n => n > 9), nums.every(n => n > 1));
            console.log(nums.slice().sort());
            console.log(nums.slice().sort((a, b) => a - b));
            """.trimIndent(),
            listOf(
                ty("What does this print?", "2", "Only 2 and 4 are even.", """console.log([1, 2, 3, 4].filter(n => n % 2 === 0).length);"""),
                mc("What does reduce do?", "Combines all items into a single value", "Removes duplicates", "Reverses the array", "Deletes the last item",
                    why = "reduce carries an accumulator through the array and returns its final value.")
            ),
            simple = "Picture an assembly line: map is a machine that changes every item that passes by, filter is a bouncer who only lets some items through, and reduce is a blender that mixes everything into one smoothie. In code, these methods let you describe what you want instead of writing the loop yourself.",
            quiz = listOf(
                ty("What does this print?", "29", "4 + 9 + 16 = 29.", """console.log([2, 3, 4].reduce((acc, n) => acc + n * n, 0));"""),
                ty("What does this print?", "1", "Default sort compares text: '1', '10', '9'. So the first is 1.", """console.log([10, 9, 1].sort()[0]);"""),
                mc("What does this print?", "[ 4, 6 ]", "[ 2, 4, 6 ]", "[ 1, 2, 3 ]", "[ 6 ]",
                    why = "map doubles to [2, 4, 6], then filter keeps those above 2.", code = "console.log([1, 2, 3].map(n => n * 2).filter(n => n > 2));"),
                mc("What does this print?", "[ 1, NaN, NaN ]", "[ 1, 2, 3 ]", "[ 1, 2, 3 ] as strings", "An error",
                    why = "map passes (item, index) so parseInt gets index as the radix: parseInt('2', 1) is NaN.", code = """console.log(["1", "2", "3"].map(parseInt));""")
            )
        )
        ,
        Lesson(
            "Destructuring, Spread & Rest", 15,
            "Destructuring unpacks values into variables in one line. For objects, match by name: const { name, age } = user. For arrays, match by position: const [first, second] = list. You can set defaults with = and skip items with an empty slot.\n\nSpread (three dots) expands an array or object in place. It is the easy way to copy or merge: [...a, ...b] and { ...obj, age: 21 }. The copy is shallow: nested objects are still shared.\n\nRest uses the same three dots on the receiving side to gather leftovers: function sum(...nums) collects all arguments into an array, and const { a, ...others } = obj collects the remaining properties.",
            """
            const user = { name: "Sam", age: 20, city: "Dhaka" };
            const { name, age } = user;
            console.log(name, age);
            const [first, , third] = [10, 20, 30];
            console.log(first, third);
            const copy = { ...user, age: 21 };
            console.log(copy.age, user.age);
            const all = [...[1, 2], ...[3]];
            console.log(all);
            function sum(...nums) { return nums.reduce((a, b) => a + b, 0); }
            console.log(sum(1, 2, 3));
            const { city = "Unknown", zip = "none" } = user;
            console.log(city, zip);
            """.trimIndent(),
            listOf(
                ty("What does this print?", "2", "The swap uses destructuring: a becomes the old b.", """
                    let a = 1, b = 2;
                    [a, b] = [b, a];
                    console.log(a);
                """.trimIndent()),
                mc("In function f(...args), what is args?", "An array of all the arguments", "Only the first argument", "An object", "A string",
                    why = "Rest parameters gather the arguments into a real array.")
            ),
            simple = "Destructuring is like unpacking a lunchbox: instead of reaching in each time, you take out the sandwich and the apple and give each one its own name. In code, you pull values out of an object or array into variables, and spread and rest use three dots to pour things out or scoop leftovers in.",
            quiz = listOf(
                ty("What does this print?", "3", "rest holds everything except a, so rest.c is 3.", """
                    const { a, ...rest } = { a: 1, b: 2, c: 3 };
                    console.log(rest.c);
                """.trimIndent()),
                mc("What does this print?", "{ x: 9, y: 2, z: 3 }", "{ x: 1, y: 2, z: 3 }", "{ x: 9, z: 3 }", "{ y: 2 }",
                    why = "Later properties overwrite earlier ones when spreading.", code = """
                    const o1 = { x: 1, y: 2 };
                    const o2 = { ...o1, x: 9, z: 3 };
                    console.log(o2);
                """.trimIndent()),
                ty("What does this print?", "3", "a takes 1 and r collects [2, 3, 4], which has length 3.", """
                    function f(a, ...r) { return r.length; }
                    console.log(f(1, 2, 3, 4));
                """.trimIndent()),
                mc("What does this print?", "2 3", "3 3", "2 2", "3 2",
                    why = "[...a] makes a new array, so pushing to b does not change a.", code = """
                    const a = [1, 2];
                    const b = [...a];
                    b.push(3);
                    console.log(a.length, b.length);
                """.trimIndent())
            )
        )
        ,
        Lesson(
            "Objects Deep-Dive: this & Prototypes", 20,
            "Inside a method, this is the object before the dot when the method is called: dog.speak() makes this equal dog. The same function attached to another object gets that object as this. Arrow functions do not have their own this.\n\nObject.keys, Object.values and Object.entries turn an object into arrays you can loop over. Shorthand lets you write { name } instead of { name: name }.\n\nEvery object has a prototype, a fallback object. When a property is missing, JavaScript looks it up the prototype chain. Object.create(parent) makes an object whose prototype is parent. This is how inheritance works under the hood.\n\nOptional chaining a?.b stops safely at undefined or null. The ?? operator gives a default only for null or undefined (unlike ||, it keeps 0 and empty strings).",
            """
            const dog = {
              name: "Rex",
              speak() { return this.name + " says woof"; }
            };
            console.log(dog.speak());
            console.log(Object.keys(dog));
            console.log(Object.entries({ a: 1, b: 2 }));
            const puppy = Object.create(dog);
            puppy.name = "Bit";
            console.log(puppy.speak());
            console.log(Object.getPrototypeOf(puppy) === dog);
            const cfg = { port: 0 };
            console.log(cfg.host?.length, cfg.port ?? 8080);
            """.trimIndent(),
            listOf(
                ty("What does this print?", "abc", "keys returns the property names in order.", """
                    const o = { a: 1, b: 2, c: 3 };
                    console.log(Object.keys(o).join(""));
                """.trimIndent()),
                mc("In dog.speak(), what is this?", "The object before the dot (dog)", "Always the global window", "The function itself", "undefined",
                    why = "For a normal method call, this is the object the method was called on.")
            ),
            simple = "An object's prototype is like asking your parents when you do not know something: if you do not have the answer, you check with them, then with their parents. In code, when a property is missing, JavaScript looks it up through the prototype chain, and this tells a method which object it is working on.",
            quiz = listOf(
                ty("What does this print?", "2", "this is whichever object the method is called on, here b.", """
                    const a = { n: 1, get() { return this.n; } };
                    const b = { n: 2, get: a.get };
                    console.log(b.get());
                """.trimIndent()),
                mc("What does this print?", "x 0", "x x", "0 0", "0 x",
                    why = "|| replaces any falsy value, but ?? only replaces null and undefined.", code = """console.log(0 || "x", 0 ?? "x");"""),
                mc("What does this print?", "false true", "true true", "true false", "false false",
                    why = "hi lives on the prototype, so it is not an own property but the in operator finds it.", code = """
                    const base = { hi() { return "hi"; } };
                    const child = Object.create(base);
                    console.log(child.hasOwnProperty("hi"), "hi" in child);
                """.trimIndent()),
                ty("What does this print?", "x1y2", "Each [key, value] pair becomes key + value, then join glues them.", """console.log(Object.entries({ x: 1, y: 2 }).map(([k, v]) => k + v).join(""));""")
            )
        )
        ,
        Lesson(
            "Classes & Inheritance", 20,
            "A class is a template for making objects. The constructor runs when you write new ClassName(...) and sets up the fields on this. Methods written in the class body are shared by every instance (they live on the prototype).\n\nextends creates a subclass that inherits everything from a parent class. In a subclass constructor you must call super(...) before using this. Inside a method, super.method() calls the parent's version.\n\nstatic members belong to the class itself, not to instances. Fields starting with # are private and can only be used inside the class. get and set define properties that run code.\n\nUnder the hood, a class is a function and inheritance still uses prototypes.",
            """
            class Animal {
              constructor(name) { this.name = name; }
              speak() { return this.name + " makes a sound"; }
            }
            class Dog extends Animal {
              speak() { return super.speak() + ": woof"; }
              static kind() { return "canine"; }
            }
            const d = new Dog("Rex");
            console.log(d.speak());
            console.log(Dog.kind(), d instanceof Animal);
            class Counter {
              #count = 0;
              inc() { this.#count++; }
              get value() { return this.#count; }
            }
            const c = new Counter();
            c.inc(); c.inc();
            console.log(c.value);
            """.trimIndent(),
            listOf(
                ty("What does this print?", "7", "The constructor stores 7 in this.x.", """
                    class P { constructor(x) { this.x = x; } }
                    console.log(new P(7).x);
                """.trimIndent()),
                mc("In a subclass constructor, what must you call before using this?", "super()", "new()", "parent()", "base()",
                    why = "The parent constructor creates the object, so super() must run first.")
            ),
            simple = "A class is a cookie cutter and each object is a cookie made with it. A subclass is a fancier cutter built on top of the basic one, so its cookies have all the basic shape plus extras. In code, class defines the template, new makes a cookie, and extends builds on another class.",
            quiz = listOf(
                ty("What does this print?", "AB", "super.hi() gives 'A' and then 'B' is added.", """
                    class A { hi() { return "A"; } }
                    class B extends A { hi() { return super.hi() + "B"; } }
                    console.log(new B().hi());
                """.trimIndent()),
                mc("What happens when this runs?", "ReferenceError, because super() was not called first", "It prints 1", "It prints undefined", "SyntaxError for the class",
                    why = "A subclass constructor must call super() before it touches this.", code = """
                    class A {}
                    class B extends A {
                      constructor() { this.x = 1; }
                    }
                    new B();
                """.trimIndent()),
                ty("What does this print?", "2", "The static field n belongs to the class and each new adds 1.", """
                    class C {
                      static n = 0;
                      constructor() { C.n++; }
                    }
                    new C();
                    new C();
                    console.log(C.n);
                """.trimIndent()),
                mc("What does this print?", "function", "class", "object", "undefined",
                    why = "A class is really a special kind of function.", code = "console.log(typeof class {});")
            )
        )
        ,
        Lesson(
            "Modules & npm", 15,
            "Modules let you split code into files. A file shares things with export and another file uses them with import. Named exports are imported with braces: import { add } from './math.js'. A file may also have one default export, imported without braces under any name.\n\nIn the browser use <script type='module' src='main.js'>. In Node use the .mjs extension or set \"type\": \"module\" in package.json. Older Node code uses require() and module.exports (CommonJS).\n\nnpm is the package manager. npm init -y creates package.json, which records your project and its dependencies. npm install name downloads a package into node_modules, and npm install alone restores everything in package.json. The scripts section lets you run npm start or npm test.\n\nDo not commit node_modules; commit package.json instead.",
            """
            // math.js
            export const add = (a, b) => a + b;
            export default function square(n) { return n * n; }

            // main.js
            import square, { add } from "./math.js";
            console.log(add(2, 3));
            console.log(square(4));

            // index.html: <script type="module" src="main.js"></script>
            // terminal: npm init -y
            // terminal: npm install lodash
            """.trimIndent(),
            listOf(
                ty("What does main.js print?", "5", "The named export add is imported and called.", """
                    // math.js
                    export const add = (a, b) => a + b;
                    // main.js
                    import { add } from "./math.js";
                    console.log(add(2, 3));
                """.trimIndent()),
                mc("What does npm install lodash do?", "Downloads the package into node_modules and records it in package.json", "Installs Node.js", "Deletes package.json", "Uploads your code to the internet",
                    why = "npm fetches the package and saves it as a dependency.")
            ),
            simple = "Modules are like separate toolboxes: instead of one giant box, each file keeps its own tools and you carry over only the ones you need. In code, export puts a tool on the shelf and import takes it, and npm is the hardware store where you download tools other people made.",
            quiz = listOf(
                mc("math.js contains: export default function add() {}. Which import is correct?", "import add from \"./math.js\";", "import { add } from \"./math.js\";", "require add \"./math.js\";", "include \"./math.js\";",
                    why = "A default export is imported without braces."),
                ty("What does main.js print?", "2", "Imports are live: they see the changed value of n.", """
                    // util.js
                    export let n = 1;
                    export function inc() { n++; }
                    // main.js
                    import { n, inc } from "./util.js";
                    inc();
                    console.log(n);
                """.trimIndent()),
                ty("What does main.js print?", "3", "two is the default export 2, plus the named x which is 1.", """
                    // a.js
                    export const x = 1;
                    export default 2;
                    // main.js
                    import two, { x } from "./a.js";
                    console.log(two + x);
                """.trimIndent()),
                ty("Fill the blank: npm ____ downloads all dependencies listed in package.json.", "install", "npm install without a name restores everything from package.json.")
            )
        )
        ,
        Lesson(
            "The DOM", 20,
            "The DOM (Document Object Model) is the browser's tree of objects for a web page. JavaScript can read and change it, which is how pages become interactive.\n\nFind elements with document.querySelector('css selector') (first match, or null) and document.querySelectorAll (all matches, as a NodeList you can loop with forEach).\n\nChange them: el.textContent sets plain text (safe), el.innerHTML parses HTML (dangerous with user input because of injected scripts, called XSS), el.classList.add / remove / toggle manage classes, el.style.color sets inline styles, setAttribute and dataset handle attributes.\n\nBuild new elements with document.createElement('li'), fill them, then attach with parent.appendChild(el) or parent.append(el). Remove with el.remove().",
            """
            // <ul id="list"><li>A</li><li>B</li></ul>
            const list = document.querySelector("#list");
            console.log(list.children.length);
            const item = document.createElement("li");
            item.textContent = "C";
            item.classList.add("new");
            list.appendChild(item);
            console.log(list.children.length);
            console.log(list.lastElementChild.textContent);
            document.querySelectorAll("li").forEach(li => {
              li.style.color = "red";
            });
            item.setAttribute("data-id", "3");
            console.log(item.dataset.id);
            item.remove();
            console.log(list.children.length);
            """.trimIndent(),
            listOf(
                ty("What does this print?", "Bye", "textContent replaces the paragraph's text.", """
                    // <p id="x">Hi</p>
                    document.getElementById("x").textContent = "Bye";
                    console.log(document.querySelector("p").textContent);
                """.trimIndent()),
                mc("Why prefer textContent over innerHTML for text typed by users?", "innerHTML can run injected HTML and scripts", "textContent is faster to type", "innerHTML does not work in browsers", "There is no difference",
                    why = "Untrusted HTML can attack your page (XSS).")
            ),
            simple = "The DOM is like a family tree of your web page, and JavaScript is a person who can walk to any relative, rename them, or add a new baby to the tree. In code, you look up an element with querySelector, then change its text, classes or children and the page updates instantly.",
            quiz = listOf(
                ty("What does this print?", "2", "removeChild deletes the first li, so the new first one has text 2.", """
                    // <ul id="u"><li>1</li><li>2</li><li>3</li></ul>
                    const u = document.getElementById("u");
                    u.removeChild(u.firstElementChild);
                    console.log(u.firstElementChild.textContent);
                """.trimIndent()),
                mc("What does document.querySelectorAll('.a') return?", "A NodeList of all matches (empty if none)", "Only the first match", "null if nothing matches", "An array of strings",
                    why = "querySelectorAll never returns null; it gives an empty list."),
                mc("What does this print?", "big on", "box big on", "on", "big",
                    why = "remove takes off box, and toggle adds on because it was missing.", code = """
                    // <div id="d" class="box big"></div>
                    const d = document.getElementById("d");
                    d.classList.remove("box");
                    d.classList.toggle("on");
                    console.log(d.className);
                """.trimIndent()),
                ty("What does this print?", "null", "querySelector returns null when nothing matches.", """console.log(document.querySelector(".missing"));""")
            )
        )
        ,
        Lesson(
            "Events & Event Delegation", 15,
            "Events are things that happen on a page: click, input, submit, keydown. You react with element.addEventListener('click', handlerFunction). The handler receives an event object with details such as event.target (what was clicked) and event.key (which key).\n\nEvents bubble: after the clicked element, the same event goes up to its parent, then the grandparent, all the way to the document. event.stopPropagation() stops this. event.preventDefault() cancels the browser's default action, such as following a link or submitting a form.\n\nBecause of bubbling, you can use event delegation: put one listener on a parent and check event.target. It works for items added later and saves many listeners.",
            """
            // <ul id="menu"><li>Home</li><li>About</li></ul>
            // <button id="btn">Click</button>
            const btn = document.querySelector("#btn");
            let clicks = 0;
            btn.addEventListener("click", () => {
              clicks++;
              console.log("clicks:", clicks);
            });
            const menu = document.querySelector("#menu");
            menu.addEventListener("click", event => {
              if (event.target.tagName === "LI") {
                console.log("picked", event.target.textContent);
              }
            });
            document.addEventListener("keydown", e => {
              if (e.key === "Escape") console.log("closed");
            });
            """.trimIndent(),
            listOf(
                ty("The user clicks the button 3 times. What does the last log print?", "3", "n counts up with every click.", """
                    let n = 0;
                    btn.addEventListener("click", () => {
                      n++;
                      console.log(n);
                    });
                """.trimIndent()),
                mc("What is event delegation?", "One listener on a parent handles events from its children using event.target", "Giving an event to another website", "Deleting an event listener", "Sending an event to the server",
                    why = "Bubbling lets the parent hear its children's events.")
            ),
            simple = "Events are like a doorbell: the page just waits, and when someone rings, your function runs. Bubbling is like the sound travelling up through the apartment building, so the building manager (a parent element) can hear every doorbell too. In code, addEventListener registers the reaction and delegation lets one parent listen for all its children.",
            quiz = listOf(
                mc("The user clicks the button. What is logged?", "inner, then outer", "outer, then inner", "Only inner", "Only outer",
                    why = "The event starts at the clicked element and bubbles upward.", code = """
                    // <div id="outer"><button id="inner">Go</button></div>
                    const outer = document.querySelector("#outer");
                    const inner = document.querySelector("#inner");
                    outer.addEventListener("click", () => console.log("outer"));
                    inner.addEventListener("click", () => console.log("inner"));
                """.trimIndent()),
                ty("The user clicks the button. What is logged?", "inner", "stopPropagation stops the event before it reaches the outer div.", """
                    inner.addEventListener("click", e => {
                      e.stopPropagation();
                      console.log("inner");
                    });
                    outer.addEventListener("click", () => console.log("outer"));
                """.trimIndent()),
                mc("What does event.preventDefault() do?", "Stops the browser's default action, such as following a link", "Stops the event bubbling", "Removes the listener", "Deletes the element",
                    why = "It cancels the default behaviour only; bubbling is separate."),
                ty("The user clicks once. How many hi lines are printed?", "1", "Adding the exact same function twice to the same event only registers it once.", """
                    function f() { console.log("hi"); }
                    btn.addEventListener("click", f);
                    btn.addEventListener("click", f);
                """.trimIndent())
            )
        )
        ,
        Lesson(
            "Fetch API & JSON", 20,
            "Web apps talk to servers over HTTP. A REST API uses URLs for things and verbs for actions: GET reads, POST creates, PUT/PATCH updates, DELETE removes. Status codes tell the result: 200 OK, 404 not found, 500 server error.\n\nfetch(url) returns a promise of a Response. Important: it only rejects on network failure, not on 404 or 500, so check res.ok. res.json() reads the body and parses it, which is another promise. To send data, pass { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(data) }.\n\nJSON is text for data. JSON.stringify turns a value into text and JSON.parse turns text back. JSON needs double quotes on keys, and functions and undefined are dropped.\n\nAPI keys: anything in front-end code is visible to every visitor. Never put secret keys in browser JavaScript. Keep them on a server in environment variables (.env files, never committed).",
            """
            const text = '{"name":"Sam","tags":["a","b"]}';
            const data = JSON.parse(text);
            console.log(data.tags.length);
            console.log(JSON.stringify({ ok: true, n: 1 }));
            async function getUser(id) {
              const res = await fetch("https://api.example.com/users/" + id);
              if (!res.ok) {
                throw new Error("HTTP " + res.status);
              }
              return res.json();
            }
            getUser(1)
              .then(u => console.log(u.name))
              .catch(err => console.log(err.message));
            // Never put secret API keys in browser code
            """.trimIndent(),
            listOf(
                ty("What does this print?", "[1,\"a\",true]", "stringify writes compact JSON text with double quotes.", """console.log(JSON.stringify([1, "a", true]));"""),
                mc("fetch gets a 404 response. What happens to the promise?", "It still resolves; you must check res.ok", "It rejects", "It retries", "It returns null",
                    why = "fetch only rejects on network errors.")
            ),
            simple = "Fetch is like ordering food by phone: you call the restaurant (the server), wait, and a delivery arrives later in a box called JSON. In code, fetch sends the request, await waits for the answer, and JSON.parse unpacks the box. Never write your secret key where customers can read it, because the browser shows everything.",
            quiz = listOf(
                ty("What does this print?", "20", "Dig down the path a, b, then index 1.", """console.log(JSON.parse('{"a":{"b":[10,20]}}').a.b[1]);"""),
                ty("What does this print?", "{\"b\":null}", "undefined and functions are skipped by stringify, but null is kept.", """console.log(JSON.stringify({ a: undefined, b: null, c: () => 1 }));"""),
                mc("Why must you not put a secret API key in browser JavaScript?", "Anyone can read it with the browser's developer tools", "Browsers refuse to run it", "It makes the page slow", "JSON cannot store keys",
                    why = "Front-end code is public. Use a server to hold secrets."),
                ty("Assume the request succeeds. Type the three numbers in order, with no spaces.", "132", "fetch is asynchronous, so the then callback runs last.", """
                    console.log(1);
                    fetch("/data").then(() => console.log(2));
                    console.log(3);
                """.trimIndent())
            )
        )
        ,
        Lesson(
            "Error Handling", 15,
            "Errors happen: bad input, missing files, failed requests. When code throws an error and nothing catches it, the program stops. try / catch lets you handle it and continue.\n\nPut risky code in try. If anything inside throws, JavaScript jumps to catch (err) and err.name and err.message describe the problem. The finally block runs always, whether or not there was an error, which is perfect for cleanup.\n\nYou can raise your own errors with throw new Error('message'). Throw Error objects rather than plain strings because they carry a message and a stack trace. Built-in types include TypeError, RangeError and SyntaxError.\n\nWith async/await, the same try / catch handles rejected promises.",
            """
            function parseAge(text) {
              const n = Number(text);
              if (Number.isNaN(n)) throw new Error("Not a number: " + text);
              if (n < 0) throw new RangeError("Negative age");
              return n;
            }
            try {
              console.log(parseAge("20"));
              console.log(parseAge("abc"));
              console.log("never printed");
            } catch (err) {
              console.log(err.name + ": " + err.message);
            } finally {
              console.log("cleanup");
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "TypeError", "Reading a property of null is a TypeError.", """
                    try {
                      null.x;
                    } catch (e) {
                      console.log(e.name);
                    }
                """.trimIndent()),
                mc("When does the finally block run?", "Always, whether or not an error happened", "Only when there is an error", "Only when there is no error", "Never after a return",
                    why = "finally is for cleanup that must always happen.")
            ),
            simple = "try / catch is like a safety net under a trapeze artist: they try the trick, and if they fall, the net catches them and the show goes on. In code, you put risky steps in try, handle the problem in catch, and use finally for tidying up that must always happen.",
            quiz = listOf(
                mc("What is printed, in order?", "fin, then try", "try, then fin", "Only try", "Only fin",
                    why = "finally runs before the function actually hands back its return value.", code = """
                    function f() {
                      try {
                        return "try";
                      } finally {
                        console.log("fin");
                      }
                    }
                    console.log(f());
                """.trimIndent()),
                ty("What does this print?", "SyntaxError", "Invalid JSON text throws a SyntaxError.", """
                    try {
                      JSON.parse("{bad");
                    } catch (e) {
                      console.log(e.name);
                    }
                """.trimIndent()),
                mc("Why throw new Error('x') instead of throw 'x'?", "Error objects carry a message and a stack trace", "Strings cannot be thrown", "It runs faster", "catch only accepts Error objects",
                    why = "The stack trace helps you find where the problem began."),
                ty("What does this print?", "1E2", "The error for 0 is caught, adds E, and the loop continues.", """
                    let r = "";
                    for (const v of [1, 0, 2]) {
                      try {
                        if (v === 0) throw new Error("zero");
                        r += v;
                      } catch (e) {
                        r += "E";
                      }
                    }
                    console.log(r);
                """.trimIndent())
            )
        )
        ,
        Lesson(
            "Regular Expressions", 15,
            "A regular expression (regex) describes a text pattern. Write it between slashes: /cat/. Flags go after: g finds all matches, i ignores case.\n\nSpecial pieces: backslash-d is a digit, backslash-w a letter/digit/underscore, backslash-s whitespace, a dot is any character, [abc] one of a, b or c, ^ marks the start of the text. Quantifiers: + one or more, * zero or more, ? optional, {2,4} between 2 and 4. Parentheses make groups you can read back.\n\nMethods: regex.test(text) gives true/false, text.match(regex) returns the matches (with g, all of them; without g, the first with its groups), and text.replace(regex, replacement) swaps text. Quantifiers are greedy by default (take as much as possible); add ? to make them lazy.",
            """
            const re = /\d+/g;
            const text = "Order 66 and 7";
            console.log(text.match(re));
            console.log(/^[a-z]+@[a-z]+\.com/.test("sam@mail.com"));
            const date = "2024-05-17".replace(/(\d+)-(\d+)-(\d+)/, (m, y, mo, d) => d + "/" + mo + "/" + y);
            console.log(date);
            console.log("a1b22".replace(/\d/g, "#"));
            const m = "key=value".match(/(\w+)=(\w+)/);
            console.log(m[1], m[2]);
            """.trimIndent(),
            listOf(
                ty("What does this print?", "2", "[cb]at matches cat and bat but not rat.", """console.log("cat bat rat".match(/[cb]at/g).length);"""),
                mc("In a regex, what does backslash-d match?", "A single digit", "A single letter", "Any character", "A space",
                    why = "d stands for digit.")
            ),
            simple = "A regex is like a search stencil: you lay the stencil over text and only the parts that fit the shape show through. In code, you write the shape between slashes, such as digits or an at-sign, and use test, match or replace to find or change the matching parts.",
            quiz = listOf(
                ty("What does this print?", "3", "The runs of digits are 1, 22 and 333.", """console.log("a1b22c333".match(/\d+/g).length);"""),
                mc("What does this print?", "true false", "true true", "false false", "false true",
                    why = "u? makes the u optional, but colouur has two u characters. The pattern only allows 0 or 1 and nothing after r.", code = """console.log(/colou?r/.test("color"), /colou?r/.test("colouur"));"""),
                ty("What does this print?", "b4n4n4", "The g flag replaces every a.", """console.log("banana".replace(/a/g, "4"));"""),
                ty("What does this print?", "8", "The greedy .+ grabs as much as it can, so the match is the whole text.", """console.log("<b>x</b>".match(/<.+>/)[0].length);""")
            )
        )
        ,
        Lesson(
            "Map, Set & Generators", 15,
            "Set stores unique values: adding a duplicate does nothing. It has add, has, delete and size, and it is the quickest way to remove duplicates: [...new Set(array)].\n\nMap stores key-value pairs like an object, but keys can be any type (numbers, objects) and it remembers insertion order. Use set, get, has, delete and size. You can loop with for (const [key, value] of map).\n\nSets, Maps, arrays and strings are iterable: they work with for...of and spread. A generator function (function*) can pause with yield and continue later, producing values one at a time. Calling it gives an iterator whose next() returns { value, done }.",
            """
            const seen = new Set([1, 2, 2, 3]);
            console.log(seen.size, seen.has(2));
            const ages = new Map();
            ages.set("Sam", 20).set("Ann", 22);
            console.log(ages.get("Ann"), ages.size);
            for (const [name, age] of ages) {
              console.log(name + ":" + age);
            }
            function* count(limit) {
              for (let i = 1; i <= limit; i++) yield i;
            }
            console.log([...count(3)]);
            const it = count(2);
            console.log(it.next().value, it.next().value, it.next().done);
            """.trimIndent(),
            listOf(
                ty("What does this print?", "3", "The set keeps 1, 2 and 3 only once.", """console.log(new Set([1, 1, 2, 3, 3]).size);"""),
                mc("What can a Map do that a plain object cannot?", "Use any type, even objects, as keys", "Store numbers", "Hold more than 10 items", "Be looped over",
                    why = "Object keys become strings; Map keys keep their type.")
            ),
            simple = "A Set is a guest list that refuses to write the same name twice, and a Map is a coat check where any kind of ticket can claim a coat. A generator is like a vending machine that hands out one snack each time you press the button. In code, yield hands out the next value and pauses until you ask again.",
            quiz = listOf(
                ty("What does this print?", "helo", "A string is iterable by character, and the Set drops the second l.", """console.log([...new Set("hello")].join(""));"""),
                ty("What does this print?", "2", "The number 1 and the string '1' are different keys in a Map.", """
                    const m = new Map();
                    m.set(1, "a");
                    m.set("1", "b");
                    console.log(m.size);
                """.trimIndent()),
                ty("What does this print?", "2", "Spread only collects yielded values, not the return value.", """
                    function* g() {
                      yield 1;
                      yield 2;
                      return 3;
                    }
                    console.log([...g()].length);
                """.trimIndent()),
                mc("What does this print?", "[ 1, 2, 3 ]", "[ 1, 2, 2, 3 ]", "[ 2, 3 ]", "3",
                    why = "Adding 2 again is ignored, so the set holds 1, 2 and 3.", code = """
                    const s = new Set([1, 2]);
                    s.add(2);
                    s.add(3);
                    console.log([...s]);
                """.trimIndent())
            )
        )
    ),
    extra = listOf(
        mc("What does typeof null return?", "object", "null", "undefined", "number", why = "A famous quirk of the language."),
        ty("What does this print?", "number", "typeof returns a string.", "console.log(typeof 5);"),
        mc("Which array method adds an item to the end?", "push", "pop", "shift", "unshift", why = "pop removes from the end; push adds."),
        ty("What does this print?", "abab", "repeat copies the string.", """console.log("ab".repeat(2));"""),
        ty("What does this print?", "6", "reduce adds 1 + 2 + 3.", "console.log([1, 2, 3].reduce((a, b) => a + b));"),
        mc("Which method turns a JSON string into an object?", "JSON.parse", "JSON.stringify", "JSON.object", "JSON.read", why = "parse reads text; stringify writes text."),
        ty("What does this print?", "b", "Strings are counted from 0.", """console.log("abc"[1]);"""),
        mc("Which keyword creates an object from a class?", "new", "create", "make", "spawn", why = "new ClassName() runs the constructor."),
        mc("Which method attaches a click handler to an element?", "addEventListener", "onListen", "attachClick", "listenTo", why = "addEventListener registers a handler for an event."),
        ty("What does this print?", "2", "A Set keeps each value once.", "console.log(new Set([1, 1, 2]).size);")
    )
)
