package com.cracked.app

internal fun htmlExam(): List<Question> = listOf(
    mc("Which rel value stops a page opened with target=\"_blank\" from reaching window.opener?", "noopener", "nofollow", "external", "author",
        why = "rel=\"noopener\" cuts the link back to the opening page."),
    mc("Which tag gives a caption to a <figure>?", "<figcaption>", "<caption>", "<legend>", "<label>", why = "figcaption belongs inside figure."),
    mc("What is the viewport meta tag mainly for?", "Making the page scale properly on phones", "Setting the page title", "Blocking search engines", "Choosing the text encoding",
        why = "width=device-width tells the phone to use its real screen width."),
    ty("Type the one-word attribute that makes a script download in parallel and run after the HTML is parsed.", "defer", "async runs as soon as it downloads, defer waits for the parser."),
    mc("Which of these is NOT a valid input type?", "phone", "tel", "color", "date", why = "The telephone type is called tel."),
    mc("Which element holds the unique main content and should appear only once per page?", "<main>", "<section>", "<article>", "<div>", why = "There is one main per page."),
    mc("What does <label for=\"email\"> do?", "Connects the label to the input with id email, so tapping it focuses the input", "Validates the email format", "Hides the input", "Adds a placeholder",
        why = "The for value must match the id of the input."),
    mc("Why use the srcset attribute on an image?", "It lets the browser pick a suitable image size for the screen", "It sets the alt text", "It loads the image from a CDN only", "It prevents caching",
        why = "srcset lists several versions of the image."),
    mc("Which kind of attribute stores your own custom data on an element?", "data-* attributes", "custom-* attributes", "meta attributes", "x-* attributes", why = "Example: data-user-id=\"7\"."),
    mc("What happens if a page has no <!DOCTYPE html>?", "Browsers may switch to quirks mode", "The page will not load", "The page loads faster", "JavaScript is disabled",
        why = "Quirks mode imitates very old browser behaviour."),
    ty("Type the HTML entity (with the & and ;) that shows a less-than sign.", "&lt;", "&lt; is the entity for <, &gt; for >."),
    mc("Which form method puts the values in the URL?", "get", "post", "put", "send", why = "GET adds ?name=value to the address."),
    mc("Which of these is a void element (it has no closing tag)?", "<br>", "<p>", "<div>", "<span>", why = "br, img, input and hr are void."),
    ty("Type the full attribute name that hides an element from screen readers.", "aria-hidden", "aria-hidden=\"true\" removes it from the accessibility tree.")
)
