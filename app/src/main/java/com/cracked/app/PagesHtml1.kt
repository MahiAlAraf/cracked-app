package com.cracked.app

internal val PAGES_HTML_1: Map<String, List<LessonPage>> = mapOf(
    "Page Structure" to listOf(
            LessonPage(
                title = "What is a web page?",
                text = "A web page is just a text file that tells the browser what to show. HTML stands for HyperText Markup Language. \"Markup\" means you wrap your text in labels, called tags, that say what each piece is: a heading, a paragraph, a picture.\n\nThink of a house plan. The plan is not the house, but the builder reads it and builds rooms. The browser is the builder, and your HTML file is the plan.\n\nYou can write HTML in any plain text editor, save it as index.html, and double-click it. The browser opens it and draws the page.",
                code = "",
                titleBn = "ওয়েব পেজ কী?",
                textBn = "একটি ওয়েব পেজ আসলে একটি সাধারণ টেক্সট ফাইল, যা ব্রাউজারকে বলে কী দেখাতে হবে। HTML-এর পুরো নাম HyperText Markup Language। \"Markup\" মানে তোমার লেখাকে কিছু লেবেল (ট্যাগ বা tag) দিয়ে ঘিরে দেওয়া, যাতে বোঝা যায় এটি হেডিং, প্যারাগ্রাফ নাকি ছবি।\n\nভাবো একটি বাড়ির নকশার কথা। নকশা নিজে বাড়ি নয়, কিন্তু মিস্ত্রি সেটা দেখে ঘর বানায়। ব্রাউজার হলো মিস্ত্রি, আর তোমার HTML ফাইল হলো নকশা।\n\nযেকোনো সাধারণ টেক্সট এডিটরে HTML লিখে index.html নামে সেভ করে ডাবল ক্লিক করলেই ব্রাউজার পেজটি এঁকে দেখায়।"
            ),
            LessonPage(
                title = "Tags and elements",
                text = "A tag is a word inside angle brackets, like <p>. Most tags come in pairs: an opening tag <p> and a closing tag </p>. The closing tag has a slash.\n\nEverything from the opening tag to the closing tag, including the text between them, is called an element. Think of a sandwich: the two slices of bread are the tags and the filling is the content.\n\nThe browser shows only the content. The tags themselves are invisible. Some tags, like <br> or <img>, have no content and no closing tag.",
                code = """
                <h1>My first page</h1>
                <p>This is a paragraph.</p>
                <p>Tags are <b>invisible</b>, text is not.</p>
                """.trimIndent(),
                titleBn = "ট্যাগ ও এলিমেন্ট",
                textBn = "ট্যাগ (tag) হলো < > চিহ্নের ভেতরের একটি শব্দ, যেমন <p>। বেশিরভাগ ট্যাগ জোড়ায় আসে: একটি শুরুর (opening) ট্যাগ <p> এবং একটি শেষের (closing) ট্যাগ </p>। শেষের ট্যাগে একটি স্ল্যাশ (/) থাকে।\n\nশুরুর ট্যাগ থেকে শেষের ট্যাগ পর্যন্ত সবকিছু, মাঝের লেখাসহ, একটি এলিমেন্ট (element)। স্যান্ডউইচের কথা ভাবো: দুই পাউরুটি হলো ট্যাগ আর ভেতরের পুর হলো কনটেন্ট।\n\nব্রাউজার শুধু কনটেন্ট দেখায়, ট্যাগ দেখা যায় না। <br> বা <img> এর মতো কিছু ট্যাগের কনটেন্ট নেই, তাই শেষের ট্যাগও নেই।"
            ),
            LessonPage(
                title = "The skeleton: head and body",
                text = "Every page has the same skeleton. First comes <!DOCTYPE html>, which tells the browser \"this is modern HTML\". Then the <html> element wraps everything.\n\nInside it are two rooms. The <head> is the filing cabinet: it holds information about the page, such as the title shown on the browser tab. The <body> is the living room: everything inside it appears in the window.\n\nWhat the browser shows: a tab named \"My page\", and in the window a big heading \"Hello\" followed by a paragraph. Nothing from <head> appears in the window except through the tab title.",
                code = """
                <!DOCTYPE html>
                <html>
                  <head>
                    <title>My page</title>
                  </head>
                  <body>
                    <h1>Hello</h1>
                    <p>First paragraph.</p>
                  </body>
                </html>
                """.trimIndent(),
                titleBn = "কাঠামো: head ও body",
                textBn = "প্রতিটি পেজের কাঠামো একই। প্রথমে থাকে <!DOCTYPE html>, যা ব্রাউজারকে বলে \"এটি আধুনিক HTML\"। তারপর <html> এলিমেন্ট সবকিছুকে ঘিরে রাখে।\n\nএর ভেতরে দুটি ঘর। <head> হলো ফাইল রাখার আলমারি: এখানে পেজের তথ্য থাকে, যেমন ব্রাউজার ট্যাবের টাইটেল। <body> হলো বসার ঘর: এর ভেতরের সবকিছু উইন্ডোতে দেখা যায়।\n\nব্রাউজারে যা দেখা যাবে: ট্যাবে \"My page\" নাম, আর উইন্ডোতে বড় হেডিং \"Hello\" ও তার নিচে একটি প্যারাগ্রাফ। <head>-এর কিছুই উইন্ডোতে দেখা যায় না, শুধু টাইটেল ট্যাবে দেখা যায়।"
            ),
            LessonPage(
                title = "Headings, paragraphs and nesting",
                text = "Headings run from <h1> (the biggest, the main title) down to <h6>. Use <p> for normal text. Browsers ignore extra spaces and line breaks in your file, so to break a line use <br>.\n\nElements can sit inside other elements. This is called nesting, like boxes inside boxes. The rule: close the inner box before the outer one.\n\nCorrect: <p>Hi <b>there</b></p>. Wrong: <p>Hi <b>there</p></b>, because the tags cross each other.\n\nIndenting nested lines, like the code here, makes your page easy for humans to read.",
                code = """
                <body>
                  <h1>Main title</h1>
                  <h2>A smaller heading</h2>
                  <p>Line one<br>Line two</p>
                  <p>Hi <b>there</b></p>
                </body>
                """.trimIndent(),
                titleBn = "হেডিং, প্যারাগ্রাফ ও নেস্টিং",
                textBn = "হেডিং <h1> (সবচেয়ে বড়, মূল শিরোনাম) থেকে <h6> পর্যন্ত যায়। সাধারণ লেখার জন্য <p> ব্যবহার করো। ব্রাউজার ফাইলের বাড়তি স্পেস ও নতুন লাইন উপেক্ষা করে, তাই লাইন ভাঙতে <br> লাগে।\n\nএকটি এলিমেন্টের ভেতরে আরেকটি এলিমেন্ট থাকতে পারে, একে নেস্টিং (nesting) বলে, বাক্সের ভেতর বাক্সের মতো। নিয়ম: ভেতরের বাক্স আগে বন্ধ করো, তারপর বাইরেরটা।\n\nঠিক: <p>Hi <b>there</b></p>। ভুল: <p>Hi <b>there</p></b>, কারণ ট্যাগগুলো একে অপরকে কেটে গেছে।\n\nনেস্টেড লাইনগুলো ভেতরে সরিয়ে লিখলে (indent) মানুষের পড়তে সহজ হয়।"
            ),
            LessonPage(
                title = "Common mistakes and practice",
                text = "Beginners often make the same few mistakes:\n\n1. Forgetting the closing tag, so the rest of the page looks strange.\n2. Putting visible content in <head>, or the <title> in <body>.\n3. Crossing tags instead of nesting them.\n4. Leaving out <!DOCTYPE html>, which can make the browser use old rules.\n\nIf something looks wrong, check that every opening tag has its partner.\n\nPractice idea: create index.html with your name as <h1>, a one-line intro in <p>, and the title \"About me\". Open it in the browser and check that the tab shows your title.",
                code = """
                <!DOCTYPE html>
                <html>
                  <head><title>About me</title></head>
                  <body>
                    <h1>Araf</h1>
                    <p>I am learning HTML.</p>
                  </body>
                </html>
                """.trimIndent(),
                titleBn = "সাধারণ ভুল ও অনুশীলন",
                textBn = "নতুনরা প্রায়ই একই কয়েকটি ভুল করে:\n\n১. শেষের ট্যাগ ভুলে যাওয়া, ফলে বাকি পেজ অদ্ভুত দেখায়।\n২. দৃশ্যমান কনটেন্ট <head>-এ রাখা, বা <title> <body>-তে রাখা।\n৩. ট্যাগ ঠিকমতো নেস্ট না করে কেটে দেওয়া।\n৪. <!DOCTYPE html> বাদ দেওয়া, ফলে ব্রাউজার পুরনো নিয়মে চলতে পারে।\n\nকিছু ভুল দেখালে দেখো প্রতিটি opening ট্যাগের জোড়া আছে কি না।\n\nঅনুশীলন: index.html বানাও, <h1>-এ তোমার নাম, <p>-তে এক লাইনের পরিচয়, আর টাইটেল \"About me\"। ব্রাউজারে খুলে দেখো ট্যাবে তোমার টাইটেল আসছে কি না।"
            )
    ),
    "Links, Images & Lists" to listOf(
            LessonPage(
                title = "Links: doors to other pages",
                text = "The web is made of pages connected by links. A link is like a door sign: the words you can see are the sign, and the address is where the door leads.\n\nYou make one with the <a> tag (a for \"anchor\"). The href attribute holds the destination. An attribute is extra information written inside the opening tag as name=\"value\".\n\nWhat the browser shows: the text \"Visit\" in blue and underlined. Clicking it takes you to example.com. Adding target=\"_blank\" opens the link in a new tab instead.",
                code = """
                <a href="https://example.com">Visit</a>
                <a href="about.html">About page</a>
                <a href="https://example.com" target="_blank">New tab</a>
                """.trimIndent(),
                titleBn = "লিংক: অন্য পেজের দরজা",
                textBn = "ওয়েব হলো লিংক দিয়ে জোড়া লাগানো অনেক পেজ। লিংক অনেকটা দরজার সাইনবোর্ডের মতো: যে লেখা দেখা যায় সেটা সাইনবোর্ড, আর ঠিকানা বলে দরজা কোথায় যায়।\n\n<a> ট্যাগ (a মানে anchor) দিয়ে লিংক বানানো হয়। href অ্যাট্রিবিউট (attribute) গন্তব্য ঠিকানা রাখে। অ্যাট্রিবিউট হলো শুরুর ট্যাগের ভেতরে name=\"value\" আকারে লেখা বাড়তি তথ্য।\n\nব্রাউজারে দেখা যাবে: \"Visit\" লেখাটি নীল রঙে নিচে দাগসহ। ক্লিক করলে example.com খুলবে। target=\"_blank\" দিলে লিংক নতুন ট্যাবে খুলবে।"
            ),
            LessonPage(
                title = "Images",
                text = "To show a picture, use <img>. It is a void tag: it has no content, so it has no closing tag.\n\nIt needs two attributes. src is the source, the file name or address of the picture. alt is a short description in words. The alt text is shown if the image cannot load, and a screen reader reads it aloud to blind users.\n\nYou can set width and height in pixels. If the file is in the same folder as your HTML file, just write its name, like cat.png.",
                code = """
                <img src="cat.png" alt="A sleeping cat">
                <img src="logo.png" alt="Shop logo" width="120">
                """.trimIndent(),
                titleBn = "ছবি",
                textBn = "ছবি দেখাতে <img> ব্যবহার করো। এটি একটি void ট্যাগ: এর কনটেন্ট নেই, তাই শেষের ট্যাগও নেই।\n\nএর দুটি অ্যাট্রিবিউট দরকার। src (source) হলো ছবির ফাইলের নাম বা ঠিকানা। alt হলো কথায় ছোট বর্ণনা। ছবি লোড না হলে alt লেখা দেখা যায়, আর স্ক্রিন রিডার অন্ধ ব্যবহারকারীকে সেটি পড়ে শোনায়।\n\nwidth ও height পিক্সেলে দেওয়া যায়। ছবি যদি HTML ফাইলের একই ফোল্ডারে থাকে, তাহলে শুধু নাম লিখলেই হয়, যেমন cat.png।"
            ),
            LessonPage(
                title = "Lists: bullets and numbers",
                text = "A list is like a shopping list on the fridge. <ul> makes an unordered list with bullet dots. <ol> makes an ordered list with numbers 1, 2, 3. Inside either one, each item is an <li> (list item).\n\nWhat the browser shows for the code below: three bullet lines (Milk, Eggs, Bread), then two numbered lines (1. Boil water, 2. Add rice).\n\nYou can put a whole list inside an <li> to make a sub-list. Remember that <li> only belongs inside <ul> or <ol>.",
                code = """
                <ul>
                  <li>Milk</li>
                  <li>Eggs</li>
                  <li>Bread</li>
                </ul>
                <ol>
                  <li>Boil water</li>
                  <li>Add rice</li>
                </ol>
                """.trimIndent(),
                titleBn = "লিস্ট: বুলেট ও নম্বর",
                textBn = "লিস্ট অনেকটা ফ্রিজে লাগানো বাজারের তালিকার মতো। <ul> বুলেট চিহ্নসহ অক্রমিক (unordered) লিস্ট বানায়। <ol> ১, ২, ৩ নম্বরসহ ক্রমিক (ordered) লিস্ট বানায়। দুটোর ভেতরেই প্রতিটি আইটেম <li> (list item)।\n\nনিচের কোডে ব্রাউজারে দেখা যাবে: তিনটি বুলেট লাইন (Milk, Eggs, Bread), তারপর দুটি নম্বর দেওয়া লাইন (১. Boil water, ২. Add rice)।\n\nএকটি <li>-এর ভেতরে আরেকটি পুরো লিস্ট রাখলে সাব-লিস্ট হয়। মনে রেখো, <li> শুধু <ul> বা <ol>-এর ভেতরেই থাকবে।"
            ),
            LessonPage(
                title = "Combining them and common mistakes",
                text = "These tools work together. A navigation menu is usually a list of links. An image can be a link too: put the <img> inside the <a>.\n\nCommon mistakes:\n\n1. Forgetting alt on images.\n2. Typing the file name wrong, such as Cat.PNG instead of cat.png, so the picture breaks.\n3. Writing <li> without a <ul> or <ol> around it.\n4. Using link text like \"click here\". Better words are \"Read the guide\".\n\nPractice idea: make a list of your three favourite sites, each item a working link, and add one picture that links to your favourite.",
                code = """
                <ul>
                  <li><a href="https://example.com">Example</a></li>
                  <li><a href="page2.html">Page 2</a></li>
                </ul>
                <a href="https://example.com">
                  <img src="cat.png" alt="Go to Example">
                </a>
                """.trimIndent(),
                titleBn = "একসাথে ব্যবহার ও সাধারণ ভুল",
                textBn = "এই টুলগুলো একসাথে কাজ করে। নেভিগেশন মেনু সাধারণত লিংকের একটি লিস্ট। ছবিও লিংক হতে পারে: <img>-কে <a>-এর ভেতরে রাখো।\n\nসাধারণ ভুল:\n\n১. ছবিতে alt না দেওয়া।\n২. ফাইলের নাম ভুল লেখা, যেমন cat.png-এর বদলে Cat.PNG, ফলে ছবি ভেঙে যায়।\n৩. <ul> বা <ol> ছাড়া <li> লেখা।\n৪. \"click here\" এর মতো লিংক টেক্সট। বরং \"Read the guide\" ভালো।\n\nঅনুশীলন: তোমার তিনটি প্রিয় সাইটের একটি লিস্ট বানাও, প্রতিটি আইটেম কাজ করা লিংক, আর একটি ছবি দাও যা তোমার প্রিয় সাইটে নিয়ে যায়।"
            )
    ),
    "Tables & Forms" to listOf(
            LessonPage(
                title = "Tables: a spreadsheet on paper",
                text = "A table shows data in rows and columns, like a school timetable. You build it from small parts.\n\n<table> is the whole table. <tr> is one row (table row). Inside a row, <th> is a header cell (bold and centred by default) and <td> is a normal data cell.\n\nA table is built row by row, never column by column. Every row should have the same number of cells, or the grid looks uneven.\n\nWhat the browser shows below: a header row with Name and Age, and one data row with Sam and 20.",
                code = """
                <table>
                  <tr><th>Name</th><th>Age</th></tr>
                  <tr><td>Sam</td><td>20</td></tr>
                  <tr><td>Rina</td><td>19</td></tr>
                </table>
                """.trimIndent(),
                titleBn = "টেবিল: কাগজের স্প্রেডশিট",
                textBn = "টেবিল সারি (row) ও কলামে ডেটা দেখায়, যেমন স্কুলের ক্লাস রুটিন। ছোট ছোট অংশ দিয়ে এটি বানাতে হয়।\n\n<table> হলো পুরো টেবিল। <tr> একটি সারি (table row)। সারির ভেতরে <th> হলো হেডার সেল (ডিফল্টে বোল্ড ও মাঝখানে) আর <td> হলো সাধারণ ডেটা সেল।\n\nটেবিল সারি ধরে ধরে বানাতে হয়, কলাম ধরে নয়। প্রতিটি সারিতে সেলের সংখ্যা সমান রাখা উচিত, নইলে ঘর এলোমেলো দেখায়।\n\nউপরের কোডে ব্রাউজার দেখাবে: Name ও Age হেডার সারি, তারপর Sam ও 20, এবং Rina ও 19-এর দুটি সারি।"
            ),
            LessonPage(
                title = "Merging cells and grouping rows",
                text = "Sometimes one cell must stretch. colspan=\"2\" makes a cell cover two columns. rowspan=\"2\" makes it cover two rows.\n\nFor bigger tables, group the rows: <thead> holds the header rows and <tbody> holds the main rows. This helps browsers, screen readers and your own CSS.\n\nBy default a table has no lines. Adding border=\"1\" to <table> is a quick way to see the grid while learning, though real pages use CSS for borders.\n\nWhat you see below: one wide header \"Scores\" across two columns, then names with their marks.",
                code = """
                <table border="1">
                  <thead>
                    <tr><th colspan="2">Scores</th></tr>
                  </thead>
                  <tbody>
                    <tr><td>Sam</td><td>85</td></tr>
                  </tbody>
                </table>
                """.trimIndent(),
                titleBn = "সেল মেলানো ও সারি গ্রুপ করা",
                textBn = "কখনো একটি সেলকে বড় করতে হয়। colspan=\"2\" দিলে সেল দুটি কলাম জুড়ে থাকে। rowspan=\"2\" দিলে দুটি সারি জুড়ে থাকে।\n\nবড় টেবিলে সারিগুলো গ্রুপ করো: <thead>-এ হেডার সারি, <tbody>-তে মূল সারি। এতে ব্রাউজার, স্ক্রিন রিডার ও তোমার CSS-এর সুবিধা হয়।\n\nডিফল্টে টেবিলে কোনো দাগ থাকে না। শেখার সময় <table>-এ border=\"1\" দিলে ঘরগুলো দেখা যায়, যদিও আসল পেজে বর্ডারের জন্য CSS ব্যবহার হয়।\n\nনিচে দেখা যাবে: দুই কলাম জুড়ে একটি চওড়া হেডার \"Scores\", তার নিচে নাম ও নম্বর।"
            ),
            LessonPage(
                title = "Forms: boxes to fill in",
                text = "A form is like a paper application at the doctor: blanks to fill in and a submit button. In HTML, <form> wraps the controls.\n\n<input> makes a blank. Its type decides how it behaves: type=\"text\" is a normal box, type=\"password\" shows dots instead of letters. The name attribute is the label under which the typed value is sent.\n\n<button type=\"submit\"> sends the form. What the browser shows: two boxes (the second hides what you type) and a Go button. The data goes to the address in the form's action attribute.",
                code = """
                <form action="/login" method="post">
                  <input type="text" name="user">
                  <input type="password" name="pw">
                  <button type="submit">Go</button>
                </form>
                """.trimIndent(),
                titleBn = "ফর্ম: পূরণ করার ঘর",
                textBn = "ফর্ম অনেকটা ডাক্তারের কাছের কাগজের আবেদনপত্রের মতো: পূরণ করার ঘর আর জমা দেওয়ার বোতাম। HTML-এ <form> সব কন্ট্রোলকে ঘিরে রাখে।\n\n<input> একটি ঘর বানায়। type ঠিক করে সেটি কেমন আচরণ করবে: type=\"text\" সাধারণ বক্স, type=\"password\" অক্ষরের বদলে ডট দেখায়। name অ্যাট্রিবিউট হলো সেই নাম, যার নিচে টাইপ করা মান পাঠানো হয়।\n\n<button type=\"submit\"> ফর্ম পাঠায়। ব্রাউজারে দেখা যাবে: দুটি বক্স (দ্বিতীয়টি টাইপ করা লেখা লুকায়) ও একটি Go বোতাম। ডেটা যায় ফর্মের action-এ দেওয়া ঠিকানায়।"
            ),
            LessonPage(
                title = "Labels, mistakes and practice",
                text = "Each input needs a label so people know what to type. Give the input an id, and write <label for=\"that-id\">. Clicking the label then focuses the box.\n\nCommon mistakes:\n\n1. Forgetting name on an input, so its value is never sent.\n2. Putting <input> outside <form>.\n3. Using <td> where you need <th> for headings.\n4. Mixing up rows and columns when building a table.\n\nPractice idea: build a small table of your weekly classes (day and subject), then a sign-up form with a labelled name box, a password box and a submit button.",
                code = """
                <form>
                  <label for="u">Name</label>
                  <input id="u" type="text" name="user">
                  <button type="submit">Send</button>
                </form>
                """.trimIndent(),
                titleBn = "লেবেল, ভুল ও অনুশীলন",
                textBn = "প্রতিটি input-এর একটি লেবেল (label) দরকার, যাতে মানুষ জানে কী লিখতে হবে। input-কে একটি id দাও, আর লেখো <label for=\"সেই-id\">। তখন লেবেলে ক্লিক করলে বক্সটি সিলেক্ট হয়।\n\nসাধারণ ভুল:\n\n১. input-এ name না দেওয়া, ফলে মান পাঠানোই হয় না।\n২. <input> কে <form>-এর বাইরে রাখা।\n৩. হেডিংয়ের জায়গায় <th>-এর বদলে <td> ব্যবহার।\n৪. টেবিলে সারি ও কলাম গুলিয়ে ফেলা।\n\nঅনুশীলন: সপ্তাহের ক্লাসের (দিন ও বিষয়) একটি ছোট টেবিল বানাও, তারপর লেবেলসহ নাম বক্স, পাসওয়ার্ড বক্স ও সাবমিট বোতামসহ একটি সাইন-আপ ফর্ম বানাও।"
            )
    ),
    "Semantic HTML" to listOf(
            LessonPage(
                title = "What does semantic mean?",
                text = "\"Semantic\" means \"carrying meaning\". Imagine moving house. If every box says only \"box\", unpacking is painful. If boxes say \"kitchen\", \"books\" and \"fragile\", everyone knows what is inside.\n\nA <div> is a box that says only \"box\". It means nothing. Semantic tags like <header>, <nav> and <footer> are the labels. They look similar on screen at first, but they tell browsers, search engines and screen readers what each part of the page is for.\n\nThe page works without them, but it works better, and is easier for you to read, with them.",
                code = "",
                titleBn = "Semantic মানে কী?",
                textBn = "\"Semantic\" মানে \"অর্থ বহন করে এমন\"। ভাবো তুমি বাসা বদলাচ্ছ। সব বাক্সে শুধু \"box\" লেখা থাকলে জিনিস খোঁজা কষ্টের। কিন্তু বাক্সে \"kitchen\", \"books\", \"fragile\" লেখা থাকলে সবাই বুঝে ভেতরে কী আছে।\n\n<div> হলো সেই বাক্স যাতে শুধু \"box\" লেখা, এর কোনো অর্থ নেই। <header>, <nav>, <footer> এর মতো semantic ট্যাগ হলো লেবেল। পর্দায় শুরুতে একই রকম দেখালেও এগুলো ব্রাউজার, সার্চ ইঞ্জিন ও স্ক্রিন রিডারকে বলে দেয় পেজের প্রতিটি অংশ কীসের জন্য।\n\nএগুলো ছাড়াও পেজ চলে, কিন্তু এগুলো থাকলে পেজ আরও ভালো চলে এবং তোমার নিজের পড়তেও সহজ হয়।"
            ),
            LessonPage(
                title = "The main page landmarks",
                text = "Here are the building blocks of a typical page.\n\n<header> is the top: logo and title. <nav> holds the main navigation links. <main> holds the unique central content, and a page should have only one. <footer> is the bottom: copyright, contact.\n\n<article> is a piece that makes sense alone, like a blog post. <aside> holds side content, like related links.\n\nWhat the browser shows below: a heading, a link, the post text, a side note and a footer line, stacked top to bottom in this order.",
                code = """
                <header><h1>Blog</h1></header>
                <nav><a href="/">Home</a></nav>
                <main>
                  <article>Post text</article>
                  <aside>Related links</aside>
                </main>
                <footer>Made by Sam</footer>
                """.trimIndent(),
                titleBn = "পেজের প্রধান অংশগুলো",
                textBn = "একটি সাধারণ পেজের গঠনের ব্লকগুলো এখানে।\n\n<header> হলো উপরের অংশ: লোগো ও শিরোনাম। <nav>-এ প্রধান নেভিগেশন লিংক থাকে। <main>-এ পেজের মূল অনন্য কনটেন্ট থাকে, আর একটি পেজে একটিই থাকা উচিত। <footer> হলো নিচের অংশ: কপিরাইট, যোগাযোগ।\n\n<article> এমন একটি অংশ যা একা থাকলেও অর্থ বোঝায়, যেমন ব্লগ পোস্ট। <aside>-এ পাশের কনটেন্ট থাকে, যেমন সম্পর্কিত লিংক।\n\nনিচের কোডে ব্রাউজার দেখাবে: একটি হেডিং, একটি লিংক, পোস্টের লেখা, পাশের নোট ও ফুটার লাইন, এই ক্রমে উপর থেকে নিচে সাজানো।"
            ),
            LessonPage(
                title = "Sections, figures and when to use div",
                text = "<section> groups a themed part of a page and usually starts with a heading, like a chapter. <figure> wraps an image or code sample, and <figcaption> is its caption.\n\nSo is <div> useless? No. Use <div> when you only need a box for styling and no meaningful tag fits. Think of it as the last choice, not the first.\n\nA quick test: ask \"what is this part?\" If you can answer \"navigation\", use <nav>. If you can only answer \"a box for layout\", use <div>.",
                code = """
                <section>
                  <h2>Our team</h2>
                  <figure>
                    <img src="team.jpg" alt="Team photo">
                    <figcaption>The team in 2026</figcaption>
                  </figure>
                </section>
                """.trimIndent(),
                titleBn = "সেকশন, ফিগার ও div কখন",
                textBn = "<section> পেজের একটি বিষয়ভিত্তিক অংশকে গ্রুপ করে এবং সাধারণত অধ্যায়ের মতো একটি হেডিং দিয়ে শুরু হয়। <figure> ছবি বা কোডের নমুনাকে ঘিরে রাখে, আর <figcaption> হলো তার ক্যাপশন।\n\nতাহলে <div> কি অকেজো? না। শুধু স্টাইলের জন্য একটি বাক্স দরকার এবং কোনো অর্থবহ ট্যাগ মেলে না, তখন <div> ব্যবহার করো। একে শেষ পছন্দ ভাবো, প্রথম নয়।\n\nএকটি সহজ পরীক্ষা: নিজেকে জিজ্ঞেস করো \"এই অংশটি কী?\" উত্তর যদি \"নেভিগেশন\" হয়, <nav> দাও। উত্তর যদি শুধু \"লেআউটের একটি বাক্স\" হয়, <div> দাও।"
            ),
            LessonPage(
                title = "Common mistakes and practice",
                text = "Mistakes to avoid:\n\n1. Using <div> for everything (\"div soup\").\n2. Using more than one <main> on a page.\n3. Choosing a tag because of how it looks, such as <h3> just to get small text. Choose by meaning; CSS handles looks.\n4. Skipping heading levels, like <h1> straight to <h4>.\n5. Putting <nav> around every single link.\n\nPractice idea: take a page you built before and replace its <div> boxes with <header>, <nav>, <main> and <footer>. It should look the same, but its structure is now clear.",
                code = """
                <body>
                  <header>Site name</header>
                  <nav>Menu links</nav>
                  <main>
                    <h1>Welcome</h1>
                  </main>
                  <footer>Contact</footer>
                </body>
                """.trimIndent(),
                titleBn = "সাধারণ ভুল ও অনুশীলন",
                textBn = "যেসব ভুল এড়াবে:\n\n১. সবকিছুতে <div> ব্যবহার (\"div soup\")।\n২. একটি পেজে একাধিক <main> রাখা।\n৩. দেখতে কেমন লাগবে সেই কারণে ট্যাগ বাছা, যেমন ছোট লেখার জন্য <h3>। অর্থ দেখে ট্যাগ বাছো; দেখতে কেমন হবে তা CSS সামলাবে।\n৪. হেডিং লেভেল বাদ দেওয়া, যেমন <h1> থেকে সোজা <h4>।\n৫. প্রতিটি লিংকের চারপাশে আলাদা <nav> দেওয়া।\n\nঅনুশীলন: আগে বানানো একটি পেজ নাও এবং তার <div> বাক্সগুলো বদলে <header>, <nav>, <main>, <footer> দাও। দেখতে একই লাগবে, কিন্তু কাঠামো এখন পরিষ্কার।"
            )
    ),
    "Inputs & Validation" to listOf(
            LessonPage(
                title = "Why validate?",
                text = "Validation means checking that what the user typed makes sense before it is sent. Think of a bouncer at a door who checks your ticket. If the ticket is wrong, you do not get in.\n\nThe browser can be your bouncer, and you only need to add attributes to your inputs. No JavaScript is needed for the basics.\n\nThis helps users, because they see a helpful message at once (\"Please fill out this field\"). It also saves time and bad data. Remember, though: a server must still check again, because a clever user can skip the browser checks.",
                code = "",
                titleBn = "ভ্যালিডেশন কেন?",
                textBn = "ভ্যালিডেশন (validation) মানে ব্যবহারকারীর টাইপ করা তথ্য পাঠানোর আগে দেখে নেওয়া যে সেটি ঠিক আছে কি না। দরজায় দাঁড়ানো প্রহরীর কথা ভাবো, যে তোমার টিকিট দেখে। টিকিট ভুল হলে ঢুকতে দেয় না।\n\nব্রাউজারই তোমার প্রহরী হতে পারে, শুধু input-এ কিছু অ্যাট্রিবিউট যোগ করতে হয়। মৌলিক কাজের জন্য JavaScript লাগে না।\n\nএতে ব্যবহারকারী সাথে সাথে সহায়ক বার্তা পায় (\"Please fill out this field\")। সময় বাঁচে, ভুল ডেটাও কমে। তবে মনে রেখো: সার্ভারকে আবার যাচাই করতেই হবে, কারণ চতুর ব্যবহারকারী ব্রাউজারের চেক এড়িয়ে যেতে পারে।"
            ),
            LessonPage(
                title = "required and input types",
                text = "The simplest rule is required. Add it and the browser refuses to send the form while the box is empty.\n\nThe type attribute also validates. type=\"email\" demands something that looks like an address (it needs an @). type=\"number\" accepts only numbers. type=\"url\" wants a web address. On phones these types also show a better keyboard.\n\nWhat happens below: press Send with an empty email box and a bubble appears saying to fill it in. Type \"abc\" and the bubble says to include an @.",
                code = """
                <form>
                  <input type="email" required>
                  <input type="number">
                  <button>Send</button>
                </form>
                """.trimIndent(),
                titleBn = "required ও input type",
                textBn = "সবচেয়ে সহজ নিয়ম required। এটি দিলে বক্স খালি থাকা অবস্থায় ব্রাউজার ফর্ম পাঠাতে দেয় না।\n\ntype অ্যাট্রিবিউটও যাচাই করে। type=\"email\" ঠিকানার মতো কিছু চায় (@ লাগবে)। type=\"number\" শুধু সংখ্যা নেয়। type=\"url\" ওয়েব ঠিকানা চায়। ফোনে এই টাইপগুলো আরও উপযোগী কীবোর্ডও দেখায়।\n\nনিচে যা ঘটবে: খালি ইমেইল বক্স নিয়ে Send চাপলে একটি বুদবুদে ঘরটি পূরণ করতে বলা হবে। \"abc\" লিখলে বলবে @ দিতে।"
            ),
            LessonPage(
                title = "Limits: min, max, maxlength, pattern",
                text = "You can restrict values further. min and max limit a number or date. minlength and maxlength limit how many characters can be typed.\n\npattern takes a regular expression, a tiny rule for text shapes. [A-Z]{3} means exactly three capital letters. The title attribute lets you explain the rule in the error bubble.\n\nplaceholder shows grey hint text inside an empty box and disappears when you type. It is a hint, not a replacement for a label.\n\nBelow, \"abc\" is rejected, but \"ABC\" is accepted.",
                code = """
                <form>
                  <input type="number" min="1" max="10">
                  <input type="text" maxlength="20">
                  <input type="text" pattern="[A-Z]{3}"
                         title="Three capital letters"
                         placeholder="ABC">
                  <button>Send</button>
                </form>
                """.trimIndent(),
                titleBn = "সীমা: min, max, maxlength, pattern",
                textBn = "মানের উপর আরও সীমা দেওয়া যায়। min ও max সংখ্যা বা তারিখ সীমিত করে। minlength ও maxlength কতগুলো অক্ষর টাইপ করা যাবে তা সীমিত করে।\n\npattern একটি regular expression নেয়, যা লেখার আকৃতির ছোট নিয়ম। [A-Z]{3} মানে ঠিক তিনটি বড় হাতের অক্ষর। title অ্যাট্রিবিউট দিয়ে ভুলের বুদবুদে নিয়মটি ব্যাখ্যা করা যায়।\n\nplaceholder খালি বক্সে ধূসর ইঙ্গিত দেখায় এবং টাইপ করলে মুছে যায়। এটি শুধু ইঙ্গিত, লেবেলের বিকল্প নয়।\n\nনিচের কোডে \"abc\" বাতিল হবে, কিন্তু \"ABC\" গ্রহণযোগ্য।"
            ),
            LessonPage(
                title = "Mistakes and practice",
                text = "Common mistakes:\n\n1. Trusting browser validation alone. Always validate on the server too.\n2. Using only placeholder instead of a real <label>.\n3. Forgetting that pattern must match the whole text.\n4. Writing min on type=\"text\". It only works for numbers and dates.\n5. Using disabled when you meant readonly. A disabled field is not sent at all.\n\nPractice idea: build a sign-up form with a required email, an age between 18 and 60, and a username of 3 to 12 letters using pattern. Try wrong values and read the messages.",
                code = """
                <form>
                  <label for="age">Age</label>
                  <input id="age" type="number" min="18" max="60" required>
                  <label for="nick">Username</label>
                  <input id="nick" pattern="[a-z]{3,12}" required>
                  <button>Join</button>
                </form>
                """.trimIndent(),
                titleBn = "ভুল ও অনুশীলন",
                textBn = "সাধারণ ভুল:\n\n১. শুধু ব্রাউজারের ভ্যালিডেশনের উপর ভরসা করা। সার্ভারেও সবসময় যাচাই করো।\n২. আসল <label>-এর বদলে শুধু placeholder ব্যবহার।\n৩. pattern যে পুরো লেখার সাথে মিলতে হয়, তা ভুলে যাওয়া।\n৪. type=\"text\"-এ min লেখা। এটি শুধু সংখ্যা ও তারিখে কাজ করে।\n৫. readonly বোঝাতে disabled ব্যবহার। disabled ঘরের মান একেবারেই পাঠানো হয় না।\n\nঅনুশীলন: একটি সাইন-আপ ফর্ম বানাও যাতে required ইমেইল, ১৮ থেকে ৬০ এর মধ্যে বয়স, আর pattern দিয়ে ৩ থেকে ১২ অক্ষরের ইউজারনেম থাকবে। ভুল মান দিয়ে চেষ্টা করো এবং বার্তাগুলো পড়ো।"
            )
    ),
    "Accessibility & SEO" to listOf(
            LessonPage(
                title = "What is accessibility?",
                text = "Accessibility (often written a11y) means building pages that everyone can use, including people who are blind, cannot use a mouse, have poor eyesight, or use a slow phone.\n\nThink of a building with a ramp, clear signs and a lift. Those help wheelchair users, but also parents with prams and people carrying boxes. Accessible pages help almost everyone.\n\nSome visitors use a screen reader, software that reads the page aloud. It can only describe what your HTML explains. Good HTML is the ramp: right tags, text for images, and labels on inputs.",
                code = "",
                titleBn = "অ্যাক্সেসিবিলিটি কী?",
                textBn = "অ্যাক্সেসিবিলিটি (accessibility, সংক্ষেপে a11y) মানে এমন পেজ বানানো যা সবাই ব্যবহার করতে পারে, যেমন অন্ধ মানুষ, যারা মাউস চালাতে পারে না, কম দেখে, বা ধীর ফোন ব্যবহার করে।\n\nভাবো এমন একটি ভবন যেখানে র‍্যাম্প, স্পষ্ট সাইন ও লিফট আছে। এগুলো হুইলচেয়ার ব্যবহারকারীর জন্য, কিন্তু প্র্যামসহ অভিভাবক ও ভারী বাক্স বহনকারীরও কাজে লাগে। অ্যাক্সেসিবল পেজ প্রায় সবার উপকারে আসে।\n\nকিছু দর্শক স্ক্রিন রিডার (screen reader) ব্যবহার করে, যা পেজ পড়ে শোনায়। তোমার HTML যা ব্যাখ্যা করে, সে শুধু সেটুকুই বলতে পারে। ভালো HTML হলো র‍্যাম্প: সঠিক ট্যাগ, ছবির জন্য লেখা, ও input-এ লেবেল।"
            ),
            LessonPage(
                title = "Alt text, labels and language",
                text = "Three habits give big wins.\n\n1. Give every meaningful image an alt text that says what the picture shows. Use alt=\"\" for pure decoration.\n\n2. Connect labels to inputs. The label's for must equal the input's id. A screen reader then says \"Search, edit box\", and clicking the label focuses the box.\n\n3. Set lang on <html>, such as lang=\"en\", so the reader uses the right voice and pronunciation.\n\nOn screen you see an image and a search box with the word Search beside it, but behind the scenes the page now explains itself.",
                code = """
                <html lang="en">
                <body>
                  <img src="logo.png" alt="Company logo">
                  <label for="q">Search</label>
                  <input id="q" type="search">
                </body>
                </html>
                """.trimIndent(),
                titleBn = "alt টেক্সট, লেবেল ও ভাষা",
                textBn = "তিনটি অভ্যাস অনেক বড় উপকার দেয়।\n\n১. প্রতিটি অর্থবহ ছবিতে alt টেক্সট দাও, যা বলে ছবিতে কী আছে। শুধু সাজসজ্জার ছবিতে alt=\"\" দাও।\n\n২. লেবেলকে input-এর সাথে জোড়ো। লেবেলের for ও input-এর id এক হতে হবে। তখন স্ক্রিন রিডার বলে \"Search, edit box\", আর লেবেলে ক্লিক করলে বক্সে কার্সর যায়।\n\n৩. <html>-এ lang দাও, যেমন lang=\"en\", যাতে রিডার সঠিক ভাষা ও উচ্চারণ ব্যবহার করে।\n\nপর্দায় একটি ছবি ও পাশে Search লেখাসহ একটি বক্স দেখা যাবে, কিন্তু পর্দার আড়ালে পেজ এখন নিজেকে ব্যাখ্যা করছে।"
            ),
            LessonPage(
                title = "Headings, viewport and SEO",
                text = "Use one <h1> per page for the main topic, then <h2> and <h3> in order, like a book's chapters. Screen reader users jump between headings, so it is their table of contents.\n\nThe viewport meta tag makes the page fit phone screens. Without it, a phone shows a tiny zoomed-out desktop page.\n\nSEO (search engine optimisation) means helping search engines understand your page. Luckily accessibility and SEO overlap: a clear <title>, real headings, alt text and semantic tags help both people and Google.",
                code = """
                <head>
                  <meta charset="utf-8">
                  <meta name="viewport"
                        content="width=device-width, initial-scale=1">
                  <title>Accessible page</title>
                </head>
                <body>
                  <h1>Main topic</h1>
                  <h2>Part one</h2>
                </body>
                """.trimIndent(),
                titleBn = "হেডিং, viewport ও SEO",
                textBn = "প্রতি পেজে মূল বিষয়ের জন্য একটি <h1> ব্যবহার করো, তারপর বইয়ের অধ্যায়ের মতো ক্রমে <h2> ও <h3>। স্ক্রিন রিডার ব্যবহারকারীরা হেডিং ধরে ধরে লাফিয়ে যায়, তাই এটি তাদের সূচিপত্র।\n\nviewport meta ট্যাগ পেজকে ফোনের পর্দায় মানিয়ে নেয়। এটি না থাকলে ফোন ছোট করে ছোট্ট ডেস্কটপ পেজ দেখায়।\n\nSEO (search engine optimisation) মানে সার্চ ইঞ্জিনকে তোমার পেজ বুঝতে সাহায্য করা। সৌভাগ্যবশত অ্যাক্সেসিবিলিটি ও SEO মিলে যায়: স্পষ্ট <title>, আসল হেডিং, alt টেক্সট ও semantic ট্যাগ মানুষ ও Google দুজনকেই সাহায্য করে।"
            ),
            LessonPage(
                title = "Mistakes and practice",
                text = "Common mistakes:\n\n1. Missing alt text, or alt=\"image\" which tells nothing.\n2. Using placeholder instead of a label.\n3. Picking headings by size rather than order.\n4. Making a link out of text like \"click here\".\n5. Using colours with weak contrast, such as light grey text on white.\n6. Making things clickable that are not buttons or links, so keyboard users cannot reach them.\n\nPractice idea: put your page through this test. Press the Tab key repeatedly. Can you reach every link and field? Then check the contrast of your text colours with a free contrast checker.",
                code = """
                <a href="guide.html">Read the full guide</a>
                <button type="button">Save</button>
                <img src="chart.png"
                     alt="Sales rose 20 percent in 2026">
                """.trimIndent(),
                titleBn = "ভুল ও অনুশীলন",
                textBn = "সাধারণ ভুল:\n\n১. alt টেক্সট না দেওয়া, বা alt=\"image\" দেওয়া যা কিছুই বলে না।\n২. লেবেলের বদলে placeholder ব্যবহার।\n৩. আকার দেখে হেডিং বাছা, ক্রম দেখে নয়।\n৪. \"click here\" লেখাকে লিংক বানানো।\n৫. দুর্বল কনট্রাস্টের রং ব্যবহার, যেমন সাদার উপর হালকা ধূসর লেখা।\n৬. বোতাম বা লিংক নয় এমন জিনিসকে ক্লিকযোগ্য বানানো, ফলে কীবোর্ড ব্যবহারকারী পৌঁছাতে পারে না।\n\nঅনুশীলন: তোমার পেজকে এই পরীক্ষা দাও। বারবার Tab কী চাপো। প্রতিটি লিংক ও ঘরে কি পৌঁছানো যায়? তারপর একটি বিনামূল্যের কনট্রাস্ট চেকারে লেখার রং পরীক্ষা করো।"
            )
    )
)
