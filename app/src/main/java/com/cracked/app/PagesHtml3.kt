package com.cracked.app

internal val PAGES_HTML_3: Map<String, List<LessonPage>> = mapOf(
    "Media & Embeds" to listOf(
            LessonPage(
                title = "Video and audio without plugins",
                text = "Modern browsers can play video and sound by themselves. Use <video> for movies and <audio> for sound.\n\nThink of putting a TV and a radio in your room. You only need to say which file to play. Adding the controls attribute shows the play button, the volume and the progress bar. Without controls, the media has no buttons at all.\n\nwidth sets the size of the video. poster is an image shown before the video starts playing.\n\nWhat the browser shows below: a small video box with a cover picture and play button, and a bar for playing the song.",
                code = """
                <video src="clip.mp4" controls width="320"
                       poster="cover.jpg"></video>
                <audio src="song.mp3" controls></audio>
                """.trimIndent(),
                titleBn = "প্লাগইন ছাড়া ভিডিও ও অডিও",
                textBn = "আধুনিক ব্রাউজার নিজেই ভিডিও ও শব্দ চালাতে পারে। সিনেমার জন্য <video> আর শব্দের জন্য <audio> ব্যবহার করো।\n\nভাবো তোমার ঘরে একটি টিভি ও একটি রেডিও রাখছ। শুধু বলে দিতে হয় কোন ফাইল চলবে। controls অ্যাট্রিবিউট দিলে প্লে বোতাম, ভলিউম ও প্রোগ্রেস বার দেখা যায়। controls না দিলে মিডিয়ায় কোনো বোতামই থাকে না।\n\nwidth ভিডিওর আকার ঠিক করে। poster হলো ভিডিও শুরুর আগে দেখানো একটি ছবি।\n\nনিচের কোডে ব্রাউজার দেখাবে: কভার ছবি ও প্লে বোতামসহ একটি ছোট ভিডিও বক্স, এবং গান চালানোর একটি বার।"
            ),
            LessonPage(
                title = "Several formats and autoplay rules",
                text = "Not every browser plays every file type. Inside <video> or <audio> you can list several <source> tags. The browser takes the first one it can play, so put your best format first.\n\nAutoplay is limited. Browsers block videos that start by themselves with sound, because it annoys people. To autoplay, add muted, and often loop to repeat.\n\nYou can write a short sentence inside the tag. Old browsers that do not understand <audio> show it instead.\n\nBelow, the browser tries the mp3 first, and uses the ogg file only if the mp3 cannot play.",
                code = """
                <audio controls>
                  <source src="song.mp3" type="audio/mpeg">
                  <source src="song.ogg" type="audio/ogg">
                  Your browser cannot play audio.
                </audio>
                <video src="loop.mp4" autoplay muted loop></video>
                """.trimIndent(),
                titleBn = "একাধিক ফরম্যাট ও অটোপ্লে নিয়ম",
                textBn = "সব ব্রাউজার সব ফাইল ধরন চালাতে পারে না। <video> বা <audio>-র ভেতরে একাধিক <source> ট্যাগ দেওয়া যায়। ব্রাউজার প্রথম যেটি চালাতে পারে সেটি নেয়, তাই সেরা ফরম্যাট আগে রাখো।\n\nঅটোপ্লে সীমিত। শব্দসহ নিজে নিজে চালু হওয়া ভিডিও ব্রাউজার আটকে দেয়, কারণ এতে মানুষ বিরক্ত হয়। অটোপ্লে করতে muted দাও, আর বারবার চালাতে প্রায়ই loop দাও।\n\nট্যাগের ভেতরে একটি ছোট বাক্য লেখা যায়। যেসব পুরনো ব্রাউজার <audio> বোঝে না, তারা সেটি দেখায়।\n\nনিচের কোডে ব্রাউজার আগে mp3 চেষ্টা করবে, mp3 না চললে তবেই ogg ফাইল নেবে।"
            ),
            LessonPage(
                title = "Smart images and iframes",
                text = "<picture> lets the browser pick a different image in different situations, such as a wide photo on desktop and a cropped one on phones. Each <source media=\"...\"> has a condition. Always keep a normal <img> with alt inside as the fallback.\n\nsrcset on <img> lists several sizes of one picture so the browser can pick the lightest that fits.\n\n<iframe> embeds another page, such as a map or a video player, like a window to another site. Give it a title so screen readers can describe it, and embed only sites you trust.\n\nBelow, screens 800px or wider load wide.jpg, others load small.jpg.",
                code = """
                <picture>
                  <source media="(min-width: 800px)" srcset="wide.jpg">
                  <img src="small.jpg" alt="Mountain lake">
                </picture>
                <iframe src="https://example.com"
                        title="Example site"
                        width="300" height="200"></iframe>
                """.trimIndent(),
                titleBn = "স্মার্ট ছবি ও iframe",
                textBn = "<picture> দিয়ে ব্রাউজার ভিন্ন পরিস্থিতিতে ভিন্ন ছবি বাছতে পারে, যেমন ডেস্কটপে চওড়া ছবি ও ফোনে কাটা ছবি। প্রতিটি <source media=\"...\">-এ একটি শর্ত থাকে। ভেতরে alt সহ একটি সাধারণ <img> সবসময় বিকল্প হিসেবে রাখো।\n\n<img>-এ srcset একই ছবির একাধিক আকার তালিকাভুক্ত করে, যাতে ব্রাউজার মানানসই সবচেয়ে হালকাটি নিতে পারে।\n\n<iframe> অন্য পেজ এম্বেড করে, যেমন মানচিত্র বা ভিডিও প্লেয়ার, অন্য সাইটের জানালার মতো। এতে title দাও যাতে স্ক্রিন রিডার বর্ণনা করতে পারে, এবং শুধু বিশ্বস্ত সাইট এম্বেড করো।\n\nনিচের কোডে ৮০০px বা চওড়া পর্দা wide.jpg লোড করবে, বাকিরা small.jpg।"
            ),
            LessonPage(
                title = "Mistakes and practice",
                text = "Common mistakes:\n\n1. Forgetting controls, so users cannot play or pause.\n2. Autoplay with sound, which browsers block.\n3. Huge video files that make the page slow. Compress them.\n4. Missing alt on the <img> inside <picture>.\n5. An <iframe> without a title, or embedding untrusted sites.\n6. Wrong file path, so the media never loads.\n\nPractice idea: build a small media page with a video that has controls and a poster, an audio player with two sources, and a picture that shows a different image above 600px wide.",
                code = """
                <video controls width="300" poster="p.jpg">
                  <source src="a.webm" type="video/webm">
                  <source src="a.mp4" type="video/mp4">
                </video>
                """.trimIndent(),
                titleBn = "ভুল ও অনুশীলন",
                textBn = "সাধারণ ভুল:\n\n১. controls ভুলে যাওয়া, ফলে ব্যবহারকারী চালাতে বা থামাতে পারে না।\n২. শব্দসহ অটোপ্লে, যা ব্রাউজার আটকে দেয়।\n৩. বিশাল ভিডিও ফাইল যা পেজ ধীর করে। কমপ্রেস করো।\n৪. <picture>-এর ভেতরের <img>-এ alt না থাকা।\n৫. title ছাড়া <iframe>, বা অবিশ্বস্ত সাইট এম্বেড করা।\n৬. ভুল ফাইল পাথ, ফলে মিডিয়া কখনো লোড হয় না।\n\nঅনুশীলন: একটি ছোট মিডিয়া পেজ বানাও: controls ও poster সহ একটি ভিডিও, দুটি source সহ অডিও প্লেয়ার, এবং এমন একটি picture যা ৬০০px-এর বেশি চওড়া পর্দায় আলাদা ছবি দেখায়।"
            )
    ),
    "SVG & Canvas" to listOf(
            LessonPage(
                title = "Two ways to draw",
                text = "HTML has two tools for drawing graphics, and they work very differently.\n\nSVG is like cutting shapes out of stretchy rubber. Each shape is a tag, like <circle>, that stays sharp at any size. You can style a shape with CSS and click it with JavaScript.\n\nCanvas is like painting on a fixed sheet of paper. It is a blank rectangle of pixels, and you paint on it with JavaScript. Once painted, a shape is just pixels; to move it you wipe and repaint.\n\nUse SVG for logos, icons and charts. Use canvas for games and heavy pixel work.",
                code = "",
                titleBn = "আঁকার দুটি উপায়",
                textBn = "HTML-এ গ্রাফিক্স আঁকার দুটি টুল আছে, এবং তারা সম্পূর্ণ আলাদাভাবে কাজ করে।\n\nSVG হলো স্থিতিস্থাপক রাবার থেকে আকৃতি কেটে নেওয়ার মতো। প্রতিটি আকৃতি একটি ট্যাগ, যেমন <circle>, যা যেকোনো আকারে স্পষ্ট থাকে। আকৃতিকে CSS দিয়ে সাজানো এবং JavaScript দিয়ে ক্লিক ধরা যায়।\n\nCanvas হলো স্থির কাগজে রং করার মতো। এটি পিক্সেলের একটি ফাঁকা আয়তক্ষেত্র, যাতে JavaScript দিয়ে আঁকতে হয়। আঁকা হয়ে গেলে আকৃতি শুধু পিক্সেল; সরাতে হলে মুছে আবার আঁকতে হয়।\n\nলোগো, আইকন ও চার্টের জন্য SVG। গেম ও ভারী পিক্সেল কাজের জন্য canvas।"
            ),
            LessonPage(
                title = "SVG shapes step by step",
                text = "An <svg> tag creates a drawing area. width and height set its size. Inside it you add shapes.\n\nFor a <circle>, cx and cy are the centre position and r is the radius. For a <rect>, x and y are the top-left corner, with width and height. fill sets the inside colour, stroke the outline colour and stroke-width its thickness.\n\nThe viewBox attribute defines the inner coordinate system, so the drawing scales smoothly if you change the size.\n\nWhat you see: a yellow circle with a black outline, and a red rectangle sitting in its middle.",
                code = """
                <svg width="120" height="120" viewBox="0 0 120 120">
                  <circle cx="60" cy="60" r="50" fill="gold"
                          stroke="black" stroke-width="3"/>
                  <rect x="40" y="45" width="40" height="30"
                        fill="tomato"/>
                </svg>
                """.trimIndent(),
                titleBn = "ধাপে ধাপে SVG আকৃতি",
                textBn = "<svg> ট্যাগ একটি আঁকার জায়গা বানায়। width ও height এর আকার ঠিক করে। এর ভেতরে আকৃতি যোগ করতে হয়।\n\n<circle>-এ cx ও cy হলো কেন্দ্রের অবস্থান আর r হলো ব্যাসার্ধ। <rect>-এ x ও y বাঁ-উপরের কোণ, সাথে width ও height। fill ভেতরের রং, stroke বাইরের দাগের রং, আর stroke-width তার পুরুত্ব ঠিক করে।\n\nviewBox অ্যাট্রিবিউট ভেতরের স্থানাঙ্ক ব্যবস্থা ঠিক করে, ফলে আকার বদলালেও ছবি মসৃণভাবে স্কেল হয়।\n\nদেখা যাবে: কালো দাগসহ হলুদ বৃত্ত, আর তার মাঝখানে একটি লাল আয়তক্ষেত্র।"
            ),
            LessonPage(
                title = "Painting on a canvas",
                text = "A <canvas> is empty until JavaScript draws on it. First find it, then ask for a drawing tool with getContext(\"2d\"). That tool is often called ctx.\n\nSet the colour with fillStyle, then call fillRect(x, y, width, height) to paint a filled rectangle. Coordinates start at the top-left corner, with x going right and y going down.\n\nThe script goes after the canvas, so the canvas already exists when the script runs.\n\nWhat you see: a 200 by 100 canvas with a teal rectangle painted near its top-left corner.",
                code = """
                <canvas id="c" width="200" height="100"></canvas>
                <script>
                  const ctx = document.getElementById("c")
                                      .getContext("2d");
                  ctx.fillStyle = "teal";
                  ctx.fillRect(10, 10, 80, 50);
                </script>
                """.trimIndent(),
                titleBn = "canvas-এ রং করা",
                textBn = "<canvas> JavaScript আঁকার আগ পর্যন্ত ফাঁকা। প্রথমে একে খুঁজে নাও, তারপর getContext(\"2d\") দিয়ে আঁকার টুল চাও। এই টুলকে প্রায়ই ctx বলা হয়।\n\nfillStyle দিয়ে রং ঠিক করো, তারপর fillRect(x, y, width, height) দিয়ে ভরাট আয়তক্ষেত্র আঁকো। স্থানাঙ্ক বাঁ-উপরের কোণ থেকে শুরু, x ডানে ও y নিচে যায়।\n\nস্ক্রিপ্ট canvas-এর পরে রাখো, যাতে স্ক্রিপ্ট চলার সময় canvas আগেই থাকে।\n\nদেখা যাবে: ২০০ বাই ১০০ canvas-এ বাঁ-উপরের কাছে একটি টিল (teal) রঙের আয়তক্ষেত্র।"
            ),
            LessonPage(
                title = "Mistakes and practice",
                text = "Common mistakes:\n\n1. Forgetting the viewBox, so an SVG does not scale.\n2. Setting a canvas size with CSS only. The drawing then stretches blurry. Use the width and height attributes.\n3. Running the canvas script before the canvas exists.\n4. Expecting to move a canvas shape. You must clear and redraw it.\n5. Mixing up the y direction: it grows downward.\n\nPractice idea: draw a simple traffic light in SVG with a rounded rectangle and three circles, then draw the same coloured squares on a canvas with three fillRect calls. Compare how each behaves when you zoom the page.",
                code = """
                <svg width="60" height="140" viewBox="0 0 60 140">
                  <rect width="60" height="140" rx="10" fill="#333"/>
                  <circle cx="30" cy="30" r="18" fill="red"/>
                  <circle cx="30" cy="70" r="18" fill="orange"/>
                  <circle cx="30" cy="110" r="18" fill="green"/>
                </svg>
                """.trimIndent(),
                titleBn = "ভুল ও অনুশীলন",
                textBn = "সাধারণ ভুল:\n\n১. viewBox ভুলে যাওয়া, ফলে SVG স্কেল হয় না।\n২. শুধু CSS দিয়ে canvas-এর আকার দেওয়া। তখন ছবি ঝাপসা হয়ে টানা যায়। width ও height অ্যাট্রিবিউট ব্যবহার করো।\n৩. canvas তৈরির আগেই canvas-এর স্ক্রিপ্ট চালানো।\n৪. canvas-এর আকৃতি সরানো যায় ভাবা। মুছে আবার আঁকতে হয়।\n৫. y-এর দিক গুলিয়ে ফেলা: এটি নিচের দিকে বাড়ে।\n\nঅনুশীলন: গোল কোণের আয়তক্ষেত্র ও তিনটি বৃত্ত দিয়ে SVG-তে একটি ট্রাফিক লাইট আঁকো, তারপর তিনটি fillRect দিয়ে canvas-এ একই রঙের বর্গ আঁকো। পেজ জুম করে দেখো প্রতিটি কেমন আচরণ করে।"
            )
    ),
    "CSS Variables & Transitions" to listOf(
            LessonPage(
                title = "Paint cans: CSS variables",
                text = "Imagine a paint can with a label. You mix the colour once and use it all over the house. If you change your mind, you change it in one place.\n\nA CSS variable (custom property) works the same. Its name starts with two dashes: --main. Define it once, usually on :root, which means the whole page. Read it anywhere with var(--main).\n\nChange the variable and every place that uses it updates. That is how themes like dark mode are built.\n\nThe button below takes its colour and padding from the two variables.",
                code = """
                <style>
                  :root { --main: #3366ff; --gap: 12px; }
                  .btn {
                    background: var(--main);
                    color: white;
                    padding: var(--gap);
                  }
                </style>
                <button class="btn">Buy now</button>
                """.trimIndent(),
                titleBn = "রঙের কৌটা: CSS ভ্যারিয়েবল",
                textBn = "ভাবো একটি লেবেল লাগানো রঙের কৌটা। রংটি একবার মিশিয়ে সারা বাড়িতে ব্যবহার করো। মত বদলালে একটি জায়গায় বদলালেই হয়।\n\nCSS ভ্যারিয়েবল (custom property) একই রকম কাজ করে। এর নাম দুটি ড্যাশ দিয়ে শুরু হয়: --main। একবার সংজ্ঞা দাও, সাধারণত :root-এ, যার মানে পুরো পেজ। যেকোনো জায়গায় var(--main) দিয়ে পড়ো।\n\nভ্যারিয়েবল বদলালে যেখানে যেখানে ব্যবহার হয়েছে সবখানে বদলে যায়। এভাবেই ডার্ক মোডের মতো থিম বানানো হয়।\n\nনিচের বোতাম দুটি ভ্যারিয়েবল থেকে রং ও প্যাডিং নেয়।"
            ),
            LessonPage(
                title = "Smooth changes with transition",
                text = "Normally a style change is instant, like a light switch. A transition makes it smooth, like a dimmer.\n\nWrite transition: transform 0.3s ease on the element itself. It means \"when transform changes, take 0.3 seconds to move, starting and ending gently\". Then something must cause the change, such as :hover.\n\nWhat you see below: move the mouse over the button and it grows smoothly to 110 percent. Move away and it shrinks back just as smoothly.\n\nYou can add several properties separated by commas, for example transition: background 0.3s, transform 0.3s.",
                code = """
                <style>
                  .btn {
                    background: #3366ff;
                    color: white;
                    padding: 12px;
                    transition: transform 0.3s ease;
                  }
                  .btn:hover { transform: scale(1.1); }
                </style>
                <button class="btn">Hover me</button>
                """.trimIndent(),
                titleBn = "transition দিয়ে মসৃণ পরিবর্তন",
                textBn = "সাধারণত স্টাইলের পরিবর্তন তাৎক্ষণিক, বাতির সুইচের মতো। transition একে মসৃণ করে, ডিমারের মতো।\n\nএলিমেন্টের নিজের উপরেই transition: transform 0.3s ease লেখো। এর মানে \"transform বদলালে ০.৩ সেকেন্ড ধরে ধীরে শুরু করে ধীরে শেষ করে সরো\"। তারপর পরিবর্তনের একটি কারণ লাগে, যেমন :hover।\n\nনিচে দেখা যাবে: বোতামের উপর মাউস নিলে সেটি মসৃণভাবে ১১০ শতাংশে বড় হয়। মাউস সরালে ঠিক তেমনি মসৃণভাবে আগের আকারে ফেরে।\n\nকমা দিয়ে একাধিক property দেওয়া যায়, যেমন transition: background 0.3s, transform 0.3s।"
            ),
            LessonPage(
                title = "Animations with @keyframes",
                text = "A transition needs a trigger. An animation can run by itself. First define the steps with @keyframes and a name. Then attach it with the animation property: name, duration, repeat count and direction.\n\nIn the code, pulse fades from fully visible to almost invisible. infinite repeats forever, and alternate plays it forwards then backwards, so it breathes in and out.\n\nFor smooth, fast animations prefer transform and opacity. Animating width or margin makes the browser recalculate the whole layout, which can look jerky.\n\nWhat you see: a small dot that keeps fading in and out.",
                code = """
                <style>
                  @keyframes pulse {
                    from { opacity: 1; }
                    to   { opacity: 0.3; }
                  }
                  .dot {
                    width: 20px; height: 20px;
                    background: tomato; border-radius: 50%;
                    animation: pulse 1s infinite alternate;
                  }
                </style>
                <div class="dot"></div>
                """.trimIndent(),
                titleBn = "@keyframes দিয়ে অ্যানিমেশন",
                textBn = "transition-এর একটি ট্রিগার দরকার। animation নিজে নিজে চলতে পারে। প্রথমে @keyframes ও একটি নাম দিয়ে ধাপগুলো সংজ্ঞায়িত করো। তারপর animation property দিয়ে যুক্ত করো: নাম, সময়কাল, পুনরাবৃত্তির সংখ্যা ও দিক।\n\nকোডে pulse পুরো দৃশ্যমান থেকে প্রায় অদৃশ্য হয়। infinite চিরকাল পুনরাবৃত্তি করে, আর alternate আগে সামনে ও তারপর পেছনে চালায়, ফলে শ্বাস নেওয়ার মতো লাগে।\n\nমসৃণ ও দ্রুত অ্যানিমেশনের জন্য transform ও opacity বেছে নাও। width বা margin অ্যানিমেট করলে ব্রাউজারকে পুরো লেআউট আবার হিসাব করতে হয়, যা ঝাঁকুনি দেখাতে পারে।\n\nদেখা যাবে: একটি ছোট বিন্দু যা বারবার ফিকে হচ্ছে ও উজ্জ্বল হচ্ছে।"
            ),
            LessonPage(
                title = "Mistakes and practice",
                text = "Common mistakes:\n\n1. Writing --main in the variable but var(main) when using it. Keep the dashes.\n2. Putting transition on :hover instead of the base element. Then it animates in but jumps back out.\n3. Forgetting the unit of time: write 0.3s, not 0.3.\n4. Animating many layout properties at once.\n5. Typing a name in animation that does not match the @keyframes name.\n\nPractice idea: make a dark mode. Define --bg and --text on :root, use them on body, then add a [data-theme=\"dark\"] rule that changes the two values. Add a transition on background so the switch fades.",
                code = """
                <style>
                  :root { --bg: white; --text: black; }
                  body {
                    background: var(--bg);
                    color: var(--text);
                    transition: background 0.4s;
                  }
                  body.dark { --bg: #111; --text: #eee; }
                </style>
                """.trimIndent(),
                titleBn = "ভুল ও অনুশীলন",
                textBn = "সাধারণ ভুল:\n\n১. ভ্যারিয়েবল সংজ্ঞায় --main লিখে ব্যবহারে var(main) লেখা। ড্যাশ রাখো।\n২. মূল এলিমেন্টের বদলে :hover-এ transition দেওয়া। তখন ঢোকার সময় অ্যানিমেট হয় কিন্তু ফেরার সময় লাফ দেয়।\n৩. সময়ের ইউনিট ভুলে যাওয়া: 0.3 নয়, 0.3s লেখো।\n৪. একসাথে অনেক লেআউট property অ্যানিমেট করা।\n৫. animation-এ এমন নাম দেওয়া যা @keyframes-এর নামের সাথে মেলে না।\n\nঅনুশীলন: একটি ডার্ক মোড বানাও। :root-এ --bg ও --text সংজ্ঞায়িত করো, body-তে ব্যবহার করো, তারপর একটি রুল যোগ করো যা দুটি মান বদলায়। background-এ transition দাও যাতে বদলটি ধীরে হয়।"
            )
    ),
    "HTML + JavaScript" to listOf(
            LessonPage(
                title = "The remote control for your page",
                text = "HTML is the TV, CSS is its design, and JavaScript is the remote control. It makes the page do things when people click, type or scroll.\n\nYou add JavaScript with a <script> tag, either written inside the tag or loaded from a file with src=\"app.js\".\n\nWhen the browser reads your HTML, it builds a tree of objects in memory called the DOM (Document Object Model). Every tag becomes a node in this tree. JavaScript can find a node, read it and change it, and the screen updates right away.\n\nThe page needs no reload.",
                code = """
                <p id="out">Waiting...</p>
                <script>
                  console.log("Script is running");
                </script>
                """.trimIndent(),
                titleBn = "তোমার পেজের রিমোট কন্ট্রোল",
                textBn = "HTML হলো টিভি, CSS তার ডিজাইন, আর JavaScript হলো রিমোট কন্ট্রোল। মানুষ ক্লিক, টাইপ বা স্ক্রল করলে পেজকে কিছু করাতে এটিই সাহায্য করে।\n\n<script> ট্যাগ দিয়ে JavaScript যোগ করা হয়, হয় ট্যাগের ভেতরে লিখে, নয়তো src=\"app.js\" দিয়ে ফাইল থেকে।\n\nব্রাউজার HTML পড়ে মেমরিতে অবজেক্টের একটি গাছ বানায়, যার নাম DOM (Document Object Model)। প্রতিটি ট্যাগ এই গাছের একটি নোড হয়। JavaScript একটি নোড খুঁজে পড়তে ও বদলাতে পারে, এবং পর্দা সাথে সাথে আপডেট হয়।\n\nপেজ রিলোড করার দরকার হয় না।"
            ),
            LessonPage(
                title = "Finding and changing elements",
                text = "To change something, first find it. document.getElementById(\"out\") finds the element with id=\"out\". document.querySelector(\".note\") finds the first element matching any CSS selector.\n\nStore the result in a variable with const. Then change its text with textContent.\n\nWhat happens below: the paragraph first says Waiting..., and the moment the script runs it changes to Hello!. You never touched the HTML text itself.\n\ninnerHTML also understands tags, but never put text typed by a user into it, because it can run harmful code. textContent is safe.",
                code = """
                <p id="out">Waiting...</p>
                <script>
                  const out = document.getElementById("out");
                  out.textContent = "Hello!";
                </script>
                """.trimIndent(),
                titleBn = "এলিমেন্ট খোঁজা ও বদলানো",
                textBn = "কিছু বদলাতে হলে আগে সেটি খুঁজে নিতে হয়। document.getElementById(\"out\") id=\"out\" থাকা এলিমেন্ট খুঁজে দেয়। document.querySelector(\".note\") যেকোনো CSS সিলেক্টরের সাথে মেলা প্রথম এলিমেন্ট খুঁজে দেয়।\n\nফলাফল const দিয়ে একটি ভ্যারিয়েবলে রাখো। তারপর textContent দিয়ে তার লেখা বদলাও।\n\nনিচে যা ঘটবে: প্যারাগ্রাফে প্রথমে লেখা Waiting..., স্ক্রিপ্ট চলামাত্র সেটি Hello! হয়ে যায়। HTML-এর লেখায় তুমি হাতই দাওনি।\n\ninnerHTML ট্যাগও বোঝে, কিন্তু ব্যবহারকারীর টাইপ করা লেখা কখনো এতে দিয়ো না, কারণ ক্ষতিকর কোড চলতে পারে। textContent নিরাপদ।"
            ),
            LessonPage(
                title = "Reacting to clicks with events",
                text = "An event is something that happens: a click, a key press, a form submit. addEventListener says \"when this event happens on this element, run this function\".\n\nIn the code, nothing happens when the page loads. Only when you click the button does the function run and change the paragraph to Clicked!. Each click runs it again.\n\nOther events are input (typing in a box), submit, keydown and mouseover.\n\nOne rule matters: the script must run after the elements exist. Put the script at the end of <body>, or put defer on a script in the head, which waits until the HTML is read.",
                code = """
                <button id="btn">Click me</button>
                <p id="out">Waiting...</p>
                <script>
                  const btn = document.getElementById("btn");
                  btn.addEventListener("click", function () {
                    document.getElementById("out").textContent = "Clicked!";
                  });
                </script>
                """.trimIndent(),
                titleBn = "ইভেন্ট দিয়ে ক্লিকে সাড়া দেওয়া",
                textBn = "ইভেন্ট (event) হলো কিছু ঘটা: ক্লিক, কী চাপা, ফর্ম সাবমিট। addEventListener বলে \"এই এলিমেন্টে এই ইভেন্ট ঘটলে এই ফাংশন চালাও\"।\n\nকোডে পেজ লোড হলে কিছু ঘটে না। শুধু বোতামে ক্লিক করলে ফাংশন চলে এবং প্যারাগ্রাফ Clicked! হয়ে যায়। প্রতিটি ক্লিকে আবার চলে।\n\nআরও ইভেন্ট: input (বক্সে টাইপ), submit, keydown ও mouseover।\n\nএকটি নিয়ম গুরুত্বপূর্ণ: এলিমেন্ট তৈরি হওয়ার পরে স্ক্রিপ্ট চলতে হবে। স্ক্রিপ্ট <body>-র শেষে রাখো, অথবা head-এর স্ক্রিপ্টে defer দাও, যা HTML পড়া শেষ হওয়া পর্যন্ত অপেক্ষা করে।"
            ),
            LessonPage(
                title = "Mistakes and practice",
                text = "Common mistakes:\n\n1. Running the script before the element exists, so getElementById gives null and you see an error in the console.\n2. A typo in the id, such as \"Out\" instead of \"out\". Case matters.\n3. Writing onclick=\"fn()\" everywhere instead of addEventListener.\n4. Using innerHTML with user text.\n5. Forgetting that quotes must match.\n\nTip: press F12 and open the Console to read error messages.\n\nPractice idea: build a counter. Show 0 in a paragraph, add a button, and each click adds 1 to a number variable and writes it into the paragraph.",
                code = """
                <button id="add">+1</button>
                <p id="n">0</p>
                <script>
                  let count = 0;
                  document.getElementById("add").addEventListener("click", function () {
                    count = count + 1;
                    document.getElementById("n").textContent = count;
                  });
                </script>
                """.trimIndent(),
                titleBn = "ভুল ও অনুশীলন",
                textBn = "সাধারণ ভুল:\n\n১. এলিমেন্ট তৈরির আগে স্ক্রিপ্ট চালানো, ফলে getElementById null দেয় এবং কনসোলে ত্রুটি দেখা যায়।\n২. id-তে বানান ভুল, যেমন \"out\"-এর বদলে \"Out\"। বড় হাতের ও ছোট হাতের অক্ষরে পার্থক্য আছে।\n৩. addEventListener-এর বদলে সব জায়গায় onclick=\"fn()\" লেখা।\n৪. ব্যবহারকারীর লেখাসহ innerHTML ব্যবহার।\n৫. উদ্ধৃতিচিহ্ন না মেলা।\n\nটিপস: F12 চেপে Console খুলে ত্রুটির বার্তা পড়ো।\n\nঅনুশীলন: একটি কাউন্টার বানাও। প্যারাগ্রাফে ০ দেখাও, একটি বোতাম দাও, আর প্রতিটি ক্লিকে একটি সংখ্যার ভ্যারিয়েবলে ১ যোগ করে সেটি প্যারাগ্রাফে লেখো।"
            )
    ),
    "Meta Tags & Open Graph" to listOf(
            LessonPage(
                title = "The label on the cover",
                text = "A book is judged by its cover and label before anyone opens it. Meta tags are that cover for your web page. They live in <head>, so visitors do not see them on the page, but browsers, search engines and chat apps read them.\n\nThe first one to learn is <meta charset=\"utf-8\">. It sets the text encoding, so accented letters, Bangla and emoji show correctly instead of strange symbols. Put it first in the head.\n\nThe second is the viewport tag you met earlier, which makes pages fit phone screens.",
                code = """
                <head>
                  <meta charset="utf-8">
                  <meta name="viewport"
                        content="width=device-width, initial-scale=1">
                  <title>My Shop</title>
                </head>
                """.trimIndent(),
                titleBn = "মলাটের লেবেল",
                textBn = "বই খোলার আগেই মানুষ তার মলাট ও লেবেল দেখে বিচার করে। মেটা ট্যাগ (meta tag) তোমার ওয়েব পেজের সেই মলাট। এগুলো <head>-এ থাকে, তাই দর্শক পেজে দেখে না, কিন্তু ব্রাউজার, সার্চ ইঞ্জিন ও চ্যাট অ্যাপ এগুলো পড়ে।\n\nপ্রথম শেখার ট্যাগ <meta charset=\"utf-8\">। এটি টেক্সট এনকোডিং ঠিক করে, ফলে অ্যাকসেন্টযুক্ত অক্ষর, বাংলা ও ইমোজি অদ্ভুত চিহ্নের বদলে ঠিকভাবে দেখা যায়। head-এর একদম প্রথমে এটি রাখো।\n\nদ্বিতীয়টি আগে দেখা viewport ট্যাগ, যা পেজকে ফোনের পর্দায় মানায়।"
            ),
            LessonPage(
                title = "Title and description for search",
                text = "In search results, the <title> is the big blue link. Keep it short and clear, for example \"My Shop - Handmade Bags\".\n\nThe small text under the link often comes from <meta name=\"description\" content=\"...\">. Write one or two helpful sentences that make people want to click.\n\nEvery page of your site should have its own title and description. If many pages share the same ones, search engines and visitors cannot tell them apart.\n\nThe browser tab shows the title, too, which is why a good title also helps people who have many tabs open.",
                code = """
                <head>
                  <meta charset="utf-8">
                  <title>My Shop - Handmade Bags</title>
                  <meta name="description"
                        content="Handmade bags and wallets from Dhaka.">
                </head>
                """.trimIndent(),
                titleBn = "সার্চের জন্য title ও description",
                textBn = "সার্চ ফলাফলে <title> হলো বড় নীল লিংক। এটি ছোট ও স্পষ্ট রাখো, যেমন \"My Shop - Handmade Bags\"।\n\nলিংকের নিচের ছোট লেখা প্রায়ই <meta name=\"description\" content=\"...\"> থেকে আসে। এক-দুটি সহায়ক বাক্য লেখো যা মানুষকে ক্লিক করতে উৎসাহ দেয়।\n\nতোমার সাইটের প্রতিটি পেজের নিজস্ব title ও description থাকা উচিত। অনেক পেজে একই থাকলে সার্চ ইঞ্জিন ও দর্শক তাদের আলাদা করতে পারে না।\n\nব্রাউজার ট্যাবেও title দেখা যায়, তাই ভালো title অনেক ট্যাব খোলা থাকা মানুষেরও সাহায্য করে।"
            ),
            LessonPage(
                title = "Open Graph, favicon and canonical",
                text = "When someone shares your link in a chat or on social media, the app shows a preview card with a title, a short text and a picture. Open Graph tags control that card. They use property instead of name: og:title, og:description and og:image.\n\n<link rel=\"icon\" href=\"favicon.ico\"> sets the tiny icon on the browser tab.\n\n<link rel=\"canonical\" href=\"...\"> tells search engines which address is the main one when the same page can be reached through several addresses.\n\nThe og:image should be a full web address, not just a file name.",
                code = """
                <meta property="og:title" content="My Shop">
                <meta property="og:description"
                      content="Handmade bags and wallets.">
                <meta property="og:image"
                      content="https://example.com/cover.png">
                <link rel="icon" href="favicon.ico">
                <link rel="canonical" href="https://example.com/">
                """.trimIndent(),
                titleBn = "Open Graph, favicon ও canonical",
                textBn = "কেউ তোমার লিংক চ্যাটে বা সোশ্যাল মিডিয়ায় শেয়ার করলে অ্যাপ একটি প্রিভিউ কার্ড দেখায়, যাতে শিরোনাম, ছোট লেখা ও ছবি থাকে। Open Graph ট্যাগ সেই কার্ড নিয়ন্ত্রণ করে। এগুলো name-এর বদলে property ব্যবহার করে: og:title, og:description ও og:image।\n\n<link rel=\"icon\" href=\"favicon.ico\"> ব্রাউজার ট্যাবের ছোট আইকন ঠিক করে।\n\n<link rel=\"canonical\" href=\"...\"> সার্চ ইঞ্জিনকে বলে একই পেজ একাধিক ঠিকানায় পাওয়া গেলে কোনটি মূল ঠিকানা।\n\nog:image শুধু ফাইলের নাম নয়, পূর্ণ ওয়েব ঠিকানা হওয়া উচিত।"
            ),
            LessonPage(
                title = "Mistakes and practice",
                text = "Common mistakes:\n\n1. Putting <meta charset> late, after text that already needs it.\n2. Using the same title on every page.\n3. A very long description, which gets cut off in search results.\n4. Writing name=\"og:title\" instead of property=\"og:title\".\n5. A relative image address in og:image.\n6. Putting meta tags in <body>. They belong in <head>.\n\nPractice idea: write the full <head> for a page about your favourite hobby: charset, viewport, a title under about 60 characters, a one-sentence description, three Open Graph tags and an icon. Then check each tag is inside <head>.",
                code = """
                <head>
                  <meta charset="utf-8">
                  <title>Football Fans BD</title>
                  <meta name="description"
                        content="News and scores for football fans.">
                  <meta property="og:title" content="Football Fans BD">
                  <link rel="icon" href="favicon.ico">
                </head>
                """.trimIndent(),
                titleBn = "ভুল ও অনুশীলন",
                textBn = "সাধারণ ভুল:\n\n১. <meta charset> দেরিতে দেওয়া, এমন লেখার পরে যার এনকোডিং আগেই দরকার।\n২. প্রতিটি পেজে একই title ব্যবহার।\n৩. খুব লম্বা description, যা সার্চ ফলাফলে কেটে যায়।\n৪. property=\"og:title\"-এর বদলে name=\"og:title\" লেখা।\n৫. og:image-এ আপেক্ষিক ঠিকানা দেওয়া।\n৬. মেটা ট্যাগ <body>-তে রাখা। এগুলো <head>-এর জিনিস।\n\nঅনুশীলন: তোমার প্রিয় শখ নিয়ে একটি পেজের পুরো <head> লেখো: charset, viewport, প্রায় ৬০ অক্ষরের কম title, এক বাক্যের description, তিনটি Open Graph ট্যাগ ও একটি আইকন। তারপর দেখো প্রতিটি ট্যাগ <head>-এর ভেতরে আছে কি না।"
            )
    ),
    "Storage, Data & Performance" to listOf(
            LessonPage(
                title = "Sticky notes: data attributes",
                text = "Sometimes you want to attach extra information to an element without showing it. Custom data attributes are like sticky notes on an object that only you can read.\n\nThey always start with data-, for example data-user=\"42\". They do not change how the element looks.\n\nJavaScript reads them with element.dataset. Notice that data-user becomes dataset.user. CSS can also select them: [data-user] matches every element that has the attribute.\n\nWhat the code below does: it finds the button, reads the hidden number 42 from its sticky note and prints it in the console.",
                code = """
                <button id="b" data-user="42">Save</button>
                <script>
                  const b = document.getElementById("b");
                  console.log(b.dataset.user);
                </script>
                """.trimIndent(),
                titleBn = "স্টিকি নোট: data অ্যাট্রিবিউট",
                textBn = "কখনো কখনো কোনো এলিমেন্টে বাড়তি তথ্য জুড়ে দিতে হয় অথচ তা দেখাতে হয় না। কাস্টম data অ্যাট্রিবিউট হলো কোনো জিনিসের গায়ে লাগানো স্টিকি নোটের মতো, যা শুধু তুমি পড়তে পারো।\n\nএগুলো সবসময় data- দিয়ে শুরু হয়, যেমন data-user=\"42\"। এগুলো এলিমেন্ট দেখতে কেমন তা বদলায় না।\n\nJavaScript এগুলো element.dataset দিয়ে পড়ে। লক্ষ করো, data-user হয়ে যায় dataset.user। CSS-ও এগুলো বাছতে পারে: [data-user] এই অ্যাট্রিবিউটসহ প্রতিটি এলিমেন্টের সাথে মেলে।\n\nনিচের কোড যা করে: বোতামটি খুঁজে, তার স্টিকি নোট থেকে লুকানো সংখ্যা 42 পড়ে কনসোলে ছাপে।"
            ),
            LessonPage(
                title = "localStorage: the browser's drawer",
                text = "localStorage is a small drawer the browser keeps for your site. You put a value in with a name, and it is still there after the page is reloaded or the browser is closed.\n\nUse setItem(name, value) to save, getItem(name) to read and removeItem(name) to delete. Values are always strings.\n\nsessionStorage works the same way but empties when the tab closes.\n\nWhat the code does: it saves \"dark\" under the name theme, then reads it back and prints dark. After a reload, getItem still returns dark. Never store passwords or secrets here, because anyone using the computer can see them.",
                code = """
                <script>
                  localStorage.setItem("theme", "dark");
                  const saved = localStorage.getItem("theme");
                  console.log(saved);
                  localStorage.removeItem("theme");
                </script>
                """.trimIndent(),
                titleBn = "localStorage: ব্রাউজারের ড্রয়ার",
                textBn = "localStorage হলো তোমার সাইটের জন্য ব্রাউজারের রাখা ছোট ড্রয়ার। একটি নামসহ মান রাখলে পেজ রিলোড বা ব্রাউজার বন্ধ করার পরেও সেটি থাকে।\n\nসেভ করতে setItem(name, value), পড়তে getItem(name), মুছতে removeItem(name) ব্যবহার করো। মান সবসময় স্ট্রিং।\n\nsessionStorage একইভাবে কাজ করে কিন্তু ট্যাব বন্ধ করলে খালি হয়ে যায়।\n\nকোড যা করে: theme নামে \"dark\" সেভ করে, তারপর পড়ে dark ছাপে। রিলোডের পরেও getItem dark ফেরত দেয়। এখানে কখনো পাসওয়ার্ড বা গোপন তথ্য রেখো না, কারণ কম্পিউটার ব্যবহারকারী যে কেউ তা দেখতে পারে।"
            ),
            LessonPage(
                title = "Making pages fast",
                text = "A fast page keeps visitors happy, especially on slow mobile data.\n\nAdd loading=\"lazy\" to images far down the page, so they load only when the visitor scrolls near them. Always set width and height on images, so the browser reserves space and the text does not jump around when the picture arrives. That jump is called layout shift.\n\nAdd defer to scripts in the head so they do not block the page from showing. Compress images, and avoid loading things you do not use.\n\nBelow, the photo loads late, and its space is saved in advance.",
                code = """
                <img src="big.jpg" alt="Photo" loading="lazy"
                     width="400" height="300">
                <script src="app.js" defer></script>
                """.trimIndent(),
                titleBn = "পেজ দ্রুত করা",
                textBn = "দ্রুত পেজ দর্শককে খুশি রাখে, বিশেষ করে ধীর মোবাইল ডেটায়।\n\nপেজের অনেক নিচের ছবিতে loading=\"lazy\" দাও, ফলে দর্শক স্ক্রল করে কাছে এলে তবেই ছবি লোড হয়। ছবিতে সবসময় width ও height দাও, যাতে ব্রাউজার জায়গা আগে থেকে রাখে এবং ছবি আসার সময় লেখা লাফিয়ে না যায়। এই লাফকে layout shift বলে।\n\nhead-এর স্ক্রিপ্টে defer দাও যাতে পেজ দেখানো আটকে না থাকে। ছবি কমপ্রেস করো, আর যা ব্যবহার করো না তা লোড করা এড়াও।\n\nনিচের কোডে ছবিটি দেরিতে লোড হবে, কিন্তু তার জায়গা আগেই রাখা থাকবে।"
            ),
            LessonPage(
                title = "Checking your work and common mistakes",
                text = "Two free tools help you improve your page. The W3C validator finds broken or mistyped HTML. Lighthouse, inside the browser developer tools (F12), scores your page for performance, accessibility and SEO and tells you what to fix.\n\nCommon mistakes:\n\n1. Storing passwords or private data in localStorage.\n2. Forgetting that localStorage gives back strings, so \"5\" is not the number 5.\n3. Lazy loading the image at the very top of the page.\n4. Missing width and height on images.\n5. Huge uncompressed pictures.\n\nPractice idea: save a visitor's name with setItem and greet them on the next visit using getItem.",
                code = """
                <p id="hi"></p>
                <script>
                  let name = localStorage.getItem("name");
                  if (name === null) {
                    name = "Araf";
                    localStorage.setItem("name", name);
                  }
                  document.getElementById("hi").textContent = "Hi " + name;
                </script>
                """.trimIndent(),
                titleBn = "কাজ যাচাই ও সাধারণ ভুল",
                textBn = "দুটি বিনামূল্যের টুল পেজ উন্নত করতে সাহায্য করে। W3C validator ভাঙা বা বানান ভুল HTML খুঁজে দেয়। ব্রাউজার ডেভেলপার টুলের (F12) ভেতরের Lighthouse পেজকে পারফরম্যান্স, অ্যাক্সেসিবিলিটি ও SEO-র জন্য নম্বর দেয় এবং কী ঠিক করতে হবে বলে দেয়।\n\nসাধারণ ভুল:\n\n১. localStorage-এ পাসওয়ার্ড বা ব্যক্তিগত তথ্য রাখা।\n২. localStorage স্ট্রিং ফেরত দেয় তা ভুলে যাওয়া, তাই \"5\" সংখ্যা 5 নয়।\n৩. পেজের একদম উপরের ছবিতে lazy loading দেওয়া।\n৪. ছবিতে width ও height না দেওয়া।\n৫. বিশাল কমপ্রেস না করা ছবি।\n\nঅনুশীলন: setItem দিয়ে দর্শকের নাম সেভ করো এবং পরের বার এলে getItem দিয়ে তাকে স্বাগত জানাও।"
            )
    )
)
