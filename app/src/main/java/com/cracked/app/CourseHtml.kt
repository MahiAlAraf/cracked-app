package com.cracked.app

internal fun htmlCourse() = Course(
    id = "html",
    name = "HTML",
    tagline = "The skeleton of every web page",
    lessons = listOf(
        Lesson(
            "Page Structure", 5,
            "Every page starts with <!DOCTYPE html>. The <head> holds information about the page (title, meta tags); the <body> holds everything visible.\n\nTags usually come in pairs: <p> opens a paragraph and </p> closes it.",
            """
            <!DOCTYPE html>
            <html>
              <head><title>My page</title></head>
              <body>
                <h1>Hello</h1>
                <p>First paragraph.</p>
              </body>
            </html>
            """.trimIndent(),
            listOf(
                mc("Which tag holds the visible page content?", "<body>", "<head>", "<title>", "<meta>", why = "The body is what appears in the browser window."),
                mc("Which declaration starts an HTML5 document?", "<!DOCTYPE html>", "<html5>", "<?html?>", "<!HTML>", why = "It tells the browser to use standards mode.")
            ),
            simple = "Think of a web page like a house: the head is the paperwork in the filing cabinet and the body is the rooms people walk into. In code, <head> holds information about the page and <body> holds everything you can see.",
            quiz = listOf(
                mc("Where does the <title> tag belong?", "Inside <head>", "Inside <body>", "Before <!DOCTYPE html>", "Inside <footer>", why = "The title lives in the head and shows on the browser tab."),
                ty("Type the tag name (no brackets) that wraps the whole document after the doctype.", "html", "<html> is the root element of the page."),
                mc("Which statement about <head> content is true?", "Most of it is not displayed in the page area", "It is the only part users see", "It must come after <body>", "It holds paragraphs and images", why = "The head holds metadata like the title and character set."),
                mc("How does a closing tag differ from an opening tag?", "It has a slash before the name", "It has an exclamation mark", "It has no angle brackets", "It is identical", why = "</p> closes what <p> opened.")
            )
        ),
        Lesson(
            "Links, Images & Lists", 5,
            "<a href=\"...\"> makes a link. <img src=\"...\" alt=\"...\"> shows an image and has no closing tag. <ul> makes a bulleted list, <ol> a numbered one, and each item is an <li>.",
            """
            <a href="https://example.com">Visit</a>
            <img src="cat.png" alt="A cat">
            <ul>
              <li>One</li>
              <li>Two</li>
            </ul>
            """.trimIndent(),
            listOf(
                mc("Which attribute gives a link its destination?", "href", "src", "link", "url", why = "href means hypertext reference."),
                ty("Type the tag name (no brackets) that inserts an image.", "img", "<img> is a void tag with a src attribute.")
            ),
            simple = "A link is like a door sign that says where the door leads, and a list is like a shopping list on the fridge. In code, <a href> is the door, <img> is a picture frame, and <ul> or <ol> with <li> items make the list.",
            quiz = listOf(
                ty("Which attribute of <img> sets the file location of the picture?", "src", "src is the source of the image file."),
                mc("Which list type numbers its items automatically?", "<ol>", "<ul>", "<dl>", "<li>", why = "ol is an ordered list."),
                mc("What does target=_blank do on an <a> link?", "Opens the link in a new tab", "Blocks the link", "Makes the text blank", "Downloads the page", why = "_blank means a new browsing context."),
                ty("Which attribute on <a> suggests the browser should download the file instead of opening it?", "download", "<a href=\"file.pdf\" download> offers the file as a download.")
            )
        ),
        Lesson(
            "Tables & Forms", 10,
            "Tables use <table>, rows <tr>, header cells <th> and data cells <td>. Forms collect input: <input type=\"text\">, <input type=\"password\">, and a <button> to submit.",
            """
            <table>
              <tr><th>Name</th><th>Age</th></tr>
              <tr><td>Sam</td><td>20</td></tr>
            </table>
            <form>
              <input type="text" name="user">
              <input type="password" name="pw">
              <button type="submit">Go</button>
            </form>
            """.trimIndent(),
            listOf(
                mc("Which tag defines a table row?", "<tr>", "<td>", "<th>", "<row>", why = "tr = table row."),
                mc("Which input type hides the characters being typed?", "password", "hidden", "secret", "text", why = "type=\"password\" shows dots instead of letters.")
            ),
            simple = "A table is like a spreadsheet drawn on paper, and a form is like a paper form at the doctor's office with blanks to fill in. In code, <tr> makes a row, <td> a cell, and <input> inside <form> makes the blanks.",
            quiz = listOf(
                ty("Which tag groups the header rows of a table?", "thead", "<thead> wraps header rows, <tbody> the body rows."),
                mc("Which attribute makes a table cell stretch across two columns?", "colspan", "rowspan", "span", "cols", why = "colspan merges cells horizontally."),
                mc("Which attribute names an input so its value is sent with the form?", "name", "id", "class", "type", why = "The name becomes the key of the submitted data."),
                mc("Which attribute of <form> says where the data is sent?", "action", "href", "src", "target", why = "action holds the URL that receives the data.")
            )
        ),
        Lesson(
            "Semantic HTML", 10,
            "Semantic tags describe meaning: <header>, <nav>, <main>, <article>, <aside>, <footer>. Browsers, search engines and screen readers use them to understand the page.",
            """
            <header><h1>Blog</h1></header>
            <nav><a href="/">Home</a></nav>
            <main>
              <article>Post text</article>
              <aside>Related links</aside>
            </main>
            <footer>Made by Sam</footer>
            """.trimIndent(),
            listOf(
                mc("Which tag is best for the main navigation links?", "<nav>", "<div>", "<section>", "<aside>", why = "nav marks a block of navigation links."),
                mc("Why prefer <header> and <article> over plain <div>?", "They describe meaning to browsers and screen readers", "They load faster", "They are required by CSS", "They add colours",
                    why = "Semantic tags carry meaning, divs carry none.")
            ),
            simple = "Imagine labelling moving boxes: 'kitchen', 'books', 'fragile' is far more helpful than writing 'box' on all of them. Semantic tags like <header>, <nav> and <footer> are those labels, so browsers and screen readers know what each part is.",
            quiz = listOf(
                ty("Type the tag name (no brackets) for a self-contained piece of content such as a blog post.", "article", "<article> can stand alone and still make sense."),
                mc("Which tag groups a themed part of a page, usually with its own heading?", "<section>", "<aside>", "<span>", "<br>", why = "section groups related content."),
                mc("How many visible <main> elements should a page have?", "One", "Two", "One per paragraph", "None", why = "main holds the unique central content, only once."),
                ty("Type the tag name (no brackets) that holds the caption of a <figure>.", "figcaption", "<figcaption> describes the image or code inside <figure>.")
            )
        ),
        Lesson(
            "Inputs & Validation", 15,
            "The browser can validate forms for you: required makes a field mandatory, type=\"email\" checks the format, min and max limit numbers, pattern takes a regular expression, placeholder shows a hint.",
            """
            <form>
              <input type="email" required>
              <input type="number" min="1" max="10">
              <input type="text" pattern="[A-Z]{3}" placeholder="ABC">
              <button>Send</button>
            </form>
            """.trimIndent(),
            listOf(
                mc("Which attribute makes an input mandatory?", "required", "mandatory", "needed", "validate", why = "required blocks submit until the field is filled."),
                mc("Which attribute shows grey hint text inside an empty input?", "placeholder", "hint", "title", "value", why = "placeholder disappears when you type.")
            ),
            simple = "Validation is like a bouncer at the door who checks your ticket before you enter. In code, attributes such as required, min, max and pattern tell the browser what a field must look like before the form can be sent.",
            quiz = listOf(
                ty("Which input type shows a date picker?", "date", "type=\"date\" gives a calendar control."),
                mc("What does maxlength limit?", "The number of characters that can be typed", "The largest number allowed", "The width of the box", "The size of an uploaded file", why = "maxlength caps the text length."),
                ty("Which attribute stops an input from being edited and from being sent with the form?", "disabled", "A disabled field is greyed out and not submitted."),
                mc("What does pattern=\"[0-9]{4}\" require?", "Exactly four digits", "At least four letters", "A number up to 4", "Four words", why = "[0-9] is one digit and {4} repeats it four times.")
            )
        ),
        Lesson(
            "Accessibility & SEO", 15,
            "Always give images an alt text, connect labels to inputs with for/id, use one <h1> per page, set lang on <html> and add a viewport meta tag so the page scales on phones.",
            """
            <html lang="en">
            <head>
              <meta charset="utf-8">
              <meta name="viewport" content="width=device-width, initial-scale=1">
              <title>Accessible page</title>
            </head>
            <body>
              <img src="logo.png" alt="Company logo">
              <label for="q">Search</label>
              <input id="q" type="search">
            </body>
            </html>
            """.trimIndent(),
            listOf(
                mc("What is the alt attribute for?", "A text alternative for an image", "An alternate link", "The image size", "An animation", why = "Screen readers read it out, and it shows if the image fails."),
                mc("Which heading should appear once per page as the main title?", "<h1>", "<h6>", "<title>", "<header>", why = "One h1 gives the page a clear main topic.")
            ),
            simple = "Building an accessible page is like adding ramps and signs to a building so everyone can get in. In code, alt text describes pictures, labels name the inputs, and lang tells screen readers which language to speak.",
            quiz = listOf(
                ty("Which attribute on <html> declares the language of the page?", "lang", "lang=\"en\" helps screen readers and search engines."),
                mc("What does the for attribute of a <label> match?", "The id of an input", "The name of the form", "The class of the page", "The alt of an image", why = "for=\"q\" connects the label to the input with id=\"q\"."),
                mc("Which element is best for something users click to run an action?", "<button>", "<div>", "<span>", "<b>", why = "A real button works with the keyboard and is announced by screen readers."),
                mc("What is the right alt text for a purely decorative image?", "An empty alt value", "The word image", "The file name", "Decoration.png", why = "Empty alt tells screen readers to skip it.")
            )
        ),
        Lesson(
            "CSS Selectors & Colours", 15,
            "HTML is the structure, CSS is the style. A CSS rule has a selector and declarations in braces, for example p { color: red; }.\n\nSelectors choose elements: p selects every paragraph, .note selects elements with class=\"note\", #intro selects the element with id=\"intro\". A space selects descendants, a comma groups selectors, and :hover styles an element under the mouse.\n\nYou can add CSS in a <style> tag in the head, in a separate file linked with <link rel=\"stylesheet\">, or inline with the style attribute. A separate file is best for real projects.\n\nColours can be names (tomato), hex codes (#ff8800), rgb(255, 136, 0) or hsl(30, 100%, 50%). When two rules clash, the more specific selector wins: id beats class, class beats tag. If they are equal, the later rule wins.",
            """
            <style>
              body { background: #f4f4f4; }
              h1 { color: rgb(30, 60, 120); }
              .note { color: darkgreen; font-weight: bold; }
              #intro { background-color: hsl(50, 100%, 85%); }
              a:hover { color: tomato; }
            </style>
            <h1>Title</h1>
            <p id="intro" class="note">Hello CSS</p>
            <a href="#">Hover me</a>
            """.trimIndent(),
            listOf(
                ty("Type the CSS property name that sets the colour of text.", "color", "color sets text colour; background-color sets the background."),
                mc("Which selector targets every element with the class card?", ".card", "#card", "card", "*card", why = "A dot means class, a hash means id.")
            ),
            simple = "If HTML is the skeleton of a page, CSS is the clothes and make-up you put on it. A CSS rule points at a part of the page with a selector, like .note, and lists style choices such as colour or bold text.",
            quiz = listOf(
                mc("Which selector has the highest specificity?", "An id selector", "A class selector", "A tag selector", "They are all equal", why = "id beats class, class beats tag."),
                ty("Type the word after the colon of the pseudo-class that styles an element while the mouse is over it.", "hover", "a:hover applies while the pointer is over the link."),
                mc("Which is a valid hex code for white?", "#ffffff", "#ff", "#fffff", "ffffff#", why = "A hex colour is a hash plus six hex digits (or three)."),
                ty("Type the longhand property that sets only the background colour.", "background-color", "background-color: tomato; fills the element's background.")
            )
        ),
        Lesson(
            "Box Model & Fonts", 15,
            "Every HTML element is a rectangular box made of four layers, from inside to outside: content, padding, border and margin. Padding is space inside the border, margin is space outside it.\n\nBy default width only sets the content size, so padding and border make the box bigger. Adding box-sizing: border-box makes width include padding and border, which is much easier to plan.\n\nmargin: 0 auto centres a block that has a width. Shorthand like padding: 10px 20px means 10px top and bottom, 20px left and right.\n\nFor text use font-family (with fallbacks such as Georgia, serif), font-size, line-height and text-align. Units: px is fixed, em is relative to the parent, rem is relative to the root font size.",
            """
            <style>
              .card {
                width: 200px;
                padding: 16px;
                border: 2px solid navy;
                margin: 20px auto;
                box-sizing: border-box;
                font-family: Georgia, serif;
                font-size: 1.1rem;
                line-height: 1.5;
                text-align: center;
              }
            </style>
            <div class="card">A box with padding, border and margin.</div>
            """.trimIndent(),
            listOf(
                mc("Which layer of the box model is the outermost?", "margin", "padding", "border", "content", why = "From inside out: content, padding, border, margin."),
                ty("Type the CSS property that adds space between the content and the border.", "padding", "padding is inside the border; margin is outside.")
            ),
            simple = "Picture a gift in a box on a shelf: the gift is the content, the bubble wrap is the padding, the cardboard wall is the border, and the gap to the next box is the margin. In CSS every element is such a box and you set each layer with padding, border and margin.",
            quiz = listOf(
                mc("With the default box-sizing, width 200px plus padding 20px on each side and no border gives a total box width of?", "240px", "200px", "220px", "260px", why = "200 + 20 + 20 = 240px."),
                ty("Which property switches how width is calculated so it includes padding and border?", "box-sizing", "box-sizing: border-box; includes padding and border in the width."),
                mc("What does margin: 0 auto do to a block with a set width?", "Centres it horizontally", "Removes its border", "Centres its text vertically", "Hides it", why = "Automatic left and right margins share the free space equally."),
                mc("Which unit is relative to the font size of the root element?", "rem", "px", "pt", "cm", why = "1rem equals the root font size, usually 16px.")
            )
        ),
        Lesson(
            "CSS Flexbox", 20,
            "Flexbox arranges items in one direction, either a row or a column. Make a container flexible with display: flex; its direct children become flex items.\n\nThe main axis is the direction of the items (a row by default, change it with flex-direction: column). justify-content spreads items along the main axis, for example center, space-between or space-around. align-items positions them on the cross axis.\n\ngap adds space between items. flex-wrap: wrap lets items move to a new line when there is not enough room. On an item, flex: 1 lets it grow and share the free space equally with its siblings.\n\nFlexbox is perfect for navigation bars, button rows and centring things.",
            """
            <style>
              .row {
                display: flex;
                justify-content: space-between;
                align-items: center;
                gap: 12px;
              }
              .row div { flex: 1; background: #cde; padding: 10px; }
            </style>
            <div class="row">
              <div>One</div>
              <div>Two</div>
              <div>Three</div>
            </div>
            """.trimIndent(),
            listOf(
                ty("Type the display value that turns a container into a flex container.", "flex", "display: flex; makes children flex items."),
                mc("Which property aligns flex items along the main axis?", "justify-content", "align-items", "flex-wrap", "gap", why = "justify-content works on the main axis, align-items on the cross axis.")
            ),
            simple = "Flexbox is like arranging books on a shelf: you can push them left, centre them, or spread them out evenly. In code you put display: flex on the shelf (the container) and the items inside line up in a row or column.",
            quiz = listOf(
                mc("Which property changes the main axis from horizontal to vertical?", "flex-direction", "flex-axis", "align-direction", "display-direction", why = "flex-direction: column stacks the items."),
                ty("Type the value of flex-wrap that lets items move to a new line.", "wrap", "flex-wrap: wrap; allows multiple lines."),
                mc("In a default row flex container, align-items controls which axis?", "The cross axis (vertical)", "The main axis (horizontal)", "Depth (z-axis)", "Both axes", why = "The cross axis is perpendicular to the main axis."),
                mc("What does flex: 1 on all items do?", "Shares the free space equally", "Hides them", "Sets their width to 1px", "Reverses their order", why = "Each item grows equally to fill the container.")
            )
        ),
        Lesson(
            "CSS Grid", 20,
            "CSS Grid lays out items in rows and columns at the same time, so it is two-dimensional. Use display: grid on the container.\n\ngrid-template-columns defines the columns. repeat(3, 1fr) makes three equal columns, where fr means one share of the free space. You can mix units, such as 200px 1fr.\n\ngap sets the space between rows and columns. An item can stretch over several cells with grid-column: span 2 or grid-row: span 2.\n\ngrid-template-areas lets you name regions such as header, sidebar and main and draw the layout like a map.\n\nRule of thumb: use Flexbox for a single row or column, Grid for a whole page or card layout.",
            """
            <style>
              .grid {
                display: grid;
                grid-template-columns: repeat(3, 1fr);
                gap: 10px;
              }
              .grid div { background: #dec; padding: 20px; }
              .wide { grid-column: span 2; }
            </style>
            <div class="grid">
              <div class="wide">Wide</div>
              <div>B</div>
              <div>C</div>
              <div>D</div>
            </div>
            """.trimIndent(),
            listOf(
                ty("Type the display value that creates a grid container.", "grid", "display: grid; starts a grid layout."),
                mc("What does 1fr mean in a grid?", "One share of the free space", "One pixel", "One frame per second", "One font row", why = "fr is a fraction of the available space.")
            ),
            simple = "A grid is like a chocolate bar or a chessboard: rows and columns that make neat squares. In code, display: grid with grid-template-columns draws the lines, and each child drops into its own cell.",
            quiz = listOf(
                mc("What is the main difference between Flexbox and Grid?", "Flexbox is one-dimensional, Grid is two-dimensional", "Grid only works on phones", "Flexbox cannot align items", "There is no difference", why = "Grid controls rows and columns together."),
                ty("Which property defines the column tracks of a grid?", "grid-template-columns", "grid-template-columns: repeat(3, 1fr); makes three columns."),
                mc("What does repeat(3, 1fr) create?", "Three equal columns", "Three rows of 1px", "One column repeated 3 times in height", "Three overlapping items", why = "repeat(3, 1fr) is short for 1fr 1fr 1fr."),
                ty("Which property sets the space between grid rows and columns?", "gap", "gap replaced the older grid-gap name.")
            )
        ),
        Lesson(
            "Responsive Design", 15,
            "Responsive design means a page looks good on phones, tablets and desktops. It starts with the viewport meta tag in the head: without it, phones pretend to be a wide desktop screen and shrink everything.\n\nMedia queries apply CSS only when a condition is true, for example @media (min-width: 600px) { ... } applies when the screen is at least 600px wide.\n\nMobile-first design writes the small-screen styles first and uses min-width queries to add improvements for bigger screens.\n\nMake media flexible with img { max-width: 100%; height: auto; } so pictures never overflow. Relative units such as %, rem and vw (1% of the viewport width) help layouts adapt, and Flexbox with flex-wrap or Grid make columns stack naturally.",
            """
            <meta name="viewport" content="width=device-width, initial-scale=1">
            <style>
              .box { background: lightblue; padding: 20px; }
              img { max-width: 100%; height: auto; }
              @media (min-width: 600px) {
                .box { background: lightgreen; font-size: 1.4rem; }
              }
            </style>
            <div class="box">I change on wide screens.</div>
            """.trimIndent(),
            listOf(
                ty("Type the word after the @ that starts a media query.", "media", "@media applies rules only when the condition matches."),
                mc("What does the viewport meta tag do?", "Makes the page width match the device screen width", "Adds a scrollbar", "Zooms every image", "Blocks desktop browsers", why = "width=device-width stops phones from faking a wide screen.")
            ),
            simple = "Responsive design is like clothes that stretch: the same T-shirt fits a child and an adult. In code, the viewport tag and media queries tell the page to rearrange itself depending on how wide the screen is.",
            quiz = listOf(
                mc("What does mobile-first mean?", "Write small-screen CSS first, then add min-width media queries", "Only build for phones", "Hide the page on desktops", "Use only pixels", why = "Start simple and enhance for larger screens."),
                ty("Which property set to 100% stops an image from growing wider than its container?", "max-width", "img { max-width: 100%; } keeps images inside their box."),
                mc("When does @media (max-width: 600px) apply?", "On screens 600px wide or narrower", "On screens 600px wide or wider", "Only at exactly 600px", "Only when printing", why = "max-width is an upper limit."),
                ty("Which unit equals 1% of the viewport width?", "vw", "vw = viewport width, vh = viewport height.")
            )
        ),
        Lesson(
            "Forms Deep-Dive", 20,
            "A good form is grouped, labelled and easy to use. Wrap related controls in <fieldset> and give the group a caption with <legend>. Always connect each <label for=\"id\"> to its input id so clicking the label focuses the field.\n\nBeyond text there are many input types: email, url, tel, number, range, date, color, file, checkbox and radio. Radio buttons that share the same name form one group where only one can be chosen.\n\nUse <select> with <option> for a drop-down (add selected to preselect an option) and <textarea rows=\"4\"> for multi-line text. The checked attribute pre-ticks a checkbox or radio.\n\nThe form tag has action (where to send) and method. GET puts the data in the URL and suits searching, POST sends it in the request body and suits logins and changes. Validation attributes like required and pattern are your first line of defence, but a server must always check data again.",
            """
            <form action="/signup" method="post">
              <fieldset>
                <legend>Account</legend>
                <label for="mail">Email</label>
                <input id="mail" type="email" name="mail" required>
                <label for="lvl">Level</label>
                <select id="lvl" name="lvl">
                  <option>Beginner</option>
                  <option selected>Advanced</option>
                </select>
                <textarea name="bio" rows="3"></textarea>
                <input type="radio" name="plan" value="free" checked> Free
                <input type="radio" name="plan" value="pro"> Pro
              </fieldset>
              <button type="submit">Join</button>
            </form>
            """.trimIndent(),
            listOf(
                ty("Type the tag name (no brackets) for a multi-line text box.", "textarea", "<textarea> allows several lines of text."),
                mc("How do you make several radio buttons act as one group?", "Give them the same name", "Give them the same id", "Put them in a <ul>", "Add required to each", why = "Radios with the same name allow only one choice.")
            ),
            simple = "A form is like a paper application: boxes grouped under headings, labels beside each blank, and tick boxes for choices. In code, <fieldset> groups boxes, <label> names them, and <select>, <textarea> and <input> are the blanks.",
            quiz = listOf(
                ty("Type the tag name (no brackets) that gives a caption to a <fieldset>.", "legend", "<legend> is the title of the group."),
                mc("Which input type opens a file picker?", "file", "upload", "browse", "document", why = "type=\"file\" lets users choose files."),
                ty("Which attribute pre-ticks a checkbox?", "checked", "checked also preselects a radio button."),
                mc("Which form method puts the data in the URL?", "get", "post", "put", "send", why = "GET adds ?name=value to the URL, good for searches.")
            )
        ),
        Lesson(
            "Media & Embeds", 15,
            "Use <video> and <audio> to play media without plugins. Add controls to show play and pause buttons. You can give several formats with <source> tags inside; the browser picks the first one it can play.\n\nBrowsers usually block autoplay with sound, so videos that start by themselves need muted (and often loop). Add a poster image to a video to show something before it plays.\n\nFor images, srcset lets the browser choose the best file by size, and <picture> with <source media=...> shows different images in different situations, for example a wide picture on desktop and a cropped one on phones. Always keep a normal <img> with alt inside <picture>.\n\n<iframe> embeds another web page, such as a map or video player. Give it a title so screen readers can describe it, and only embed sites you trust.",
            """
            <video src="clip.mp4" controls width="320" poster="cover.jpg"></video>
            <audio controls>
              <source src="song.mp3" type="audio/mpeg">
              <source src="song.ogg" type="audio/ogg">
            </audio>
            <picture>
              <source media="(min-width: 800px)" srcset="wide.jpg">
              <img src="small.jpg" alt="Mountain lake">
            </picture>
            <iframe src="https://example.com" title="Example site" width="300" height="200"></iframe>
            """.trimIndent(),
            listOf(
                mc("Which attribute shows play and pause buttons on a video?", "controls", "buttons", "play", "ui", why = "controls shows the browser's built-in player UI."),
                ty("Type the tag name (no brackets) that embeds another web page inside your page.", "iframe", "<iframe> is an inline frame.")
            ),
            simple = "Embedding media is like putting a TV, a radio and a window in your room: each shows something that lives elsewhere. In code, <video> and <audio> are the TV and radio, <picture> picks the best photo, and <iframe> is the window to another site.",
            quiz = listOf(
                ty("Which attribute of <img> lists several image files with their widths so the browser can pick one?", "srcset", "srcset: small.jpg 400w, big.jpg 800w."),
                ty("Type the tag name (no brackets) used inside <video> or <audio> to offer alternative files.", "source", "The browser plays the first source it supports."),
                mc("Which attribute is normally needed for a video to autoplay in most browsers?", "muted", "silent", "quiet", "nosound", why = "Autoplay with sound is usually blocked."),
                mc("Why should an <iframe> have a title attribute?", "So screen readers can describe it", "To make it load faster", "To block cookies", "To add a border", why = "It is an accessibility requirement.")
            )
        ),
        Lesson(
            "SVG & Canvas", 15,
            "SVG and canvas both draw graphics, but in different ways. SVG is made of vector shapes written as tags: <circle>, <rect>, <line>, <path> and <text>. Because it is vectors, it stays sharp at any size and each shape can be styled with CSS or clicked with JavaScript.\n\nIn SVG, attributes like cx, cy and r set a circle's centre and radius, and fill and stroke set colours. The viewBox attribute defines the internal coordinate system so the image scales.\n\n<canvas> is a blank bitmap of pixels that you paint with JavaScript. Get a drawing tool with getContext(\"2d\"), then call methods such as fillRect(x, y, width, height). Once drawn, shapes are just pixels, so to animate you clear and redraw.\n\nUse SVG for logos, icons and charts; use canvas for games and heavy pixel work.",
            """
            <svg width="120" height="120" viewBox="0 0 120 120">
              <circle cx="60" cy="60" r="50" fill="gold" stroke="black" stroke-width="3"/>
              <rect x="40" y="45" width="40" height="30" fill="tomato"/>
            </svg>
            <canvas id="c" width="200" height="100"></canvas>
            <script>
              const ctx = document.getElementById("c").getContext("2d");
              ctx.fillStyle = "teal";
              ctx.fillRect(10, 10, 80, 50);
            </script>
            """.trimIndent(),
            listOf(
                mc("Which one stays sharp when scaled up?", "SVG", "Canvas", "Both look blurry", "Neither", why = "SVG is vector based, canvas is pixels."),
                ty("Type the method name that returns a canvas drawing context.", "getContext", "canvas.getContext(\"2d\") gives you the drawing tools.")
            ),
            simple = "SVG is like cutting shapes out of stretchy rubber that keeps its look at any size, while canvas is like painting on a fixed sheet of paper. In code, SVG shapes are tags like <circle>, and canvas is painted with JavaScript commands like fillRect.",
            quiz = listOf(
                ty("Which SVG attribute sets the radius of a <circle>?", "r", "cx and cy set the centre, r the radius."),
                mc("How is SVG described?", "As vector shapes written in XML tags", "As a grid of pixels", "As a video format", "As a font", why = "SVG means Scalable Vector Graphics."),
                mc("What happens to shapes drawn on a canvas?", "They become pixels and must be redrawn to change", "They stay as separate objects", "They become HTML tags", "They are saved on the server", why = "Canvas has no memory of shapes."),
                ty("Which context method draws a filled rectangle?", "fillRect", "ctx.fillRect(x, y, width, height).")
            )
        ),
        Lesson(
            "CSS Variables & Transitions", 15,
            "CSS custom properties (variables) store a value once and reuse it. Their names start with two dashes and they are usually defined on :root so the whole page can use them: :root { --main: #3366ff; }. You read one with var(--main). Change the variable and every place using it updates, which makes themes like dark mode easy.\n\nA transition animates the change between two states. Write transition: transform 0.3s ease; on the element, and when :hover changes the style the browser moves smoothly instead of jumping.\n\nFor animations that run on their own, define steps with @keyframes and attach them with the animation property, for example animation: pulse 1s infinite alternate.\n\nFor smooth, fast animation prefer transform and opacity; animating width or margin forces the browser to recalculate the layout.",
            """
            <style>
              :root { --main: #3366ff; --gap: 12px; }
              .btn {
                background: var(--main);
                color: white;
                padding: var(--gap);
                transition: transform 0.3s ease;
              }
              .btn:hover { transform: scale(1.1); }
              @keyframes pulse {
                from { opacity: 1; }
                to   { opacity: 0.3; }
              }
              .dot { animation: pulse 1s infinite alternate; }
            </style>
            <button class="btn">Hover me</button>
            <span class="dot">Blinking</span>
            """.trimIndent(),
            listOf(
                mc("How do you use a variable named --main?", "var(--main)", "get(--main)", "--main()", "main(--)", why = "var() reads a custom property."),
                ty("Type the property name that smoothly animates the change between two states.", "transition", "transition: color 0.3s; animates the colour change.")
            ),
            simple = "A CSS variable is like a paint can with a label: you mix the colour once and reuse it everywhere. A transition is like a dimmer switch that fades the light instead of snapping it on. In code, --main stores the value, var(--main) uses it, and transition makes changes smooth.",
            quiz = listOf(
                mc("Where are global CSS variables usually defined?", ":root", "body p", "#global", "@variables", why = ":root matches the top element so every element can read the variable."),
                ty("Type the at-rule name (without the @) that defines the steps of an animation.", "keyframes", "@keyframes lists the stages of the animation."),
                mc("Which property is the better choice to animate smoothly?", "transform", "width", "margin", "top and left together", why = "transform and opacity do not force a layout recalculation."),
                ty("Which longhand property sets how long a transition takes?", "transition-duration", "transition-duration: 0.3s;")
            )
        ),
        Lesson(
            "HTML + JavaScript", 20,
            "JavaScript makes a page interactive. Add it with a <script> tag, either inline or with src=\"app.js\". The browser turns your HTML into a tree called the DOM, and JavaScript can read and change it.\n\nFind an element with document.getElementById(\"out\") or document.querySelector(\".note\"). Change its text with textContent. innerHTML also parses HTML tags, but never put untrusted text in it because it can run harmful code.\n\nReact to the user with events: element.addEventListener(\"click\", function) runs your function on each click. Other events are input, submit, keydown and mouseover.\n\nThe script must run after the elements exist. Put it at the end of <body> or add defer to a script in the head, which downloads in parallel and runs after the HTML is parsed.",
            """
            <button id="btn">Click me</button>
            <p id="out">Waiting...</p>
            <script>
              const btn = document.getElementById("btn");
              btn.addEventListener("click", function () {
                document.getElementById("out").textContent = "Clicked!";
              });
            </script>
            """.trimIndent(),
            listOf(
                ty("Type the method name that finds an element by its id.", "getElementById", "document.getElementById(\"out\") returns the element."),
                mc("Why is a script often placed at the end of the body?", "So the elements already exist when it runs", "So it runs twice", "Because script tags are not allowed in the head", "To make the text bold", why = "Code that looks for elements must run after they are parsed.")
            ),
            simple = "If HTML is a TV and CSS is its design, JavaScript is the remote control that makes it do things. In code, you find an element, for example with getElementById, and addEventListener tells it what to do when someone clicks.",
            quiz = listOf(
                ty("Which script attribute downloads the file in parallel and runs it after the HTML is parsed?", "defer", "defer keeps the page from being blocked."),
                mc("Which property parses HTML tags and is risky with untrusted text?", "innerHTML", "textContent", "id", "title", why = "innerHTML can inject and run harmful markup."),
                mc("Which event fires when the user presses the mouse on a button?", "click", "press", "tap", "mousego", why = "click is the standard event."),
                ty("Which method attaches an event handler without replacing existing ones?", "addEventListener", "You can add several listeners to the same event.")
            )
        ),
        Lesson(
            "Meta Tags & Open Graph", 15,
            "Meta tags live in <head> and describe the page to browsers, search engines and social networks. <meta charset=\"utf-8\"> sets the text encoding so letters like e with accents and emoji display correctly. It should be the first thing in the head.\n\nSearch engines show <title> as the blue link and often use <meta name=\"description\" content=\"...\"> as the summary below it. Keep titles short and descriptions around one or two sentences.\n\nOpen Graph tags such as og:title, og:description and og:image control the preview card when someone shares your link on social media or chat apps. They use the property attribute instead of name.\n\n<link rel=\"icon\" href=\"favicon.ico\"> sets the small icon on the browser tab, and <link rel=\"canonical\" href=\"...\"> tells search engines which URL is the main one if the same page has several addresses.",
            """
            <head>
              <meta charset="utf-8">
              <meta name="viewport" content="width=device-width, initial-scale=1">
              <title>My Shop</title>
              <meta name="description" content="Handmade bags and wallets.">
              <meta property="og:title" content="My Shop">
              <meta property="og:description" content="Handmade bags and wallets.">
              <meta property="og:image" content="https://example.com/cover.png">
              <link rel="icon" href="favicon.ico">
              <link rel="canonical" href="https://example.com/">
            </head>
            """.trimIndent(),
            listOf(
                mc("Which meta name provides the summary often shown in search results?", "description", "summary", "keywords-list", "preview", why = "<meta name=\"description\"> is used as the snippet."),
                ty("Type the rel value of the <link> that sets the browser tab icon.", "icon", "<link rel=\"icon\" href=\"favicon.ico\">.")
            ),
            simple = "Meta tags are like the cover and label of a book: people judge it before opening it. In code, <title> and description are the label in search results, Open Graph tags design the preview card when you share a link, and the favicon is the tiny logo on the tab.",
            quiz = listOf(
                mc("Open Graph meta tags have property values that start with what?", "og:", "meta:", "share:", "fb-", why = "Examples: og:title, og:image."),
                ty("Which meta attribute sets the character encoding of the page?", "charset", "<meta charset=\"utf-8\">."),
                mc("Why use charset utf-8?", "So almost every language and emoji display correctly", "To make the page load faster", "To hide the title", "To enable JavaScript", why = "UTF-8 can encode virtually all characters."),
                ty("Type the rel value of the <link> that names the preferred URL for search engines.", "canonical", "rel=canonical avoids duplicate-page problems.")
            )
        ),
        Lesson(
            "Storage, Data & Performance", 20,
            "Custom data attributes start with data-, for example data-user=\"42\". They store extra information on an element without affecting how it looks. JavaScript reads them with element.dataset.user, and CSS can select them with [data-user].\n\nThe browser can also remember values. localStorage keeps string key-value pairs with no expiry until they are cleared; sessionStorage works the same but is wiped when the tab closes. Use setItem, getItem and removeItem. Never store passwords or secrets there.\n\nFor speed, add loading=\"lazy\" to images below the fold so they load only when needed, and always set width and height so the page does not jump around while loading (layout shift). Use defer on scripts, compress images and keep the number of requests low.\n\nFinally, check your HTML with the W3C validator and run Lighthouse in the browser developer tools to find accessibility and performance problems.",
            """
            <img src="big.jpg" alt="Photo" loading="lazy" width="400" height="300">
            <button id="b" data-user="42">Save</button>
            <script src="app.js" defer></script>
            <script>
              const b = document.getElementById("b");
              console.log(b.dataset.user);
              localStorage.setItem("theme", "dark");
              console.log(localStorage.getItem("theme"));
            </script>
            """.trimIndent(),
            listOf(
                ty("Type the value of the loading attribute that delays loading an image until it is near the screen.", "lazy", "loading=\"lazy\" saves bandwidth."),
                mc("How does JavaScript read data-user=\"42\" from an element el?", "el.dataset.user", "el.data-user", "el.getData()", "el.user.data", why = "dataset exposes data- attributes as properties.")
            ),
            simple = "Data attributes are like sticky notes on an object that only you can read, and localStorage is like a small drawer the browser keeps for your site. In code, data-* adds notes to elements and localStorage saves values that survive a page reload, while lazy loading means pictures load only when you scroll to them.",
            quiz = listOf(
                ty("Which JavaScript property of an element exposes its data- attributes?", "dataset", "el.dataset.user reads data-user."),
                mc("How long does sessionStorage data last?", "Until the tab is closed", "Forever", "One hour", "Until the server restarts", why = "localStorage lasts until cleared, sessionStorage until the tab closes."),
                mc("Why set width and height on images?", "So the browser reserves space and the layout does not jump", "To make the image colourful", "To stop lazy loading", "To enable alt text", why = "It prevents layout shift."),
                mc("Which data attribute name is valid?", "data-user-id", "data_user", "user-data", "data user", why = "It must start with data- followed by lowercase letters, digits or dashes.")
            )
        )
    ),
    extra = listOf(
        mc("Which tag embeds JavaScript?", "<script>", "<js>", "<code>", "<link>", why = "script holds or loads JavaScript."),
        ty("Type the tag name (no brackets) for the biggest heading.", "h1", "h1 is the largest, h6 the smallest."),
        ty("Type the tag name (no brackets) for a paragraph.", "p", "<p> wraps a paragraph of text."),
        mc("Which tag links a CSS file?", "<link>", "<style src>", "<css>", "<script>", why = "<link rel=\"stylesheet\" href=\"...\"> in the head."),
        ty("Type the CSS property that changes the text colour.", "color", "color: red; makes text red."),
        mc("Which display value starts a Flexbox layout?", "flex", "block-flex", "row", "flexbox", why = "display: flex; on the container."),
        mc("Which CSS rule makes layouts adapt to screen width?", "@media", "@import", "@font", "@layer-size", why = "Media queries apply CSS conditionally."),
        ty("Type the tag name (no brackets) that draws pixels with JavaScript.", "canvas", "<canvas> is a bitmap drawing area.")
    )
)
