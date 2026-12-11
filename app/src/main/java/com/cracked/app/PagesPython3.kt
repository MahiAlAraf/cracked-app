package com.cracked.app

internal val PAGES_PYTHON_3: Map<String, List<LessonPage>> = mapOf(
    "Requests, APIs & Keys" to listOf(
        LessonPage(
            title = "What is an API?",
            text = "An API lets one program talk to another over the internet. It works like a restaurant. You give the waiter a slip with your order (the request), the kitchen cooks, and you get food back with a note saying how it went (the response).\n\nA request has a method such as GET (fetch data) or POST (send data), and a URL saying where to send it. The response holds a status code and usually data, often in JSON.\n\nExamples: a weather app asks a weather server for today's forecast, or a map app asks for directions. Your Python program can do the same thing using the requests library.",
            code = """
            # Idea only, no internet needed:
            request = {"method": "GET", "url": "https://example.com/weather"}
            response = {"status": 200, "data": {"city": "Dhaka", "temp": 31}}

            print(request["method"])          # GET
            print(response["data"]["temp"])   # 31
            """.trimIndent(),
            titleBn = "API কী?",
            textBn = "API এক প্রোগ্রামকে ইন্টারনেটে অন্য প্রোগ্রামের সাথে কথা বলতে দেয়। এটা রেস্তোরাঁর মতো। ওয়েটারকে অর্ডারের কাগজ দাও (request), রান্নাঘর রান্না করে, আর কেমন হলো তার নোটসহ খাবার ফেরত পাও (response)।\n\nrequest-এ একটা মেথড থাকে, যেমন GET (ডেটা আনা) বা POST (ডেটা পাঠানো), আর কোথায় পাঠাবে তা বলা URL। response-এ থাকে স্ট্যাটাস কোড ও সাধারণত ডেটা, প্রায়ই JSON-এ।\n\nউদাহরণ: আবহাওয়ার অ্যাপ সার্ভারের কাছে আজকের পূর্বাভাস চায়, বা ম্যাপ অ্যাপ দিকনির্দেশ চায়। তোমার Python প্রোগ্রামও requests লাইব্রেরি দিয়ে একই কাজ করতে পারে।"
        ),
        LessonPage(
            title = "Sending a GET request",
            text = "Install the library with pip install requests, then import it. requests.get(url) sends the order.\n\nUseful pieces of the answer:\n- r.status_code is the number saying how it went.\n- r.json() decodes JSON into a Python dictionary.\n- r.text is the raw text.\n- r.ok is True for success.\n\nPass extra details with params, which become the part of the URL after the question mark. Always add timeout=5 so your program does not wait forever if the server is slow.\n\nTrace: with params={\"q\": \"cats\"}, the URL becomes the address followed by ?q=cats.",
            code = """
            import requests

            r = requests.get("https://httpbin.org/get",
                             params={"q": "cats"}, timeout=5)
            print(r.status_code)        # 200
            data = r.json()
            print(data["args"])         # {'q': 'cats'}
            """.trimIndent(),
            titleBn = "GET request পাঠানো",
            textBn = "pip install requests দিয়ে লাইব্রেরি ইনস্টল করে import করো। requests.get(url) অর্ডার পাঠায়।\n\nউত্তরের কাজের অংশগুলো:\n- r.status_code একটা সংখ্যা যা বলে কেমন হলো।\n- r.json() JSON-কে Python ডিকশনারিতে বদলায়।\n- r.text কাঁচা লেখা।\n- r.ok সফল হলে True।\n\nবাড়তি তথ্য params দিয়ে পাঠাও, যা URL-এর প্রশ্নবোধকের পরের অংশ হয়ে যায়। সবসময় timeout=5 দাও, যাতে সার্ভার ধীর হলে প্রোগ্রাম চিরকাল অপেক্ষা না করে।\n\nট্রেস: params={\"q\": \"cats\"} দিলে URL ঠিকানার পরে ?q=cats হয়ে যায়।"
        ),
        LessonPage(
            title = "Status codes and handling errors",
            text = "The status code is the kitchen's note. The first digit tells the story:\n- 2xx success: 200 OK, 201 created.\n- 4xx your mistake: 400 bad request, 401 not logged in, 403 forbidden, 404 not found, 429 too many requests.\n- 5xx the server's mistake: 500 server error.\n\nNever assume success. Check r.ok or call r.raise_for_status(), which raises an error for 4xx and 5xx. Wrap the call in try / except requests.RequestException to catch network failures too.\n\nTrace: a 404 makes r.ok False, so the else branch prints a friendly message instead of crashing.",
            code = """
            import requests

            try:
                r = requests.get("https://httpbin.org/status/404", timeout=5)
                if r.ok:
                    print(r.json())
                else:
                    print("Failed with", r.status_code)   # Failed with 404
            except requests.RequestException:
                print("Network problem")
            """.trimIndent(),
            titleBn = "স্ট্যাটাস কোড ও এরর সামলানো",
            textBn = "স্ট্যাটাস কোড হলো রান্নাঘরের নোট। প্রথম অঙ্কই গল্প বলে দেয়:\n- 2xx সফল: 200 OK, 201 তৈরি হয়েছে।\n- 4xx তোমার ভুল: 400 খারাপ অনুরোধ, 401 লগইন নেই, 403 নিষেধ, 404 পাওয়া যায়নি, 429 অনেক বেশি অনুরোধ।\n- 5xx সার্ভারের ভুল: 500 সার্ভার এরর।\n\nসফল হবেই ধরে নিও না। r.ok দেখো বা r.raise_for_status() ডাকো, যা 4xx ও 5xx-এ এরর তোলে। নেটওয়ার্ক সমস্যাও ধরতে try / except requests.RequestException ব্যবহার করো।\n\nট্রেস: 404 হলে r.ok হয় False, তাই else অংশ ক্র্যাশ না করে ভদ্র বার্তা ছাপে।"
        ),
        LessonPage(
            title = "Keeping API keys secret",
            text = "Many APIs need a key, which is like a membership card that says who you are. If someone steals it, they can use your account and you may pay the bill.\n\nNever write a key directly in your code, and never push it to GitHub. Keep it in an environment variable and read it with os.getenv(\"MY_KEY\"). A .env file works too, as long as it is listed in .gitignore.\n\nos.getenv returns None when the variable is missing, or a default you give: os.getenv(\"MY_KEY\", \"none\").\n\nSend the key in a header, for example Authorization.",
            code = """
            import os

            os.environ["MY_KEY"] = "abc123"      # normally set outside the code
            key = os.getenv("MY_KEY")
            print(key)                           # abc123
            print(os.getenv("MISSING", "none"))  # none

            headers = {"Authorization": "Bearer " + str(key)}
            print(headers["Authorization"])      # Bearer abc123
            """.trimIndent(),
            titleBn = "API কী গোপন রাখা",
            textBn = "অনেক API-তে কী (key) লাগে, যা সদস্য কার্ডের মতো, বলে দেয় তুমি কে। কেউ চুরি করলে তোমার অ্যাকাউন্ট ব্যবহার করতে পারে আর বিল তোমাকে দিতে হতে পারে।\n\nকী কখনো সরাসরি কোডে লিখো না আর GitHub-এ পুশ করো না। এনভায়রনমেন্ট ভ্যারিয়েবলে রাখো আর os.getenv(\"MY_KEY\") দিয়ে পড়ো। .env ফাইলও চলে, যদি সেটা .gitignore-এ থাকে।\n\nভ্যারিয়েবল না থাকলে os.getenv None দেয়, অথবা তোমার দেওয়া ডিফল্ট: os.getenv(\"MY_KEY\", \"none\")।\n\nকী পাঠাও হেডারে, যেমন Authorization।"
        ),
        LessonPage(
            title = "Common mistakes and a practice idea",
            text = "Watch out for:\n\n1. Hard-coding a key and committing it. Treat that key as leaked and replace it.\n2. No timeout, so the program hangs.\n3. Calling r.json() on an error page that is not JSON. Check r.ok first.\n4. Ignoring 429. The API says slow down, so wait before retrying.\n5. Forgetting that r.status_code is a number: compare with 200, not \"200\".\n\nPractice idea: call https://httpbin.org/get with two params, print the status code and the args from the JSON, and handle failure with try / except. Read a made-up key from an environment variable.",
            code = """
            import requests

            r = requests.get("https://httpbin.org/get",
                             params={"a": 1, "b": 2}, timeout=5)
            if r.status_code == 200:
                print(r.json()["args"])     # {'a': '1', 'b': '2'}
            else:
                print("Error", r.status_code)
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলনের আইডিয়া",
            textBn = "খেয়াল রাখো:\n\n1. কী কোডে লিখে কমিট করা। সেই কী ফাঁস হয়েছে ধরে নিয়ে বদলে ফেলো।\n2. timeout না দেওয়া, ফলে প্রোগ্রাম আটকে থাকে।\n3. JSON নয় এমন এরর পেজে r.json() ডাকা। আগে r.ok দেখো।\n4. 429 উপেক্ষা করা। API ধীরে যেতে বলছে, তাই আবার চেষ্টার আগে অপেক্ষা করো।\n5. r.status_code যে সংখ্যা তা ভুলে যাওয়া: 200-এর সাথে তুলনা করো, \"200\"-এর সাথে নয়।\n\nঅনুশীলনের আইডিয়া: https://httpbin.org/get দুটো params সহ ডাকো, স্ট্যাটাস কোড ও JSON-এর args ছাপাও, আর try / except দিয়ে ব্যর্থতা সামলাও। একটা বানানো কী এনভায়রনমেন্ট ভ্যারিয়েবল থেকে পড়ো।"
        )
    ),
    "Images with Pillow" to listOf(
        LessonPage(
            title = "Pictures are grids of pixels",
            text = "A digital picture is a grid of tiny coloured dots called pixels. A photo that is 400 wide and 300 tall has 400 columns and 300 rows of them.\n\nPillow is Python's standard image library. Install it with pip install Pillow and import it with from PIL import Image. The install name and the import name differ.\n\nImage.open(\"photo.jpg\") loads a picture from disk. Image.new(\"RGB\", (400, 300), \"skyblue\") makes a fresh one.\n\nUseful facts: img.size is (width, height), img.mode is the colour mode such as RGB (colour) or L (grey), and img.format is the file type.",
            code = """
            from PIL import Image

            img = Image.new("RGB", (400, 300), "skyblue")
            print(img.size)       # (400, 300)
            print(img.size[0])    # 400 (width)
            print(img.mode)       # RGB
            """.trimIndent(),
            titleBn = "ছবি হলো পিক্সেলের গ্রিড",
            textBn = "ডিজিটাল ছবি হলো পিক্সেল (pixel) নামের ছোট রঙিন বিন্দুর গ্রিড। ৪০০ চওড়া আর ৩০০ উঁচু ছবিতে ৪০০টি কলাম আর ৩০০টি সারি আছে।\n\nPillow হলো Python-এর স্ট্যান্ডার্ড ছবির লাইব্রেরি। pip install Pillow দিয়ে ইনস্টল করো আর from PIL import Image দিয়ে import করো। ইনস্টলের নাম আর import-এর নাম আলাদা।\n\nImage.open(\"photo.jpg\") ডিস্ক থেকে ছবি লোড করে। Image.new(\"RGB\", (400, 300), \"skyblue\") নতুন ছবি বানায়।\n\nকাজের তথ্য: img.size হলো (width, height), img.mode হলো রঙের মোড যেমন RGB (রঙিন) বা L (ধূসর), আর img.format হলো ফাইলের ধরন।"
        ),
        LessonPage(
            title = "Resize, thumbnail and crop",
            text = "Three everyday jobs:\n\n- resize((w, h)) returns a new picture of exactly that size. It can stretch the picture.\n- thumbnail((w, h)) shrinks the picture in place, keeping the shape so nothing is stretched.\n- crop((left, upper, right, lower)) cuts a rectangle, like scissors. The box lists four edges, not width and height.\n\nTrace: crop((0, 0, 100, 50)) has width 100 - 0 = 100 and height 50 - 0 = 50. A 400 by 200 image after thumbnail((100, 100)) becomes 100 by 50, because the 2 to 1 shape is kept.",
            code = """
            from PIL import Image

            img = Image.new("RGB", (400, 200))
            print(img.resize((200, 100)).size)       # (200, 100)
            print(img.crop((0, 0, 100, 50)).size)    # (100, 50)
            img.thumbnail((100, 100))
            print(img.size)                          # (100, 50)
            """.trimIndent(),
            titleBn = "resize, thumbnail ও crop",
            textBn = "তিনটি দৈনন্দিন কাজ:\n\n- resize((w, h)) ঠিক সেই মাপের নতুন ছবি দেয়। এতে ছবি টান পড়তে পারে।\n- thumbnail((w, h)) ছবিকে জায়গাতেই ছোট করে, আকৃতি ঠিক রেখে, তাই কিছু বেঁকে যায় না।\n- crop((left, upper, right, lower)) কাঁচির মতো একটা আয়তক্ষেত্র কাটে। বক্সে চারটি কিনারা দিতে হয়, চওড়া-উচ্চতা নয়।\n\nট্রেস: crop((0, 0, 100, 50))-এর চওড়া 100 - 0 = 100 আর উচ্চতা 50 - 0 = 50। ৪০০ বাই ২০০ ছবিতে thumbnail((100, 100)) দিলে 100 বাই 50 হয়, কারণ ২ঃ১ আকৃতি বজায় থাকে।"
        ),
        LessonPage(
            title = "Rotate, grey and filters",
            text = "More fun effects:\n\n- rotate(90) turns the picture. Add expand=True so the canvas grows to fit, which swaps width and height for 90 degrees.\n- convert(\"L\") makes it greyscale.\n- filter(ImageFilter.BLUR) applies a blur from the ImageFilter module.\n\nMost methods return a new image and leave the original unchanged, so remember to store the result in a variable.\n\nTrace: a 100 by 40 image rotated by 90 with expand=True becomes 40 by 100.",
            code = """
            from PIL import Image, ImageFilter

            img = Image.new("RGB", (100, 40), "red")
            print(img.rotate(90, expand=True).size)   # (40, 100)
            gray = img.convert("L")
            print(gray.mode)                          # L
            blur = img.filter(ImageFilter.BLUR)
            print(blur.size)                          # (100, 40)
            """.trimIndent(),
            titleBn = "rotate, ধূসর ও ফিল্টার",
            textBn = "আরও মজার ইফেক্ট:\n\n- rotate(90) ছবি ঘোরায়। expand=True দিলে ক্যানভাস বড় হয়ে খাপ খায়, ফলে ৯০ ডিগ্রিতে চওড়া ও উচ্চতা অদলবদল হয়।\n- convert(\"L\") ছবিকে ধূসর (greyscale) করে।\n- filter(ImageFilter.BLUR) ImageFilter মডিউল থেকে ঝাপসা করে।\n\nবেশিরভাগ মেথড নতুন ছবি ফেরত দেয় আর আসলটা অপরিবর্তিত রাখে, তাই ফল ভ্যারিয়েবলে রাখতে ভুলো না।\n\nট্রেস: ১০০ বাই ৪০ ছবিকে expand=True সহ ৯০ ঘোরালে ৪০ বাই ১০০ হয়।"
        ),
        LessonPage(
            title = "Saving and common mistakes",
            text = "save(\"out.png\") writes the picture to a file, and Pillow picks the format from the extension. Use .jpg for JPEG and .png for PNG.\n\nCommon mistakes:\n1. Calling img.resize(...) without storing the result. The original does not change.\n2. Mixing up size order. It is (width, height), not (height, width).\n3. Giving crop a width and height instead of four edges.\n4. Saving an RGBA image as JPEG, which has no transparency. Convert with convert(\"RGB\") first.\n5. A wrong file path in open(), giving FileNotFoundError.\n\nPractice idea: make a 300 by 200 image, crop the top-left 100 by 100 square, convert it to grey, save it and open it again to check the size.",
            code = """
            from PIL import Image

            img = Image.new("RGB", (300, 200), "orange")
            piece = img.crop((0, 0, 100, 100)).convert("L")
            piece.save("piece.png")

            again = Image.open("piece.png")
            print(again.size, again.mode)    # (100, 100) L
            """.trimIndent(),
            titleBn = "সেভ করা ও সাধারণ ভুল",
            textBn = "save(\"out.png\") ছবিকে ফাইলে লেখে, আর Pillow এক্সটেনশন দেখে ফরম্যাট বেছে নেয়। JPEG-এর জন্য .jpg আর PNG-এর জন্য .png ব্যবহার করো।\n\nসাধারণ ভুল:\n1. ফল না রেখে img.resize(...) ডাকা। আসল ছবি বদলায় না।\n2. size-এর ক্রম গুলিয়ে ফেলা। এটা (width, height), (height, width) নয়।\n3. crop-কে চারটি কিনারার বদলে চওড়া ও উচ্চতা দেওয়া।\n4. RGBA ছবি JPEG হিসেবে সেভ করা, যাতে স্বচ্ছতা নেই। আগে convert(\"RGB\") করো।\n5. open()-এ ভুল ফাইল পাথ দেওয়া, ফলে FileNotFoundError।\n\nঅনুশীলনের আইডিয়া: ৩০০ বাই ২০০ ছবি বানাও, ওপরের বাঁদিকের ১০০ বাই ১০০ বর্গ কাটো, ধূসর করো, সেভ করো আর আবার খুলে মাপ দেখো।"
        )
    ),
    "Classes Deeper" to listOf(
        LessonPage(
            title = "Dunder methods: secret switches",
            text = "Dunder means double underscore. These special methods tell Python how your objects should behave with built-in features, like secret switches in a house.\n\n- __str__ controls what print shows.\n- __len__ makes len(obj) work.\n- __eq__ makes == work.\n- __add__ makes + work.\n\nWithout __str__, printing an object shows an ugly code like <__main__.V object at 0x...>.\n\nTrace: V(2) + V(5) calls __add__, which builds a new V holding 2 + 5 = 7. print then calls __str__ and shows V(7).",
            code = """
            class V:
                def __init__(self, n):
                    self.n = n
                def __add__(self, other):
                    return V(self.n + other.n)
                def __str__(self):
                    return "V(" + str(self.n) + ")"

            print(V(2) + V(5))     # V(7)
            """.trimIndent(),
            titleBn = "ডান্ডার মেথড: গোপন সুইচ",
            textBn = "ডান্ডার (dunder) মানে ডাবল আন্ডারস্কোর। এই বিশেষ মেথডগুলো Python-কে বলে দেয় বিল্ট-ইন সুবিধার সাথে তোমার অবজেক্ট কেমন আচরণ করবে, যেন বাড়ির গোপন সুইচ।\n\n- __str__ ঠিক করে print কী দেখাবে।\n- __len__ দিয়ে len(obj) কাজ করে।\n- __eq__ দিয়ে == কাজ করে।\n- __add__ দিয়ে + কাজ করে।\n\n__str__ না থাকলে অবজেক্ট print করলে <__main__.V object at 0x...>-এর মতো কুৎসিত কোড দেখায়।\n\nট্রেস: V(2) + V(5) __add__ ডাকে, যা 2 + 5 = 7 ধরা নতুন V বানায়। তারপর print __str__ ডেকে V(7) দেখায়।"
        ),
        LessonPage(
            title = "@property: a polite front desk",
            text = "Suppose a bank account keeps its balance in self._balance. The leading underscore is a signal: please do not touch this directly.\n\nA @property turns a method into something you read without brackets, like account.balance. Callers use it like a plain attribute, but behind the scenes you decide what to give back. Later you can add checks without changing how callers write their code.\n\nTrace: a.balance runs the method and returns 100. Trying a.balance = 5 raises AttributeError, because we defined no setter, so the value is protected.",
            code = """
            class Account:
                def __init__(self, owner, balance=0):
                    self.owner = owner
                    self._balance = balance

                @property
                def balance(self):
                    return self._balance

            a = Account("Ana", 100)
            print(a.balance)       # 100  (no brackets)
            """.trimIndent(),
            titleBn = "@property: ভদ্র রিসেপশন ডেস্ক",
            textBn = "ধরো ব্যাংক অ্যাকাউন্ট ব্যালেন্স রাখে self._balance-এ। শুরুর আন্ডারস্কোর একটা সংকেত: দয়া করে সরাসরি ছুঁয়ো না।\n\n@property একটা মেথডকে এমন জিনিস বানায় যা বন্ধনী ছাড়া পড়া যায়, যেমন account.balance। ডাকনেওয়ালা একে সাধারণ অ্যাট্রিবিউটের মতোই ব্যবহার করে, কিন্তু পেছনে তুমি ঠিক করো কী ফেরত যাবে। পরে ডাকার কোড না বদলেই যাচাই যোগ করা যায়।\n\nট্রেস: a.balance মেথড চালিয়ে 100 ফেরত দেয়। a.balance = 5 করতে গেলে AttributeError আসে, কারণ আমরা কোনো setter বানাইনি, তাই মানটা সুরক্ষিত।"
        ),
        LessonPage(
            title = "classmethod and staticmethod",
            text = "Normal methods receive self, the object. Two other kinds exist.\n\n@classmethod receives the class itself as cls. It is often used as an alternative constructor, a second way to make an object, like Account.empty(\"Bo\") which makes an account with zero balance.\n\n@staticmethod receives neither self nor cls. It is just an ordinary function that lives inside the class because it belongs to the topic.\n\nTrace: Account.empty(\"Bo\") calls cls(\"Bo\"), which is the same as Account(\"Bo\"), so the balance is 0. is_valid(5) knows nothing about any object and simply checks the number.",
            code = """
            class Account:
                def __init__(self, owner, balance=0):
                    self.owner = owner
                    self.balance = balance

                @classmethod
                def empty(cls, owner):
                    return cls(owner)

                @staticmethod
                def is_valid(amount):
                    return amount > 0

            print(Account.empty("Bo").balance)   # 0
            print(Account.is_valid(5))           # True
            """.trimIndent(),
            titleBn = "classmethod ও staticmethod",
            textBn = "সাধারণ মেথড অবজেক্ট self পায়। আরও দুই ধরনের মেথড আছে।\n\n@classmethod ক্লাসটাকেই cls হিসেবে পায়। এটা প্রায়ই বিকল্প কনস্ট্রাক্টর হিসেবে ব্যবহার হয়, মানে অবজেক্ট বানানোর দ্বিতীয় উপায়, যেমন Account.empty(\"Bo\") শূন্য ব্যালেন্সের অ্যাকাউন্ট বানায়।\n\n@staticmethod self বা cls কিছুই পায় না। এটা সাধারণ ফাংশন, যা বিষয় মেলে বলে ক্লাসের ভেতরে থাকে।\n\nট্রেস: Account.empty(\"Bo\") cls(\"Bo\") ডাকে, যা Account(\"Bo\")-এর সমান, তাই ব্যালেন্স 0। is_valid(5) কোনো অবজেক্ট জানে না, শুধু সংখ্যাটা পরীক্ষা করে।"
        ),
        LessonPage(
            title = "Inheritance and super()",
            text = "A child class can reuse a parent: class Savings(Account). It gets all the parent's methods.\n\nIf the child needs its own __init__, call super().__init__(...) first so the parent's setup still runs. Then add the child's extra data.\n\nA child can also override a method by defining one with the same name. Python uses the child's version for child objects.\n\nTrace: Savings(\"Ana\", 100) calls the child __init__, which uses super() to store the owner and balance via the parent, then stores the rate 0.05.",
            code = """
            class Account:
                def __init__(self, owner, balance=0):
                    self.owner = owner
                    self.balance = balance

            class Savings(Account):
                def __init__(self, owner, balance=0, rate=0.05):
                    super().__init__(owner, balance)
                    self.rate = rate

            s = Savings("Ana", 100)
            print(s.owner, s.balance, s.rate)   # Ana 100 0.05
            """.trimIndent(),
            titleBn = "ইনহেরিট্যান্স ও super()",
            textBn = "চাইল্ড ক্লাস প্যারেন্টকে আবার ব্যবহার করতে পারে: class Savings(Account)। সে প্যারেন্টের সব মেথড পায়।\n\nচাইল্ডের নিজের __init__ লাগলে আগে super().__init__(...) ডাকো, যাতে প্যারেন্টের সেটআপ চলে। তারপর চাইল্ডের বাড়তি ডেটা যোগ করো।\n\nচাইল্ড একই নামের মেথড লিখে ওভাররাইডও করতে পারে। Python চাইল্ডের অবজেক্টে চাইল্ডের সংস্করণ ব্যবহার করে।\n\nট্রেস: Savings(\"Ana\", 100) চাইল্ডের __init__ ডাকে, যা super() দিয়ে প্যারেন্টের মাধ্যমে owner ও balance রাখে, তারপর rate 0.05 রাখে।"
        ),
        LessonPage(
            title = "Common mistakes and a practice idea",
            text = "Typical slips:\n\n1. Forgetting super().__init__(...) in the child, so parent data is never set and you get AttributeError.\n2. Using a property with brackets: a.balance() fails, because the value is not a function any more.\n3. Forgetting cls or self as the first parameter.\n4. Making __str__ print instead of return. It must return a string.\n5. Comparing objects with == without defining __eq__. Python then compares identity, not content.\n\nPractice idea: make a class Money with an amount, add __add__, __eq__ and __str__, then check that Money(2) + Money(3) == Money(5) is True.",
            code = """
            class Money:
                def __init__(self, amount):
                    self.amount = amount
                def __add__(self, other):
                    return Money(self.amount + other.amount)
                def __eq__(self, other):
                    return self.amount == other.amount
                def __str__(self):
                    return str(self.amount) + " taka"

            print(Money(2) + Money(3))               # 5 taka
            print(Money(2) + Money(3) == Money(5))   # True
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলনের আইডিয়া",
            textBn = "সাধারণ ভুলগুলো:\n\n1. চাইল্ডে super().__init__(...) ভুলে যাওয়া, ফলে প্যারেন্টের ডেটা সেট হয় না আর AttributeError আসে।\n2. property-কে বন্ধনীসহ ডাকা: a.balance() ফেল করে, কারণ মানটা এখন আর ফাংশন নয়।\n3. প্রথম প্যারামিটার হিসেবে cls বা self ভুলে যাওয়া।\n4. __str__-এ return-এর বদলে print করা। এটাকে অবশ্যই string return করতে হবে।\n5. __eq__ না লিখে অবজেক্টকে == দিয়ে তুলনা করা। তখন Python বিষয়বস্তু নয়, পরিচয় তুলনা করে।\n\nঅনুশীলনের আইডিয়া: amount সহ Money ক্লাস বানাও, __add__, __eq__ ও __str__ যোগ করো, তারপর দেখো Money(2) + Money(3) == Money(5) True হয় কিনা।"
        )
    ),
    "Decorators & Generators" to listOf(
        LessonPage(
            title = "Functions are values",
            text = "In Python a function is just a value, like a number. You can store it in a variable, pass it to another function, and even return it from one.\n\nThat idea is the key to decorators. Look at the example: say = hello copies the function itself, with no brackets. Writing hello() with brackets calls it and gets the result.\n\nTrace: call_twice receives a function f and calls it two times. Passing hello prints hi two times.\n\nA function that takes or returns another function is called a higher-order function.",
            code = """
            def hello():
                print("hi")

            say = hello        # no brackets: copy the function
            say()              # hi

            def call_twice(f):
                f()
                f()

            call_twice(hello)  # hi, then hi
            """.trimIndent(),
            titleBn = "ফাংশনও একটা মান",
            textBn = "Python-এ ফাংশন সংখ্যার মতোই একটা মান। ভ্যারিয়েবলে রাখা যায়, অন্য ফাংশনে পাঠানো যায়, এমনকি ফাংশন থেকে ফেরতও দেওয়া যায়।\n\nএই ধারণাই ডেকোরেটরের চাবিকাঠি। উদাহরণে দেখো: say = hello ফাংশনটাকেই কপি করে, বন্ধনী ছাড়া। বন্ধনীসহ hello() লিখলে ফাংশন চলে আর ফল পাওয়া যায়।\n\nট্রেস: call_twice একটা ফাংশন f পায় আর দুবার চালায়। hello পাঠালে hi দুবার ছাপে।\n\nযে ফাংশন অন্য ফাংশন নেয় বা ফেরত দেয় তাকে হাইয়ার-অর্ডার ফাংশন বলে।"
        ),
        LessonPage(
            title = "Decorators: gift wrapping",
            text = "A decorator is gift wrapping: the present inside stays the same, but it comes out with a ribbon. It is a function that takes a function and returns a new, wrapped one.\n\nWriting @shout above def greet is shorthand for greet = shout(greet).\n\nTrace greet(\"ana\"):\n1. The wrapper runs instead of the original greet.\n2. It calls the original, which returns hi ana.\n3. The wrapper changes it to upper case and adds an exclamation mark.\n4. The result is HI ANA!\n\nDecorators add logging, timing or checks without touching the original code.",
            code = """
            def shout(func):
                def wrapper(*args):
                    return func(*args).upper() + "!"
                return wrapper

            @shout
            def greet(name):
                return "hi " + name

            print(greet("ana"))    # HI ANA!
            """.trimIndent(),
            titleBn = "ডেকোরেটর: উপহার মোড়ানো",
            textBn = "ডেকোরেটর (decorator) হলো উপহার মোড়ানোর মতো: ভেতরের উপহার একই থাকে, কিন্তু ফিতাসহ বেরোয়। এটা এমন ফাংশন যা একটা ফাংশন নেয় আর একটা নতুন মোড়ানো ফাংশন ফেরত দেয়।\n\ndef greet-এর ওপরে @shout লেখা মানে greet = shout(greet)-এর সংক্ষেপ।\n\ngreet(\"ana\") ট্রেস করো:\n1. আসল greet-এর বদলে wrapper চলে।\n2. সে আসলটা ডাকে, যা hi ana ফেরত দেয়।\n3. wrapper তাকে বড় হাতের করে আর আশ্চর্যবোধক চিহ্ন যোগ করে।\n4. ফল হয় HI ANA!\n\nআসল কোডে হাত না দিয়েই ডেকোরেটর লগিং, সময় মাপা বা যাচাই যোগ করে।"
        ),
        LessonPage(
            title = "Generators and yield",
            text = "A generator is a ticket dispenser that gives one ticket at a time instead of printing a thousand at once. It is a function that uses yield instead of return.\n\nCalling it does not run the body. It returns an iterator. Each next() runs the body until the next yield, hands out that value, and pauses, remembering where it stopped.\n\nTrace countdown(3): the first next gives 3, the second gives 2, the third gives 1, and the fourth raises StopIteration because there is nothing left. A for loop catches that quietly.",
            code = """
            def countdown(n):
                while n > 0:
                    yield n
                    n -= 1

            it = countdown(3)
            print(next(it))          # 3
            print(next(it))          # 2
            print(list(it))          # [1]
            for x in countdown(2):
                print(x)             # 2 then 1
            """.trimIndent(),
            titleBn = "জেনারেটর ও yield",
            textBn = "জেনারেটর (generator) হলো টিকিট ডিসপেনসারের মতো, যা হাজার টিকিট একসাথে ছাপার বদলে একবারে একটা দেয়। এটা এমন ফাংশন যাতে return-এর বদলে yield থাকে।\n\nডাকলে বডি চলে না, একটা ইটারেটর ফেরত আসে। প্রতিটি next() পরের yield পর্যন্ত বডি চালায়, মানটা দেয় আর থেমে যায়, কোথায় থেমেছে মনে রাখে।\n\ncountdown(3) ট্রেস করো: প্রথম next দেয় 3, দ্বিতীয় দেয় 2, তৃতীয় দেয় 1, আর চতুর্থবার কিছু না থাকায় StopIteration ওঠে। for লুপ এটা চুপচাপ ধরে ফেলে।"
        ),
        LessonPage(
            title = "Lazy values and generator expressions",
            text = "Generators are lazy: they make a value only when asked. A list of a million squares fills memory, but a generator makes one square at a time and uses almost no memory. It can even be endless.\n\nA generator expression looks like a list comprehension with round brackets: (x * x for x in range(3)). Pass it straight to sum() or loop over it.\n\nTrace: the generator for squares of 0, 1, 2 gives 0, then 1, then 4. sum of it is 5.\n\nRemember: a generator can be used only once. After it is used up, it is empty.",
            code = """
            gen = (x * x for x in range(3))
            print(next(gen), next(gen))      # 0 1
            print(sum(gen))                  # 4 (only 4 is left)

            print(sum(x * x for x in range(1000)))   # 332833500
            print(list(x for x in range(6) if x % 2))  # [1, 3, 5]
            """.trimIndent(),
            titleBn = "অলস মান ও জেনারেটর এক্সপ্রেশন",
            textBn = "জেনারেটর অলস (lazy): চাইলে তবেই মান বানায়। দশ লক্ষ বর্গের লিস্ট মেমরি ভরে দেয়, কিন্তু জেনারেটর একবারে একটা বর্গ বানায় আর প্রায় কোনো মেমরি নেয় না। এমনকি অসীমও হতে পারে।\n\nজেনারেটর এক্সপ্রেশন দেখতে লিস্ট কমপ্রিহেনশনের মতো কিন্তু গোল বন্ধনীতে: (x * x for x in range(3))। সরাসরি sum()-এ দাও বা লুপ চালাও।\n\nট্রেস: 0, 1, 2-এর বর্গের জেনারেটর দেয় 0, তারপর 1, তারপর 4। প্রথম দুটো নেওয়ার পর বাকি থাকে শুধু 4।\n\nমনে রেখো: জেনারেটর একবারই ব্যবহার করা যায়। ফুরিয়ে গেলে সে খালি।"
        ),
        LessonPage(
            title = "Common mistakes and a practice idea",
            text = "Typical slips:\n\n1. Forgetting to return the wrapper from a decorator. The decorated function becomes None.\n2. Forgetting *args in wrapper, so the wrapper cannot take arguments.\n3. Forgetting to call the original function inside the wrapper.\n4. Using return instead of yield, which stops after one value.\n5. Looping over the same generator twice. The second loop gets nothing.\n6. Calling next() too many times and getting StopIteration.\n\nPractice idea: write a decorator log that prints calling and then the function name before running it, and a generator evens(limit) that yields even numbers below limit.",
            code = """
            def log(func):
                def wrapper(*args):
                    print("calling", func.__name__)
                    return func(*args)
                return wrapper

            @log
            def add(a, b):
                return a + b

            print(add(2, 3))         # calling add, then 5

            def evens(limit):
                for n in range(limit):
                    if n % 2 == 0:
                        yield n
            print(list(evens(7)))    # [0, 2, 4, 6]
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলনের আইডিয়া",
            textBn = "সাধারণ ভুলগুলো:\n\n1. ডেকোরেটর থেকে wrapper return করতে ভুলে যাওয়া। তখন সাজানো ফাংশন None হয়ে যায়।\n2. wrapper-এ *args ভুলে যাওয়া, ফলে সে আর্গুমেন্ট নিতে পারে না।\n3. wrapper-এর ভেতরে আসল ফাংশন ডাকতে ভুলে যাওয়া।\n4. yield-এর বদলে return ব্যবহার করা, ফলে একটা মানের পরেই থেমে যায়।\n5. একই জেনারেটরে দুবার লুপ চালানো। দ্বিতীয়বার কিছুই মেলে না।\n6. অনেকবার next() ডেকে StopIteration পাওয়া।\n\nঅনুশীলনের আইডিয়া: log নামে ডেকোরেটর লেখো যা চালানোর আগে calling ও ফাংশনের নাম ছাপে, আর evens(limit) জেনারেটর লেখো যা limit-এর নিচের জোড় সংখ্যা yield করে।"
        )
    ),
    "Regular Expressions" to listOf(
        LessonPage(
            title = "What is a regular expression?",
            text = "A regular expression, or regex, is a pattern for finding text. It is like a search with wildcards: 'any three digits, a dash, then four digits'. Think of it as a stencil you slide over text to see where it fits.\n\nPython's re module applies the stencil. Write patterns as raw strings with an r before the quote, like r\"\\d+\", so Python does not treat backslashes as escapes.\n\nThe first building blocks:\n- \\d is one digit.\n- \\w is a letter, digit or underscore.\n- \\s is whitespace.\n- . is any character.\n\nTrace: re.findall(r\"\\d\", \"a1b22\") finds every single digit: 1, 2, 2.",
            code = """
            import re

            print(re.findall(r"\d", "a1b22"))      # ['1', '2', '2']
            print(re.findall(r"\w", "a-b"))        # ['a', 'b']
            print(re.findall(r"a.", "abacad"))     # ['ab', 'ac', 'ad']
            """.trimIndent(),
            titleBn = "রেগুলার এক্সপ্রেশন কী?",
            textBn = "রেগুলার এক্সপ্রেশন (regular expression) বা regex হলো লেখা খোঁজার একটা প্যাটার্ন। এটা ওয়াইল্ডকার্ড দিয়ে খোঁজার মতো: 'যেকোনো তিনটি অঙ্ক, একটা ড্যাশ, তারপর চারটি অঙ্ক'। ভাবো একটা স্টেনসিল, যা লেখার ওপর সরিয়ে দেখো কোথায় মেলে।\n\nPython-এর re মডিউল স্টেনসিল প্রয়োগ করে। প্যাটার্ন লিখো quote-এর আগে r দিয়ে, যেমন r\"\\d+\", যাতে Python ব্যাকস্ল্যাশকে এসকেপ না ধরে।\n\nপ্রথম বিল্ডিং ব্লক:\n- \\d একটি অঙ্ক।\n- \\w একটি অক্ষর, অঙ্ক বা আন্ডারস্কোর।\n- \\s ফাঁকা জায়গা।\n- . যেকোনো একটি অক্ষর।\n\nট্রেস: re.findall(r\"\\d\", \"a1b22\") প্রতিটি আলাদা অঙ্ক খোঁজে: 1, 2, 2।"
        ),
        LessonPage(
            title = "Quantifiers and sets",
            text = "Quantifiers say how many times to match:\n- + one or more\n- * zero or more\n- ? optional (zero or one)\n- {3} exactly three\n\nA set in square brackets matches one of several characters: [abc] means a or b or c. ^ means start of text and | means or.\n\nCombine them: \\d{3}-\\d{4} means three digits, a dash, four digits. \\d+ matches a whole run of digits, so in a12b3 it finds 12 and 3 as two separate matches.",
            code = """
            import re

            print(re.findall(r"\d+", "a12b3"))              # ['12', '3']
            print(re.findall(r"\d{3}-\d{4}", "Call 555-1234 or 555-9876"))
            # ['555-1234', '555-9876']
            print(re.findall(r"[aeiou]", "banana"))         # ['a', 'a', 'a']
            print(bool(re.match(r"colou?r", "color")))      # True
            """.trimIndent(),
            titleBn = "কোয়ান্টিফায়ার ও সেট",
            textBn = "কোয়ান্টিফায়ার (quantifier) বলে কতবার মিলবে:\n- + এক বা একাধিক\n- * শূন্য বা একাধিক\n- ? ঐচ্ছিক (শূন্য বা এক)\n- {3} ঠিক তিনবার\n\nবর্গ বন্ধনীর সেট কয়েকটির একটা অক্ষর মেলায়: [abc] মানে a বা b বা c। ^ মানে লেখার শুরু আর | মানে অথবা।\n\nমিলিয়ে ব্যবহার করো: \\d{3}-\\d{4} মানে তিন অঙ্ক, একটা ড্যাশ, চার অঙ্ক। \\d+ অঙ্কের পুরো ধারা মেলায়, তাই a12b3-তে 12 আর 3 আলাদা দুটো মিল হিসেবে পাওয়া যায়।"
        ),
        LessonPage(
            title = "search, match, sub and split",
            text = "The re module has four workhorses:\n\n- re.search finds the first match anywhere and returns a match object, or None if nothing matches.\n- re.match matches only at the very start.\n- re.sub replaces matches with new text.\n- re.split cuts text at every match.\n\nTrace: re.sub(r\"\\d\", \"#\", \"a1b22\") swaps each digit and gives a#b##. re.split(r\"[,;]\", \"a,b;c\") cuts at commas and semicolons and gives ['a', 'b', 'c'].\n\nre.match(r\"hi\", \"oh hi\") is None, because the text does not begin with hi, while re.search finds it.",
            code = """
            import re

            print(re.sub(r"\d", "#", "a1b22"))        # a#b##
            print(re.split(r"[,;]", "a,b;c"))         # ['a', 'b', 'c']
            print(re.match(r"hi", "oh hi"))           # None
            print(re.search(r"hi", "oh hi") is None)  # False
            print(re.sub(r"\s+", " ", "a   b  c"))    # a b c
            """.trimIndent(),
            titleBn = "search, match, sub ও split",
            textBn = "re মডিউলের চারটি প্রধান কাজের ঘোড়া:\n\n- re.search যেকোনো জায়গায় প্রথম মিল খোঁজে এবং match অবজেক্ট দেয়, না মিললে None।\n- re.match শুধু একদম শুরুতে মেলায়।\n- re.sub মিলগুলো নতুন লেখা দিয়ে বদলায়।\n- re.split প্রতিটি মিলে লেখা কাটে।\n\nট্রেস: re.sub(r\"\\d\", \"#\", \"a1b22\") প্রতিটি অঙ্ক বদলে a#b## দেয়। re.split(r\"[,;]\", \"a,b;c\") কমা ও সেমিকোলনে কেটে ['a', 'b', 'c'] দেয়।\n\nre.match(r\"hi\", \"oh hi\") হয় None, কারণ লেখা hi দিয়ে শুরু হয়নি, কিন্তু re.search সেটা খুঁজে পায়।"
        ),
        LessonPage(
            title = "Groups and greedy matching",
            text = "Parentheses make groups, which capture parts of a match. m.group(0) is the whole match, m.group(1) is the first group, m.group(2) the second.\n\nTrace: with r\"(\\w+)@(\\w+)\" on \"mail bob@site now\", group 1 is bob and group 2 is site.\n\nQuantifiers are greedy: they grab as much as possible. In r\"<.+>\" on <a><b> the match is the whole <a><b>. Add a question mark, as in <.+?>, to take as little as possible, which gives <a>.\n\nAlways check that search did not return None before calling group.",
            code = """
            import re

            m = re.search(r"(\w+)@(\w+)", "mail bob@site now")
            if m:
                print(m.group(0))    # bob@site
                print(m.group(1))    # bob
                print(m.group(2))    # site

            print(re.findall(r"<.+>", "<a><b>"))    # ['<a><b>']
            print(re.findall(r"<.+?>", "<a><b>"))   # ['<a>', '<b>']
            """.trimIndent(),
            titleBn = "গ্রুপ ও গ্রিডি ম্যাচিং",
            textBn = "বন্ধনী (parentheses) দিয়ে গ্রুপ বানানো যায়, যা মিলের অংশ ধরে রাখে। m.group(0) পুরো মিল, m.group(1) প্রথম গ্রুপ, m.group(2) দ্বিতীয় গ্রুপ।\n\nট্রেস: \"mail bob@site now\"-এ r\"(\\w+)@(\\w+)\" দিলে গ্রুপ ১ হলো bob আর গ্রুপ ২ হলো site।\n\nকোয়ান্টিফায়ার গ্রিডি (greedy): যতটা পারে বেশি নেয়। <a><b>-তে r\"<.+>\" পুরো <a><b> মেলায়। প্রশ্নবোধক যোগ করে <.+?> লিখলে যতটা সম্ভব কম নেয়, ফলে <a> পাওয়া যায়।\n\ngroup ডাকার আগে সবসময় দেখে নাও search None দেয়নি।"
        ),
        LessonPage(
            title = "Common mistakes and a practice idea",
            text = "Watch out for:\n\n1. Forgetting the r in front of the pattern. Python may misread backslashes.\n2. Calling m.group(1) when m is None. Check with if m first.\n3. Using re.match when you meant re.search.\n4. Forgetting that + and * are greedy.\n5. Forgetting to escape special characters. To match a real dot, write \\. because a bare dot means any character.\n6. Making a pattern so clever nobody can read it. Build it in small steps and test each part.\n\nPractice idea: write a pattern that finds all phone numbers like 017-12345678 in a sentence, then use re.sub to hide the digits with stars.",
            code = """
            import re

            text = "Call 017-12345678 or 018-87654321"
            print(re.findall(r"\d{3}-\d{8}", text))
            # ['017-12345678', '018-87654321']
            print(re.sub(r"\d", "*", "017-12"))   # ***-**
            print(re.findall(r"a\.b", "a.b axb"))   # ['a.b']
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলনের আইডিয়া",
            textBn = "খেয়াল রাখো:\n\n1. প্যাটার্নের আগে r ভুলে যাওয়া। Python ব্যাকস্ল্যাশ ভুল বুঝতে পারে।\n2. m যখন None তখন m.group(1) ডাকা। আগে if m দিয়ে দেখো।\n3. re.search চাইলে re.match ব্যবহার করা।\n4. + ও * যে গ্রিডি তা ভুলে যাওয়া।\n5. বিশেষ চিহ্ন এসকেপ করতে ভুলে যাওয়া। আসল ডট মেলাতে \\. লেখো, কারণ খালি ডটের মানে যেকোনো অক্ষর।\n6. এত চালাক প্যাটার্ন বানানো যে কেউ পড়তে পারে না। ছোট ছোট ধাপে বানাও আর প্রতিটি অংশ পরীক্ষা করো।\n\nঅনুশীলনের আইডিয়া: বাক্যে 017-12345678-এর মতো সব ফোন নম্বর খোঁজার প্যাটার্ন লেখো, তারপর re.sub দিয়ে অঙ্কগুলো তারা দিয়ে লুকিয়ে ফেলো।"
        )
    ),
    "Testing & Recursion" to listOf(
        LessonPage(
            title = "Testing with assert",
            text = "How do you know your function works? You can run it and look, but a better way is to write checks that run automatically, like ticking a checklist after baking a cake.\n\nThe simplest check is assert. assert add(2, 3) == 5 does nothing when the condition is True. When it is False, Python stops with an AssertionError, and you know something is broken.\n\nGood tests cover normal cases and edge cases, such as an empty list, zero or a negative number.\n\nTrace: the first two asserts pass silently, then the message prints. If add had a bug, the first failing assert would stop the program right there.",
            code = """
            def add(a, b):
                return a + b

            assert add(2, 3) == 5
            assert add(-1, 1) == 0
            assert add(0, 0) == 0
            print("all checks passed")     # printed if no assert failed
            """.trimIndent(),
            titleBn = "assert দিয়ে টেস্টিং",
            textBn = "তোমার ফাংশন ঠিক কাজ করছে কীভাবে বুঝবে? চালিয়ে দেখা যায়, কিন্তু ভালো উপায় হলো এমন চেক লেখা যা নিজে নিজে চলে, যেন কেক বানানোর পর চেকলিস্টে টিক দেওয়া।\n\nসবচেয়ে সহজ চেক হলো assert। assert add(2, 3) == 5 শর্ত True হলে কিছুই করে না। False হলে Python AssertionError দিয়ে থেমে যায়, আর তুমি বোঝো কিছু ভেঙেছে।\n\nভালো টেস্ট সাধারণ ও কোণার (edge) ক্ষেত্র ঢাকে, যেমন ফাঁকা লিস্ট, শূন্য বা ঋণাত্মক সংখ্যা।\n\nট্রেস: প্রথম দুটো assert চুপচাপ পাস করে, তারপর বার্তা ছাপে। add-এ ভুল থাকলে প্রথম ফেল করা assert-ই প্রোগ্রাম থামিয়ে দিত।"
        ),
        LessonPage(
            title = "Test functions, unittest and pytest",
            text = "Group your checks into functions whose names start with test_. This keeps tests tidy and lets tools find them.\n\nTwo popular tools:\n- unittest comes with Python. You write a class that inherits from TestCase and use methods such as assertEqual.\n- pytest is an add-on. You write plain test_ functions with simple assert, run the command pytest, and it finds and runs them all.\n\nTrace: test_double calls double three times with different inputs. If all three asserts hold, the test passes. Calling the test yourself, as at the bottom, runs the checks once.",
            code = """
            def double(x):
                return x * 2

            def test_double():
                assert double(2) == 4
                assert double(0) == 0
                assert double(-3) == -6

            test_double()
            print("test_double passed")
            # With pytest: save as test_demo.py and run:  pytest
            """.trimIndent(),
            titleBn = "টেস্ট ফাংশন, unittest ও pytest",
            textBn = "চেকগুলো test_ দিয়ে শুরু হওয়া নামের ফাংশনে গুছিয়ে রাখো। এতে টেস্ট পরিপাটি থাকে আর টুল সহজে খুঁজে পায়।\n\nদুটো জনপ্রিয় টুল:\n- unittest Python-এর সাথেই আসে। TestCase থেকে ইনহেরিট করা ক্লাস লিখে assertEqual-এর মতো মেথড ব্যবহার করতে হয়।\n- pytest একটা অ্যাড-অন। সাধারণ test_ ফাংশনে সহজ assert লিখে pytest কমান্ড চালালে সে সব খুঁজে চালায়।\n\nট্রেস: test_double তিনটি ভিন্ন ইনপুটে double ডাকে। তিনটি assert-ই ঠিক হলে টেস্ট পাস। নিচে যেমন নিজে ডেকেছি, তাতে চেকগুলো একবার চলে।"
        ),
        LessonPage(
            title = "Recursion: Russian dolls",
            text = "Recursion means a function calls itself on a smaller version of the problem. Imagine Russian nesting dolls: open one and find a smaller doll, until you reach the tiny one that does not open.\n\nEvery recursive function needs two parts:\n1. A base case that stops the chain.\n2. A recursive case that moves closer to the base case.\n\nTrace factorial(3):\nfactorial(3) = 3 * factorial(2)\nfactorial(2) = 2 * factorial(1)\nfactorial(1) = 1, the base case.\nThe answers come back up: 2 * 1 = 2, then 3 * 2 = 6.",
            code = """
            def factorial(n):
                if n <= 1:           # base case
                    return 1
                return n * factorial(n - 1)

            print(factorial(1))      # 1
            print(factorial(3))      # 6
            print(factorial(5))      # 120
            """.trimIndent(),
            titleBn = "রিকার্শন: রাশিয়ান পুতুল",
            textBn = "রিকার্শন (recursion) মানে ফাংশন সমস্যার ছোট সংস্করণের জন্য নিজেকেই ডাকে। রাশিয়ান নেস্টিং পুতুলের কথা ভাবো: একটা খুললে ছোট আরেকটা মেলে, যতক্ষণ না সবচেয়ে ছোটটায় পৌঁছাও যেটা আর খোলে না।\n\nপ্রতিটি রিকার্সিভ ফাংশনে দুটো অংশ লাগে:\n1. বেস কেস (base case), যা ধারা থামায়।\n2. রিকার্সিভ কেস, যা বেস কেসের কাছে এগোয়।\n\nfactorial(3) ট্রেস করো:\nfactorial(3) = 3 * factorial(2)\nfactorial(2) = 2 * factorial(1)\nfactorial(1) = 1, এটাই বেস কেস।\nউত্তরগুলো ওপরে ফেরে: 2 * 1 = 2, তারপর 3 * 2 = 6।"
        ),
        LessonPage(
            title = "More recursion: sums and Fibonacci",
            text = "The same idea works for other problems. To add 1 to n, add n to the sum of 1 to n-1, and the base case is that the sum for 0 is 0.\n\nFibonacci numbers go 0, 1, 1, 2, 3, 5, 8. Each is the sum of the two before it, so fib(n) = fib(n-1) + fib(n-2). The base case is n less than 2, which returns n.\n\nTrace total(3): 3 + total(2), then 2 + total(1), then 1 + total(0), and total(0) is 0. Answers return: 1, then 3, then 6.\n\nFibonacci calls itself twice per step, so it gets slow for large n. That is a good topic for later.",
            code = """
            def total(n):
                if n == 0:
                    return 0
                return n + total(n - 1)

            def fib(n):
                if n < 2:
                    return n
                return fib(n - 1) + fib(n - 2)

            print(total(3))    # 6
            print(fib(6))      # 8
            """.trimIndent(),
            titleBn = "আরও রিকার্শন: যোগফল ও ফিবোনাচ্চি",
            textBn = "একই ধারণা অন্য সমস্যাতেও কাজ করে। 1 থেকে n-এর যোগফল মানে n যোগ 1 থেকে n-1-এর যোগফল, আর বেস কেস হলো 0-এর যোগফল 0।\n\nফিবোনাচ্চি (Fibonacci) সংখ্যা: 0, 1, 1, 2, 3, 5, 8। প্রতিটি আগের দুটোর যোগফল, তাই fib(n) = fib(n-1) + fib(n-2)। বেস কেস হলো n 2-এর কম হলে n ফেরত দেওয়া।\n\ntotal(3) ট্রেস করো: 3 + total(2), তারপর 2 + total(1), তারপর 1 + total(0), আর total(0) হলো 0। উত্তর ফেরে: 1, তারপর 3, তারপর 6।\n\nফিবোনাচ্চি প্রতি ধাপে দুবার নিজেকে ডাকে, তাই বড় n-এর জন্য ধীর হয়। এটা পরে শেখার ভালো বিষয়।"
        ),
        LessonPage(
            title = "Sorting, mistakes and a practice idea",
            text = "A quick reminder about sorting. sorted(nums) returns a new sorted list and leaves nums alone. nums.sort() sorts in place and returns None. Both accept key= and reverse=True.\n\nCommon mistakes:\n1. No base case, giving RecursionError, since the calls never stop.\n2. A recursive step that does not get closer, like factorial(n) calling factorial(n).\n3. Writing result = nums.sort() and getting None.\n4. Tests that only check easy cases. Add zero, one item and negatives.\n5. Forgetting to return the recursive call's value.\n\nPractice idea: write power(base, exp) recursively, where power(2, 3) is 2 * power(2, 2), then write three assert checks for it.",
            code = """
            nums = [3, 1, 2]
            print(sorted(nums, reverse=True))   # [3, 2, 1]
            print(nums)                         # [3, 1, 2]
            print(nums.sort())                  # None
            print(nums)                         # [1, 2, 3]

            def power(base, exp):
                if exp == 0:
                    return 1
                return base * power(base, exp - 1)

            assert power(2, 3) == 8
            assert power(5, 0) == 1
            """.trimIndent(),
            titleBn = "সর্টিং, ভুল ও অনুশীলনের আইডিয়া",
            textBn = "সর্টিং নিয়ে দ্রুত মনে করিয়ে দিই। sorted(nums) নতুন সাজানো লিস্ট দেয় আর nums-কে অক্ষত রাখে। nums.sort() জায়গাতেই সাজায় এবং None ফেরত দেয়। দুটোই key= ও reverse=True নেয়।\n\nসাধারণ ভুল:\n1. বেস কেস না থাকা, ফলে RecursionError আসে, কারণ ডাক কখনো থামে না।\n2. রিকার্সিভ ধাপ কাছে না আসা, যেমন factorial(n) নিজেই factorial(n) ডাকা।\n3. result = nums.sort() লিখে None পাওয়া।\n4. শুধু সহজ ক্ষেত্রের টেস্ট লেখা। শূন্য, একটি আইটেম ও ঋণাত্মক সংখ্যা যোগ করো।\n5. রিকার্সিভ ডাকের মান return করতে ভুলে যাওয়া।\n\nঅনুশীলনের আইডিয়া: power(base, exp) রিকার্সিভভাবে লেখো, যেখানে power(2, 3) হলো 2 * power(2, 2), তারপর এর জন্য তিনটি assert চেক লেখো।"
        )
    )
)
