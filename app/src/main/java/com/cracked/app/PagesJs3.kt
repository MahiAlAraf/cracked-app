package com.cracked.app

internal val PAGES_JS_3: Map<String, List<LessonPage>> = mapOf(
    "The DOM" to listOf(
        LessonPage(
            title = "The page is a family tree",
            text = "When a browser loads a web page, it builds a tree of objects in memory. This tree is the DOM, the Document Object Model.\n\nThink of it as a family tree. The html element is the grandparent. Inside it are body and head. Inside body are headings, paragraphs and lists, and so on. Every tag becomes a node on the tree.\n\nJavaScript is like a person who can walk to any relative in this tree, rename them, change their clothes, or add a new baby. When the tree changes, the page on screen changes instantly.\n\nThe global object document is your front door to the whole tree.",
            code = """
// <ul id="list"><li>A</li><li>B</li></ul>
const list = document.getElementById("list");
console.log(list.children.length);
console.log(list.firstElementChild.textContent);
// Output: 2
// Output: A
""".trimIndent(),
            titleBn = "পেজ একটি বংশলতিকা",
            textBn = "ব্রাউজার একটি ওয়েব পেজ লোড করলে মেমরিতে অবজেক্টের একটি গাছ বানায়। এই গাছই DOM, মানে Document Object Model।\n\nএকে বংশলতিকার মতো ভাবো। html এলিমেন্ট হলো দাদা। তার ভেতরে body আর head। body-র ভেতরে শিরোনাম, অনুচ্ছেদ, তালিকা ইত্যাদি। প্রতিটি ট্যাগ গাছের একটি নোড (node) হয়ে যায়।\n\nJavaScript হলো এমন একজন মানুষ, যে এই গাছের যেকোনো আত্মীয়ের কাছে হেঁটে গিয়ে তার নাম বদলাতে, পোশাক বদলাতে বা নতুন শিশু যোগ করতে পারে। গাছ বদলালেই পর্দার পেজ সঙ্গে সঙ্গে বদলে যায়।\n\nগ্লোবাল অবজেক্ট document হলো এই পুরো গাছে ঢোকার সদর দরজা।"
        ),
        LessonPage(
            title = "Finding elements",
            text = "To change something, you first find it.\n\ndocument.querySelector(\"css selector\") returns the FIRST element that matches, or null if there is none. Use the same selectors as in CSS: \"#id\", \".class\", \"p\".\n\ndocument.querySelectorAll(\"selector\") returns ALL matches in a list called a NodeList. It never gives null: if nothing matches, the list is simply empty. You can loop it with forEach.\n\ngetElementById(\"x\") is an older, faster way to find one element by its id, without the # sign.\n\nAlways check the result is not null before using it.",
            code = """
// <p class="a">One</p><p class="a">Two</p>
const first = document.querySelector(".a");
console.log(first.textContent);
// Output: One
const all = document.querySelectorAll(".a");
console.log(all.length);
// Output: 2
console.log(document.querySelector(".missing"));
// Output: null
""".trimIndent(),
            titleBn = "এলিমেন্ট খুঁজে বের করা",
            textBn = "কিছু বদলাতে হলে আগে সেটা খুঁজে বের করতে হয়।\n\ndocument.querySelector(\"css selector\") প্রথম মিল পাওয়া এলিমেন্ট দেয়, না পেলে null। CSS-এর মতোই সিলেক্টর ব্যবহার করো: \"#id\", \".class\", \"p\"।\n\ndocument.querySelectorAll(\"selector\") সব মিল NodeList নামের তালিকায় দেয়। এটা কখনো null দেয় না: কিছু না মিললে তালিকা শুধু খালি থাকে। forEach দিয়ে এর ওপর লুপ চালানো যায়।\n\ngetElementById(\"x\") একটি পুরনো, দ্রুত উপায়, id দিয়ে একটি এলিমেন্ট খোঁজে, # চিহ্ন ছাড়া।\n\nব্যবহারের আগে ফলাফল null কি না সবসময় দেখে নাও।"
        ),
        LessonPage(
            title = "Changing text, classes and styles",
            text = "Once you hold an element, you can change it.\n\nel.textContent sets plain text. It is safe, because the browser treats whatever you give it as just text.\n\nel.classList.add(\"x\"), remove(\"x\") and toggle(\"x\") manage CSS classes. toggle adds the class if it is missing and removes it if present. Changing classes is the cleanest way to restyle things.\n\nel.style.color = \"red\" sets a quick inline style. setAttribute and el.dataset handle attributes such as data-id.\n\nThese changes appear on screen immediately.",
            code = """
// <div id="d" class="box big"></div>
const d = document.getElementById("d");
d.textContent = "Hello";
d.classList.remove("box");
d.classList.toggle("on");
console.log(d.className);
// Output: big on
d.style.color = "red";
""".trimIndent(),
            titleBn = "টেক্সট, ক্লাস আর স্টাইল বদলানো",
            textBn = "এলিমেন্ট হাতে পেলে তাকে বদলানো যায়।\n\nel.textContent সাধারণ টেক্সট বসায়। এটা নিরাপদ, কারণ ব্রাউজার যা-ই দাও তাকে শুধু টেক্সট হিসেবে দেখে।\n\nel.classList.add(\"x\"), remove(\"x\") আর toggle(\"x\") CSS ক্লাস সামলায়। toggle ক্লাস না থাকলে যোগ করে, থাকলে সরায়। ক্লাস বদলানো স্টাইল বদলের সবচেয়ে পরিচ্ছন্ন উপায়।\n\nel.style.color = \"red\" দ্রুত ইনলাইন স্টাইল বসায়। setAttribute আর el.dataset data-id-এর মতো অ্যাট্রিবিউট সামলায়।\n\nএই বদলগুলো পর্দায় সঙ্গে সঙ্গে দেখা যায়।"
        ),
        LessonPage(
            title = "Creating and removing elements",
            text = "You can also grow the tree.\n\nStep 1: document.createElement(\"li\") makes a new element, floating in the air, not yet on the page.\n\nStep 2: fill it, for example item.textContent = \"C\".\n\nStep 3: attach it with parent.appendChild(item) or parent.append(item). Now it appears on the page.\n\nTo delete, call item.remove().\n\nBe careful with innerHTML. It parses text as real HTML, so if the text came from a user, an attacker could inject a script. That attack is called XSS. Prefer textContent for user text.",
            code = """
// <ul id="list"><li>A</li><li>B</li></ul>
const list = document.querySelector("#list");
const item = document.createElement("li");
item.textContent = "C";
list.appendChild(item);
console.log(list.children.length);
// Output: 3
item.remove();
console.log(list.children.length);
// Output: 2
""".trimIndent(),
            titleBn = "এলিমেন্ট বানানো আর মুছে ফেলা",
            textBn = "গাছকে বড়ও করা যায়।\n\nধাপ ১: document.createElement(\"li\") একটি নতুন এলিমেন্ট বানায়, যেটা হাওয়ায় ভাসছে, এখনো পেজে নেই।\n\nধাপ ২: তা ভরো, যেমন item.textContent = \"C\"।\n\nধাপ ৩: parent.appendChild(item) বা parent.append(item) দিয়ে জুড়ে দাও। এবার তা পেজে দেখা যায়।\n\nমুছতে item.remove() ডাকো।\n\ninnerHTML নিয়ে সাবধান। এটা টেক্সটকে আসল HTML হিসেবে পার্স করে, তাই টেক্সট ব্যবহারকারীর কাছ থেকে এলে আক্রমণকারী স্ক্রিপ্ট ঢুকিয়ে দিতে পারে। এই আক্রমণের নাম XSS। ব্যবহারকারীর টেক্সটের জন্য textContent বেছে নাও।"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Common mistakes:\n\n1. Running the script before the page is loaded, so querySelector returns null. Put the script at the end of body or use type=\"module\".\n2. Using the result of querySelector without checking for null.\n3. Using innerHTML with user text.\n4. Forgetting the # for ids or the . for classes in selectors.\n5. Creating an element but never appending it.\n\nPractice idea: make a ul with three li items. With JavaScript, change the text of the first item, add a class \"done\" to the second, create a fourth item, and remove the third. Check the page after each step.",
            code = """
const list = document.querySelector("ul");
list.firstElementChild.textContent = "Updated";
list.children[1].classList.add("done");
const extra = document.createElement("li");
extra.textContent = "Fourth";
list.append(extra);
list.children[2].remove();
console.log(list.children.length);
// Output: 3
""".trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলন",
            textBn = "সাধারণ ভুলগুলো:\n\n১. পেজ লোড হওয়ার আগেই স্ক্রিপ্ট চালানো, ফলে querySelector null দেয়। স্ক্রিপ্ট body-র শেষে রাখো বা type=\"module\" ব্যবহার করো।\n২. querySelector-এর ফলাফল null কি না না দেখে ব্যবহার করা।\n৩. ব্যবহারকারীর টেক্সটে innerHTML ব্যবহার করা।\n৪. সিলেক্টরে id-র জন্য # বা ক্লাসের জন্য . ভুলে যাওয়া।\n৫. এলিমেন্ট বানিয়ে কখনো append না করা।\n\nঅনুশীলনের আইডিয়া: তিনটি li সহ একটি ul বানাও। JavaScript দিয়ে প্রথম আইটেমের টেক্সট বদলাও, দ্বিতীয়টিতে \"done\" ক্লাস যোগ করো, চতুর্থ একটি আইটেম বানাও আর তৃতীয়টি মুছে দাও। প্রতিটি ধাপের পর পেজ দেখো।"
        )
    ),

    "Events & Event Delegation" to listOf(
        LessonPage(
            title = "Events: the doorbell",
            text = "A web page mostly sits and waits. Things happen to it: a click, a key press, a form submit, a typed letter. These happenings are called events.\n\nThink of a doorbell. The house does nothing until someone rings. When the bell rings, you react. In code, you tell the page in advance: when this event happens on this element, run this function.\n\nThe function you give is called an event handler. It is not run now. It is stored and run later, each time the event happens.\n\nCommon events: click, input, submit, keydown, mouseover.",
            code = """
// <button id="btn">Click</button>
const btn = document.querySelector("#btn");
btn.addEventListener("click", () => {
  console.log("Button was clicked");
});
// Each click prints: Button was clicked
""".trimIndent(),
            titleBn = "ইভেন্ট: দরজার ঘণ্টা",
            textBn = "ওয়েব পেজ বেশিরভাগ সময় বসে অপেক্ষা করে। তার ওপর নানা ঘটনা ঘটে: ক্লিক, কি-প্রেস, ফর্ম সাবমিট, কোনো অক্ষর টাইপ করা। এই ঘটনাগুলোকে ইভেন্ট (event) বলে।\n\nদরজার ঘণ্টার কথা ভাবো। কেউ না বাজানো পর্যন্ত বাড়ি কিছু করে না। ঘণ্টা বাজলে তুমি সাড়া দাও। কোডে আগেই পেজকে বলে রাখতে হয়: এই এলিমেন্টে এই ইভেন্ট ঘটলে এই ফাংশন চালাও।\n\nতুমি যে ফাংশন দাও, তাকে ইভেন্ট হ্যান্ডলার (event handler) বলে। এটা এখনই চলে না। জমা থাকে আর ইভেন্ট ঘটলে প্রতিবার চলে।\n\nপ্রচলিত ইভেন্ট: click, input, submit, keydown, mouseover।"
        ),
        LessonPage(
            title = "addEventListener and the event object",
            text = "The tool is element.addEventListener(\"click\", handler). The first argument is the event name as text, the second is the function.\n\nJavaScript calls your handler and passes it an event object full of details. event.target is the exact element that was clicked. event.key is the key that was pressed in a keydown event.\n\nTrace the example: clicks starts at 0. Each click makes it 1, 2, 3, and prints the new total. The variable lives outside the handler, so it remembers its value between clicks. That is a closure at work.",
            code = """
const btn = document.querySelector("#btn");
let clicks = 0;
btn.addEventListener("click", () => {
  clicks++;
  console.log("clicks:", clicks);
});
document.addEventListener("keydown", e => {
  if (e.key === "Escape") console.log("closed");
});
// 3 clicks print: clicks: 1, clicks: 2, clicks: 3
""".trimIndent(),
            titleBn = "addEventListener আর ইভেন্ট অবজেক্ট",
            textBn = "সরঞ্জামটি হলো element.addEventListener(\"click\", handler)। প্রথম আর্গুমেন্ট টেক্সট হিসেবে ইভেন্টের নাম, দ্বিতীয়টি ফাংশন।\n\nJavaScript তোমার হ্যান্ডলার ডাকে আর তাকে বিস্তারিত তথ্যে ভরা একটি ইভেন্ট অবজেক্ট পাঠায়। event.target হলো যে এলিমেন্টে ক্লিক হয়েছে সেটা। keydown ইভেন্টে event.key হলো যে কী টেপা হয়েছে।\n\nউদাহরণ ট্রেস করো: clicks শুরুতে 0। প্রতি ক্লিকে তা 1, 2, 3 হয় আর নতুন মোট ছাপে। ভ্যারিয়েবলটি হ্যান্ডলারের বাইরে থাকে, তাই ক্লিকগুলোর মাঝেও মান মনে রাখে। এটাই ক্লোজারের কাজ।"
        ),
        LessonPage(
            title = "Bubbling and stopping events",
            text = "Events bubble. When you click a button inside a div, the click happens on the button first, then the same event rises to the div, then to the body, all the way up to the document, like a bubble in water.\n\nSo with a button inside an outer div, both with click handlers, a click on the button prints inner first, then outer.\n\nevent.stopPropagation() stops the bubble from rising further. Then only inner is printed.\n\nevent.preventDefault() is different: it cancels the browser's default action, such as following a link or submitting a form. It does not stop bubbling.",
            code = """
// <div id="outer"><button id="inner">Go</button></div>
const outer = document.querySelector("#outer");
const inner = document.querySelector("#inner");
outer.addEventListener("click", () => console.log("outer"));
inner.addEventListener("click", e => {
  console.log("inner");
  // e.stopPropagation();  // would hide "outer"
});
// Click the button. Output: inner, then outer
""".trimIndent(),
            titleBn = "বাবল করা আর ইভেন্ট থামানো",
            textBn = "ইভেন্ট বুদবুদের মতো ওপরে ওঠে (bubble)। একটি div-এর ভেতরের বাটনে ক্লিক করলে ক্লিকটা প্রথমে বাটনে ঘটে, তারপর একই ইভেন্ট div-এ ওঠে, তারপর body-তে, এভাবে একেবারে document পর্যন্ত, যেমন পানির ভেতরে বুদবুদ ওঠে।\n\nতাই বাইরের div আর ভেতরের বাটন, দুটোতেই ক্লিক হ্যান্ডলার থাকলে, বাটনে ক্লিক করলে আগে inner, তারপর outer ছাপা হয়।\n\nevent.stopPropagation() বুদবুদকে আর ওপরে উঠতে দেয় না। তখন শুধু inner ছাপা হয়।\n\nevent.preventDefault() আলাদা জিনিস: এটা ব্রাউজারের ডিফল্ট কাজ বাতিল করে, যেমন লিংক খোলা বা ফর্ম সাবমিট। এটা বাবলিং থামায় না।"
        ),
        LessonPage(
            title = "Event delegation",
            text = "Imagine a menu with 100 items. Adding 100 listeners is wasteful, and items added later would have no listener at all.\n\nBecause of bubbling there is a smarter way: event delegation. Put ONE listener on the parent. When any child is clicked, the event bubbles up to the parent, where you check event.target to see which child it was.\n\nBenefits: fewer listeners, and it works automatically for items you add later.\n\nIn the example, we check tagName so that clicks on empty space in the list are ignored.",
            code = """
// <ul id="menu"><li>Home</li><li>About</li></ul>
const menu = document.querySelector("#menu");
menu.addEventListener("click", event => {
  if (event.target.tagName === "LI") {
    console.log("picked", event.target.textContent);
  }
});
// Click About. Output: picked About
""".trimIndent(),
            titleBn = "ইভেন্ট ডেলিগেশন (event delegation)",
            textBn = "ভাবো, একটি মেনুতে 100টি আইটেম। 100টি লিসেনার বসানো অপচয়, আর পরে যোগ করা আইটেমে কোনো লিসেনারই থাকবে না।\n\nবাবলিংয়ের কারণে একটি চালাক উপায় আছে: ইভেন্ট ডেলিগেশন। প্যারেন্টে মাত্র একটি লিসেনার বসাও। কোনো চাইল্ডে ক্লিক হলে ইভেন্ট ওপরে প্যারেন্টে উঠে আসে, আর সেখানে event.target দেখে বুঝে নাও কোন চাইল্ড ছিল।\n\nসুবিধা: লিসেনার কম লাগে, আর পরে যোগ করা আইটেমেও আপনাআপনি কাজ করে।\n\nউদাহরণে tagName পরীক্ষা করা হয়েছে, যাতে তালিকার ফাঁকা জায়গায় ক্লিক উপেক্ষা করা হয়।"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Common mistakes:\n\n1. Calling the function instead of passing it: addEventListener(\"click\", f()) runs f right away. Write f without brackets.\n2. Forgetting that bubbling reaches parent handlers too.\n3. Confusing preventDefault (cancel the browser action) with stopPropagation (stop bubbling).\n4. Adding the same anonymous function again and again, creating duplicate handlers. Adding the exact same named function twice registers it only once.\n\nPractice idea: make a list of todo items and one listener on the ul. When an li is clicked, toggle the class \"done\" on it. Then add a new li with JavaScript and see that it works too.",
            code = """
// <ul id="todo"><li>Study</li><li>Gym</li></ul>
const todo = document.querySelector("#todo");
todo.addEventListener("click", e => {
  if (e.target.tagName === "LI") {
    e.target.classList.toggle("done");
  }
});
const extra = document.createElement("li");
extra.textContent = "Sleep";
todo.append(extra);
// The new item also toggles when clicked
""".trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলন",
            textBn = "সাধারণ ভুলগুলো:\n\n১. ফাংশন পাঠানোর বদলে ডেকে ফেলা: addEventListener(\"click\", f()) f-কে সঙ্গে সঙ্গে চালায়। বন্ধনী ছাড়া f লেখো।\n২. ভুলে যাওয়া যে বাবলিং প্যারেন্টের হ্যান্ডলারেও পৌঁছায়।\n৩. preventDefault (ব্রাউজারের কাজ বাতিল) আর stopPropagation (বাবলিং থামানো) গুলিয়ে ফেলা।\n৪. একই বেনামী ফাংশন বারবার যোগ করে ডুপ্লিকেট হ্যান্ডলার বানানো। হুবহু একই নামযুক্ত ফাংশন দুবার যোগ করলে একবারই নিবন্ধিত হয়।\n\nঅনুশীলনের আইডিয়া: কয়েকটি todo আইটেমের তালিকা বানাও আর ul-এ একটি লিসেনার বসাও। li-তে ক্লিক করলে তাতে \"done\" ক্লাস toggle করো। তারপর JavaScript দিয়ে নতুন li যোগ করে দেখো সেটাও কাজ করে।"
        )
    ),

    "Fetch API & JSON" to listOf(
        LessonPage(
            title = "How web apps talk to servers",
            text = "Most apps need data that lives on a server: weather, posts, products. Your page asks over the internet using HTTP.\n\nA REST API uses URLs for things and verbs for actions. GET reads data, POST creates it, PUT or PATCH updates it, DELETE removes it.\n\nThe server answers with a status code. 200 means OK. 404 means not found. 500 means the server broke.\n\nThink of it like ordering food by phone: you call the restaurant (the server), say what you want (the request), wait, and a delivery arrives later (the response).",
            code = """
// Request:  GET https://api.example.com/users/1
// Response: status 200
// Body:     {"id":1,"name":"Sam"}

// Other examples
// GET    /users      read all users
// POST   /users      create a user
// DELETE /users/1    remove user 1
""".trimIndent(),
            titleBn = "ওয়েব অ্যাপ সার্ভারের সঙ্গে কীভাবে কথা বলে",
            textBn = "বেশিরভাগ অ্যাপের এমন ডেটা লাগে যা সার্ভারে থাকে: আবহাওয়া, পোস্ট, পণ্য। তোমার পেজ ইন্টারনেটে HTTP দিয়ে তা চেয়ে নেয়।\n\nREST API জিনিসের জন্য URL আর কাজের জন্য ক্রিয়া ব্যবহার করে। GET ডেটা পড়ে, POST বানায়, PUT বা PATCH আপডেট করে, DELETE মুছে ফেলে।\n\nসার্ভার একটি স্ট্যাটাস কোড দিয়ে উত্তর দেয়। 200 মানে ঠিক আছে। 404 মানে পাওয়া যায়নি। 500 মানে সার্ভারে গোলমাল।\n\nফোনে খাবার অর্ডারের মতো ভাবো: রেস্তোরাঁয় (সার্ভার) ফোন করে কী চাও বলো (রিকোয়েস্ট), অপেক্ষা করো, আর পরে ডেলিভারি আসে (রেসপন্স)।"
        ),
        LessonPage(
            title = "JSON: data as text",
            text = "Servers send data as text in a format called JSON (JavaScript Object Notation). It looks like a JavaScript object, but it is just a string.\n\nJSON.parse(text) turns the text into a real object you can use. JSON.stringify(value) turns a value back into text.\n\nJSON rules are stricter: keys must be in double quotes, and text values need double quotes too. Functions and undefined are dropped by stringify, but null is kept.\n\nThink of JSON as a sealed delivery box. parse opens the box, stringify packs it again.",
            code = """
const text = '{"name":"Sam","tags":["a","b"]}';
const data = JSON.parse(text);
console.log(data.tags.length);
// Output: 2
console.log(JSON.stringify({ ok: true, n: 1 }));
// Output: {"ok":true,"n":1}
console.log(JSON.stringify({ a: undefined, b: null }));
// Output: {"b":null}
""".trimIndent(),
            titleBn = "JSON: টেক্সট হিসেবে ডেটা",
            textBn = "সার্ভার ডেটা পাঠায় JSON (JavaScript Object Notation) নামের ফরম্যাটে টেক্সট হিসেবে। এটা দেখতে JavaScript অবজেক্টের মতো, কিন্তু আসলে শুধু একটি স্ট্রিং।\n\nJSON.parse(text) টেক্সটকে ব্যবহারযোগ্য আসল অবজেক্ট বানায়। JSON.stringify(value) মানকে আবার টেক্সটে বদলায়।\n\nJSON-এর নিয়ম কড়া: কী ডাবল কোটে থাকতে হয়, টেক্সট মানও ডাবল কোটে। stringify ফাংশন আর undefined বাদ দেয়, কিন্তু null রাখে।\n\nJSON-কে একটি সিল করা ডেলিভারি বাক্স ভাবো। parse বাক্স খোলে, stringify আবার প্যাক করে।"
        ),
        LessonPage(
            title = "Using fetch step by step",
            text = "fetch(url) sends a GET request and returns a promise of a Response. Combine it with async/await to keep the code readable.\n\nStep 1: const res = await fetch(url) waits for the server's answer.\nStep 2: check res.ok. It is true for statuses like 200.\nStep 3: const data = await res.json() reads the body and parses the JSON. This is another promise, so it needs its own await.\n\nIf something goes wrong, throw an error and handle it with catch.\n\nThe fetch itself never completes instantly, so the lines after a plain fetch run first.",
            code = """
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
// Success prints the name; a 404 prints: HTTP 404
""".trimIndent(),
            titleBn = "ধাপে ধাপে fetch ব্যবহার",
            textBn = "fetch(url) একটি GET রিকোয়েস্ট পাঠায় আর Response-এর একটি প্রমিজ ফেরত দেয়। কোড পড়তে সহজ রাখতে async/await-এর সঙ্গে ব্যবহার করো।\n\nধাপ ১: const res = await fetch(url) সার্ভারের উত্তরের জন্য অপেক্ষা করে।\nধাপ ২: res.ok দেখো। 200-এর মতো স্ট্যাটাসে এটা true।\nধাপ ৩: const data = await res.json() বডি পড়ে JSON পার্স করে। এটা আরেকটি প্রমিজ, তাই নিজের await লাগে।\n\nকিছু ভুল হলে error throw করো আর catch দিয়ে সামলাও।\n\nfetch কখনো তাৎক্ষণিকভাবে শেষ হয় না, তাই সাধারণ fetch-এর পরের লাইনগুলো আগে চলে।"
        ),
        LessonPage(
            title = "Sending data and the 404 trap",
            text = "To send data, pass a second argument to fetch: the method, the headers and the body. The body must be text, so use JSON.stringify.\n\nBig trap: fetch only rejects when the network fails. A 404 or 500 still counts as a successful delivery, so the promise resolves! You must check res.ok yourself, or your code will try to read an error page as data.\n\nAlso remember: anything in browser JavaScript is visible to every visitor. Never put a secret API key there. Keep secrets on a server, in environment variables.",
            code = """
async function createUser(user) {
  const res = await fetch("/users", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(user)
  });
  if (!res.ok) throw new Error("Failed: " + res.status);
  return res.json();
}
// Never put secret API keys in browser code
""".trimIndent(),
            titleBn = "ডেটা পাঠানো আর 404-এর ফাঁদ",
            textBn = "ডেটা পাঠাতে fetch-কে দ্বিতীয় আর্গুমেন্ট দাও: method, headers আর body। body অবশ্যই টেক্সট হতে হবে, তাই JSON.stringify ব্যবহার করো।\n\nবড় ফাঁদ: fetch শুধু নেটওয়ার্ক বিকল হলে reject করে। 404 বা 500 ও সফল ডেলিভারি গণ্য হয়, তাই প্রমিজ resolve হয়! res.ok তোমাকেই দেখে নিতে হবে, নয়তো কোড এরর পেজকে ডেটা ভেবে পড়তে যাবে।\n\nআরও মনে রাখো: ব্রাউজারের JavaScript-এর সবকিছু প্রত্যেক ভিজিটর দেখতে পায়। সেখানে গোপন API key কখনো রেখো না। গোপন জিনিস সার্ভারে, এনভায়রনমেন্ট ভ্যারিয়েবলে রাখো।"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Common mistakes:\n\n1. Forgetting await before res.json(), so you get a promise instead of data.\n2. Not checking res.ok.\n3. Trying to read the result of fetch on the next line without waiting. The order of prints is 1, 3, 2, because the response arrives later.\n4. Sending an object without JSON.stringify.\n5. Leaving secret keys in front-end code.\n\nPractice idea: write a function that fetches a list of items from any public API you like, checks res.ok, and prints the first item's name. Wrap the call in try/catch and print a friendly message if it fails.",
            code = """
async function main() {
  try {
    const res = await fetch("https://api.example.com/items");
    if (!res.ok) throw new Error("HTTP " + res.status);
    const items = await res.json();
    console.log(items[0].name);
  } catch (err) {
    console.log("Could not load items:", err.message);
  }
}
main();
""".trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলন",
            textBn = "সাধারণ ভুলগুলো:\n\n১. res.json()-এর আগে await ভুলে যাওয়া, ফলে ডেটার বদলে প্রমিজ পাওয়া।\n২. res.ok না দেখা।\n৩. অপেক্ষা না করে পরের লাইনেই fetch-এর ফল পড়তে চাওয়া। ছাপার ক্রম হয় 1, 3, 2, কারণ উত্তর পরে আসে।\n৪. JSON.stringify ছাড়া অবজেক্ট পাঠানো।\n৫. ফ্রন্ট-এন্ড কোডে গোপন key রেখে দেওয়া।\n\nঅনুশীলনের আইডিয়া: তোমার পছন্দের যেকোনো পাবলিক API থেকে আইটেমের তালিকা আনার একটি ফাংশন লেখো, res.ok পরীক্ষা করো আর প্রথম আইটেমের নাম ছাপাও। কলটিকে try/catch-এ মুড়ে দাও, ব্যর্থ হলে একটি বন্ধুত্বপূর্ণ বার্তা ছাপাও।"
        )
    ),

    "Error Handling" to listOf(
        LessonPage(
            title = "Errors are normal",
            text = "Errors happen in every program: bad user input, a missing file, a failed network request. They are not a sign that you are a bad programmer.\n\nWhen code throws an error and nobody catches it, the program stops at that line and prints a red message. Everything after it never runs.\n\nError handling means preparing for trouble so that your program can recover or at least explain what went wrong.\n\nThe error message is a gift: it names the type of error, tells you what happened, and shows the line number. Read it from the top.",
            code = """
console.log("before");
null.x;
console.log("after");
// Output: before
// Then the program stops with:
// TypeError: Cannot read properties of null
""".trimIndent(),
            titleBn = "এরর স্বাভাবিক ব্যাপার",
            textBn = "প্রতিটি প্রোগ্রামে এরর হয়: ভুল ইনপুট, হারানো ফাইল, ব্যর্থ নেটওয়ার্ক রিকোয়েস্ট। এরর মানেই তুমি খারাপ প্রোগ্রামার, তা নয়।\n\nকোড এরর throw করলে আর কেউ তা না ধরলে প্রোগ্রাম সেই লাইনেই থেমে যায় আর লাল বার্তা ছাপে। এর পরের কিছুই চলে না।\n\nএরর হ্যান্ডলিং মানে সমস্যার জন্য আগে থেকে তৈরি থাকা, যাতে প্রোগ্রাম সামলে নিতে পারে বা অন্তত বলতে পারে কী ভুল হয়েছে।\n\nএরর বার্তা একটি উপহার: এটা এররের ধরন বলে, কী ঘটেছে জানায় আর লাইন নম্বর দেখায়। উপর থেকে পড়ো।"
        ),
        LessonPage(
            title = "try, catch and finally",
            text = "try / catch is a safety net under a trapeze artist.\n\nPut risky code inside try. If anything inside throws an error, JavaScript immediately jumps to the catch block, skipping the rest of try. The catch receives an error object with err.name (the type) and err.message (what happened).\n\nThe finally block runs ALWAYS, whether there was an error or not. It is perfect for cleanup, like hiding a loading spinner.\n\nAfter catch, the program continues normally.",
            code = """
try {
  console.log("start");
  JSON.parse("{bad");
  console.log("never printed");
} catch (err) {
  console.log(err.name);
} finally {
  console.log("cleanup");
}
// Output: start
// Output: SyntaxError
// Output: cleanup
""".trimIndent(),
            titleBn = "try, catch আর finally",
            textBn = "try / catch হলো ট্রাপিজ শিল্পীর নিচের সেফটি নেট।\n\nঝুঁকিপূর্ণ কোড try-এর ভেতরে রাখো। ভেতরে কোনো এরর throw হলে JavaScript সঙ্গে সঙ্গে catch ব্লকে চলে যায়, try-এর বাকি অংশ বাদ দিয়ে। catch একটি এরর অবজেক্ট পায়, যাতে err.name (ধরন) আর err.message (কী ঘটেছে) থাকে।\n\nfinally ব্লক সবসময় চলে, এরর হোক বা না হোক। লোডিং স্পিনার লুকানোর মতো পরিষ্কারের কাজে এটা একদম উপযুক্ত।\n\ncatch-এর পর প্রোগ্রাম স্বাভাবিকভাবে এগিয়ে যায়।"
        ),
        LessonPage(
            title = "Throwing your own errors",
            text = "You can raise errors yourself with throw. This is how a function says: I cannot continue with this input.\n\nAlways throw Error objects, such as throw new Error(\"Not a number\"), not plain strings. An Error carries a message and a stack trace, a map of where it began.\n\nBuilt-in types include TypeError (wrong kind of value), RangeError (number out of range) and SyntaxError (bad syntax or bad JSON).\n\nIn the example, parseAge checks the input. The caller wraps it in try/catch and prints the problem in a friendly way.",
            code = """
function parseAge(text) {
  const n = Number(text);
  if (Number.isNaN(n)) throw new Error("Not a number: " + text);
  if (n < 0) throw new RangeError("Negative age");
  return n;
}
try {
  console.log(parseAge("20"));
  console.log(parseAge("abc"));
} catch (err) {
  console.log(err.name + ": " + err.message);
}
// Output: 20
// Output: Error: Not a number: abc
""".trimIndent(),
            titleBn = "নিজে error throw করা",
            textBn = "তুমি নিজেও throw দিয়ে এরর তুলতে পারো। এভাবেই ফাংশন বলে: এই ইনপুট নিয়ে আমি এগোতে পারব না।\n\nসবসময় Error অবজেক্ট throw করো, যেমন throw new Error(\"Not a number\"), সাধারণ স্ট্রিং নয়। Error-এ বার্তা আর স্ট্যাক ট্রেস থাকে, যা কোথায় শুরু হয়েছিল তার নকশা।\n\nবিল্ট-ইন ধরনগুলোর মধ্যে আছে TypeError (ভুল ধরনের মান), RangeError (সীমার বাইরের সংখ্যা) আর SyntaxError (ভুল সিনট্যাক্স বা ভুল JSON)।\n\nউদাহরণে parseAge ইনপুট পরীক্ষা করে। কলার তাকে try/catch-এ মুড়ে সমস্যাটা বন্ধুত্বপূর্ণভাবে ছাপে।"
        ),
        LessonPage(
            title = "Errors with async and loops",
            text = "With async/await, the same try / catch handles rejected promises. await turns a rejected promise into a thrown error, which catch then receives.\n\nTry / catch inside a loop lets the loop continue after a bad item. Trace: values [1, 0, 2]. For 1: r becomes \"1\". For 0: throw, catch adds \"E\". For 2: r becomes \"1E2\". The bad value did not stop the others.\n\nA surprise about finally: even when try has a return, finally runs BEFORE the function hands back the value.",
            code = """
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
// Output: 1E2
async function g() {
  try { await Promise.reject(new Error("x")); }
  catch (e) { console.log("caught"); }
}
""".trimIndent(),
            titleBn = "async আর লুপে এরর",
            textBn = "async/await-এ একই try / catch ব্যর্থ প্রমিজ সামলায়। await ব্যর্থ প্রমিজকে throw করা এররে বদলে দেয়, যা catch পায়।\n\nলুপের ভেতরে try / catch থাকলে খারাপ আইটেমের পরেও লুপ চলতে থাকে। ট্রেস করো: মান [1, 0, 2]। 1-এর জন্য r হয় \"1\"। 0-এর জন্য throw হয়, catch \"E\" যোগ করে। 2-এর জন্য r হয় \"1E2\"। খারাপ মানটি অন্যদের থামায়নি।\n\nfinally নিয়ে একটি চমক: try-তে return থাকলেও ফাংশন মান ফেরত দেওয়ার আগে finally চলে।"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Common mistakes:\n\n1. Wrapping the whole program in one huge try. Catch close to the risky line.\n2. An empty catch block that hides the problem. At least print the message.\n3. Throwing a string instead of an Error.\n4. Forgetting that try / catch does not catch errors from setTimeout callbacks or un-awaited promises.\n\nPractice idea: write a function safeDivide(a, b) that throws an Error when b is 0. Call it with 10 and 2, then with 5 and 0, each inside try/catch. Print the result or the message. Add a finally that prints \"done\" each time.",
            code = """
function safeDivide(a, b) {
  if (b === 0) throw new Error("Cannot divide by zero");
  return a / b;
}
for (const [x, y] of [[10, 2], [5, 0]]) {
  try {
    console.log(safeDivide(x, y));
  } catch (e) {
    console.log(e.message);
  } finally {
    console.log("done");
  }
}
// Output: 5, done, Cannot divide by zero, done
""".trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলন",
            textBn = "সাধারণ ভুলগুলো:\n\n১. পুরো প্রোগ্রাম একটি বিশাল try-তে মুড়ে ফেলা। ঝুঁকির লাইনের কাছেই catch করো।\n২. খালি catch ব্লক, যা সমস্যা লুকিয়ে ফেলে। অন্তত বার্তাটা ছাপাও।\n৩. Error-এর বদলে স্ট্রিং throw করা।\n৪. ভুলে যাওয়া যে try / catch setTimeout কলব্যাক বা await না করা প্রমিজের এরর ধরে না।\n\nঅনুশীলনের আইডিয়া: safeDivide(a, b) লেখো, যা b 0 হলে Error throw করে। 10 আর 2 দিয়ে, তারপর 5 আর 0 দিয়ে ডাকো, প্রতিটি try/catch-এর ভেতরে। ফলাফল বা বার্তা ছাপাও। প্রতিবার \"done\" ছাপা একটি finally যোগ করো।"
        )
    ),

    "Regular Expressions" to listOf(
        LessonPage(
            title = "A search stencil for text",
            text = "A regular expression, or regex, describes a pattern of text. Think of a stencil: you lay it over a text and only the parts that fit its shape show through.\n\nIn JavaScript you write a regex between slashes: /cat/. This simplest pattern matches the letters c, a, t in a row.\n\nFlags go after the closing slash. g means find ALL matches, not just the first. i means ignore upper and lower case.\n\nThe easiest method to start with is regex.test(text), which gives true if the pattern is found anywhere in the text, otherwise false.",
            code = """
console.log(/cat/.test("concatenate"));
// Output: true
console.log(/cat/.test("dog"));
// Output: false
console.log(/CAT/i.test("My cat"));
// Output: true
""".trimIndent(),
            titleBn = "টেক্সটের জন্য সার্চ স্টেনসিল",
            textBn = "রেগুলার এক্সপ্রেশন (regular expression), সংক্ষেপে regex, টেক্সটের একটি নকশা বর্ণনা করে। স্টেনসিলের কথা ভাবো: টেক্সটের ওপর বসালে শুধু যে অংশগুলো তার আকারে মেলে সেগুলো দেখা যায়।\n\nJavaScript-এ regex লেখা হয় দুই স্ল্যাশের মাঝে: /cat/। এই সবচেয়ে সহজ নকশা পরপর c, a, t অক্ষরে মেলে।\n\nফ্ল্যাগ বন্ধ স্ল্যাশের পরে বসে। g মানে শুধু প্রথমটি নয়, সব মিল খোঁজো। i মানে বড় আর ছোট হাতের অক্ষর উপেক্ষা করো।\n\nশুরু করার সবচেয়ে সহজ মেথড regex.test(text), যা টেক্সটের কোথাও নকশা পেলে true দেয়, নইলে false।"
        ),
        LessonPage(
            title = "Special pieces",
            text = "Regex has special symbols that stand for kinds of characters.\n\n\\d is one digit. \\w is a letter, digit or underscore. \\s is whitespace. A dot . is any character. [abc] is one of a, b or c. [a-z] is any lowercase letter. ^ marks the start of the text and a dollar-style end marker is the end of it.\n\nQuantifiers say how many: + means one or more, * means zero or more, ? means optional, and {2,4} means between 2 and 4.\n\nSo \\d+ means 'one or more digits in a row', which finds whole numbers.",
            code = """
console.log("Order 66 and 7".match(/\d+/g));
// Output: [ '66', '7' ]
console.log("cat bat rat".match(/[cb]at/g).length);
// Output: 2
console.log(/colou?r/.test("color"));
// Output: true
console.log(/colou?r/.test("colouur"));
// Output: false
""".trimIndent(),
            titleBn = "বিশেষ অংশগুলো",
            textBn = "Regex-এ কিছু বিশেষ চিহ্ন আছে, যা বিভিন্ন ধরনের অক্ষর বোঝায়।\n\n\\d মানে একটি ডিজিট। \\w মানে অক্ষর, ডিজিট বা আন্ডারস্কোর। \\s মানে ফাঁকা জায়গা। ডট . মানে যেকোনো অক্ষর। [abc] মানে a, b বা c-এর একটি। [a-z] মানে যেকোনো ছোট হাতের অক্ষর। ^ লেখার শুরু বোঝায়।\n\nকোয়ান্টিফায়ার (quantifier) বলে কতগুলো: + মানে এক বা একাধিক, * মানে শূন্য বা একাধিক, ? মানে ঐচ্ছিক, আর {2,4} মানে 2 থেকে 4।\n\nতাই \\d+ মানে 'পরপর এক বা একাধিক ডিজিট', যা পূর্ণ সংখ্যা খুঁজে বের করে।"
        ),
        LessonPage(
            title = "match and replace",
            text = "Two more methods put regex to work.\n\ntext.match(regex) returns the matches. With the g flag you get an array of all matches. Without g you get the first match together with its groups.\n\nParentheses make groups, which let you read parts of a match. In /(\\w+)=(\\w+)/ on \"key=value\", group 1 is key and group 2 is value.\n\ntext.replace(regex, replacement) swaps the matches. Without g only the first match changes, so add g to replace all.\n\nThe original string never changes. You get a new string back.",
            code = """
const m = "key=value".match(/(\w+)=(\w+)/);
console.log(m[1], m[2]);
// Output: key value
console.log("a1b22".replace(/\d/g, "#"));
// Output: a#b##
console.log("banana".replace(/a/g, "4"));
// Output: b4n4n4
""".trimIndent(),
            titleBn = "match আর replace",
            textBn = "আরও দুটি মেথড regex-কে কাজে লাগায়।\n\ntext.match(regex) মিলগুলো ফেরত দেয়। g ফ্ল্যাগ থাকলে সব মিলের একটি অ্যারে পাওয়া যায়। g না থাকলে প্রথম মিলটি তার গ্রুপসহ পাওয়া যায়।\n\nবন্ধনী গ্রুপ বানায়, যা দিয়ে মিলের অংশ পড়া যায়। \"key=value\"-তে /(\\w+)=(\\w+)/ চালালে গ্রুপ 1 হলো key আর গ্রুপ 2 হলো value।\n\ntext.replace(regex, replacement) মিলগুলো বদলে দেয়। g ছাড়া শুধু প্রথম মিল বদলায়, তাই সব বদলাতে g যোগ করো।\n\nআসল স্ট্রিং কখনো বদলায় না। তুমি একটি নতুন স্ট্রিং ফেরত পাও।"
        ),
        LessonPage(
            title = "Greedy matching and a real example",
            text = "By default, quantifiers are greedy: they grab as much text as they can. On \"<b>x</b>\", the pattern /<.+>/ matches the WHOLE text, 8 characters, because .+ swallows everything up to the last >.\n\nAdd a question mark to make it lazy, which takes as little as possible: /<.+?>/ matches just \"<b>\".\n\nA practical use is checking input, such as a simple email shape: ^ and the end marker make the pattern cover the whole text, not just a part of it.\n\nRegex gets powerful and hard to read fast. Keep patterns small and test them on examples.",
            code = """
console.log("<b>x</b>".match(/<.+>/)[0].length);
// Output: 8
console.log("<b>x</b>".match(/<.+?>/)[0]);
// Output: <b>
console.log(/^[a-z]+@[a-z]+\.com/.test("sam@mail.com"));
// Output: true
const d = "2024-05-17".replace(/(\d+)-(\d+)-(\d+)/, (m, y, mo, dd) => dd + "/" + mo + "/" + y);
console.log(d);
// Output: 17/05/2024
""".trimIndent(),
            titleBn = "গ্রিডি ম্যাচিং আর একটি বাস্তব উদাহরণ",
            textBn = "ডিফল্টভাবে কোয়ান্টিফায়ার গ্রিডি (greedy), অর্থাৎ যত বেশি টেক্সট পারে তত নেয়। \"<b>x</b>\"-এ /<.+>/ নকশা পুরো টেক্সটের সঙ্গে, 8টি অক্ষরে, মেলে, কারণ .+ শেষ > পর্যন্ত সবকিছু গিলে ফেলে।\n\nপ্রশ্নবোধক চিহ্ন যোগ করলে তা লেজি (lazy) হয়, মানে যতটা কম সম্ভব নেয়: /<.+?>/ শুধু \"<b>\"-এর সঙ্গে মেলে।\n\nবাস্তব ব্যবহার হলো ইনপুট যাচাই, যেমন সহজ ইমেইলের গড়ন। ^ আর শেষ চিহ্ন নকশাকে শুধু একটি অংশে নয়, পুরো টেক্সটে ছড়িয়ে দেয়।\n\nRegex দ্রুত শক্তিশালী কিন্তু পড়তে কঠিন হয়ে যায়। নকশা ছোট রাখো আর উদাহরণ দিয়ে পরীক্ষা করো।"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Common mistakes:\n\n1. Forgetting the g flag, so only the first match is found or replaced.\n2. Forgetting that a dot matches any character. To match a real dot, write a backslash before it.\n3. match with g returns null when nothing matches, so check before using .length.\n4. Writing patterns that are too clever. Simple is better.\n\nPractice idea: from the text \"Call 017-123 or 018-456\", use match with /\\d+/g to list all number groups. Then use replace to change every digit into a star. Finally, test whether a word starts with a capital letter using /^[A-Z]/.",
            code = """
const text = "Call 017-123 or 018-456";
console.log(text.match(/\d+/g));
// Output: [ '017', '123', '018', '456' ]
console.log(text.replace(/\d/g, "*"));
// Output: Call ***-*** or ***-***
console.log(/^[A-Z]/.test("Hello"), /^[A-Z]/.test("hello"));
// Output: true false
""".trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলন",
            textBn = "সাধারণ ভুলগুলো:\n\n১. g ফ্ল্যাগ ভুলে যাওয়া, ফলে শুধু প্রথম মিল খোঁজা বা বদলানো হয়।\n২. ভুলে যাওয়া যে ডট যেকোনো অক্ষরে মেলে। আসল ডট মেলাতে তার আগে ব্যাকস্ল্যাশ লেখো।\n৩. g সহ match কিছু না মিললে null দেয়, তাই .length ব্যবহারের আগে পরীক্ষা করো।\n৪. অতি চালাক নকশা লেখা। সহজই ভালো।\n\nঅনুশীলনের আইডিয়া: \"Call 017-123 or 018-456\" টেক্সট থেকে /\\d+/g দিয়ে match করে সব সংখ্যার গুচ্ছ তালিকা করো। তারপর replace দিয়ে প্রতিটি ডিজিট তারকা চিহ্নে বদলাও। শেষে /^[A-Z]/ দিয়ে পরীক্ষা করো কোনো শব্দ বড় হাতের অক্ষর দিয়ে শুরু হয়েছে কি না।"
        )
    ),

    "Map, Set & Generators" to listOf(
        LessonPage(
            title = "Set: a guest list with no repeats",
            text = "A Set is a collection of unique values. Imagine a guest list that refuses to write the same name twice.\n\nCreate one with new Set(). Use add to put a value in, has to ask whether a value is inside, delete to remove it, and size for the count. Adding a value that is already there does nothing.\n\nThe quickest way to remove duplicates from an array is to pour it through a Set: [...new Set(array)].\n\nA string is also a collection of characters, so new Set(\"hello\") keeps h, e, l, o. The second l is dropped.",
            code = """
const seen = new Set([1, 2, 2, 3]);
console.log(seen.size, seen.has(2));
// Output: 3 true
seen.add(2);
seen.add(4);
console.log([...seen]);
// Output: [ 1, 2, 3, 4 ]
console.log([...new Set("hello")].join(""));
// Output: helo
""".trimIndent(),
            titleBn = "Set: পুনরাবৃত্তিহীন অতিথি তালিকা",
            textBn = "Set হলো অনন্য (unique) মানের সংগ্রহ। ভাবো, একটি অতিথি তালিকা, যেখানে একই নাম দুবার লেখা হয় না।\n\nnew Set() দিয়ে বানাও। মান ঢোকাতে add, আছে কি না জানতে has, সরাতে delete আর সংখ্যা জানতে size ব্যবহার করো। যে মান আগেই আছে তা আবার যোগ করলে কিছুই হয় না।\n\nঅ্যারে থেকে ডুপ্লিকেট সরানোর দ্রুততম উপায় হলো তাকে Set-এর ভেতর দিয়ে ঢালা: [...new Set(array)]।\n\nস্ট্রিংও অক্ষরের সংগ্রহ, তাই new Set(\"hello\") রাখে h, e, l, o। দ্বিতীয় l বাদ পড়ে।"
        ),
        LessonPage(
            title = "Map: a coat check with any ticket",
            text = "A Map stores key-value pairs, like an object, but with two upgrades. Keys can be ANY type, including numbers and objects (object keys always turn into text). And a Map remembers insertion order and knows its own size.\n\nUse set(key, value) to store, get(key) to read, has(key) and delete(key). set returns the map, so calls can be chained.\n\nThe number 1 and the string \"1\" are different keys in a Map.\n\nLoop with for (const [key, value] of map), using destructuring on each pair.",
            code = """
const ages = new Map();
ages.set("Sam", 20).set("Ann", 22);
console.log(ages.get("Ann"), ages.size);
// Output: 22 2
for (const [name, age] of ages) {
  console.log(name + ":" + age);
}
// Output: Sam:20
// Output: Ann:22
const m = new Map([[1, "a"], ["1", "b"]]);
console.log(m.size);
// Output: 2
""".trimIndent(),
            titleBn = "Map: যেকোনো টিকেটের কোট-চেক",
            textBn = "Map কী-ভ্যালু জোড়া রাখে, অবজেক্টের মতো, কিন্তু দুটি উন্নতি সহ। কী যেকোনো ধরনের হতে পারে, সংখ্যা এমনকি অবজেক্টও (অবজেক্টের কী সবসময় টেক্সটে বদলে যায়)। আর Map ঢোকানোর ক্রম মনে রাখে এবং নিজের size জানে।\n\nরাখতে set(key, value), পড়তে get(key), এছাড়া has(key) আর delete(key) ব্যবহার করো। set map-টিকেই ফেরত দেয়, তাই কল পরপর জোড়া যায়।\n\nসংখ্যা 1 আর স্ট্রিং \"1\" Map-এ আলাদা কী।\n\nfor (const [key, value] of map) দিয়ে লুপ চালাও, প্রতিটি জোড়ায় ডিস্ট্রাকচারিং ব্যবহার করে।"
        ),
        LessonPage(
            title = "Iterables and for...of",
            text = "Arrays, strings, Sets and Maps are all iterable: they can hand out their items one by one. Iterables work with for...of loops and with spread.\n\nfor (const x of collection) visits every item in order. Spread [...collection] pours all items into a new array.\n\nA plain object is not iterable by default. That is why for...of does not work on one, and why Object.entries is needed.\n\nThis shared protocol is why so many different things can be looped in the same simple way.",
            code = """
for (const ch of "hi") console.log(ch);
// Output: h
// Output: i
const s = new Set(["a", "b"]);
for (const v of s) console.log(v);
// Output: a
// Output: b
console.log([...new Map([["x", 1]])]);
// Output: [ [ 'x', 1 ] ]
""".trimIndent(),
            titleBn = "ইটারেবল আর for...of",
            textBn = "অ্যারে, স্ট্রিং, Set আর Map সবই ইটারেবল (iterable): তারা তাদের আইটেম একটি একটি করে তুলে দিতে পারে। ইটারেবল for...of লুপ আর স্প্রেডের সঙ্গে কাজ করে।\n\nfor (const x of collection) প্রতিটি আইটেম ক্রমানুসারে ঘুরে দেখে। স্প্রেড [...collection] সব আইটেম নতুন অ্যারেতে ঢালে।\n\nসাধারণ অবজেক্ট ডিফল্টভাবে ইটারেবল নয়। এ কারণেই তার ওপর for...of চলে না, আর Object.entries লাগে।\n\nএই সর্বজনীন নিয়মের কারণেই এত ভিন্ন জিনিসকে একই সহজ উপায়ে লুপ করা যায়।"
        ),
        LessonPage(
            title = "Generators: a vending machine",
            text = "A generator is a function that can pause and continue later. It is like a vending machine that hands out one snack each time you press the button.\n\nWrite it with function* and use yield to hand out a value and pause. Calling the generator does not run it. It gives you an iterator. Each call to next() resumes the function until the next yield and returns { value, done }.\n\nWhen the function ends, done becomes true. Spread and for...of use only the yielded values, not a final return value.\n\nGenerators are great for long or even endless sequences, because values are made only when asked for.",
            code = """
function* count(limit) {
  for (let i = 1; i <= limit; i++) yield i;
}
console.log([...count(3)]);
// Output: [ 1, 2, 3 ]
const it = count(2);
console.log(it.next().value, it.next().value, it.next().done);
// Output: 1 2 true
""".trimIndent(),
            titleBn = "জেনারেটর: ভেন্ডিং মেশিন",
            textBn = "জেনারেটর (generator) এমন ফাংশন, যে থামতে পারে আর পরে আবার চলতে পারে। এটা ভেন্ডিং মেশিনের মতো, যেখানে বোতাম চাপলে প্রতিবার একটি করে স্ন্যাক পাওয়া যায়।\n\nfunction* দিয়ে লেখো আর yield দিয়ে মান দিয়ে থামো। জেনারেটর ডাকলে তা চলে না, বরং একটি ইটারেটর পাওয়া যায়। প্রতিবার next() ডাকলে ফাংশন পরের yield পর্যন্ত চলে আর { value, done } ফেরত দেয়।\n\nফাংশন শেষ হলে done হয় true। স্প্রেড আর for...of শুধু yield করা মান নেয়, শেষের return মান নয়।\n\nজেনারেটর লম্বা বা এমনকি অন্তহীন ক্রমের জন্য দারুণ, কারণ মান শুধু চাইলেই তৈরি হয়।"
        ),
        LessonPage(
            title = "Common mistakes and practice",
            text = "Common mistakes:\n\n1. Using an array and filtering duplicates by hand when a Set does it in one line.\n2. Using map[key] on a Map. Use map.get(key), because the square-bracket way sets a plain property, not a stored pair.\n3. Forgetting that a Set has size, not length.\n4. Calling a generator and expecting it to run immediately. It only runs as you ask for values.\n\nPractice idea: given [3, 1, 3, 2, 1], build a Set to get the unique values and print its size. Then use a Map to count how many times each number appears. Finally write a generator that yields the even numbers up to 10.",
            code = """
const nums = [3, 1, 3, 2, 1];
console.log(new Set(nums).size);
// Output: 3
const counts = new Map();
for (const n of nums) {
  counts.set(n, (counts.get(n) || 0) + 1);
}
console.log([...counts]);
// Output: [ [ 3, 2 ], [ 1, 2 ], [ 2, 1 ] ]
function* evens(max) {
  for (let i = 2; i <= max; i += 2) yield i;
}
console.log([...evens(10)]);
""".trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলন",
            textBn = "সাধারণ ভুলগুলো:\n\n১. যেখানে Set এক লাইনে কাজ করে দেয়, সেখানে হাতে ডুপ্লিকেট ছেঁকে ফেলা।\n২. Map-এ map[key] ব্যবহার করা। map.get(key) ব্যবহার করো, কারণ বর্গ বন্ধনীর পথে সাধারণ প্রপার্টি বসে, সংরক্ষিত জোড়া নয়।\n৩. ভুলে যাওয়া যে Set-এ length নেই, আছে size।\n৪. জেনারেটর ডেকেই তা সঙ্গে সঙ্গে চলবে আশা করা। তুমি মান চাইলেই শুধু সে চলে।\n\nঅনুশীলনের আইডিয়া: [3, 1, 3, 2, 1] থেকে Set বানিয়ে অনন্য মান পাও আর তার size ছাপাও। তারপর Map দিয়ে গোনো প্রতিটি সংখ্যা কতবার এসেছে। শেষে 10 পর্যন্ত জোড় সংখ্যা yield করা একটি জেনারেটর লেখো।"
        )
    )
)
