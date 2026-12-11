package com.cracked.app

internal val PAGES_HTML_2: Map<String, List<LessonPage>> = mapOf(
    "CSS Selectors & Colours" to listOf(
            LessonPage(
                title = "HTML is bones, CSS is clothes",
                text = "HTML gives a page its structure. CSS (Cascading Style Sheets) gives it a look: colours, sizes, spacing. If HTML is the skeleton, CSS is the clothes and make-up.\n\nA CSS rule has two parts. The selector says which elements to style. The declarations, inside curly braces, say how. Each declaration is property: value; with a semicolon at the end.\n\np { color: red; } reads as \"every paragraph gets red text\". You can write CSS inside a <style> tag in the head, which is the easiest way to start.",
                code = """
                <style>
                  p { color: red; }
                  h1 { color: navy; }
                </style>
                <h1>Title</h1>
                <p>I am red.</p>
                """.trimIndent(),
                titleBn = "HTML হলো হাড়, CSS হলো পোশাক",
                textBn = "HTML পেজের কাঠামো দেয়। CSS (Cascading Style Sheets) দেয় চেহারা: রং, আকার, ফাঁকা জায়গা। HTML যদি কঙ্কাল হয়, CSS হলো পোশাক ও সাজ।\n\nCSS রুলের দুটি অংশ। সিলেক্টর (selector) বলে কোন এলিমেন্টকে স্টাইল করবে। ডিক্লারেশন (declaration) কোঁকড়া ব্রেসের ভেতরে বলে কীভাবে। প্রতিটি ডিক্লারেশন property: value; আকারে, শেষে সেমিকোলনসহ।\n\np { color: red; } মানে \"প্রতিটি প্যারাগ্রাফের লেখা হবে লাল\"। শুরু করার সবচেয়ে সহজ উপায় হলো head-এর ভেতরে <style> ট্যাগে CSS লেখা।"
            ),
            LessonPage(
                title = "Choosing elements with selectors",
                text = "Selectors point at the part of the page you want to style.\n\np selects every paragraph (a tag selector). .note selects every element with class=\"note\" (a class selector, starts with a dot). #intro selects the one element with id=\"intro\" (starts with #). A class can be reused many times, an id should be used once.\n\nA space selects descendants: div p means paragraphs inside a div. A comma groups: h1, h2 styles both. And a:hover applies only while the mouse is over a link.\n\nBelow, only the second paragraph turns bold green.",
                code = """
                <style>
                  .note { color: darkgreen; font-weight: bold; }
                  a:hover { color: tomato; }
                </style>
                <p>Normal text.</p>
                <p class="note">Important text.</p>
                <a href="#">Hover me</a>
                """.trimIndent(),
                titleBn = "সিলেক্টর দিয়ে এলিমেন্ট বাছা",
                textBn = "সিলেক্টর (selector) পেজের যে অংশ স্টাইল করতে চাও তার দিকে আঙুল তোলে।\n\np প্রতিটি প্যারাগ্রাফ বাছে (tag selector)। .note বাছে class=\"note\" থাকা সব এলিমেন্ট (class selector, ডট দিয়ে শুরু)। #intro বাছে id=\"intro\" থাকা একটি এলিমেন্ট (# দিয়ে শুরু)। class বারবার ব্যবহার করা যায়, id একবারই ব্যবহার করা উচিত।\n\nস্পেস ভেতরের এলিমেন্ট বাছে: div p মানে div-এর ভেতরের প্যারাগ্রাফ। কমা গ্রুপ করে: h1, h2 দুটোকেই স্টাইল করে। আর a:hover শুধু তখনই কাজ করে যখন মাউস লিংকের উপর থাকে।\n\nনিচের কোডে শুধু দ্বিতীয় প্যারাগ্রাফ বোল্ড সবুজ হবে।"
            ),
            LessonPage(
                title = "Colours",
                text = "CSS gives four easy ways to write a colour.\n\nNames: tomato, navy, gold. Hex codes: #ff8800, made of red, green and blue in pairs of digits. rgb(255, 136, 0), the same three amounts from 0 to 255. hsl(30, 100%, 50%): hue (position on the colour wheel from 0 to 360), saturation and lightness.\n\nUse color for text and background-color (or background) for the fill behind it. Pick a few colours and reuse them, so your page looks calm and consistent.\n\nThe browser shows a light yellow box with dark blue text below.",
                code = """
                <style>
                  body { background: #f4f4f4; }
                  h1 { color: rgb(30, 60, 120); }
                  #intro { background-color: hsl(50, 100%, 85%); }
                </style>
                <h1>Title</h1>
                <p id="intro">Hello CSS</p>
                """.trimIndent(),
                titleBn = "রং",
                textBn = "CSS-এ রং লেখার চারটি সহজ উপায় আছে।\n\nনাম: tomato, navy, gold। হেক্স কোড: #ff8800, লাল, সবুজ ও নীল জোড়া অঙ্কে। rgb(255, 136, 0), একই তিনটি পরিমাণ ০ থেকে ২৫৫। hsl(30, 100%, 50%): hue (রঙের চাকায় ০ থেকে ৩৬০ অবস্থান), saturation ও lightness।\n\nলেখার রঙের জন্য color এবং পেছনের রঙের জন্য background-color (বা background) ব্যবহার করো। কয়েকটি রং বেছে বারবার ব্যবহার করলে পেজ শান্ত ও সংগত দেখায়।\n\nনিচের কোডে ব্রাউজার ধূসর পটভূমিতে গাঢ় নীল হেডিং এবং হালকা হলুদ বাক্সে প্যারাগ্রাফ দেখাবে।"
            ),
            LessonPage(
                title = "Conflicts, mistakes and practice",
                text = "When two rules disagree, the more specific selector wins: id beats class, and class beats tag. If they are equally specific, the later rule wins.\n\nThree ways to add CSS: a <style> tag, a separate file linked with <link rel=\"stylesheet\" href=\"style.css\">, or the inline style attribute. A separate file is best for real projects.\n\nCommon mistakes: forgetting the semicolon, a typo in the property name, writing class=\"note\" but selecting #note, and forgetting the dot before a class name.\n\nPractice idea: make three paragraphs, give one a class, one an id, and style all three with different colours.",
                code = """
                <link rel="stylesheet" href="style.css">
                <style>
                  p { color: blue; }
                  .big { color: green; }
                  #top { color: red; }
                </style>
                <p id="top" class="big">Which colour?</p>
                """.trimIndent(),
                titleBn = "দ্বন্দ্ব, ভুল ও অনুশীলন",
                textBn = "দুটি রুল একে অপরের বিরোধী হলে বেশি নির্দিষ্ট (specific) সিলেক্টর জেতে: id হারায় class-কে, আর class হারায় tag-কে। সমান নির্দিষ্ট হলে পরের রুল জেতে।\n\nCSS যোগ করার তিনটি উপায়: <style> ট্যাগ, <link rel=\"stylesheet\" href=\"style.css\"> দিয়ে আলাদা ফাইল, অথবা ইনলাইন style অ্যাট্রিবিউট। আসল প্রজেক্টে আলাদা ফাইলই সেরা।\n\nসাধারণ ভুল: সেমিকোলন ভুলে যাওয়া, property-র নামে বানান ভুল, class=\"note\" লিখে #note দিয়ে বাছা, আর class নামের আগে ডট ভুলে যাওয়া।\n\nঅনুশীলন: তিনটি প্যারাগ্রাফ বানাও, একটিতে class, একটিতে id দাও, এবং তিনটিকে আলাদা রঙে সাজাও। উপরের কোডে লেখা হবে লাল, কারণ id সবচেয়ে শক্তিশালী।"
            )
    ),
    "Box Model & Fonts" to listOf(
            LessonPage(
                title = "Every element is a box",
                text = "Here is the secret of CSS layout: every element is a rectangular box, even when it looks round or like plain text.\n\nPicture a gift on a shelf. The gift is the content. The bubble wrap around it is the padding. The cardboard wall is the border. The gap to the next box on the shelf is the margin.\n\nSo from inside to outside the layers are: content, padding, border, margin. Padding is space inside the border, margin is space outside it. Learning to see these boxes makes every layout problem easier.",
                code = "",
                titleBn = "প্রতিটি এলিমেন্ট একটি বাক্স",
                textBn = "CSS লেআউটের গোপন কথা: প্রতিটি এলিমেন্ট একটি আয়তাকার বাক্স, এমনকি গোল বা সাধারণ লেখার মতো দেখালেও।\n\nভাবো তাকের উপর একটি উপহার। উপহারটি হলো কনটেন্ট (content)। চারপাশের বাবল র‍্যাপ হলো প্যাডিং (padding)। কার্ডবোর্ডের দেয়াল হলো বর্ডার (border)। তাকে পাশের বাক্সের সাথে ফাঁকা জায়গা হলো মার্জিন (margin)।\n\nতাই ভেতর থেকে বাইরে স্তরগুলো: content, padding, border, margin। প্যাডিং বর্ডারের ভেতরের ফাঁকা জায়গা, মার্জিন বাইরের। এই বাক্সগুলো দেখতে শিখলে প্রতিটি লেআউট সমস্যা সহজ হয়ে যায়।"
            ),
            LessonPage(
                title = "Padding, border and margin in code",
                text = "Each layer has its own property. padding: 16px adds space inside. border: 2px solid navy draws a line (width, style, colour). margin: 20px adds space outside.\n\nShorthand saves typing. padding: 10px 20px means 10px top and bottom, 20px left and right. With four values they go clockwise: top, right, bottom, left.\n\nmargin: 0 auto centres a block that has a width, because the left and right margins share the leftover space equally.\n\nWhat you see: a 200px wide box with a navy frame, soft space between text and frame, sitting in the middle of the page.",
                code = """
                <style>
                  .card {
                    width: 200px;
                    padding: 16px;
                    border: 2px solid navy;
                    margin: 20px auto;
                  }
                </style>
                <div class="card">A box with padding, border and margin.</div>
                """.trimIndent(),
                titleBn = "কোডে padding, border ও margin",
                textBn = "প্রতিটি স্তরের নিজস্ব property আছে। padding: 16px ভেতরে ফাঁকা জায়গা দেয়। border: 2px solid navy একটি দাগ আঁকে (পুরুত্ব, ধরন, রং)। margin: 20px বাইরে ফাঁকা জায়গা দেয়।\n\nশর্টহ্যান্ডে টাইপ কম লাগে। padding: 10px 20px মানে উপর-নিচে ১০px, বাম-ডানে ২০px। চারটি মান দিলে ঘড়ির কাঁটার দিকে যায়: উপর, ডান, নিচ, বাম।\n\nmargin: 0 auto এমন ব্লককে মাঝখানে আনে যার width আছে, কারণ বাম ও ডান মার্জিন বাকি জায়গা সমান ভাগ করে নেয়।\n\nদেখা যাবে: ২০০px চওড়া একটি বাক্স, নেভি রঙের ফ্রেমসহ, লেখা ও ফ্রেমের মাঝে ফাঁকা জায়গা, আর পেজের মাঝখানে বসানো।"
            ),
            LessonPage(
                title = "The width surprise: box-sizing",
                text = "By default width sets only the content size. A box with width: 200px and padding: 16px and a 2px border is really 200 + 32 + 4 = 236px wide. That surprises everyone at first.\n\nThe fix is one line: box-sizing: border-box. Now width includes padding and border, so a 200px box stays 200px no matter what you add.\n\nMany developers put it on every element at the top of their CSS, so that sizes behave the way you expect.\n\nTry it: add the line to the previous example and the box becomes exactly 200px wide, with the text area shrinking inside.",
                code = """
                <style>
                  * { box-sizing: border-box; }
                  .card {
                    width: 200px;
                    padding: 16px;
                    border: 2px solid navy;
                  }
                </style>
                <div class="card">Still 200px wide.</div>
                """.trimIndent(),
                titleBn = "width-এর চমক: box-sizing",
                textBn = "ডিফল্টে width শুধু কনটেন্টের আকার ঠিক করে। width: 200px, padding: 16px ও ২px বর্ডারওয়ালা বাক্স আসলে ২০০ + ৩২ + ৪ = ২৩৬px চওড়া। প্রথমে এটি সবাইকে অবাক করে।\n\nসমাধান এক লাইনে: box-sizing: border-box। এখন width-এর ভেতরেই padding ও border ধরা হয়, তাই যা-ই যোগ করো ২০০px বাক্স ২০০px-ই থাকে।\n\nঅনেক ডেভেলপার CSS-এর শুরুতে সব এলিমেন্টে এটি দেয়, যাতে আকার প্রত্যাশামতো চলে।\n\nচেষ্টা করো: আগের উদাহরণে এই লাইন যোগ করলে বাক্স ঠিক ২০০px চওড়া হবে, আর লেখার জায়গা ভেতরে একটু ছোট হবে।"
            ),
            LessonPage(
                title = "Fonts, units and practice",
                text = "Text has its own properties. font-family picks the typeface; list fallbacks, like Georgia, serif. font-size sets the size, line-height the space between lines (1.5 is comfortable), and text-align moves text left, center or right.\n\nUnits: px is fixed. em is relative to the parent's font size. rem is relative to the root font size, which makes it a friendly choice for scalable pages.\n\nMistakes: forgetting units (16 alone does nothing, write 16px), and tiny line-height that crowds the lines.\n\nPractice idea: make a card with padding, a border, centred text in Georgia at 1.1rem, and set margin: 20px auto.",
                code = """
                <style>
                  .card {
                    font-family: Georgia, serif;
                    font-size: 1.1rem;
                    line-height: 1.5;
                    text-align: center;
                  }
                </style>
                <div class="card">Readable text looks calm.</div>
                """.trimIndent(),
                titleBn = "ফন্ট, ইউনিট ও অনুশীলন",
                textBn = "লেখার নিজস্ব property আছে। font-family ফন্ট বাছে; বিকল্পও দাও, যেমন Georgia, serif। font-size আকার ঠিক করে, line-height লাইনের মাঝের ফাঁক (১.৫ আরামদায়ক), আর text-align লেখাকে left, center বা right-এ নেয়।\n\nইউনিট: px স্থির। em অভিভাবক এলিমেন্টের ফন্ট সাইজের সাপেক্ষে। rem রুটের ফন্ট সাইজের সাপেক্ষে, ফলে স্কেলযোগ্য পেজের জন্য ভালো।\n\nভুল: ইউনিট ভুলে যাওয়া (শুধু 16 কিছু করে না, 16px লেখো), আর খুব ছোট line-height যাতে লাইনগুলো ঠাসাঠাসি দেখায়।\n\nঅনুশীলন: padding, border ও Georgia ফন্টে ১.১rem মাঝ-সারিবদ্ধ লেখাসহ একটি কার্ড বানাও এবং margin: 20px auto দাও।"
            )
    ),
    "CSS Flexbox" to listOf(
            LessonPage(
                title = "Shelf thinking: what is Flexbox?",
                text = "Flexbox is a tool to arrange items in a line. Imagine books on a shelf: you can push them to the left, centre them, or spread them evenly with gaps. The shelf is the container, and the books are the items.\n\nBy default, boxes stack on top of each other like a pile of plates. Flexbox puts them side by side instead. You need just one line on the container: display: flex.\n\nThe direct children become flex items automatically. You write nothing on them yet. Flexbox is perfect for menus, button rows and centring things.",
                code = """
                <style>
                  .shelf { display: flex; }
                  .shelf div { background: #cde; padding: 10px; }
                </style>
                <div class="shelf">
                  <div>One</div>
                  <div>Two</div>
                  <div>Three</div>
                </div>
                """.trimIndent(),
                titleBn = "তাকের মতো ভাবো: Flexbox কী?",
                textBn = "Flexbox হলো আইটেমগুলোকে এক লাইনে সাজানোর টুল। ভাবো তাকে সাজানো বই: তুমি সেগুলো বাঁয়ে ঠেলতে পারো, মাঝখানে আনতে পারো, বা সমান ফাঁক রেখে ছড়িয়ে দিতে পারো। তাক হলো কন্টেইনার (container), আর বইগুলো আইটেম (item)।\n\nডিফল্টে বাক্সগুলো থালার স্তূপের মতো একটির নিচে একটি থাকে। Flexbox সেগুলোকে পাশাপাশি বসায়। কন্টেইনারে শুধু এক লাইন লাগে: display: flex।\n\nসরাসরি সন্তানগুলো নিজে থেকেই flex আইটেম হয়ে যায়। আপাতত সেগুলোতে কিছু লিখতে হয় না। মেনু, বোতামের সারি ও কিছু মাঝখানে আনার জন্য Flexbox দারুণ।"
            ),
            LessonPage(
                title = "Main axis: justify-content",
                text = "A flex container has a main axis, the direction the items run. It is a row by default. Change it with flex-direction: column to stack them vertically.\n\njustify-content spreads items along the main axis. flex-start packs them at the start, center puts them in the middle, space-between pushes the first and last to the edges with equal gaps between, and space-around gives each item equal space on both sides.\n\ngap adds a fixed space between items, much easier than margins.\n\nBelow, three boxes are spread to the left edge, the middle and the right edge.",
                code = """
                <style>
                  .row {
                    display: flex;
                    justify-content: space-between;
                    gap: 12px;
                  }
                  .row div { background: #cde; padding: 10px; }
                </style>
                <div class="row">
                  <div>One</div><div>Two</div><div>Three</div>
                </div>
                """.trimIndent(),
                titleBn = "মূল অক্ষ: justify-content",
                textBn = "ফ্লেক্স কন্টেইনারের একটি মূল অক্ষ (main axis) থাকে, অর্থাৎ যে দিকে আইটেমগুলো চলে। ডিফল্টে এটি সারি (row)। flex-direction: column দিলে আইটেমগুলো উপর-নিচে সাজে।\n\njustify-content মূল অক্ষ বরাবর আইটেম ছড়ায়। flex-start শুরুতে জড়ো করে, center মাঝখানে রাখে, space-between প্রথম ও শেষটিকে কিনারায় ঠেলে মাঝে সমান ফাঁক রাখে, আর space-around প্রতিটি আইটেমের দুই পাশে সমান জায়গা দেয়।\n\ngap আইটেমের মাঝে নির্দিষ্ট ফাঁক দেয়, যা মার্জিনের চেয়ে অনেক সহজ।\n\nনিচের কোডে তিনটি বাক্স বাম কিনারা, মাঝখান ও ডান কিনারায় ছড়িয়ে যাবে।"
            ),
            LessonPage(
                title = "Cross axis, growing and wrapping",
                text = "The cross axis runs the other way. align-items positions items along it: center puts them in the vertical middle of a row, stretch (the default) makes them equally tall.\n\nTo centre something perfectly, both ways, use justify-content: center and align-items: center on a container with some height.\n\nOn an item, flex: 1 lets it grow and share free space equally with its siblings. flex-wrap: wrap on the container lets items drop to a new line when there is no room, instead of squeezing.\n\nThe result below: a tall box with one label exactly in the middle.",
                code = """
                <style>
                  .center {
                    display: flex;
                    justify-content: center;
                    align-items: center;
                    height: 120px;
                    background: #eef;
                  }
                </style>
                <div class="center">
                  <p>Perfectly centred</p>
                </div>
                """.trimIndent(),
                titleBn = "আড়াআড়ি অক্ষ, বড় হওয়া ও র‍্যাপ",
                textBn = "ক্রস অক্ষ (cross axis) উল্টো দিকে চলে। align-items এই অক্ষ বরাবর আইটেম বসায়: center সারির উলম্ব মাঝখানে রাখে, stretch (ডিফল্ট) সবাইকে সমান উচ্চতা দেয়।\n\nকোনো কিছুকে দুই দিকেই ঠিক মাঝখানে আনতে, উচ্চতা আছে এমন কন্টেইনারে justify-content: center ও align-items: center দাও।\n\nআইটেমে flex: 1 দিলে সেটি বড় হয়ে ফাঁকা জায়গা ভাইবোনদের সাথে সমান ভাগ করে নেয়। কন্টেইনারে flex-wrap: wrap দিলে জায়গা না থাকলে আইটেম চেপে না গিয়ে নতুন লাইনে নামে।\n\nনিচের ফলাফল: একটি লম্বা বাক্স, যার ঠিক মাঝখানে একটি লেখা।"
            ),
            LessonPage(
                title = "Mistakes and practice",
                text = "Common mistakes:\n\n1. Putting display: flex on the items instead of the container.\n2. Expecting grandchildren to be flex items. Only direct children are.\n3. Mixing up the two axes. Remember: justify is along the main axis, align is across it. If you switch to column, they swap roles.\n4. Forgetting height when centring vertically.\n\nPractice idea: build a navigation bar. Make a <nav> with display: flex, a logo on the left, three links on the right using justify-content: space-between, and gap: 16px. Then add flex-wrap and shrink the window to see what happens.",
                code = """
                <style>
                  nav {
                    display: flex;
                    justify-content: space-between;
                    align-items: center;
                    gap: 16px;
                  }
                </style>
                <nav>
                  <b>Logo</b>
                  <a href="#">Home</a>
                  <a href="#">About</a>
                </nav>
                """.trimIndent(),
                titleBn = "ভুল ও অনুশীলন",
                textBn = "সাধারণ ভুল:\n\n১. display: flex কন্টেইনারের বদলে আইটেমে দেওয়া।\n২. নাতি-নাতনিকেও flex আইটেম ভাবা। শুধু সরাসরি সন্তানরা আইটেম হয়।\n৩. দুই অক্ষ গুলিয়ে ফেলা। মনে রাখো: justify মূল অক্ষ বরাবর, align আড়াআড়ি। column করলে দুটির ভূমিকা অদলবদল হয়।\n৪. উলম্ব মাঝখানে আনতে height দিতে ভুলে যাওয়া।\n\nঅনুশীলন: একটি নেভিগেশন বার বানাও। display: flex দিয়ে <nav>, বামে লোগো, ডানে তিনটি লিংক, justify-content: space-between ও gap: 16px দাও। তারপর flex-wrap যোগ করে উইন্ডো ছোট করে দেখো কী হয়।"
            )
    ),
    "CSS Grid" to listOf(
            LessonPage(
                title = "Rows and columns together",
                text = "Flexbox arranges things in one line. CSS Grid arranges them in rows and columns at the same time, like a chocolate bar or a chessboard. That makes it two-dimensional.\n\nTo start, put display: grid on a container. Its direct children each drop into their own cell automatically.\n\nBy itself that stacks them in one column. The magic comes when you describe the columns. Grid is the right tool for whole page layouts, photo galleries and card collections.\n\nRule of thumb: Flexbox for one row or column, Grid for a full layout.",
                code = "",
                titleBn = "সারি ও কলাম একসাথে",
                textBn = "Flexbox জিনিস এক লাইনে সাজায়। CSS Grid সারি ও কলাম একই সাথে সাজায়, চকলেট বার বা দাবার ছকের মতো। তাই এটি দ্বি-মাত্রিক (two-dimensional)।\n\nশুরুতে কন্টেইনারে display: grid দাও। সরাসরি সন্তানরা নিজে থেকেই আলাদা আলাদা ঘরে (cell) বসে।\n\nএকা এটি দিলে সবাই এক কলামে নামে। জাদু শুরু হয় যখন কলামের বর্ণনা দাও। পুরো পেজ লেআউট, ছবির গ্যালারি ও কার্ডের সংগ্রহের জন্য Grid সঠিক টুল।\n\nসহজ নিয়ম: এক সারি বা এক কলামের জন্য Flexbox, পুরো লেআউটের জন্য Grid।"
            ),
            LessonPage(
                title = "Defining columns with fr",
                text = "grid-template-columns draws the vertical lines. Each value is one column width.\n\nThe unit fr means \"one share of the free space\". 1fr 1fr 1fr makes three equal columns. repeat(3, 1fr) is a short way to write the same. You can mix units: 200px 1fr gives a fixed sidebar and a main area that takes everything left.\n\ngap sets the space between rows and columns together.\n\nWhat the browser shows below: with four boxes and three columns, boxes A, B, C fill the first row and D starts a second row.",
                code = """
                <style>
                  .grid {
                    display: grid;
                    grid-template-columns: repeat(3, 1fr);
                    gap: 10px;
                  }
                  .grid div { background: #dec; padding: 20px; }
                </style>
                <div class="grid">
                  <div>A</div><div>B</div><div>C</div><div>D</div>
                </div>
                """.trimIndent(),
                titleBn = "fr দিয়ে কলাম ঠিক করা",
                textBn = "grid-template-columns উলম্ব দাগ আঁকে। প্রতিটি মান একটি কলামের প্রস্থ।\n\nfr ইউনিটের মানে \"ফাঁকা জায়গার এক ভাগ\"। 1fr 1fr 1fr তিনটি সমান কলাম বানায়। repeat(3, 1fr) একই কথা সংক্ষেপে লেখে। ইউনিট মেশানো যায়: 200px 1fr দিলে নির্দিষ্ট প্রস্থের সাইডবার আর বাকি সবটুকু নেওয়া মূল অংশ হয়।\n\ngap সারি ও কলামের মাঝের ফাঁক একসাথে ঠিক করে।\n\nনিচে ব্রাউজারে দেখা যাবে: চারটি বাক্স ও তিন কলামে A, B, C প্রথম সারি ভরে আর D দ্বিতীয় সারি শুরু করে।"
            ),
            LessonPage(
                title = "Spanning cells and naming areas",
                text = "An item can cover several cells. grid-column: span 2 makes it two columns wide, and grid-row: span 2 makes it two rows tall.\n\nFor page layouts, grid-template-areas lets you draw the layout like a map. Each quoted line is a row, and each word is a cell name. Then you place an element with grid-area: name.\n\nIn the code below, the header stretches across both columns, the sidebar is on the left of main, and the footer is across the bottom. The ASCII-map is almost the page itself.",
                code = """
                <style>
                  .page {
                    display: grid;
                    grid-template-columns: 150px 1fr;
                    grid-template-areas:
                      "head head"
                      "side main"
                      "foot foot";
                  }
                  header { grid-area: head; }
                  aside  { grid-area: side; }
                  main   { grid-area: main; }
                  footer { grid-area: foot; }
                </style>
                """.trimIndent(),
                titleBn = "ঘর জুড়ে থাকা ও এলাকার নাম",
                textBn = "একটি আইটেম একাধিক ঘর জুড়ে থাকতে পারে। grid-column: span 2 দিলে সেটি দুই কলাম চওড়া হয়, আর grid-row: span 2 দিলে দুই সারি লম্বা হয়।\n\nপেজ লেআউটের জন্য grid-template-areas দিয়ে মানচিত্রের মতো লেআউট আঁকা যায়। উদ্ধৃতিচিহ্নের প্রতিটি লাইন একটি সারি, আর প্রতিটি শব্দ একটি ঘরের নাম। তারপর grid-area: নাম দিয়ে এলিমেন্ট বসাও।\n\nনিচের কোডে header দুই কলাম জুড়ে, sidebar main-এর বাঁয়ে, আর footer নিচ জুড়ে থাকবে। লেখা মানচিত্রটিই প্রায় পেজের ছবি।"
            ),
            LessonPage(
                title = "Mistakes and practice",
                text = "Common mistakes:\n\n1. Forgetting display: grid, so the other grid properties do nothing.\n2. Writing grid-template-columns on the item instead of the container.\n3. Using fr inside a container with no width limit and wondering why it overflows.\n4. Mismatched area maps: every row must have the same number of names.\n5. Using Grid for a simple row when Flexbox is easier.\n\nPractice idea: build a photo gallery. Make six coloured boxes in a grid of three columns with gap: 10px, then make the first box span 2 columns. Resize the window and notice how the grid stays tidy.",
                code = """
                <style>
                  .gallery {
                    display: grid;
                    grid-template-columns: repeat(3, 1fr);
                    gap: 10px;
                  }
                  .big { grid-column: span 2; }
                </style>
                <div class="gallery">
                  <div class="big">1</div><div>2</div><div>3</div>
                </div>
                """.trimIndent(),
                titleBn = "ভুল ও অনুশীলন",
                textBn = "সাধারণ ভুল:\n\n১. display: grid ভুলে যাওয়া, ফলে অন্য grid property কিছুই করে না।\n২. grid-template-columns কন্টেইনারের বদলে আইটেমে লেখা।\n৩. প্রস্থের সীমা ছাড়া কন্টেইনারে fr ব্যবহার করে উপচে পড়লে অবাক হওয়া।\n৪. এলাকার মানচিত্র না মেলা: প্রতিটি সারিতে নামের সংখ্যা সমান হতে হবে।\n৫. সাধারণ এক সারির জন্য Grid ব্যবহার, যেখানে Flexbox সহজ।\n\nঅনুশীলন: একটি ছবির গ্যালারি বানাও। gap: 10px সহ তিন কলামের গ্রিডে ছয়টি রঙিন বাক্স দাও, তারপর প্রথমটিকে দুই কলাম জুড়ে (span 2) বসাও। উইন্ডো ছোট-বড় করে দেখো গ্রিড কেমন গোছানো থাকে।"
            )
    ),
    "Responsive Design" to listOf(
            LessonPage(
                title = "One page, every screen",
                text = "People open your page on a small phone, a tablet and a wide desktop monitor. Responsive design means the same page looks good on all of them.\n\nThink of a T-shirt made of stretchy cloth: the same shirt fits a child and an adult. Your page should stretch and rearrange itself in the same way.\n\nIt starts with one line in the head, the viewport meta tag. Without it a phone pretends to be a wide desktop screen and shrinks your page into tiny unreadable text. With it, the page uses the real width of the device.",
                code = """
                <head>
                  <meta charset="utf-8">
                  <meta name="viewport"
                        content="width=device-width, initial-scale=1">
                </head>
                """.trimIndent(),
                titleBn = "একটি পেজ, সব পর্দা",
                textBn = "মানুষ তোমার পেজ ছোট ফোন, ট্যাবলেট ও চওড়া ডেস্কটপ মনিটরে খোলে। রেসপন্সিভ ডিজাইন (responsive design) মানে একই পেজ সব ডিভাইসে ভালো দেখায়।\n\nভাবো স্থিতিস্থাপক কাপড়ের টি-শার্ট: একই শার্ট শিশু ও বড় দুজনের গায়েই লাগে। তোমার পেজকেও তেমনি টেনে বড়-ছোট ও নতুন করে সাজাতে হবে।\n\nশুরু হয় head-এ এক লাইন দিয়ে, viewport meta ট্যাগ। এটি না থাকলে ফোন নিজেকে চওড়া ডেস্কটপ পর্দা ভাবে এবং তোমার পেজকে পড়ার অযোগ্য ছোট লেখায় চেপে দেয়। এটি থাকলে পেজ ডিভাইসের আসল প্রস্থ ব্যবহার করে।"
            ),
            LessonPage(
                title = "Media queries",
                text = "A media query applies CSS only when a condition is true. The most common condition is screen width.\n\n@media (min-width: 600px) { ... } means \"when the screen is at least 600px wide, use these rules\". Outside it, the normal rules apply.\n\nBelow, the box is light blue on a phone. When the window becomes 600px or wider it turns light green and the text grows. Drag the browser window narrower and wider to watch it flip.\n\nThe width where a layout changes is called a breakpoint. Pick breakpoints where your design starts to look bad, not by device names.",
                code = """
                <style>
                  .box { background: lightblue; padding: 20px; }
                  @media (min-width: 600px) {
                    .box { background: lightgreen; font-size: 1.4rem; }
                  }
                </style>
                <div class="box">I change on wide screens.</div>
                """.trimIndent(),
                titleBn = "মিডিয়া কোয়েরি",
                textBn = "মিডিয়া কোয়েরি (media query) শুধু একটি শর্ত সত্য হলে CSS প্রয়োগ করে। সবচেয়ে প্রচলিত শর্ত হলো পর্দার প্রস্থ।\n\n@media (min-width: 600px) { ... } মানে \"পর্দা কমপক্ষে ৬০০px চওড়া হলে এই রুলগুলো ব্যবহার করো\"। এর বাইরে সাধারণ রুল চলে।\n\nনিচের কোডে ফোনে বাক্সটি হালকা নীল। উইন্ডো ৬০০px বা তার বেশি চওড়া হলে সেটি হালকা সবুজ হয় ও লেখা বড় হয়। ব্রাউজার উইন্ডো ছোট-বড় টেনে পরিবর্তনটি দেখো।\n\nযে প্রস্থে লেআউট বদলায় তাকে ব্রেকপয়েন্ট (breakpoint) বলে। ডিভাইসের নাম দেখে নয়, যেখানে তোমার ডিজাইন খারাপ দেখাতে শুরু করে সেখানে ব্রেকপয়েন্ট বাছো।"
            ),
            LessonPage(
                title = "Mobile-first and flexible media",
                text = "Mobile-first means you write the small-screen styles first, as the normal rules, and then add improvements for bigger screens with min-width queries. Phones get the simplest, fastest layout.\n\nMake images flexible with img { max-width: 100%; height: auto; }. A picture then shrinks to fit its container and never overflows the screen.\n\nUse relative units like %, rem and vw (1% of the viewport width) instead of fixed pixel widths. Combine this with Grid or Flexbox and flex-wrap, and columns stack naturally on phones.\n\nOn a phone you see one column; on a desktop, three side by side.",
                code = """
                <style>
                  img { max-width: 100%; height: auto; }
                  .cards { display: grid; gap: 10px; }
                  @media (min-width: 700px) {
                    .cards { grid-template-columns: repeat(3, 1fr); }
                  }
                </style>
                <div class="cards">
                  <div>A</div><div>B</div><div>C</div>
                </div>
                """.trimIndent(),
                titleBn = "মোবাইল-ফার্স্ট ও নমনীয় মিডিয়া",
                textBn = "মোবাইল-ফার্স্ট (mobile-first) মানে আগে ছোট পর্দার স্টাইল সাধারণ রুল হিসেবে লেখা, তারপর min-width কোয়েরি দিয়ে বড় পর্দার উন্নতি যোগ করা। ফোন পায় সবচেয়ে সহজ ও দ্রুত লেআউট।\n\nimg { max-width: 100%; height: auto; } দিয়ে ছবিকে নমনীয় করো। তখন ছবি তার কন্টেইনারে মানিয়ে ছোট হয় এবং কখনো পর্দা ছাপিয়ে যায় না।\n\nস্থির পিক্সেল প্রস্থের বদলে %, rem ও vw (ভিউপোর্ট প্রস্থের ১%) এর মতো আপেক্ষিক ইউনিট ব্যবহার করো। Grid বা Flexbox ও flex-wrap-এর সাথে মেলালে ফোনে কলামগুলো আপনাআপনি উপর-নিচে সাজে।\n\nফোনে দেখা যাবে এক কলাম; ডেস্কটপে তিনটি পাশাপাশি।"
            ),
            LessonPage(
                title = "Mistakes and practice",
                text = "Common mistakes:\n\n1. Forgetting the viewport meta tag, so media queries seem to do nothing on phones.\n2. Using fixed widths like width: 800px, which force sideways scrolling on small screens.\n3. Testing only at one size. Always resize the window.\n4. Hiding important content on mobile instead of redesigning it.\n5. Writing max-width queries everywhere and mixing styles confusingly. Stay consistent.\n\nPractice idea: make a page with a title, three cards and a footer. On phones the cards stack; from 700px wide they sit in three columns. Test using your browser's device toolbar.",
                code = """
                <style>
                  .card { padding: 16px; background: #eef; }
                  .row { display: flex; flex-direction: column; gap: 10px; }
                  @media (min-width: 700px) {
                    .row { flex-direction: row; }
                  }
                </style>
                """.trimIndent(),
                titleBn = "ভুল ও অনুশীলন",
                textBn = "সাধারণ ভুল:\n\n১. viewport meta ট্যাগ ভুলে যাওয়া, ফলে ফোনে মিডিয়া কোয়েরি কাজ করছে না মনে হয়।\n২. width: 800px এর মতো স্থির প্রস্থ, যা ছোট পর্দায় পাশে স্ক্রল করতে বাধ্য করে।\n৩. শুধু একটি মাপে পরীক্ষা করা। সবসময় উইন্ডো ছোট-বড় করো।\n৪. মোবাইলে নতুন করে ডিজাইন না করে জরুরি কনটেন্ট লুকিয়ে ফেলা।\n৫. সব জায়গায় max-width কোয়েরি লিখে স্টাইল গুলিয়ে ফেলা। একটি পদ্ধতিতে থাকো।\n\nঅনুশীলন: শিরোনাম, তিনটি কার্ড ও ফুটারসহ একটি পেজ বানাও। ফোনে কার্ডগুলো উপর-নিচে থাকবে; ৭০০px চওড়া থেকে তিন কলামে বসবে। ব্রাউজারের ডিভাইস টুলবার দিয়ে পরীক্ষা করো।"
            )
    ),
    "Forms Deep-Dive" to listOf(
            LessonPage(
                title = "Grouping and labelling",
                text = "A good form is like a tidy paper application: boxes grouped under headings, with a label beside each blank.\n\nWrap related controls in <fieldset>, and give the group a caption with <legend>. Browsers draw a frame with the caption on its border, and screen readers announce the group name.\n\nEvery input needs a <label for=\"id\">. The for value must match the input's id. Clicking the label then focuses the input, which also gives touch users a bigger target.\n\nWhat you see below: a framed group named Account, with the word Email beside an empty box.",
                code = """
                <form>
                  <fieldset>
                    <legend>Account</legend>
                    <label for="mail">Email</label>
                    <input id="mail" type="email" name="mail" required>
                  </fieldset>
                </form>
                """.trimIndent(),
                titleBn = "গ্রুপ ও লেবেল করা",
                textBn = "ভালো ফর্ম গোছানো কাগজের আবেদনপত্রের মতো: শিরোনামের নিচে গ্রুপ করা ঘর, আর প্রতিটি ঘরের পাশে লেবেল।\n\nসম্পর্কিত কন্ট্রোলগুলো <fieldset>-এ রাখো এবং <legend> দিয়ে গ্রুপের ক্যাপশন দাও। ব্রাউজার বর্ডারের উপর ক্যাপশনসহ ফ্রেম আঁকে, আর স্ক্রিন রিডার গ্রুপের নাম ঘোষণা করে।\n\nপ্রতিটি input-এর <label for=\"id\"> দরকার। for-এর মান input-এর id-র সাথে মিলতে হবে। তখন লেবেলে ক্লিক করলে input সিলেক্ট হয়, যা টাচ ব্যবহারকারীর জন্য বড় লক্ষ্যও দেয়।\n\nনিচে দেখা যাবে: Account নামের ফ্রেমে ঘেরা গ্রুপ, আর খালি বক্সের পাশে Email লেখা।"
            ),
            LessonPage(
                title = "Many kinds of input",
                text = "There are many input types. email, url, tel, number, range (a slider), date, color and file each give a fitting control. type=\"checkbox\" lets you tick any number of options.\n\ntype=\"radio\" lets you pick exactly one. Radio buttons form a group only when they share the same name.\n\nFor a drop-down use <select> with <option> items. Add selected to preselect one. For multi-line text use <textarea rows=\"4\">. The checked attribute pre-ticks a checkbox or radio.\n\nBelow, only one of the two radios can be chosen, and Beginner is ticked at the start.",
                code = """
                <label><input type="radio" name="lvl" value="b" checked> Beginner</label>
                <label><input type="radio" name="lvl" value="a"> Advanced</label>
                <select name="city">
                  <option>Dhaka</option>
                  <option selected>Bhola</option>
                </select>
                <textarea name="bio" rows="3"></textarea>
                """.trimIndent(),
                titleBn = "নানা রকম input",
                textBn = "input-এর অনেক ধরন আছে। email, url, tel, number, range (স্লাইডার), date, color ও file প্রতিটি উপযুক্ত কন্ট্রোল দেয়। type=\"checkbox\" দিয়ে যত খুশি অপশন টিক দেওয়া যায়।\n\ntype=\"radio\" দিয়ে ঠিক একটি বাছা যায়। রেডিও বোতামগুলো একই name শেয়ার করলে তবেই একটি গ্রুপ হয়।\n\nড্রপ-ডাউনের জন্য <select> ও <option> ব্যবহার করো। selected দিলে একটি আগে থেকে বাছা থাকে। একাধিক লাইনের লেখার জন্য <textarea rows=\"4\">। checked অ্যাট্রিবিউট চেকবক্স বা রেডিও আগে থেকে টিক দেয়।\n\nনিচে দুটি রেডিওর একটিই বাছা যাবে, আর শুরুতে Beginner টিক দেওয়া থাকবে।"
            ),
            LessonPage(
                title = "Sending the data: action and method",
                text = "The <form> tag decides where and how the data goes. action is the address that receives it. method is GET or POST.\n\nGET puts the data visible in the web address, like ?q=cats. It suits searches, because the result can be bookmarked and shared. POST sends the data hidden in the request body. Use it for logins, sign-ups and anything that changes data.\n\nOnly inputs that have a name are sent. The button with type=\"submit\" triggers the sending.\n\nValidation attributes such as required are your first guard, but a server must always check the data again.",
                code = """
                <form action="/search" method="get">
                  <input name="q" type="search">
                  <button>Search</button>
                </form>
                <form action="/signup" method="post">
                  <input name="mail" type="email" required>
                  <button>Join</button>
                </form>
                """.trimIndent(),
                titleBn = "ডেটা পাঠানো: action ও method",
                textBn = "<form> ট্যাগ ঠিক করে ডেটা কোথায় ও কীভাবে যাবে। action হলো যে ঠিকানা ডেটা গ্রহণ করবে। method হলো GET বা POST।\n\nGET ডেটা ওয়েব ঠিকানায় দৃশ্যমান রাখে, যেমন ?q=cats। এটি সার্চের জন্য ভালো, কারণ ফলাফল বুকমার্ক ও শেয়ার করা যায়। POST ডেটা রিকোয়েস্টের ভেতরে লুকিয়ে পাঠায়। লগইন, সাইন-আপ এবং ডেটা বদলায় এমন সব কিছুর জন্য এটি ব্যবহার করো।\n\nশুধু name থাকা input-ই পাঠানো হয়। type=\"submit\" বোতাম পাঠানো শুরু করে।\n\nrequired এর মতো ভ্যালিডেশন অ্যাট্রিবিউট প্রথম পাহারাদার, কিন্তু সার্ভারকে সবসময় ডেটা আবার যাচাই করতে হবে।"
            ),
            LessonPage(
                title = "Mistakes and practice",
                text = "Common mistakes:\n\n1. Radio buttons with different names, so many can be chosen.\n2. Missing name attributes, so values never arrive.\n3. Using POST for a search or GET for a password. A password in the address bar is unsafe.\n4. Labels with no matching id.\n5. Trusting only browser validation.\n\nPractice idea: build a feedback form with a fieldset called Your details (name, email), a radio group for rating, a select for topic, a textarea for comments and a submit button. Check that every control has a label and a name.",
                code = """
                <form action="/feedback" method="post">
                  <fieldset>
                    <legend>Your details</legend>
                    <label for="n">Name</label>
                    <input id="n" name="name" required>
                  </fieldset>
                  <textarea name="comment" rows="4"></textarea>
                  <button type="submit">Send</button>
                </form>
                """.trimIndent(),
                titleBn = "ভুল ও অনুশীলন",
                textBn = "সাধারণ ভুল:\n\n১. রেডিও বোতামে আলাদা name দেওয়া, ফলে অনেকগুলো বাছা যায়।\n২. name অ্যাট্রিবিউট না থাকা, ফলে মান কখনো পৌঁছায় না।\n৩. সার্চে POST বা পাসওয়ার্ডে GET ব্যবহার। ঠিকানার বারে পাসওয়ার্ড নিরাপদ নয়।\n৪. মিলে না এমন id সহ লেবেল।\n৫. শুধু ব্রাউজারের ভ্যালিডেশনে ভরসা করা।\n\nঅনুশীলন: একটি মতামত ফর্ম বানাও: Your details নামের fieldset (নাম, ইমেইল), রেটিংয়ের জন্য রেডিও গ্রুপ, বিষয়ের জন্য select, মন্তব্যের জন্য textarea ও একটি সাবমিট বোতাম। দেখো প্রতিটি কন্ট্রোলে label ও name আছে কি না।"
            )
    )
)
