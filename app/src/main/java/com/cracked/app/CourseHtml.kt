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
            )
        )
    ),
    extra = listOf(
        mc("Which tag embeds JavaScript?", "<script>", "<js>", "<code>", "<link>", why = "script holds or loads JavaScript."),
        ty("Type the tag name (no brackets) for the biggest heading.", "h1", "h1 is the largest, h6 the smallest."),
        ty("Type the tag name (no brackets) for a paragraph.", "p", "<p> wraps a paragraph of text."),
        mc("Which tag links a CSS file?", "<link>", "<style src>", "<css>", "<script>", why = "<link rel=\"stylesheet\" href=\"...\"> in the head.")
    )
)
