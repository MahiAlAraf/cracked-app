package com.cracked.app

internal val PAGES_JS_1: Map<String, List<LessonPage>> = mapOf(
    "Variables & Console" to listOf(
        LessonPage(
            title = "What is a variable?",
            text = "A variable is a labelled box where your program keeps a value. Imagine a jar in your kitchen with a sticky label 'sugar'. Whenever you need sugar, you look for the label instead of remembering where the sugar is.\n\nIn JavaScript you create a variable with a keyword, a name, and a value. The name is the label. The value is what is inside the jar.\n\nThe console is a window where your program can write messages. console.log(something) prints that something so you can see what your code is doing. It is the best friend of every beginner.",
            code = """
let city = "Dhaka";
console.log(city);
// Output: Dhaka
""".trimIndent(),
            titleBn = "ভ্যারিয়েবল (variable) কী?",
            textBn = "ভ্যারিয়েবল হলো একটি নাম লেখা বাক্স, যেখানে প্রোগ্রাম কোনো মান জমা রাখে। ভাবো, রান্নাঘরে একটি বয়ামে 'চিনি' লেখা স্টিকার লাগানো আছে। চিনি লাগলে তুমি স্টিকার দেখে বয়াম খুঁজে নাও, চিনি কোথায় আছে মনে রাখতে হয় না।\n\nJavaScript-এ ভ্যারিয়েবল বানাতে একটি কিওয়ার্ড (keyword), একটি নাম আর একটি মান লাগে। নামটা হলো স্টিকার, মানটা হলো বয়ামের ভেতরের জিনিস।\n\nকনসোল (console) হলো একটি জানালা, যেখানে প্রোগ্রাম বার্তা লিখতে পারে। console.log(কিছু) লিখলে সেই জিনিসটা পর্দায় দেখা যায়। নতুনদের সবচেয়ে ভালো বন্ধু এটাই।"
        ),
        LessonPage(
            title = "const and let",
            text = "JavaScript gives you two good keywords. Use const when the label will always stay on the same value. Use let when the value may change later.\n\nThink of const as a label glued permanently on the jar, and let as a sticky note you can peel off and move.\n\nIf you try to give a new value to a const, JavaScript stops with an error. That is useful: it protects values that must not change.\n\nThere is also an old keyword, var. It still works but has confusing rules, so modern code avoids it. Start with const, and switch to let only when you really need to change the value.",
            code = """
const name = "Sam";
let score = 10;
score = score + 5;
console.log(name, score);
// Output: Sam 15
// name = "Ann";  // Error: Assignment to constant variable
""".trimIndent(),
            titleBn = "const আর let",
            textBn = "JavaScript-এ দুটি ভালো কিওয়ার্ড আছে। যে মান কখনো বদলাবে না, তার জন্য const ব্যবহার করো। যে মান পরে বদলাতে পারে, তার জন্য let ব্যবহার করো।\n\nভাবো, const হলো বয়ামে স্থায়ীভাবে আঠা দিয়ে লাগানো লেবেল, আর let হলো স্টিকি নোট, যেটা খুলে অন্য বয়ামে লাগানো যায়।\n\nconst-এ নতুন মান দিতে গেলে JavaScript এরর (error) দেখিয়ে থেমে যায়। এটা ভালো, কারণ যে মান বদলানো উচিত নয় তা সুরক্ষিত থাকে।\n\nপুরনো একটি কিওয়ার্ড var আছে। সেটা কাজ করে, কিন্তু তার নিয়ম গোলমেলে, তাই আধুনিক কোডে এড়িয়ে চলা হয়। প্রথমে const দিয়ে শুরু করো, মান বদলানোর দরকার হলে তবেই let নাও।"
        ),
        LessonPage(
            title = "Numbers, text and joining",
            text = "Values come in types. A number like 42 is used for maths. Text goes inside quotes, like \"hello\", and is called a string.\n\nThe + sign adds two numbers, but with text it joins them. Joining text is called concatenation.\n\nWhat happens when you mix a string and a number? JavaScript turns the number into text and joins them. So \"5\" + 2 gives \"52\", not 7. The * sign works differently: it always does maths, so \"3\" * \"4\" gives 12.\n\nTip: console.log can take many values separated by commas, and it prints them with spaces between.",
            code = """
console.log(5 + 2);
console.log("5" + 2);
console.log("3" * "4");
console.log("Hi " + "Sam");
// Output: 7
// Output: 52
// Output: 12
// Output: Hi Sam
""".trimIndent(),
            titleBn = "সংখ্যা, টেক্সট আর জোড়া লাগানো",
            textBn = "মানের আলাদা আলাদা ধরন (type) থাকে। 42-এর মতো সংখ্যা হিসাবের জন্য ব্যবহার হয়। লেখা বা টেক্সট কোটেশনের ভেতরে থাকে, যেমন \"hello\", একে স্ট্রিং (string) বলে।\n\n+ চিহ্ন সংখ্যায় যোগ করে, কিন্তু টেক্সটে জোড়া লাগায়। টেক্সট জোড়া লাগানোকে কনক্যাটেনেশন (concatenation) বলে।\n\nস্ট্রিং আর সংখ্যা মিশালে কী হয়? JavaScript সংখ্যাটাকে টেক্সট বানিয়ে জোড়া লাগায়। তাই \"5\" + 2 হয় \"52\", ৭ নয়। কিন্তু * চিহ্ন সবসময় অঙ্ক কষে, তাই \"3\" * \"4\" হয় 12।\n\nটিপস: console.log-এ কমা দিয়ে অনেক মান দেওয়া যায়, মাঝখানে ফাঁকা দিয়ে ছাপা হয়।"
        ),
        LessonPage(
            title = "Common mistakes",
            text = "Mistake 1: changing a const. If you wrote const but later need to change the value, use let instead.\n\nMistake 2: thinking const freezes everything. const only stops you from giving the name a NEW value. If the box holds an array, you can still add items to that array.\n\nMistake 3: forgetting that numbers are copied. If you write let y = x and then change y, x stays the same.\n\nMistake 4: expecting 3 + 4 + \"5\" to behave like \"3\" + 4 + 5. JavaScript works left to right: 7 then \"75\" for the first, and \"345\" for the second.",
            code = """
const arr = [1];
arr.push(2);
console.log(arr.length);
// Output: 2
let x = 5;
let y = x;
y = y + 1;
console.log(x, y);
// Output: 5 6
""".trimIndent(),
            titleBn = "সাধারণ ভুলগুলো",
            textBn = "ভুল ১: const বদলাতে চাওয়া। মান পরে বদলাতে হলে শুরুতেই let লেখো।\n\nভুল ২: ভাবা যে const সবকিছু জমিয়ে দেয়। const শুধু নামকে নতুন মান দিতে দেয় না। বাক্সের ভেতরে অ্যারে থাকলে সেই অ্যারেতে নতুন আইটেম যোগ করা যায়।\n\nভুল ৩: ভুলে যাওয়া যে সংখ্যা কপি হয়ে যায়। let y = x লিখে y বদলালে x আগের মতোই থাকে।\n\nভুল ৪: ভাবা যে 3 + 4 + \"5\" আর \"3\" + 4 + 5 একই রকম হবে। JavaScript বাঁ দিক থেকে ডান দিকে কাজ করে। প্রথমটায় আগে 7, তারপর \"75\" হয়। দ্বিতীয়টায় হয় \"345\"।"
        ),
        LessonPage(
            title = "Recap and practice",
            text = "Quick recap:\n\n1. A variable is a labelled box for a value.\n2. const for values that never change, let for values that do.\n3. console.log prints values so you can see them.\n4. + adds numbers but joins text.\n\nPractice idea: make a const called myName with your name, and a let called age. Print both with console.log. Then add 1 to age and print again. Finally try to change myName and read the error message carefully. Reading errors is a real skill, and the message usually tells you exactly what went wrong.",
            code = """
const myName = "Araf";
let age = 19;
console.log(myName, age);
age = age + 1;
console.log(myName, age);
// Output: Araf 19
// Output: Araf 20
""".trimIndent(),
            titleBn = "সারসংক্ষেপ ও অনুশীলন",
            textBn = "দ্রুত মনে করি:\n\n১. ভ্যারিয়েবল হলো মান রাখার নাম লেখা বাক্স।\n২. যে মান বদলায় না তার জন্য const, যে মান বদলায় তার জন্য let।\n৩. console.log মান ছাপিয়ে দেখায়।\n৪. + সংখ্যায় যোগ করে, টেক্সটে জোড়া লাগায়।\n\nঅনুশীলনের আইডিয়া: তোমার নাম দিয়ে myName নামে একটি const আর age নামে একটি let বানাও। দুটোই console.log দিয়ে ছাপাও। তারপর age-এ 1 যোগ করে আবার ছাপাও। শেষে myName বদলানোর চেষ্টা করে এররের বার্তাটা মন দিয়ে পড়ো। এরর পড়তে পারা একটি আসল দক্ষতা, কারণ বার্তা সাধারণত ঠিক বলে দেয় কোথায় সমস্যা।"
        )
    ),

    "Control Flow & Loops" to listOf(
        LessonPage(
            title = "Making decisions with if",
            text = "Programs need to choose. Think about leaving home: if it is raining, take an umbrella, otherwise do not. Code does the same with if and else.\n\nYou write a condition inside round brackets. If the condition is true, the first block runs. If it is false, the else block runs instead.\n\nA condition is anything that becomes true or false, such as age >= 18 or score === 100. You can chain choices with else if.\n\nThe curly braces { } mark the block of code that belongs to the choice.",
            code = """
const temp = 35;
if (temp > 30) {
  console.log("Hot day");
} else {
  console.log("Nice day");
}
// Output: Hot day
""".trimIndent(),
            titleBn = "if দিয়ে সিদ্ধান্ত নেওয়া",
            textBn = "প্রোগ্রামকে মাঝে মাঝে বেছে নিতে হয়। ভাবো, বাইরে যাওয়ার সময় বৃষ্টি হলে ছাতা নাও, না হলে নাও না। কোডে এটাই করা হয় if আর else দিয়ে।\n\nগোল বন্ধনীর ভেতরে একটি শর্ত (condition) লেখো। শর্ত সত্য (true) হলে প্রথম ব্লক চলে। মিথ্যা (false) হলে else ব্লক চলে।\n\nশর্ত মানে এমন কিছু, যা true বা false হয়, যেমন age >= 18 বা score === 100। else if দিয়ে একাধিক বিকল্প যোগ করা যায়।\n\nকোঁকড়া বন্ধনী { } দেখায় কোন কোডটুকু ওই সিদ্ধান্তের অংশ।"
        ),
        LessonPage(
            title = "Comparing: === versus ==",
            text = "To compare values, JavaScript has two kinds of equals. The triple === checks the value AND the type. The double == is looser: it quietly converts types first.\n\nExample: 0 == \"\" is true because both are converted to the same thing. But 0 === \"\" is false because a number is not a string.\n\nThe loose version causes surprising bugs, so the safe habit is: always use === and !==.\n\nSome values count as false in a condition, and they are called falsy: 0, empty string, null, undefined and NaN. Almost everything else is truthy, even \"0\" and an empty array.",
            code = """
console.log(0 == "", 0 === "");
// Output: true false
console.log(5 === 5, 5 === "5");
// Output: true false
if ("0") console.log("truthy");
// Output: truthy
""".trimIndent(),
            titleBn = "তুলনা: === আর ==",
            textBn = "মান তুলনা করতে JavaScript-এ দুই রকম সমান চিহ্ন আছে। তিনটি === মান আর টাইপ (type) দুটোই মেলায়। দুটি == একটু ঢিলেঢালা, আগে চুপচাপ টাইপ বদলে নেয়।\n\nউদাহরণ: 0 == \"\" হয় true, কারণ দুটোই একই জিনিসে বদলে যায়। কিন্তু 0 === \"\" হয় false, কারণ সংখ্যা আর স্ট্রিং এক নয়।\n\nঢিলেঢালা তুলনা অদ্ভুত বাগ (bug) তৈরি করে, তাই নিরাপদ অভ্যাস হলো সবসময় === আর !== ব্যবহার করা।\n\nকিছু মান শর্তে false ধরা হয়, এদের বলে falsy: 0, খালি স্ট্রিং, null, undefined আর NaN। বাকি প্রায় সবই truthy, এমনকি \"0\" আর খালি অ্যারেও।"
        ),
        LessonPage(
            title = "Repeating with for and while",
            text = "A loop is like a washing machine cycle: it repeats the same steps until the timer says stop.\n\nA for loop has three parts: where to start, when to keep going, and how to step. In for (let i = 0; i < 3; i++), i starts at 0, keeps going while i is less than 3, and adds 1 each round.\n\nA while loop is simpler: it repeats while its condition stays true. Be careful: if the condition never becomes false, the loop runs forever and your program hangs.\n\nThe symbol % gives the remainder after division, so i % 2 === 0 means 'i is even'.",
            code = """
for (let i = 0; i < 3; i++) {
  console.log(i % 2 === 0 ? "even" : "odd");
}
// Output: even
// Output: odd
// Output: even
let n = 0;
while (n < 3) { n++; }
console.log(n);
// Output: 3
""".trimIndent(),
            titleBn = "for আর while দিয়ে পুনরাবৃত্তি",
            textBn = "লুপ (loop) হলো ওয়াশিং মেশিনের চক্রের মতো: টাইমার থামতে না বলা পর্যন্ত একই ধাপ বারবার করে।\n\nfor লুপের তিনটি অংশ: কোথা থেকে শুরু, কখন পর্যন্ত চলবে, আর প্রতিবার কতটা এগোবে। for (let i = 0; i < 3; i++)-এ i শুরু হয় 0 থেকে, i ছোট থাকা পর্যন্ত চলে, আর প্রতিবার 1 বাড়ে।\n\nwhile লুপ আরও সহজ: শর্ত সত্য থাকা পর্যন্ত চলে। সাবধান: শর্ত কখনো false না হলে লুপ চিরকাল চলে আর প্রোগ্রাম আটকে যায়।\n\n% চিহ্ন ভাগশেষ দেয়, তাই i % 2 === 0 মানে 'i জোড় সংখ্যা'।"
        ),
        LessonPage(
            title = "break, continue and tracing a loop",
            text = "Two keywords control a loop from the inside. break leaves the loop at once. continue skips the rest of this round and jumps to the next one.\n\nThe best way to understand a loop is to trace it, round by round, like a detective writing down every step.\n\nIn the example, s starts at 0. Round i=1: s becomes 1. Round i=2: s becomes 3. Round i=3: continue skips the adding, s stays 3. Round i=4: s becomes 7. The loop ends and prints 7.\n\nTracing with pen and paper is the fastest way to find loop bugs.",
            code = """
let s = 0;
for (let i = 1; i <= 4; i++) {
  if (i === 3) continue;
  s += i;
}
console.log(s);
// Output: 7
""".trimIndent(),
            titleBn = "break, continue আর লুপ ট্রেস করা",
            textBn = "দুটি কিওয়ার্ড লুপকে ভেতর থেকে নিয়ন্ত্রণ করে। break সঙ্গে সঙ্গে লুপ থেকে বেরিয়ে যায়। continue এই পাকের বাকি অংশ বাদ দিয়ে সরাসরি পরের পাকে চলে যায়।\n\nলুপ বোঝার সেরা উপায় হলো ট্রেস (trace) করা, অর্থাৎ গোয়েন্দার মতো প্রতিটি ধাপ লিখে চলা।\n\nউদাহরণে s শুরুতে 0। i=1 হলে s হয় 1। i=2 হলে s হয় 3। i=3 হলে continue যোগ করা বাদ দেয়, s থাকে 3। i=4 হলে s হয় 7। লুপ শেষ হয়ে 7 ছাপে।\n\nকাগজ-কলমে ট্রেস করলে লুপের বাগ সবচেয়ে দ্রুত ধরা পড়ে।"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Common mistakes:\n\n1. Writing = (assign) instead of === (compare) inside an if.\n2. Forgetting to change the variable in a while loop, so it never stops.\n3. Off-by-one errors: i <= 3 runs one more time than i < 3.\n4. Using == and being surprised by type conversion.\n\nPractice idea: write a for loop that prints the numbers 1 to 10, but prints \"skip\" for multiples of 3. Trace the first four rounds on paper before you run it. Then change it to stop completely with break when it reaches 8.",
            code = """
for (let i = 1; i <= 5; i++) {
  if (i % 3 === 0) {
    console.log("skip");
  } else {
    console.log(i);
  }
}
// Output: 1, 2, skip, 4, 5 (one per line)
""".trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলন",
            textBn = "সাধারণ ভুলগুলো:\n\n১. if-এর ভেতরে তুলনার জন্য === না লিখে = (মান বসানো) লিখে ফেলা।\n২. while লুপে ভ্যারিয়েবল বদলাতে ভুলে যাওয়া, ফলে লুপ আর থামে না।\n৩. এক ঘর এদিক-ওদিক ভুল (off-by-one): i <= 3 লিখলে i < 3-এর চেয়ে একবার বেশি চলে।\n৪. == ব্যবহার করে টাইপ বদলের কারণে অবাক হওয়া।\n\nঅনুশীলনের আইডিয়া: একটি for লুপ লেখো, যেটা 1 থেকে 10 ছাপে, কিন্তু 3-এর গুণিতকের জায়গায় \"skip\" ছাপে। চালানোর আগে কাগজে প্রথম চার পাক ট্রেস করো। তারপর 8-এ পৌঁছালে break দিয়ে পুরো লুপ থামিয়ে দাও।"
        )
    ),

    "Arrays & Objects" to listOf(
        LessonPage(
            title = "Arrays: a row of lockers",
            text = "An array is a list of values kept in order, like a row of numbered lockers in a school. Each locker has a position number called an index, and counting starts from 0, not 1.\n\nYou create an array with square brackets and commas. To open a locker, write the array name and the index in brackets: nums[0] is the first item.\n\nThe length property tells you how many items there are. The last item is always at position length - 1.\n\nArrays can hold anything: numbers, text, even other arrays.",
            code = """
const nums = [10, 20, 30];
console.log(nums[0]);
console.log(nums[2]);
console.log(nums.length);
// Output: 10
// Output: 30
// Output: 3
""".trimIndent(),
            titleBn = "অ্যারে: সারি সারি লকার",
            textBn = "অ্যারে (array) হলো ক্রম মেনে সাজানো মানের তালিকা, ঠিক স্কুলের নম্বর দেওয়া লকারের সারির মতো। প্রতিটি লকারের একটি অবস্থান নম্বর আছে, যাকে ইনডেক্স (index) বলে। গোনা শুরু হয় 0 থেকে, 1 থেকে নয়।\n\nবর্গ বন্ধনী আর কমা দিয়ে অ্যারে বানানো হয়। লকার খুলতে অ্যারের নামের পরে বন্ধনীতে ইনডেক্স লেখো: nums[0] মানে প্রথম আইটেম।\n\nlength দিয়ে জানা যায় কতগুলো আইটেম আছে। শেষ আইটেম সবসময় length - 1 অবস্থানে থাকে।\n\nঅ্যারেতে যেকোনো কিছু রাখা যায়: সংখ্যা, টেক্সট, এমনকি আরেকটি অ্যারেও।"
        ),
        LessonPage(
            title = "Changing arrays",
            text = "Arrays are not frozen. You can add and remove items with methods.\n\npush adds to the end. pop removes the last item. unshift adds to the front. shift removes the first item. slice(start, end) copies a piece into a new array and leaves the original alone.\n\nTrace this: [3, 1, 2], pop removes 2 giving [3, 1], then shift removes 3 giving [1].\n\nImportant: const b = a does NOT copy the array. Both names point to the same locker row, so a push through b is visible through a.",
            code = """
const a = [3, 1, 2];
a.push(9);
console.log(a);
// Output: [ 3, 1, 2, 9 ]
a.pop();
a.shift();
console.log(a);
// Output: [ 1, 2 ]
console.log(a.slice(0, 1));
// Output: [ 1 ]
""".trimIndent(),
            titleBn = "অ্যারে বদলানো",
            textBn = "অ্যারে জমাট নয়। মেথড (method) দিয়ে আইটেম যোগ আর বাদ দেওয়া যায়।\n\npush শেষে যোগ করে। pop শেষের আইটেম সরায়। unshift শুরুতে যোগ করে। shift প্রথম আইটেম সরায়। slice(start, end) একটি অংশের কপি দিয়ে নতুন অ্যারে বানায়, আসলটা অক্ষত থাকে।\n\nট্রেস করো: [3, 1, 2]-এ pop করলে 2 যায়, হয় [3, 1]। তারপর shift করলে 3 যায়, হয় [1]।\n\nগুরুত্বপূর্ণ: const b = a লিখলে অ্যারের কপি হয় না। দুটি নামই একই লকারের সারি দেখায়, তাই b দিয়ে push করলে a-তেও সেটা দেখা যায়।"
        ),
        LessonPage(
            title = "Objects: labelled drawers",
            text = "An object stores information under names instead of numbers. Think of a cabinet with labelled drawers: 'name', 'age', 'city'. Each label is called a key, and what is inside is the value.\n\nYou write an object with curly braces and key: value pairs. To open a drawer, use a dot: user.name, or brackets with text: user[\"age\"].\n\nYou can add or change a drawer any time: user.city = \"Dhaka\".\n\nIf you ask for a drawer that does not exist, you do not get an error. You get the special value undefined.",
            code = """
const user = { name: "Sam", age: 20 };
console.log(user.name, user["age"]);
// Output: Sam 20
user.city = "Dhaka";
console.log(user.city);
// Output: Dhaka
console.log(user.phone);
// Output: undefined
""".trimIndent(),
            titleBn = "অবজেক্ট: লেবেল লাগানো ড্রয়ার",
            textBn = "অবজেক্ট (object) তথ্য রাখে নম্বর দিয়ে নয়, নাম দিয়ে। ভাবো একটি আলমারি, যার ড্রয়ারে লেবেল লাগানো: 'name', 'age', 'city'। প্রতিটি লেবেলকে কী (key) বলে, আর ভেতরের জিনিসটা হলো মান (value)।\n\nকোঁকড়া বন্ধনী আর key: value জোড়া দিয়ে অবজেক্ট লেখা হয়। ড্রয়ার খুলতে ডট ব্যবহার করো: user.name, অথবা টেক্সট দিয়ে বন্ধনী: user[\"age\"]।\n\nযেকোনো সময় নতুন ড্রয়ার যোগ বা বদলানো যায়: user.city = \"Dhaka\"।\n\nযে ড্রয়ার নেই তা চাইলে এরর আসে না। বদলে বিশেষ মান undefined পাওয়া যায়।"
        ),
        LessonPage(
            title = "map, filter and mixing both",
            text = "Two very useful array methods build NEW arrays and never change the old one.\n\nmap runs a small function on every item and collects the results: [1, 2, 3].map(n => n * 2) gives [2, 4, 6]. filter keeps only the items for which the function says true: [1, 2, 3, 4].filter(n => n % 2 === 0) gives [2, 4].\n\nThe arrow => is a short way to write a function; you will study it soon.\n\nYou can also hold objects inside arrays, like a list of students. Then map can pull out just one field from each object.",
            code = """
const nums = [1, 2, 3, 4];
console.log(nums.map(n => n * 2));
// Output: [ 2, 4, 6, 8 ]
console.log(nums.filter(n => n > 2));
// Output: [ 3, 4 ]
const people = [{ name: "Sam" }, { name: "Ann" }];
console.log(people.map(p => p.name));
// Output: [ 'Sam', 'Ann' ]
""".trimIndent(),
            titleBn = "map, filter আর দুটোর মিশ্রণ",
            textBn = "দুটি খুব কাজের অ্যারে মেথড নতুন অ্যারে বানায়, পুরনোটা কখনো বদলায় না।\n\nmap প্রতিটি আইটেমের ওপর ছোট একটি ফাংশন চালায় আর ফলাফল জমায়: [1, 2, 3].map(n => n * 2) দেয় [2, 4, 6]। filter শুধু সেই আইটেমগুলো রাখে, যাদের জন্য ফাংশন true বলে: [1, 2, 3, 4].filter(n => n % 2 === 0) দেয় [2, 4]।\n\nতীর চিহ্ন => ফাংশন লেখার একটি সংক্ষিপ্ত উপায়। এটা তুমি শিগগিরই শিখবে।\n\nঅ্যারের ভেতরে অবজেক্টও রাখা যায়, যেমন ছাত্রদের তালিকা। তখন map দিয়ে প্রতিটি অবজেক্ট থেকে শুধু একটি ফিল্ড তুলে আনা যায়।"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Common mistakes:\n\n1. Counting from 1. The first item is index 0.\n2. Thinking const b = a makes a copy. To copy, use [...a] or a.slice().\n3. Expecting map to change the original array. It returns a new one, so save it in a variable.\n4. Writing user.Name when the key is name. Keys are case-sensitive.\n\nPractice idea: make an array of five marks. Use filter to keep marks above 50, then map to add 5 bonus points to each. Print both results and check them by hand. Then make an object for yourself with name, age and city, and print each field.",
            code = """
const marks = [40, 55, 70, 90, 30];
const passed = marks.filter(m => m > 50);
const boosted = passed.map(m => m + 5);
console.log(passed);
console.log(boosted);
// Output: [ 55, 70, 90 ]
// Output: [ 60, 75, 95 ]
""".trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলন",
            textBn = "সাধারণ ভুলগুলো:\n\n১. 1 থেকে গোনা। প্রথম আইটেমের ইনডেক্স 0।\n২. ভাবা যে const b = a কপি বানায়। কপি করতে [...a] বা a.slice() ব্যবহার করো।\n৩. আশা করা যে map আসল অ্যারে বদলে দেবে। এটা নতুন অ্যারে ফেরত দেয়, তাই সেটা ভ্যারিয়েবলে রাখো।\n৪. কী-এর নাম name হলে user.Name লেখা। কী-তে বড় হাতের আর ছোট হাতের অক্ষর আলাদা।\n\nঅনুশীলনের আইডিয়া: পাঁচটি নম্বরের একটি অ্যারে বানাও। filter দিয়ে 50-এর বেশি নম্বরগুলো রাখো, তারপর map দিয়ে প্রতিটিতে 5 বোনাস যোগ করো। দুটো ফলাফল ছাপিয়ে হাতে হিসাব মিলিয়ে দেখো। এরপর নিজের নাম, বয়স আর শহর দিয়ে একটি অবজেক্ট বানিয়ে প্রতিটি ফিল্ড ছাপাও।"
        )
    ),

    "Functions & Arrows" to listOf(
        LessonPage(
            title = "What is a function?",
            text = "A function is a recipe card. You write the steps once, give it a name, and cook the dish again and again whenever you hand over new ingredients.\n\nIn code, the ingredients are called parameters (the names inside the brackets when you write the function) and arguments (the actual values you pass when you call it).\n\nTo define a function use the keyword function, a name, the parameters, and a body in curly braces. To run it, write its name followed by brackets: add(2, 3).\n\nThe return keyword hands a value back to the place that called the function.",
            code = """
function add(a, b) {
  return a + b;
}
console.log(add(2, 3));
console.log(add(10, 5));
// Output: 5
// Output: 15
""".trimIndent(),
            titleBn = "ফাংশন (function) কী?",
            textBn = "ফাংশন হলো রান্নার রেসিপি কার্ড। ধাপগুলো একবার লিখে একটি নাম দাও, তারপর নতুন উপকরণ দিয়ে যতবার খুশি একই রান্না করো।\n\nকোডে উপকরণগুলোকে বলা হয় প্যারামিটার (parameter), যা ফাংশন লেখার সময় বন্ধনীর ভেতরের নাম, আর আর্গুমেন্ট (argument), যা ফাংশন ডাকার সময় দেওয়া আসল মান।\n\nফাংশন বানাতে function কিওয়ার্ড, একটি নাম, প্যারামিটার আর কোঁকড়া বন্ধনীতে বডি লেখো। চালাতে নামের পরে বন্ধনী দাও: add(2, 3)।\n\nreturn কিওয়ার্ড একটি মান ফাংশনের ডাকার জায়গায় ফেরত পাঠায়।"
        ),
        LessonPage(
            title = "Arrow functions",
            text = "An arrow function is just a shorter way to write the same recipe card. You write the parameters, then =>, then the result.\n\nWhen the body is a single expression, you can skip the curly braces and the word return: it returns automatically. With one parameter you can even skip the round brackets.\n\nArrow functions are very popular with map and filter, because they keep the code on one line.\n\nOne special difference: an arrow function does not have its own this. It borrows this from the code around it. You will meet this idea again in the objects lesson.",
            code = """
const mul = (a, b) => a * b;
const double = n => n * 2;
console.log(mul(2, 3));
console.log(double(7));
// Output: 6
// Output: 14
console.log([1, 2, 3].map(n => n + 1));
// Output: [ 2, 3, 4 ]
""".trimIndent(),
            titleBn = "অ্যারো ফাংশন (arrow function)",
            textBn = "অ্যারো ফাংশন হলো একই রেসিপি কার্ড লেখার ছোট একটি উপায়। আগে প্যারামিটার, তারপর =>, তারপর ফলাফল লেখো।\n\nবডি যখন একটিমাত্র এক্সপ্রেশন, তখন কোঁকড়া বন্ধনী আর return শব্দটা বাদ দেওয়া যায়, মান আপনাআপনি ফেরত আসে। প্যারামিটার একটি হলে গোল বন্ধনীও বাদ দেওয়া যায়।\n\nmap আর filter-এর সঙ্গে অ্যারো ফাংশন খুব জনপ্রিয়, কারণ কোড এক লাইনে ধরে যায়।\n\nএকটি বিশেষ পার্থক্য: অ্যারো ফাংশনের নিজস্ব this নেই। এটা চারপাশের কোড থেকে this ধার নেয়। অবজেক্টের পাঠে এই ধারণা আবার আসবে।"
        ),
        LessonPage(
            title = "Defaults, return and undefined",
            text = "A parameter can have a default value, used when the caller does not give that argument: function f(a, b = 10).\n\nTrace f(1): a is 1, b is missing so it becomes 10, and the answer is 11.\n\nIf a function has no return, or just return;, the caller gets undefined. This surprises many beginners: printing instead of returning is not the same thing. console.log shows a value on screen, but only return gives the value back for more calculation.\n\nA function can even return another function, which is a powerful trick used a lot in JavaScript.",
            code = """
function f(a, b = 10) { return a + b; }
console.log(f(1));
console.log(f(1, 2));
// Output: 11
// Output: 3
function g() { console.log("hi"); }
console.log(g());
// Output: hi
// Output: undefined
""".trimIndent(),
            titleBn = "ডিফল্ট মান, return আর undefined",
            textBn = "কোনো প্যারামিটারের ডিফল্ট মান থাকতে পারে। ডাকার সময় ওই আর্গুমেন্ট না দিলে ডিফল্টটা ব্যবহার হয়: function f(a, b = 10)।\n\nf(1) ট্রেস করো: a হলো 1, b নেই তাই 10 ধরা হয়, উত্তর 11।\n\nযে ফাংশনে return নেই বা শুধু return; আছে, সেখান থেকে undefined ফেরত আসে। অনেক নতুন শিক্ষার্থী এখানে অবাক হয়: ছাপানো আর ফেরত দেওয়া এক জিনিস নয়। console.log পর্দায় মান দেখায়, কিন্তু আরও হিসাবের জন্য মান ফেরত দেয় শুধু return।\n\nএকটি ফাংশন আরেকটি ফাংশনও ফেরত দিতে পারে। JavaScript-এ এই কৌশল প্রচুর ব্যবহার হয়।"
        ),
        LessonPage(
            title = "Declarations versus arrows, and mistakes",
            text = "Function declarations (function add() {}) are lifted to the top of their scope, so you can call them before the line where you wrote them. A const arrow function is not: it exists only after its line runs.\n\nThis breaks: console.log(add(2, 3)); const add = (a, b) => a + b; The error says you cannot access add before initialization.\n\nOther common mistakes: forgetting the round brackets when calling (add without brackets is the function itself, not its result), forgetting return in a function with curly braces, and mixing up the order of arguments.",
            code = """
console.log(sq(4));
// Output: 16
function sq(n) { return n * n; }
const twice = f => x => f(f(x));
console.log(twice(n => n + 3)(1));
// Output: 7
""".trimIndent(),
            titleBn = "ডিক্লারেশন বনাম অ্যারো, আর ভুলগুলো",
            textBn = "ফাংশন ডিক্লারেশন (function add() {}) তার স্কোপের উপরে তুলে নেওয়া হয়, তাই লেখার লাইনের আগেও তাকে ডাকা যায়। কিন্তু const দিয়ে বানানো অ্যারো ফাংশন তা নয়। তার লাইন চলার পরেই সে থাকে।\n\nএটা ভেঙে যায়: console.log(add(2, 3)); const add = (a, b) => a + b; এরর বলে, initialization-এর আগে add ব্যবহার করা যায় না।\n\nআরও সাধারণ ভুল: ডাকার সময় গোল বন্ধনী ভুলে যাওয়া (বন্ধনী ছাড়া add মানে ফাংশনটাই, তার ফলাফল নয়), কোঁকড়া বন্ধনী দিলে return লিখতে ভুলে যাওয়া, আর আর্গুমেন্টের ক্রম গুলিয়ে ফেলা।"
        ),
        LessonPage(
            title = "Recap and practice",
            text = "Quick recap:\n\n1. A function is a reusable recipe: parameters in, return value out.\n2. Arrow functions are a shorter way to write them.\n3. Defaults fill in missing arguments.\n4. No return means undefined.\n\nPractice idea: write a function area(width, height) that returns the area of a rectangle. Then write the arrow version. Then write greet(name = \"friend\") that returns \"Hello, \" + name, and call it with and without an argument. Predict each output before running it.",
            code = """
const area = (w, h) => w * h;
const greet = (name = "friend") => "Hello, " + name;
console.log(area(3, 4));
console.log(greet());
console.log(greet("Sam"));
// Output: 12
// Output: Hello, friend
// Output: Hello, Sam
""".trimIndent(),
            titleBn = "সারসংক্ষেপ ও অনুশীলন",
            textBn = "দ্রুত মনে করি:\n\n১. ফাংশন হলো বারবার ব্যবহারযোগ্য রেসিপি: প্যারামিটার ঢোকে, return মান বেরোয়।\n২. অ্যারো ফাংশন তা লেখার ছোট উপায়।\n৩. ডিফল্ট মান না দেওয়া আর্গুমেন্ট পূরণ করে।\n৪. return না থাকলে undefined আসে।\n\nঅনুশীলনের আইডিয়া: area(width, height) নামে একটি ফাংশন লেখো, যেটা আয়তক্ষেত্রের ক্ষেত্রফল ফেরত দেয়। তারপর অ্যারো ফাংশন দিয়ে লেখো। এরপর greet(name = \"friend\") লেখো, যেটা \"Hello, \" + name ফেরত দেয়, আর আর্গুমেন্ট দিয়ে ও না দিয়ে দুভাবে ডাকো। চালানোর আগে প্রতিটি আউটপুট অনুমান করে নাও।"
        )
    ),

    "Closures & Scope" to listOf(
        LessonPage(
            title = "Scope: who can see what",
            text = "Scope means the area of code where a variable is visible. Think of rooms in a house: a variable made inside a room can be used in that room, but people outside cannot see it.\n\nA variable made inside a function is local to that function. A variable made inside curly braces with let or const belongs only to that block. A variable made at the top of the file is global and every part of the file can see it.\n\nInner code can look outward to see the variables of outer rooms, but outer code cannot look inward.",
            code = """
const outside = "global";
function show() {
  const inside = "local";
  console.log(outside, inside);
}
show();
// Output: global local
console.log(typeof inside);
// Output: undefined
""".trimIndent(),
            titleBn = "স্কোপ (scope): কে কী দেখতে পায়",
            textBn = "স্কোপ মানে কোডের সেই এলাকা, যেখানে একটি ভ্যারিয়েবল দেখা যায়। একটি বাড়ির ঘরগুলোর কথা ভাবো: কোনো ঘরে বানানো জিনিস সেই ঘরে ব্যবহার করা যায়, কিন্তু বাইরের লোক তা দেখতে পায় না।\n\nফাংশনের ভেতরে বানানো ভ্যারিয়েবল ওই ফাংশনের লোকাল (local)। let বা const দিয়ে কোঁকড়া বন্ধনীর ভেতরে বানালে তা শুধু ওই ব্লকের। ফাইলের একদম উপরে বানালে তা গ্লোবাল (global), ফাইলের সবখানে দেখা যায়।\n\nভেতরের কোড বাইরের ঘরের ভ্যারিয়েবল দেখতে পায়, কিন্তু বাইরের কোড ভেতরে উঁকি দিতে পারে না।"
        ),
        LessonPage(
            title = "What is a closure?",
            text = "Normally, when a function finishes, its local variables disappear. A closure is the surprising exception.\n\nA closure is a function that carries a backpack. When an inner function leaves the house where it was made, it takes the variables from that house with it, and can keep using them even after the outer function has finished.\n\nIn the counter below, makeCounter ends after returning, yet the returned function still remembers count. Each call adds 1 to the same private count. Nobody outside can touch count directly.",
            code = """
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
// Output: 2
""".trimIndent(),
            titleBn = "ক্লোজার (closure) কী?",
            textBn = "সাধারণত ফাংশন শেষ হলে তার লোকাল ভ্যারিয়েবলগুলো হারিয়ে যায়। ক্লোজার হলো এর চমকপ্রদ ব্যতিক্রম।\n\nক্লোজার হলো এমন ফাংশন, যে একটি ব্যাকপ্যাক বহন করে। ভেতরের ফাংশন যে বাড়িতে তৈরি হয়েছিল সেখান থেকে বেরোনোর সময় সেই বাড়ির ভ্যারিয়েবলগুলো সঙ্গে নিয়ে যায়, আর বাইরের ফাংশন শেষ হয়ে গেলেও সেগুলো ব্যবহার করতে পারে।\n\nনিচের কাউন্টারে makeCounter ফেরত দিয়ে শেষ হয়ে যায়, তবু ফেরত আসা ফাংশনটি count মনে রাখে। প্রতিবার ডাকলে একই গোপন count-এ 1 যোগ হয়। বাইরে থেকে কেউ সরাসরি count ছুঁতে পারে না।"
        ),
        LessonPage(
            title = "Each closure has its own backpack",
            text = "Every time you call the outer function, a brand new set of variables is created. So two counters made from the same function do not share anything.\n\nTrace: a = make() gets its own n = 10. Two calls to a.inc() make it 12. Then b = make() creates another n = 10. So a.get() is 12 and b.get() is still 10.\n\nThis is how JavaScript gives you private data: variables hidden inside a function, reachable only through the small functions you choose to hand out. Many real programs use this to protect values from accidental changes.",
            code = """
function make() {
  let n = 10;
  return { inc: () => ++n, get: () => n };
}
const a = make();
a.inc();
a.inc();
const b = make();
console.log(a.get(), b.get());
// Output: 12 10
""".trimIndent(),
            titleBn = "প্রতিটি ক্লোজারের নিজস্ব ব্যাকপ্যাক",
            textBn = "বাইরের ফাংশন যতবার ডাকা হয়, একদম নতুন একসেট ভ্যারিয়েবল তৈরি হয়। তাই একই ফাংশন থেকে বানানো দুটি কাউন্টার কিছুই ভাগ করে নেয় না।\n\nট্রেস করো: a = make() নিজস্ব n = 10 পায়। a.inc() দুবার ডাকলে তা 12 হয়। তারপর b = make() আরেকটি n = 10 বানায়। তাই a.get() হয় 12, আর b.get() থাকে 10।\n\nএভাবেই JavaScript প্রাইভেট ডেটা দেয়: ভ্যারিয়েবল ফাংশনের ভেতরে লুকানো থাকে, আর শুধু তুমি যে ছোট ফাংশনগুলো বাইরে দাও সেগুলো দিয়েই তাদের ধরা যায়। অনেক আসল প্রোগ্রাম এভাবে মানকে ভুলবশত বদলে যাওয়া থেকে বাঁচায়।"
        ),
        LessonPage(
            title = "The famous loop trap: var versus let",
            text = "A classic puzzle: you push functions into an array inside a loop, and each function returns i.\n\nWith let, every turn of the loop gets its own fresh i, so each function remembers its own copy: 0, 1, 2.\n\nWith var, there is only ONE i shared by the whole loop. By the time you call the functions, the loop has finished and i is 3, so every function gives 3.\n\nThis is the main reason modern code uses let and const. When in doubt, use let inside loops and the closure will remember what you expect.",
            code = """
const good = [];
for (let i = 0; i < 3; i++) { good.push(() => i); }
console.log(good[0](), good[2]());
// Output: 0 2
const bad = [];
for (var j = 0; j < 3; j++) { bad.push(() => j); }
console.log(bad[0]());
// Output: 3
""".trimIndent(),
            titleBn = "বিখ্যাত লুপের ফাঁদ: var বনাম let",
            textBn = "একটি ক্লাসিক ধাঁধা: লুপের ভেতরে একটি অ্যারেতে ফাংশন পুশ করা হলো, যার প্রতিটি i ফেরত দেয়।\n\nlet দিয়ে লুপের প্রতিটি পাকে নতুন i তৈরি হয়, তাই প্রতিটি ফাংশন নিজের কপি মনে রাখে: 0, 1, 2।\n\nvar দিয়ে পুরো লুপে মাত্র একটাই i থাকে, সবাই সেটা ভাগ করে। ফাংশনগুলো ডাকার সময় লুপ শেষ আর i হয়ে গেছে 3, তাই সব ফাংশন 3 দেয়।\n\nএ কারণেই আধুনিক কোডে let আর const ব্যবহার হয়। সন্দেহ হলে লুপের ভেতরে let লেখো, তাহলে ক্লোজার ঠিক তুমি যা আশা করো তাই মনে রাখবে।"
        ),
        LessonPage(
            title = "Recap and practice",
            text = "Quick recap:\n\n1. Scope decides which code can see a variable. Inner can see outer, never the reverse.\n2. A closure is an inner function that remembers the variables of the place where it was created.\n3. Each call of the outer function gives a fresh private set of variables.\n4. Use let in loops to avoid the var trap.\n\nPractice idea: write makeGreeter(greeting) that returns a function taking a name and returning greeting + \", \" + name. Create a hello version and a hi version and call both. Notice that each one remembers its own greeting.",
            code = """
function makeGreeter(greeting) {
  return name => greeting + ", " + name;
}
const hello = makeGreeter("Hello");
const hi = makeGreeter("Hi");
console.log(hello("Sam"), hi("Ann"));
// Output: Hello, Sam Hi, Ann
""".trimIndent(),
            titleBn = "সারসংক্ষেপ ও অনুশীলন",
            textBn = "দ্রুত মনে করি:\n\n১. স্কোপ ঠিক করে কোন কোড কোন ভ্যারিয়েবল দেখতে পাবে। ভেতর থেকে বাইরে দেখা যায়, উল্টোটা নয়।\n২. ক্লোজার হলো ভেতরের এমন ফাংশন, যে নিজের তৈরি হওয়ার জায়গার ভ্যারিয়েবল মনে রাখে।\n৩. বাইরের ফাংশন প্রতিবার ডাকলে নতুন গোপন ভ্যারিয়েবলের সেট পাওয়া যায়।\n৪. var-এর ফাঁদ এড়াতে লুপে let ব্যবহার করো।\n\nঅনুশীলনের আইডিয়া: makeGreeter(greeting) লেখো, যেটা এমন একটি ফাংশন ফেরত দেয় যা নাম নিয়ে greeting + \", \" + name ফেরত দেয়। একটি hello আর একটি hi সংস্করণ বানিয়ে দুটোই ডাকো। লক্ষ করো, প্রতিটি নিজের greeting মনে রেখেছে।"
        )
    ),

    "Promises & async/await" to listOf(
        LessonPage(
            title = "Why waiting needs special tools",
            text = "Some things take time: loading data from the internet, reading a file, or waiting for a timer. If JavaScript froze while waiting, the whole page would hang.\n\nSo JavaScript uses asynchronous code. It says: start this slow job, carry on with other work, and come back when it is finished.\n\nA good picture is ordering at a busy restaurant. You do not stand frozen at the counter. You get a buzzer, sit down, and the buzzer tells you when the food is ready.\n\nsetTimeout(function, ms) is the simplest example: it runs a function after a delay, while the rest of the code continues.",
            code = """
console.log("A");
setTimeout(() => console.log("B"), 0);
console.log("C");
// Output: A
// Output: C
// Output: B
""".trimIndent(),
            titleBn = "অপেক্ষার জন্য বিশেষ সরঞ্জাম কেন লাগে",
            textBn = "কিছু কাজে সময় লাগে: ইন্টারনেট থেকে ডেটা আনা, ফাইল পড়া বা টাইমারের জন্য অপেক্ষা করা। অপেক্ষার সময় JavaScript জমে গেলে পুরো পেজ আটকে যেত।\n\nতাই JavaScript অ্যাসিঙ্ক্রোনাস (asynchronous) কোড ব্যবহার করে। সে বলে: এই ধীর কাজটা শুরু করো, অন্য কাজ চালিয়ে যাও, শেষ হলে ফিরে এসো।\n\nভাবো ব্যস্ত রেস্তোরাঁয় অর্ডার দিয়েছ। তুমি কাউন্টারে দাঁড়িয়ে থাকো না। একটি বাজার (buzzer) নিয়ে বসে পড়ো, খাবার তৈরি হলে বাজারটি জানিয়ে দেয়।\n\nসবচেয়ে সহজ উদাহরণ setTimeout(function, ms): এটা দেরি করে একটি ফাংশন চালায়, আর বাকি কোড ততক্ষণে এগিয়ে যায়।"
        ),
        LessonPage(
            title = "What is a Promise?",
            text = "A Promise is a value that will arrive later, like the restaurant buzzer. It is always in one of three states: pending (still waiting), fulfilled (it worked and has a value), or rejected (it failed with an error).\n\nYou create one with new Promise, giving it a function that receives resolve. Calling resolve finishes the promise successfully.\n\nTo react when it is done, use .then(function), which runs with the result. To react to failure, use .catch(function).\n\nTrace the example: 1 prints, the promise callback is scheduled, 3 prints, and only then does 2 print.",
            code = """
console.log(1);
Promise.resolve("ready").then(v => console.log(2, v));
console.log(3);
// Output: 1
// Output: 3
// Output: 2 ready
""".trimIndent(),
            titleBn = "প্রমিজ (Promise) কী?",
            textBn = "প্রমিজ হলো এমন একটি মান, যা পরে এসে পৌঁছাবে, ঠিক রেস্তোরাঁর বাজারের মতো। এটা সবসময় তিন অবস্থার একটিতে থাকে: pending (এখনো অপেক্ষায়), fulfilled (সফল, মান পেয়েছে) বা rejected (ব্যর্থ, এরর নিয়ে)।\n\nnew Promise দিয়ে প্রমিজ বানানো হয়, যার ফাংশন resolve পায়। resolve ডাকলে প্রমিজ সফলভাবে শেষ হয়।\n\nশেষ হলে কিছু করতে .then(function) ব্যবহার করো, এটা ফলাফল নিয়ে চলে। ব্যর্থতায় কিছু করতে .catch(function) ব্যবহার করো।\n\nউদাহরণ ট্রেস করো: 1 ছাপে, প্রমিজের কলব্যাক অপেক্ষায় থাকে, 3 ছাপে, এবং তারপরেই 2 ছাপে।"
        ),
        LessonPage(
            title = "async and await",
            text = "Chaining .then can look messy. async/await lets you write waiting code that reads like normal top-to-bottom code.\n\nPut async before a function. Inside it, put await before a promise. The function pauses at that line until the promise is done, then continues with the value. Only that function pauses. The rest of the page keeps running happily.\n\nAn async function always returns a promise itself.\n\nThe wait helper below makes a promise that finishes after some milliseconds, so you can practise pausing.",
            code = """
const wait = ms => new Promise(r => setTimeout(r, ms));
async function main() {
  console.log("start");
  await wait(500);
  console.log("done");
}
main();
console.log("after main");
// Output: start
// Output: after main
// Output (0.5s later): done
""".trimIndent(),
            titleBn = "async আর await",
            textBn = "একের পর এক .then লিখলে কোড এলোমেলো দেখায়। async/await দিয়ে অপেক্ষার কোডও সাধারণ উপর থেকে নিচের কোডের মতো পড়া যায়।\n\nফাংশনের আগে async লেখো। ভেতরে প্রমিজের আগে await লেখো। ওই লাইনে ফাংশন থামে যতক্ষণ প্রমিজ শেষ না হয়, তারপর মান নিয়ে এগিয়ে যায়। শুধু ওই ফাংশনটাই থামে, পেজের বাকি অংশ দিব্যি চলতে থাকে।\n\nasync ফাংশন নিজেও সবসময় একটি প্রমিজ ফেরত দেয়।\n\nনিচের wait সহায়ক ফাংশনটি কিছু মিলিসেকেন্ড পরে শেষ হওয়া প্রমিজ বানায়, যাতে থামার অনুশীলন করা যায়।"
        ),
        LessonPage(
            title = "Order of output and handling errors",
            text = "Order rule: normal code runs first. Then promise callbacks (called microtasks). Then timer callbacks like setTimeout, even with 0 ms. So A, D, C, B in the example below.\n\nErrors: a rejected promise is handled with .catch, or with try/catch around await, which turns a rejected promise into a normal thrown error.\n\nPromise.all([p1, p2]) waits for many promises at once and gives all results together. But if any one of them rejects, the combined promise rejects straight away.",
            code = """
console.log("A");
setTimeout(() => console.log("B"), 0);
Promise.resolve().then(() => console.log("C"));
console.log("D");
// Output: A, D, C, B (one per line)
async function g() {
  try { await Promise.reject(new Error("x")); }
  catch (e) { console.log("caught"); }
}
g();
""".trimIndent(),
            titleBn = "আউটপুটের ক্রম আর এরর সামলানো",
            textBn = "ক্রমের নিয়ম: আগে সাধারণ কোড চলে। তারপর প্রমিজের কলব্যাক (মাইক্রোটাস্ক)। সবশেষে setTimeout-এর মতো টাইমারের কলব্যাক, এমনকি 0 ms হলেও। তাই নিচের উদাহরণে ক্রম A, D, C, B।\n\nএরর: ব্যর্থ (rejected) প্রমিজ .catch দিয়ে সামলানো যায়, অথবা await-এর চারপাশে try/catch দিয়ে, যেটা rejected প্রমিজকে সাধারণ throw করা এররে বদলে দেয়।\n\nPromise.all([p1, p2]) একসঙ্গে অনেক প্রমিজের জন্য অপেক্ষা করে আর সব ফলাফল একসাথে দেয়। কিন্তু একটিও ব্যর্থ হলে পুরো প্রমিজ সঙ্গে সঙ্গে ব্যর্থ হয়।"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Common mistakes:\n\n1. Forgetting await. Without it you get a pending promise object, not the value.\n2. Using await outside an async function (in a normal script).\n3. Expecting setTimeout to pause the code. It does not: the lines after it run immediately.\n4. Not handling errors, so a failed request silently breaks the program.\n\nPractice idea: write an async function countdown that prints 3, waits 1 second, prints 2, waits 1 second, prints 1, and finally prints \"go\". Use the wait helper. Predict the order of output before you run it.",
            code = """
const wait = ms => new Promise(r => setTimeout(r, ms));
async function countdown() {
  for (let i = 3; i >= 1; i--) {
    console.log(i);
    await wait(1000);
  }
  console.log("go");
}
countdown();
""".trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলন",
            textBn = "সাধারণ ভুলগুলো:\n\n১. await লিখতে ভুলে যাওয়া। তাহলে মানের বদলে একটি pending প্রমিজ অবজেক্ট পাওয়া যায়।\n২. async ফাংশনের বাইরে (সাধারণ স্ক্রিপ্টে) await ব্যবহার করা।\n৩. ভাবা যে setTimeout কোড থামিয়ে দেয়। দেয় না, এর পরের লাইনগুলো সঙ্গে সঙ্গে চলে।\n৪. এরর না সামলানো, ফলে ব্যর্থ রিকোয়েস্ট চুপচাপ প্রোগ্রাম ভেঙে দেয়।\n\nঅনুশীলনের আইডিয়া: countdown নামে একটি async ফাংশন লেখো, যা 3 ছাপে, 1 সেকেন্ড অপেক্ষা করে, 2 ছাপে, আবার 1 সেকেন্ড অপেক্ষা করে, 1 ছাপে, আর শেষে \"go\" ছাপে। wait সহায়ক ফাংশন ব্যবহার করো। চালানোর আগে আউটপুটের ক্রম অনুমান করো।"
        )
    )
)
