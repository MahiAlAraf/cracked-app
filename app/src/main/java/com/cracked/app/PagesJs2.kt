package com.cracked.app

internal val PAGES_JS_2: Map<String, List<LessonPage>> = mapOf(
    "Strings & Template Literals" to listOf(
        LessonPage(
            title = "A string is a necklace of characters",
            text = "A string is text: a row of characters like beads on a necklace. Each bead has a position, counted from 0. So in \"abc\", the character at position 1 is \"b\".\n\nThe length property tells you how many characters there are, and at(-1) gives the last one.\n\nThe most important fact: strings are immutable. You cannot change a bead in place. Every string method hands you a NEW string and leaves the original untouched. If you want to keep the result, save it in a variable.\n\nYou can use single quotes, double quotes or backticks to write a string. Pick one style and stay with it.",
            code = """
const word = "abc";
console.log(word[1]);
console.log(word.length);
console.log(word.at(-1));
// Output: b
// Output: 3
// Output: c
""".trimIndent(),
            titleBn = "স্ট্রিং হলো অক্ষরের মালা",
            textBn = "স্ট্রিং (string) হলো টেক্সট, অর্থাৎ মালার পুঁতির মতো সাজানো অক্ষরের সারি। প্রতিটি পুঁতির একটি অবস্থান আছে, গোনা শুরু 0 থেকে। তাই \"abc\"-এর 1 নম্বর অবস্থানে আছে \"b\"।\n\nlength বলে কতগুলো অক্ষর আছে, আর at(-1) শেষ অক্ষরটি দেয়।\n\nসবচেয়ে গুরুত্বপূর্ণ কথা: স্ট্রিং অপরিবর্তনীয় (immutable)। জায়গায় বসেই কোনো পুঁতি বদলানো যায় না। প্রতিটি স্ট্রিং মেথড একটি নতুন স্ট্রিং দেয়, আসলটা অক্ষত থাকে। ফলাফল রাখতে চাইলে ভ্যারিয়েবলে সেভ করো।\n\nস্ট্রিং লিখতে সিঙ্গেল কোট, ডাবল কোট বা ব্যাকটিক ব্যবহার করা যায়। একটি স্টাইল বেছে নিয়ে তাতেই থাকো।"
        ),
        LessonPage(
            title = "Useful string methods",
            text = "Here are the methods you will use every day. Remember: each returns a new string or value.\n\ntrim removes spaces at both ends. toUpperCase and toLowerCase change letter case. slice(start, end) cuts out a piece. includes tells you if a piece of text is inside. indexOf tells you where it starts (or -1). split cuts the text into an array, join glues an array back into text. padStart fills the front, repeat copies the text.\n\nTrace the example: after trim the text is \"Hello, World\" with 12 characters.",
            code = """
const t = "  Hello, World  ".trim();
console.log(t.length);
console.log(t.toUpperCase());
console.log(t.slice(0, 5));
console.log(t.split(", "));
console.log(t.includes("World"));
console.log("7".padStart(3, "0"));
// Output: 12 / HELLO, WORLD / Hello
// Output: [ 'Hello', 'World' ] / true / 007
""".trimIndent(),
            titleBn = "কাজের স্ট্রিং মেথড",
            textBn = "এই মেথডগুলো প্রতিদিন কাজে লাগবে। মনে রেখো, প্রতিটি নতুন স্ট্রিং বা নতুন মান ফেরত দেয়।\n\ntrim দুই মাথার ফাঁকা জায়গা সরায়। toUpperCase আর toLowerCase অক্ষরের কেস বদলায়। slice(start, end) একটি টুকরো কেটে আনে। includes বলে কোনো টেক্সট ভেতরে আছে কি না। indexOf বলে তা কোথায় শুরু হয় (না থাকলে -1)। split টেক্সটকে অ্যারেতে কাটে, join অ্যারেকে আবার টেক্সটে জোড়ে। padStart সামনে ভরাট করে, repeat টেক্সট কপি করে।\n\nউদাহরণ ট্রেস করো: trim-এর পর টেক্সট হয় \"Hello, World\", অর্থাৎ 12টি অক্ষর।"
        ),
        LessonPage(
            title = "Template literals",
            text = "Template literals use backticks instead of quotes. They have two superpowers.\n\nFirst, they can span several lines, so you can write a paragraph or a poem exactly as it looks.\n\nSecond, they can hold placeholders: a dollar sign followed by curly braces around any expression, and JavaScript puts the value into the text. For example, the placeholder with name inside inserts the variable called name. That is cleaner than joining many pieces with +.\n\nOlder code builds the same message with + signs. Both give the same result, but backticks are easier to read when the message is long.",
            code = """
const name = "Sam";
const age = 20;
const oldWay = "Hi " + name + ", you are " + age;
console.log(oldWay);
// Output: Hi Sam, you are 20
const lines = `line one
line two`;
console.log(lines);
// Output: line one
// Output: line two
""".trimIndent(),
            titleBn = "টেমপ্লেট লিটারেল (template literal)",
            textBn = "টেমপ্লেট লিটারেল কোটেশনের বদলে ব্যাকটিক (backtick) ব্যবহার করে। এর দুটি বিশেষ ক্ষমতা আছে।\n\nপ্রথমত, এটি একাধিক লাইনে লেখা যায়, তাই অনুচ্ছেদ বা কবিতা যেমন দেখতে ঠিক তেমন লেখা যায়।\n\nদ্বিতীয়ত, এতে প্লেসহোল্ডার বসানো যায়: ডলার চিহ্নের পরে কোঁকড়া বন্ধনীর ভেতরে যেকোনো এক্সপ্রেশন লিখলে JavaScript তার মান টেক্সটে বসিয়ে দেয়। যেমন name ভ্যারিয়েবলের মান বসাতে প্লেসহোল্ডারের ভেতরে name লেখা হয়। অনেক টুকরো + দিয়ে জোড়ার চেয়ে এটা পরিষ্কার।\n\nপুরনো কোডে একই বার্তা + দিয়ে বানানো হয়। দুটোর ফল একই, কিন্তু বার্তা লম্বা হলে ব্যাকটিক পড়তে সহজ।"
        ),
        LessonPage(
            title = "Numbers and text: conversions and surprises",
            text = "Text and numbers mix in surprising ways.\n\nNumber(\"42\") and parseInt(\"42px\") turn text into a number. If the text is not a number, you get NaN, which means 'Not a Number'. toFixed(2) rounds to 2 decimals but returns a string.\n\nPlus with a string joins, but minus always does maths: \"5\" - 2 is 3, while \"5\" + 2 is \"52\".\n\nDecimal fractions are stored in binary, so some are not exact. That is why 0.1 + 0.2 gives 0.30000000000000004, and 0.1 + 0.2 === 0.3 is false. Round with toFixed when showing money.",
            code = """
console.log(Number("42") + 1);
console.log(parseInt("42px"));
console.log(Number("abc"));
console.log((4.5678).toFixed(2));
console.log(0.1 + 0.2);
// Output: 43
// Output: 42
// Output: NaN
// Output: 4.57
// Output: 0.30000000000000004
""".trimIndent(),
            titleBn = "সংখ্যা ও টেক্সট: রূপান্তর আর চমক",
            textBn = "টেক্সট আর সংখ্যা মিশলে অদ্ভুত ব্যাপার ঘটে।\n\nNumber(\"42\") আর parseInt(\"42px\") টেক্সটকে সংখ্যায় বদলায়। টেক্সট সংখ্যা না হলে পাওয়া যায় NaN, মানে 'Not a Number'। toFixed(2) দুই দশমিক পর্যন্ত রাউন্ড করে, কিন্তু ফলাফল স্ট্রিং।\n\nস্ট্রিংয়ের সঙ্গে + জোড়া লাগায়, কিন্তু - সবসময় অঙ্ক কষে: \"5\" - 2 হয় 3, আর \"5\" + 2 হয় \"52\"।\n\nদশমিক ভগ্নাংশ বাইনারিতে জমা হয়, তাই কিছু মান নিখুঁত হয় না। এ কারণেই 0.1 + 0.2 হয় 0.30000000000000004, আর 0.1 + 0.2 === 0.3 হয় false। টাকার অঙ্ক দেখাতে toFixed দিয়ে রাউন্ড করো।"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Common mistakes:\n\n1. Writing s.toUpperCase() and expecting s itself to change. Strings never change, save the result: const big = s.toUpperCase().\n2. Counting characters from 1. The first is at position 0.\n3. slice(1, 3) stops BEFORE index 3, so it gives positions 1 and 2.\n4. Comparing floating point numbers with ===.\n\nPractice idea: take the sentence \"  learn js  \". Trim it, make it uppercase, split it into words, and print how many words there are. Then build a message with a template literal that contains the word count.",
            code = """
const s = "  learn js  ";
const words = s.trim().toUpperCase().split(" ");
console.log(words);
console.log(words.length);
// Output: [ 'LEARN', 'JS' ]
// Output: 2
console.log("a-b-c".split("-").length);
// Output: 3
""".trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলন",
            textBn = "সাধারণ ভুলগুলো:\n\n১. s.toUpperCase() লিখে ভাবা যে s নিজেই বদলে গেছে। স্ট্রিং কখনো বদলায় না, ফলাফল রাখো: const big = s.toUpperCase()।\n২. অক্ষর 1 থেকে গোনা। প্রথম অক্ষরের অবস্থান 0।\n৩. slice(1, 3) ইনডেক্স 3-এর আগে থামে, তাই 1 আর 2 নম্বর অবস্থান দেয়।\n৪. দশমিক সংখ্যা === দিয়ে তুলনা করা।\n\nঅনুশীলনের আইডিয়া: \"  learn js  \" বাক্যটি নাও। trim করো, বড় হাতের অক্ষরে বদলাও, শব্দে ভাগ করো আর শব্দের সংখ্যা ছাপাও। তারপর টেমপ্লেট লিটারেল দিয়ে একটি বার্তা বানাও, যাতে শব্দের সংখ্যাটা থাকে।"
        )
    ),

    "Array Methods" to listOf(
        LessonPage(
            title = "Loops without loops",
            text = "You already know the for loop. Modern JavaScript offers array methods that say WHAT you want instead of HOW to loop.\n\nPicture an assembly line in a factory. map is a machine that changes every item. filter is a bouncer who lets only some items through. reduce is a blender that mixes everything into one smoothie.\n\nEach method takes a small function. JavaScript calls that function for every item in the array. Most of these methods build a new array and leave the original alone, which keeps your data safe.",
            code = """
const nums = [5, 1, 10, 3];
console.log(nums.map(n => n * 2));
// Output: [ 10, 2, 20, 6 ]
console.log(nums.filter(n => n > 2));
// Output: [ 5, 10, 3 ]
console.log(nums);
// Output: [ 5, 1, 10, 3 ]  (unchanged)
""".trimIndent(),
            titleBn = "লুপ ছাড়াই লুপ",
            textBn = "for লুপ তো তুমি জানোই। আধুনিক JavaScript-এ অ্যারে মেথড আছে, যেখানে 'কীভাবে লুপ চালাবে' নয়, 'কী চাও' সেটা বলতে হয়।\n\nকারখানার অ্যাসেম্বলি লাইনের কথা ভাবো। map হলো যন্ত্র, যা প্রতিটি জিনিস বদলে দেয়। filter হলো দারোয়ান, যে কিছু জিনিস ঢুকতে দেয়। reduce হলো ব্লেন্ডার, যে সবকিছু মিশিয়ে একটি স্মুদি বানায়।\n\nপ্রতিটি মেথড একটি ছোট ফাংশন নেয়। অ্যারের প্রতিটি আইটেমের জন্য JavaScript সেই ফাংশন ডাকে। এদের বেশিরভাগ নতুন অ্যারে বানায় আর আসলটা অক্ষত রাখে, ফলে তোমার ডেটা নিরাপদ থাকে।"
        ),
        LessonPage(
            title = "reduce, step by step",
            text = "reduce is the hardest one, so let us trace it slowly. It carries an accumulator (a running total) through the array.\n\nreduce((sum, n) => sum + n, 0) starts with sum = 0. Then for each item it computes a new sum.\n\nOn [5, 1, 10, 3]: sum 0 + 5 = 5. Then 5 + 1 = 6. Then 6 + 10 = 16. Then 16 + 3 = 19. The final answer is 19.\n\nThe second argument 0 is the starting value. Always give it, so empty arrays also work. reduce can build any single result: a total, a maximum, even an object.",
            code = """
const nums = [5, 1, 10, 3];
const total = nums.reduce((sum, n) => sum + n, 0);
console.log(total);
// Output: 19
const squares = [2, 3, 4].reduce((acc, n) => acc + n * n, 0);
console.log(squares);
// Output: 29
""".trimIndent(),
            titleBn = "reduce, ধাপে ধাপে",
            textBn = "reduce সবচেয়ে কঠিন, তাই ধীরে ট্রেস করি। এটা পুরো অ্যারের ভেতর দিয়ে একটি অ্যাকিউমুলেটর (accumulator), অর্থাৎ চলমান মোট, বয়ে নিয়ে যায়।\n\nreduce((sum, n) => sum + n, 0) শুরু হয় sum = 0 দিয়ে। তারপর প্রতিটি আইটেমের জন্য নতুন sum হিসাব করে।\n\n[5, 1, 10, 3]-এ: 0 + 5 = 5। তারপর 5 + 1 = 6। তারপর 6 + 10 = 16। তারপর 16 + 3 = 19। শেষ উত্তর 19।\n\nদ্বিতীয় আর্গুমেন্ট 0 হলো শুরুর মান। এটা সবসময় দাও, তাহলে খালি অ্যারেতেও কাজ করবে। reduce যেকোনো একক ফলাফল বানাতে পারে: যোগফল, সর্বোচ্চ মান, এমনকি অবজেক্টও।"
        ),
        LessonPage(
            title = "find, some, every and forEach",
            text = "Some methods answer questions instead of building arrays.\n\nfind returns the first item that passes the test, or undefined if none does. some asks: does ANY item pass? It gives true or false. every asks: do ALL items pass? Also true or false.\n\nforEach just runs code for each item and returns nothing. Use it when you only want a side effect like printing.\n\nYou can chain methods with dots. Each step feeds the next: nums.filter(...).map(...).reduce(...). Read it from left to right like a sentence.",
            code = """
const nums = [5, 1, 10, 3];
console.log(nums.find(n => n > 4));
console.log(nums.some(n => n > 9), nums.every(n => n > 1));
// Output: 5
// Output: true false
nums.forEach(n => console.log("item", n));
const r = nums.filter(n => n > 2).map(n => n * 10);
console.log(r);
// Output: [ 50, 100, 30 ]
""".trimIndent(),
            titleBn = "find, some, every আর forEach",
            textBn = "কিছু মেথড অ্যারে বানায় না, প্রশ্নের উত্তর দেয়।\n\nfind শর্ত পাস করা প্রথম আইটেম দেয়, কোনোটাই না পেলে undefined। some প্রশ্ন করে: কোনো একটি আইটেম কি পাস করে? উত্তর true বা false। every প্রশ্ন করে: সবগুলো কি পাস করে? এটিও true বা false।\n\nforEach প্রতিটি আইটেমের জন্য কোড চালায় কিন্তু কিছু ফেরত দেয় না। শুধু ছাপানোর মতো কাজের জন্য এটা ব্যবহার করো।\n\nডট দিয়ে মেথড জোড়া লাগানো যায়। প্রতিটি ধাপ পরেরটাকে খাবার দেয়: nums.filter(...).map(...).reduce(...)। একটি বাক্যের মতো বাঁ থেকে ডানে পড়ো।"
        ),
        LessonPage(
            title = "The sort trap",
            text = "sort has two surprises.\n\nFirst, it changes the array in place. If you need the original order later, copy first with slice().\n\nSecond, by default it compares items as TEXT. So [10, 9, 1].sort() gives [1, 10, 9], because \"10\" comes before \"9\" like words in a dictionary.\n\nFor numbers, pass a compare function: (a, b) => a - b. If it returns a negative number, a goes first. Positive means b goes first. That gives the correct numeric order: [1, 9, 10].",
            code = """
const nums = [10, 9, 1];
console.log(nums.slice().sort());
// Output: [ 1, 10, 9 ]
console.log(nums.slice().sort((a, b) => a - b));
// Output: [ 1, 9, 10 ]
console.log(nums);
// Output: [ 10, 9, 1 ]  (original kept)
""".trimIndent(),
            titleBn = "sort-এর ফাঁদ",
            textBn = "sort-এ দুটি চমক আছে।\n\nপ্রথমত, এটি অ্যারেটিকে জায়গাতেই বদলে দেয়। আগের ক্রম পরে লাগলে আগে slice() দিয়ে কপি করে নাও।\n\nদ্বিতীয়ত, ডিফল্টভাবে এটি আইটেমগুলোকে টেক্সট ধরে তুলনা করে। তাই [10, 9, 1].sort() দেয় [1, 10, 9], কারণ অভিধানের শব্দের মতো \"10\" আসে \"9\"-এর আগে।\n\nসংখ্যার জন্য একটি তুলনা-ফাংশন দাও: (a, b) => a - b। এটি ঋণাত্মক সংখ্যা দিলে a আগে যায়। ধনাত্মক হলে b আগে যায়। এতে সঠিক সংখ্যার ক্রম পাওয়া যায়: [1, 9, 10]।"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Common mistakes:\n\n1. Forgetting that map returns a new array. Save it, or use forEach if you only want to print.\n2. Forgetting the starting value in reduce.\n3. Using the default sort on numbers.\n4. Writing map(parseInt). map passes the index too, so parseInt(\"2\", 1) gives NaN. Write map(s => parseInt(s)) or map(Number) instead.\n\nPractice idea: given [4, 7, 12, 3, 9], keep numbers above 5, double them, and add them up. Trace each step on paper first: [7, 12, 9], then [14, 24, 18], then 56.",
            code = """
const data = [4, 7, 12, 3, 9];
const answer = data
  .filter(n => n > 5)
  .map(n => n * 2)
  .reduce((sum, n) => sum + n, 0);
console.log(answer);
// Output: 56
console.log(["1", "2", "3"].map(Number));
// Output: [ 1, 2, 3 ]
""".trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলন",
            textBn = "সাধারণ ভুলগুলো:\n\n১. map নতুন অ্যারে ফেরত দেয়, এটা ভুলে যাওয়া। ফলাফল রাখো, অথবা শুধু ছাপাতে চাইলে forEach ব্যবহার করো।\n২. reduce-এ শুরুর মান দিতে ভুলে যাওয়া।\n৩. সংখ্যার ওপর ডিফল্ট sort চালানো।\n৪. map(parseInt) লেখা। map ইনডেক্সও পাঠায়, তাই parseInt(\"2\", 1) দেয় NaN। এর বদলে map(s => parseInt(s)) বা map(Number) লেখো।\n\nঅনুশীলনের আইডিয়া: [4, 7, 12, 3, 9] থেকে 5-এর বড় সংখ্যাগুলো রাখো, দ্বিগুণ করো, আর যোগ করো। আগে কাগজে ধাপগুলো ট্রেস করো: [7, 12, 9], তারপর [14, 24, 18], তারপর 56।"
        )
    ),

    "Destructuring, Spread & Rest" to listOf(
        LessonPage(
            title = "Destructuring: unpacking a lunchbox",
            text = "Imagine a lunchbox with a sandwich and an apple. You could say lunchbox.sandwich and lunchbox.apple every time, or you could take both out once and give each its own name. That is destructuring.\n\nFor objects, you match by name using curly braces: const { name, age } = user. JavaScript looks for the keys name and age and creates two variables.\n\nFor arrays, you match by position using square brackets: const [first, second] = list. You can skip an item with an empty slot, and you can give defaults with =, used when the value is missing.",
            code = """
const user = { name: "Sam", age: 20, city: "Dhaka" };
const { name, age } = user;
console.log(name, age);
// Output: Sam 20
const [first, , third] = [10, 20, 30];
console.log(first, third);
// Output: 10 30
const { zip = "none" } = user;
console.log(zip);
// Output: none
""".trimIndent(),
            titleBn = "ডিস্ট্রাকচারিং: টিফিন বাক্স খোলা",
            textBn = "ভাবো, একটি টিফিন বাক্সে স্যান্ডউইচ আর আপেল আছে। প্রতিবার lunchbox.sandwich, lunchbox.apple লিখতে পারো, অথবা একবারই দুটো বের করে প্রতিটির আলাদা নাম দিতে পারো। এটাই ডিস্ট্রাকচারিং (destructuring)।\n\nঅবজেক্টের জন্য কোঁকড়া বন্ধনী দিয়ে নাম ধরে মেলাও: const { name, age } = user। JavaScript name আর age কী খুঁজে দুটি ভ্যারিয়েবল বানায়।\n\nঅ্যারের জন্য বর্গ বন্ধনী দিয়ে অবস্থান ধরে মেলাও: const [first, second] = list। কোনো আইটেম বাদ দিতে ফাঁকা জায়গা রাখো, আর = দিয়ে ডিফল্ট দাও, যা মান না থাকলে কাজে লাগে।"
        ),
        LessonPage(
            title = "Spread: pouring things out",
            text = "Three dots (...) before an array or object spread it out, like pouring a bag of marbles onto a table.\n\nIt is the easy way to copy or merge. [...a, ...b] makes a new array holding both. { ...user, age: 21 } makes a new object with the same keys, but age replaced.\n\nOrder matters: later properties overwrite earlier ones.\n\nThe copy is shallow. The top level is new, but if an object holds another object inside, that inner one is still shared between the copies.",
            code = """
const all = [...[1, 2], ...[3]];
console.log(all);
// Output: [ 1, 2, 3 ]
const user = { name: "Sam", age: 20 };
const copy = { ...user, age: 21 };
console.log(copy.age, user.age);
// Output: 21 20
const o2 = { ...user, name: "Ann", z: 3 };
console.log(o2);
// Output: { name: 'Ann', age: 20, z: 3 }
""".trimIndent(),
            titleBn = "স্প্রেড: সবকিছু ঢেলে দেওয়া",
            textBn = "অ্যারে বা অবজেক্টের আগে তিনটি ডট (...) থাকলে তা ছড়িয়ে দেয়, যেন একথলে মার্বেল টেবিলে ঢেলে দেওয়া হলো।\n\nকপি বা মিলিয়ে ফেলার সহজ উপায় এটাই। [...a, ...b] দুটোকে নিয়ে নতুন অ্যারে বানায়। { ...user, age: 21 } একই কী নিয়ে নতুন অবজেক্ট বানায়, শুধু age বদলে যায়।\n\nক্রম গুরুত্বপূর্ণ: পরের প্রপার্টি আগেরটিকে ওভাররাইট করে।\n\nকপিটি অগভীর (shallow)। উপরের স্তর নতুন, কিন্তু অবজেক্টের ভেতরে আরেকটি অবজেক্ট থাকলে সেই ভেতরেরটা কপিগুলোর মধ্যে ভাগাভাগি হয়েই থাকে।"
        ),
        LessonPage(
            title = "Rest: scooping up the leftovers",
            text = "Rest uses the same three dots, but on the receiving side. Spread pours things out; rest gathers things in.\n\nIn function sum(...nums), all the arguments are scooped into one real array called nums. So sum(1, 2, 3) works with any number of arguments.\n\nIn f(a, ...r), a takes the first argument and r collects the others. Calling f(1, 2, 3, 4) gives r = [2, 3, 4].\n\nIn destructuring, const { a, ...others } = obj takes a out and puts every remaining property into others. The rest part must always come last.",
            code = """
function sum(...nums) {
  return nums.reduce((a, b) => a + b, 0);
}
console.log(sum(1, 2, 3));
// Output: 6
function f(a, ...r) { return r.length; }
console.log(f(1, 2, 3, 4));
// Output: 3
const { a, ...rest } = { a: 1, b: 2, c: 3 };
console.log(rest);
// Output: { b: 2, c: 3 }
""".trimIndent(),
            titleBn = "রেস্ট: বাকিগুলো কুড়িয়ে নেওয়া",
            textBn = "রেস্ট (rest) একই তিন ডট ব্যবহার করে, কিন্তু গ্রহণের দিকে। স্প্রেড জিনিস ঢেলে দেয়, রেস্ট জিনিস গুটিয়ে নেয়।\n\nfunction sum(...nums)-এ সব আর্গুমেন্ট জড়ো হয়ে nums নামের একটি আসল অ্যারেতে আসে। তাই sum(1, 2, 3) যেকোনো সংখ্যক আর্গুমেন্ট নিয়ে কাজ করে।\n\nf(a, ...r)-এ a প্রথম আর্গুমেন্ট নেয়, আর r বাকিগুলো জমায়। f(1, 2, 3, 4) ডাকলে r = [2, 3, 4]।\n\nডিস্ট্রাকচারিংয়ে const { a, ...others } = obj লিখলে a বেরিয়ে যায় আর বাকি সব প্রপার্টি others-এ জমা হয়। রেস্ট অংশ সবসময় সবার শেষে থাকতে হবে।"
        ),
        LessonPage(
            title = "Handy patterns and mistakes",
            text = "A neat trick: swap two variables with no helper. [a, b] = [b, a] builds a pair from the old values and unpacks it in the swapped order.\n\nDestructuring also works right in function parameters: function show({ name, age }) lets you pass a whole object and use the fields directly.\n\nMistakes to avoid:\n\n1. Thinking spread makes a deep copy. Nested objects are still shared.\n2. Using the wrong brackets: curly for objects, square for arrays.\n3. Putting rest anywhere but last.\n\nPractice: merge two arrays, then make a copy of an object with one field changed, and prove the original did not change.",
            code = """
let a = 1, b = 2;
[a, b] = [b, a];
console.log(a, b);
// Output: 2 1
function show({ name, age }) {
  return name + " is " + age;
}
console.log(show({ name: "Ann", age: 22 }));
// Output: Ann is 22
""".trimIndent(),
            titleBn = "কাজের প্যাটার্ন আর ভুল",
            textBn = "একটি চমৎকার কৌশল: কোনো সহায়ক ছাড়াই দুটি ভ্যারিয়েবল অদলবদল করা। [a, b] = [b, a] পুরনো মান দিয়ে একটি জোড়া বানায় আর উল্টো ক্রমে খুলে নেয়।\n\nফাংশনের প্যারামিটারেও ডিস্ট্রাকচারিং চলে: function show({ name, age }) লিখলে পুরো অবজেক্ট পাঠিয়ে ফিল্ডগুলো সরাসরি ব্যবহার করা যায়।\n\nযেসব ভুল এড়াবে:\n\n১. ভাবা যে স্প্রেড গভীর কপি বানায়। ভেতরের অবজেক্ট এখনো ভাগাভাগি হয়।\n২. ভুল বন্ধনী ব্যবহার করা: অবজেক্টে কোঁকড়া, অ্যারেতে বর্গ।\n৩. রেস্টকে শেষ ছাড়া অন্য জায়গায় বসানো।\n\nঅনুশীলন: দুটি অ্যারে মিলাও, তারপর একটি অবজেক্টের কপি বানিয়ে একটি ফিল্ড বদলাও, আর প্রমাণ করো যে আসলটা বদলায়নি।"
        )
    ),

    "Objects Deep-Dive: this & Prototypes" to listOf(
        LessonPage(
            title = "this: who is calling?",
            text = "Inside a method, the word this means 'the object that is calling me right now'. A simple rule: look at what is before the dot when the method is called.\n\ndog.speak() makes this equal dog. So this.name is dog's name.\n\nThe same function attached to another object gets that object as this. It is like the word 'I': when you say it, it means you, and when your friend says it, it means your friend.\n\nArrow functions are different. They do not have their own this; they use the this of the code around them. So do not use an arrow function as an object method that needs this.",
            code = """
const dog = {
  name: "Rex",
  speak() { return this.name + " says woof"; }
};
console.log(dog.speak());
// Output: Rex says woof
const a = { n: 1, get() { return this.n; } };
const b = { n: 2, get: a.get };
console.log(b.get());
// Output: 2
""".trimIndent(),
            titleBn = "this: কে ডাকছে?",
            textBn = "মেথডের ভেতরে this শব্দের মানে 'যে অবজেক্ট এখন আমাকে ডাকছে'। একটি সহজ নিয়ম: মেথড ডাকার সময় ডটের আগে কী আছে দেখো।\n\ndog.speak() হলে this হয় dog। তাই this.name হলো dog-এর নাম।\n\nএকই ফাংশন অন্য অবজেক্টে বসালে সেই অবজেক্ট this হয়ে যায়। এটা 'আমি' শব্দের মতো: তুমি বললে মানে তুমি, তোমার বন্ধু বললে মানে তোমার বন্ধু।\n\nঅ্যারো ফাংশন আলাদা। তাদের নিজস্ব this নেই, তারা চারপাশের কোডের this ব্যবহার করে। তাই this দরকার এমন অবজেক্ট মেথডে অ্যারো ফাংশন ব্যবহার কোরো না।"
        ),
        LessonPage(
            title = "Looping over objects",
            text = "Objects are not arrays, so you cannot use map directly. But three helpers turn an object into arrays you can loop over.\n\nObject.keys(obj) gives the names. Object.values(obj) gives the values. Object.entries(obj) gives pairs of [key, value].\n\nCombine entries with destructuring to loop neatly: Object.entries(o).map(([k, v]) => k + v).\n\nShorthand: when a variable has the same name as the key, write { name } instead of { name: name }. It saves typing and is very common.",
            code = """
const o = { a: 1, b: 2, c: 3 };
console.log(Object.keys(o));
console.log(Object.values(o));
console.log(Object.entries({ x: 1, y: 2 }));
// Output: [ 'a', 'b', 'c' ]
// Output: [ 1, 2, 3 ]
// Output: [ [ 'x', 1 ], [ 'y', 2 ] ]
const name = "Sam";
console.log({ name });
// Output: { name: 'Sam' }
""".trimIndent(),
            titleBn = "অবজেক্টের ওপর লুপ চালানো",
            textBn = "অবজেক্ট অ্যারে নয়, তাই সরাসরি map চলে না। কিন্তু তিনটি সহায়ক অবজেক্টকে অ্যারেতে বদলে দেয়, যার ওপর লুপ চালানো যায়।\n\nObject.keys(obj) নামগুলো দেয়। Object.values(obj) মানগুলো দেয়। Object.entries(obj) [key, value] জোড়া দেয়।\n\nentries আর ডিস্ট্রাকচারিং মিলিয়ে সুন্দরভাবে লুপ চলে: Object.entries(o).map(([k, v]) => k + v)।\n\nসংক্ষিপ্ত রূপ: ভ্যারিয়েবলের নাম আর কী-এর নাম এক হলে { name: name }-এর বদলে { name } লেখা যায়। লেখা কমে এবং এটা খুব প্রচলিত।"
        ),
        LessonPage(
            title = "Prototypes: asking your parents",
            text = "Every object has a prototype, which is a fallback object. It works like asking your parents when you do not know something. If you do not have the answer, you ask them, and then their parents, and so on up the chain.\n\nWhen you read a property that the object does not have, JavaScript looks at its prototype, then the prototype's prototype, until it finds it or reaches the end.\n\nObject.create(parent) makes a new object whose prototype is parent. In the example, puppy has no speak of its own, so JavaScript finds it on dog.\n\nThis prototype chain is how inheritance works under the hood.",
            code = """
const dog = {
  name: "Rex",
  speak() { return this.name + " says woof"; }
};
const puppy = Object.create(dog);
puppy.name = "Bit";
console.log(puppy.speak());
// Output: Bit says woof
console.log(Object.getPrototypeOf(puppy) === dog);
// Output: true
console.log(puppy.hasOwnProperty("speak"), "speak" in puppy);
// Output: false true
""".trimIndent(),
            titleBn = "প্রোটোটাইপ (prototype): বাবা-মাকে জিজ্ঞেস করা",
            textBn = "প্রতিটি অবজেক্টের একটি প্রোটোটাইপ আছে, যেটা একটি বিকল্প অবজেক্ট। কিছু না জানলে তুমি যেমন বাবা-মাকে জিজ্ঞেস করো, তারপর তাঁদের বাবা-মাকে, এও তেমনই।\n\nঅবজেক্টে নেই এমন প্রপার্টি পড়তে গেলে JavaScript প্রোটোটাইপে দেখে, তারপর প্রোটোটাইপের প্রোটোটাইপে দেখে, যতক্ষণ না খুঁজে পায় বা শেষ মাথায় পৌঁছায়।\n\nObject.create(parent) এমন নতুন অবজেক্ট বানায়, যার প্রোটোটাইপ parent। উদাহরণে puppy-র নিজের কোনো speak নেই, তাই JavaScript সেটা dog-এ খুঁজে পায়।\n\nএই প্রোটোটাইপ শৃঙ্খলই আড়ালে ইনহেরিটেন্সের কাজ করে।"
        ),
        LessonPage(
            title = "Optional chaining and ??",
            text = "Reading a property of undefined crashes the program. Optional chaining a?.b stops safely: if a is undefined or null, the whole expression becomes undefined instead of an error.\n\nThe ?? operator gives a default value only when the left side is null or undefined. Compare it with ||, which replaces ANY falsy value. For port 0, port || 8080 wrongly gives 8080, but port ?? 8080 correctly keeps 0.\n\nUse ?? when 0, an empty string or false are real, valid answers.",
            code = """
const cfg = { port: 0 };
console.log(cfg.host?.length);
// Output: undefined
console.log(cfg.port || 8080);
// Output: 8080
console.log(cfg.port ?? 8080);
// Output: 0
console.log(0 || "x", 0 ?? "x");
// Output: x 0
""".trimIndent(),
            titleBn = "অপশনাল চেইনিং আর ??",
            textBn = "undefined-এর প্রপার্টি পড়তে গেলে প্রোগ্রাম ক্র্যাশ করে। অপশনাল চেইনিং a?.b নিরাপদে থামে: a undefined বা null হলে পুরো এক্সপ্রেশন এররের বদলে undefined হয়ে যায়।\n\n?? অপারেটর ডিফল্ট মান দেয় শুধু তখনই, যখন বাঁ দিকটা null বা undefined। এটাকে || এর সঙ্গে তুলনা করো, যেটা যেকোনো falsy মান বদলে দেয়। port 0 হলে port || 8080 ভুলভাবে 8080 দেয়, কিন্তু port ?? 8080 ঠিকভাবে 0 রাখে।\n\n0, খালি স্ট্রিং বা false যখন সঠিক বৈধ উত্তর, তখন ?? ব্যবহার করো।"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Common mistakes:\n\n1. Pulling a method out of its object and calling it alone: const f = dog.speak; f() loses this, because there is nothing before the dot.\n2. Using an arrow function for a method that needs this.\n3. Confusing own properties with inherited ones. hasOwnProperty checks only the object itself, while the in operator checks the whole chain.\n4. Using || when 0 is a valid value.\n\nPractice idea: make a car object with brand and a describe() method that uses this. Then make electricCar with Object.create(car), set its own brand, and call describe(). Predict the output first.",
            code = """
const car = {
  brand: "Toyota",
  describe() { return "Car: " + this.brand; }
};
const ev = Object.create(car);
ev.brand = "Tesla";
console.log(car.describe());
console.log(ev.describe());
// Output: Car: Toyota
// Output: Car: Tesla
""".trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলন",
            textBn = "সাধারণ ভুলগুলো:\n\n১. অবজেক্ট থেকে মেথড বের করে একা ডাকা: const f = dog.speak; f() করলে this হারিয়ে যায়, কারণ ডটের আগে কিছুই নেই।\n২. this দরকার এমন মেথডে অ্যারো ফাংশন ব্যবহার করা।\n৩. নিজস্ব প্রপার্টি আর উত্তরাধিকারে পাওয়া প্রপার্টি গুলিয়ে ফেলা। hasOwnProperty শুধু অবজেক্টটিকেই দেখে, আর in অপারেটর পুরো শৃঙ্খল দেখে।\n৪. 0 বৈধ মান হলেও || ব্যবহার করা।\n\nঅনুশীলনের আইডিয়া: brand আর this ব্যবহার করা একটি describe() মেথড সহ car অবজেক্ট বানাও। তারপর Object.create(car) দিয়ে ev বানিয়ে নিজের brand বসাও আর describe() ডাকো। আগে আউটপুট অনুমান করো।"
        )
    ),

    "Classes & Inheritance" to listOf(
        LessonPage(
            title = "A class is a cookie cutter",
            text = "A class is a template for making objects, like a cookie cutter. The cutter is the class, and every cookie you press out is an object, also called an instance.\n\nYou write class Name { }. Inside, the special constructor method runs automatically when you create an object with new. It sets up the fields on this.\n\nOther methods in the class body are shared by every instance. You call them with a dot: p.greet().\n\nWithout classes you would copy-paste the same object shape again and again. With a class, you describe it once.",
            code = """
class Person {
  constructor(name) { this.name = name; }
  greet() { return "Hi, I am " + this.name; }
}
const p = new Person("Sam");
const q = new Person("Ann");
console.log(p.greet());
console.log(q.greet());
// Output: Hi, I am Sam
// Output: Hi, I am Ann
""".trimIndent(),
            titleBn = "ক্লাস হলো কুকি কাটার",
            textBn = "ক্লাস (class) হলো অবজেক্ট বানানোর ছাঁচ, যেন কুকি কাটার। কাটারটা হলো ক্লাস, আর তা দিয়ে চেপে বানানো প্রতিটি কুকি হলো একটি অবজেক্ট, যাকে ইনস্ট্যান্স (instance)-ও বলে।\n\nclass Name { } লিখে ক্লাস বানাও। ভেতরে বিশেষ constructor মেথড new দিয়ে অবজেক্ট বানালেই নিজে নিজে চলে। এটা this-এর ওপর ফিল্ড বসায়।\n\nক্লাসের বডির অন্য মেথডগুলো সব ইনস্ট্যান্স ভাগ করে নেয়। ডট দিয়ে ডাকো: p.greet()।\n\nক্লাস না থাকলে একই অবজেক্টের গড়ন বারবার কপি-পেস্ট করতে হতো। ক্লাসে একবার বর্ণনা করলেই হয়।"
        ),
        LessonPage(
            title = "Inheritance with extends",
            text = "A subclass is a fancier cutter built on top of a basic one. It gets everything from the parent class and can add or change things.\n\nWrite class Dog extends Animal. Now every Dog has the Animal methods too.\n\nIf the subclass has its own constructor, it MUST call super(...) first. super runs the parent constructor, which creates the object. Only after that can you use this.\n\nInside a method, super.speak() calls the parent's version, so you can extend the behaviour instead of replacing it.",
            code = """
class Animal {
  constructor(name) { this.name = name; }
  speak() { return this.name + " makes a sound"; }
}
class Dog extends Animal {
  speak() { return super.speak() + ": woof"; }
}
const d = new Dog("Rex");
console.log(d.speak());
console.log(d instanceof Animal);
// Output: Rex makes a sound: woof
// Output: true
""".trimIndent(),
            titleBn = "extends দিয়ে ইনহেরিটেন্স",
            textBn = "সাবক্লাস (subclass) হলো সাধারণ কাটারের ওপর বানানো আরও সুন্দর কাটার। সে প্যারেন্ট ক্লাসের সবকিছু পায় আর নতুন কিছু যোগ বা বদল করতে পারে।\n\nclass Dog extends Animal লেখো। এখন প্রতিটি Dog-এ Animal-এর মেথডও আছে।\n\nসাবক্লাসের নিজস্ব constructor থাকলে সবার আগে super(...) ডাকতেই হবে। super প্যারেন্টের constructor চালায়, যা অবজেক্ট তৈরি করে। এরপরেই শুধু this ব্যবহার করা যায়।\n\nমেথডের ভেতরে super.speak() প্যারেন্টের সংস্করণ ডাকে, ফলে আচরণ পুরো বদলে না দিয়ে বাড়ানো যায়।"
        ),
        LessonPage(
            title = "static, private and getters",
            text = "static members belong to the class itself, not to its objects. You call them on the class: Dog.kind(). A static counter can count how many objects were created.\n\nFields starting with # are private. Only code inside the class can touch them. Outside access is a syntax error. That protects your data.\n\nget and set define properties that run code. A getter looks like a normal property, c.value, but runs a function behind the scenes.\n\nIn the example, two inc() calls make the private count 2, and the getter reads it safely.",
            code = """
class Counter {
  static made = 0;
  #count = 0;
  constructor() { Counter.made++; }
  inc() { this.#count++; }
  get value() { return this.#count; }
}
const c = new Counter();
c.inc(); c.inc();
console.log(c.value, Counter.made);
// Output: 2 1
""".trimIndent(),
            titleBn = "static, প্রাইভেট আর getter",
            textBn = "static সদস্য ক্লাসের নিজের, অবজেক্টগুলোর নয়। এদের ক্লাসের ওপর ডাকতে হয়: Dog.kind()। static কাউন্টার দিয়ে গোনা যায় কতগুলো অবজেক্ট বানানো হয়েছে।\n\n# দিয়ে শুরু হওয়া ফিল্ড প্রাইভেট (private)। শুধু ক্লাসের ভেতরের কোড এদের ছুঁতে পারে। বাইরে থেকে ধরতে গেলে সিনট্যাক্স এরর হয়। এতে তোমার ডেটা সুরক্ষিত থাকে।\n\nget আর set এমন প্রপার্টি বানায় যা কোড চালায়। getter দেখতে সাধারণ প্রপার্টির মতো, c.value, কিন্তু আড়ালে একটি ফাংশন চালায়।\n\nউদাহরণে inc() দুবার ডাকলে প্রাইভেট count হয় 2, আর getter তা নিরাপদে পড়ে।"
        ),
        LessonPage(
            title = "Common mistakes",
            text = "Mistake 1: forgetting super() in a subclass constructor. You get a ReferenceError the moment you touch this.\n\nMistake 2: forgetting new. Without it, the constructor does not run correctly and you get an error.\n\nMistake 3: forgetting this. Inside a method, writing name alone means a variable, not the field. Write this.name.\n\nMistake 4: adding commas between methods in a class body. Class methods are not separated by commas.\n\nGood to know: a class is really a special kind of function, so typeof class {} gives \"function\". Prototypes still work underneath.",
            code = """
class A {}
class B extends A {
  constructor() {
    super();
    this.x = 1;
  }
}
console.log(new B().x);
// Output: 1
console.log(typeof class {});
// Output: function
""".trimIndent(),
            titleBn = "সাধারণ ভুলগুলো",
            textBn = "ভুল ১: সাবক্লাসের constructor-এ super() ভুলে যাওয়া। this ছোঁয়ার মুহূর্তেই ReferenceError আসে।\n\nভুল ২: new লিখতে ভুলে যাওয়া। এটা ছাড়া constructor ঠিকমতো চলে না, এরর আসে।\n\nভুল ৩: this ভুলে যাওয়া। মেথডের ভেতরে শুধু name লিখলে সেটা ভ্যারিয়েবল বোঝায়, ফিল্ড নয়। this.name লেখো।\n\nভুল ৪: ক্লাসের বডিতে মেথডের মাঝে কমা দেওয়া। ক্লাসের মেথড কমা দিয়ে আলাদা করা হয় না।\n\nজেনে রাখো: ক্লাস আসলে একরকম ফাংশন, তাই typeof class {} দেয় \"function\"। নিচে প্রোটোটাইপ এখনো কাজ করে।"
        ),
        LessonPage(
            title = "Recap and practice",
            text = "Quick recap:\n\n1. class is a template, new makes an object from it.\n2. constructor sets up the fields on this.\n3. extends builds a subclass, and super() must come first in its constructor.\n4. static belongs to the class, # makes a field private.\n\nPractice idea: write a class BankAccount with a private #balance, a deposit(amount) method, and a getter balance. Then write SavingsAccount extends BankAccount with an addInterest method. Create one, deposit 100, and print the balance.",
            code = """
class BankAccount {
  #balance = 0;
  deposit(amount) { this.#balance += amount; }
  get balance() { return this.#balance; }
}
class Savings extends BankAccount {
  addInterest() { this.deposit(this.balance * 0.1); }
}
const s = new Savings();
s.deposit(100);
s.addInterest();
console.log(s.balance);
// Output: 110
""".trimIndent(),
            titleBn = "সারসংক্ষেপ ও অনুশীলন",
            textBn = "দ্রুত মনে করি:\n\n১. class হলো ছাঁচ, new তা থেকে অবজেক্ট বানায়।\n২. constructor this-এর ওপর ফিল্ড বসায়।\n৩. extends সাবক্লাস বানায়, আর তার constructor-এ super() সবার আগে আসতে হবে।\n৪. static ক্লাসের নিজের, # ফিল্ডকে প্রাইভেট করে।\n\nঅনুশীলনের আইডিয়া: প্রাইভেট #balance, deposit(amount) মেথড আর balance getter সহ BankAccount ক্লাস লেখো। তারপর BankAccount থেকে extends করে addInterest মেথড সহ SavingsAccount লেখো। একটি বানিয়ে 100 জমা দাও আর balance ছাপাও।"
        )
    ),

    "Modules & npm" to listOf(
        LessonPage(
            title = "Why split code into files?",
            text = "Imagine keeping every tool you own in one giant box. Finding a screwdriver would be painful. Modules are separate toolboxes: each file keeps its own tools, and you carry over only the ones you need.\n\nBy default, a file's variables are private to that file. To share something, you export it. Another file then brings it in with import.\n\nSplitting code into modules keeps files short, avoids name clashes between files, and lets you reuse the same code in many projects.",
            code = """
// math.js
export const add = (a, b) => a + b;

// main.js
import { add } from "./math.js";
console.log(add(2, 3));
// Output: 5
""".trimIndent(),
            titleBn = "কোড ফাইলে ভাগ করব কেন?",
            textBn = "ভাবো, তোমার সব যন্ত্রপাতি একটি বিশাল বাক্সে রাখা। স্ক্রুড্রাইভার খুঁজে পাওয়া কষ্টের হবে। মডিউল (module) হলো আলাদা আলাদা টুলবক্স: প্রতিটি ফাইল তার নিজের টুল রাখে, আর তুমি শুধু দরকারিগুলো সঙ্গে নাও।\n\nডিফল্টভাবে ফাইলের ভ্যারিয়েবল সেই ফাইলের ভেতরেই থাকে। কিছু শেয়ার করতে export করতে হয়। অন্য ফাইল তখন import দিয়ে তা আনে।\n\nকোডকে মডিউলে ভাগ করলে ফাইল ছোট থাকে, ফাইলগুলোর মধ্যে নামের সংঘাত হয় না, আর একই কোড অনেক প্রজেক্টে আবার ব্যবহার করা যায়।"
        ),
        LessonPage(
            title = "Named and default exports",
            text = "There are two kinds of export.\n\nNamed exports: a file can have many. You import them with curly braces and the exact name: import { add, sub } from \"./math.js\".\n\nDefault export: a file can have only one, written export default. You import it WITHOUT braces and can give it any name you like: import square from \"./math.js\".\n\nYou can use both together: import square, { add } from \"./math.js\".\n\nImports are live: if the exporting file changes its exported variable, the importer sees the new value.",
            code = """
// math.js
export const add = (a, b) => a + b;
export default function square(n) { return n * n; }

// main.js
import square, { add } from "./math.js";
console.log(add(2, 3));
console.log(square(4));
// Output: 5
// Output: 16
""".trimIndent(),
            titleBn = "নামযুক্ত আর ডিফল্ট export",
            textBn = "export দুই রকম।\n\nনামযুক্ত (named) export: একটি ফাইলে অনেকগুলো থাকতে পারে। কোঁকড়া বন্ধনী আর হুবহু নাম দিয়ে import করতে হয়: import { add, sub } from \"./math.js\"।\n\nডিফল্ট export: একটি ফাইলে মাত্র একটাই থাকতে পারে, লেখা হয় export default। বন্ধনী ছাড়াই import করা হয় আর তুমি যেকোনো নাম দিতে পারো: import square from \"./math.js\"।\n\nদুটো একসঙ্গেও ব্যবহার করা যায়: import square, { add } from \"./math.js\"।\n\nImport লাইভ: রপ্তানিকারী ফাইল তার export করা ভ্যারিয়েবল বদলালে import করা ফাইল নতুন মান দেখে।"
        ),
        LessonPage(
            title = "Running modules in browser and Node",
            text = "Modules need to be switched on.\n\nIn the browser, add type=\"module\" to the script tag: <script type=\"module\" src=\"main.js\"></script>. Paths must start with ./ or ../ and include the .js ending.\n\nIn Node.js, either use the .mjs file extension or add \"type\": \"module\" to package.json.\n\nYou may also meet older Node code that uses require() and module.exports. That style is called CommonJS. New code uses import and export, so learn those first.",
            code = """
// index.html
// <script type="module" src="main.js"></script>

// package.json (for Node)
// { "type": "module" }

// run in terminal
// node main.js
""".trimIndent(),
            titleBn = "ব্রাউজার আর Node-এ মডিউল চালানো",
            textBn = "মডিউল চালু করে নিতে হয়।\n\nব্রাউজারে script ট্যাগে type=\"module\" যোগ করো: <script type=\"module\" src=\"main.js\"></script>। পাথ ./ বা ../ দিয়ে শুরু হতে হবে আর শেষে .js থাকতে হবে।\n\nNode.js-এ হয় .mjs ফাইল এক্সটেনশন ব্যবহার করো, নয়তো package.json-এ \"type\": \"module\" যোগ করো।\n\nপুরনো Node কোডে require() আর module.exports দেখতে পাবে। এই স্টাইলকে CommonJS বলে। নতুন কোডে import আর export ব্যবহার হয়, তাই আগে সেগুলোই শেখো।"
        ),
        LessonPage(
            title = "npm: the hardware store",
            text = "npm (Node Package Manager) is a giant hardware store where other people share ready-made tools, called packages.\n\nnpm init -y creates package.json, a file that records your project and its dependencies. npm install lodash downloads the package into a folder called node_modules and writes it into package.json. Running npm install with no name restores everything listed in package.json.\n\nThe scripts section lets you make shortcuts such as npm start or npm test.\n\nDo not commit node_modules to git. It is huge and can be rebuilt. Commit package.json instead.",
            code = """
// run these in the terminal
// npm init -y
// npm install lodash
// npm install
// npm start

// package.json (part)
// { "scripts": { "start": "node main.js" } }
""".trimIndent(),
            titleBn = "npm: যন্ত্রপাতির দোকান",
            textBn = "npm (Node Package Manager) একটি বিশাল যন্ত্রপাতির দোকান, যেখানে অন্যরা তৈরি করা টুল শেয়ার করে। এই টুলগুলোকে প্যাকেজ (package) বলে।\n\nnpm init -y package.json বানায়, যে ফাইলে তোমার প্রজেক্ট আর তার ডিপেন্ডেন্সির তথ্য থাকে। npm install lodash প্যাকেজটি node_modules ফোল্ডারে নামায় আর package.json-এ লিখে রাখে। নাম ছাড়া npm install চালালে package.json-এর সবকিছু আবার নামানো হয়।\n\nscripts অংশে npm start বা npm test-এর মতো শর্টকাট বানানো যায়।\n\nnode_modules git-এ কমিট কোরো না। এটা বিশাল, আর আবার বানিয়ে নেওয়া যায়। তার বদলে package.json কমিট করো।"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Common mistakes:\n\n1. Using braces for a default import, or leaving them out for a named import.\n2. Forgetting ./ at the start of the path, so JavaScript looks for a package instead of your file.\n3. Forgetting type=\"module\", which gives the error 'Cannot use import statement outside a module'.\n4. Committing node_modules.\n\nPractice idea: create greet.js with a named export sayHi(name) and a default export called shout(text). In main.js import both and print their results. Then run npm init -y and read the package.json that appears.",
            code = """
// greet.js
export const sayHi = name => "Hi " + name;
export default text => text.toUpperCase() + "!";

// main.js
import shout, { sayHi } from "./greet.js";
console.log(sayHi("Sam"));
console.log(shout("hello"));
// Output: Hi Sam
// Output: HELLO!
""".trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলন",
            textBn = "সাধারণ ভুলগুলো:\n\n১. ডিফল্ট import-এ বন্ধনী দেওয়া, অথবা নামযুক্ত import-এ বন্ধনী না দেওয়া।\n২. পাথের শুরুতে ./ ভুলে যাওয়া, ফলে JavaScript তোমার ফাইলের বদলে প্যাকেজ খোঁজে।\n৩. type=\"module\" ভুলে যাওয়া, যার ফলে 'Cannot use import statement outside a module' এরর আসে।\n৪. node_modules কমিট করা।\n\nঅনুশীলনের আইডিয়া: greet.js বানাও, যাতে sayHi(name) নামে একটি named export আর shout(text) নামে একটি default export থাকে। main.js-এ দুটোই import করে ফলাফল ছাপাও। তারপর npm init -y চালিয়ে যে package.json তৈরি হলো সেটা পড়ো।"
        )
    )
)
