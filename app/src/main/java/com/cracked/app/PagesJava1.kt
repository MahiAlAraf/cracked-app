package com.cracked.app

internal val PAGES_JAVA_1: Map<String, List<LessonPage>> = mapOf(
    "Hello World & Types" to listOf(
        LessonPage(
            title = "What is Java?",
            text = "Java is a programming language. You write instructions in a text file, and the computer follows them, much like a cook follows a recipe.\n\nA Java program lives inside a class, and the computer starts running from a special method called main. Think of main as the front door of your house: every visit begins there.\n\nJava is 'strongly typed'. That means you must tell Java what kind of data you are using, such as a whole number or some text. It is like labeling jars in a kitchen: a jar marked 'sugar' should never hold salt.",
            code = """
                public class Main {
                    public static void main(String[] args) {
                        System.out.println("Hello, World!");
                    }
                }
                // Output: Hello, World!
            """.trimIndent(),
            titleBn = "Java কী?",
            textBn = "Java একটি প্রোগ্রামিং ল্যাঙ্গুয়েজ। তুমি একটি টেক্সট ফাইলে নির্দেশ লেখো, আর কম্পিউটার সেগুলো অনুসরণ করে, ঠিক যেমন বাবুর্চি রেসিপি দেখে রান্না করে।\n\nএকটি Java প্রোগ্রাম class এর ভেতরে থাকে, আর কম্পিউটার main নামের বিশেষ method থেকে চলা শুরু করে। main কে বাড়ির সদর দরজা ভাবো: প্রতিটি যাত্রা এখান থেকেই শুরু হয়।\n\nJava হলো 'strongly typed'। অর্থাৎ তোমাকে বলে দিতে হবে কোন ধরনের ডেটা ব্যবহার করছ, যেমন পূর্ণসংখ্যা বা লেখা। রান্নাঘরের কৌটায় লেবেল লাগানোর মতো: 'চিনি' লেখা কৌটায় লবণ রাখা উচিত নয়।"
        ),
        LessonPage(
            title = "Printing with Hello World",
            text = "Let us read the Hello World program line by line.\n\npublic class Main creates a box called Main that holds our code. The file must be named Main.java.\n\npublic static void main(String[] args) is the starting point. For now, just copy it exactly.\n\nSystem.out.println(\"...\") prints text on the screen and then moves to a new line. The text goes inside double quotes, and every statement ends with a semicolon (;), like a full stop in a sentence.\n\nprint (without ln) stays on the same line.",
            code = """
                System.out.println("Hi");
                System.out.print("A");
                System.out.print("B");
                System.out.println();
                System.out.println("Done");
                // Output:
                // Hi
                // AB
                // Done
            """.trimIndent(),
            titleBn = "Hello World দিয়ে প্রিন্ট করা",
            textBn = "চলো Hello World প্রোগ্রামটি লাইন ধরে ধরে পড়ি।\n\npublic class Main নামে একটি বাক্স তৈরি করে যার ভেতরে আমাদের কোড থাকে। ফাইলের নাম হতে হবে Main.java।\n\npublic static void main(String[] args) হলো শুরুর জায়গা। এখন শুধু হুবহু কপি করো।\n\nSystem.out.println(\"...\") স্ক্রিনে লেখা প্রিন্ট করে এবং নতুন লাইনে যায়। লেখা double quote এর ভেতরে থাকে, আর প্রতিটি স্টেটমেন্টের শেষে সেমিকোলন (;) দিতে হয়, বাক্যের শেষে দাঁড়ির মতো।\n\nprint (ln ছাড়া) একই লাইনে থাকে।"
        ),
        LessonPage(
            title = "Variables and Basic Types",
            text = "A variable is a named box that stores a value. Before using it you pick its type, which decides what can go inside.\n\nCommon types:\n- int: whole numbers like 25\n- double: decimals like 3.14\n- boolean: true or false\n- char: one character like 'A'\n- String: text like \"Araf\"\n\nYou create a variable by writing the type, the name, an equals sign and a value. The equals sign here means 'store this value', not 'is equal to'.",
            code = """
                int age = 19;
                double gpa = 3.75;
                boolean isStudent = true;
                char grade = 'A';
                String name = "Araf";
                System.out.println(name + " is " + age);
                // Output: Araf is 19
            """.trimIndent(),
            titleBn = "ভ্যারিয়েবল ও বেসিক টাইপ",
            textBn = "ভ্যারিয়েবল (variable) হলো নাম দেওয়া একটি বাক্স যেখানে মান জমা থাকে। ব্যবহারের আগে তার টাইপ ঠিক করতে হয়, যা বলে দেয় ভেতরে কী রাখা যাবে।\n\nপ্রচলিত টাইপ:\n- int: পূর্ণসংখ্যা, যেমন 25\n- double: দশমিক সংখ্যা, যেমন 3.14\n- boolean: true বা false\n- char: একটি অক্ষর, যেমন 'A'\n- String: লেখা, যেমন \"Araf\"\n\nভ্যারিয়েবল বানাতে টাইপ, নাম, সমান চিহ্ন এবং মান লিখতে হয়। এখানে সমান চিহ্নের মানে 'এই মানটি জমা করো', 'সমান' নয়।"
        ),
        LessonPage(
            title = "Math, Casting and Mistakes",
            text = "Java can do math with + - * / and % (remainder). Watch out: dividing two ints gives an int, so 7 / 2 is 3, not 3.5.\n\nTo get a decimal answer, make one side a double. Casting means converting a type, like (double) x.\n\nCommon mistakes:\n- Forgetting the semicolon.\n- Writing int x = 3.5; (a decimal does not fit in an int).\n- Using a variable before giving it a value.\n- Writing string instead of String (capital S).\n\nPractice idea: store two numbers and print their sum, difference and average.",
            code = """
                int a = 7;
                int b = 2;
                System.out.println(a / b);
                System.out.println(a % b);
                System.out.println((double) a / b);
                // Output:
                // 3
                // 1
                // 3.5
            """.trimIndent(),
            titleBn = "অঙ্ক, কাস্টিং ও সাধারণ ভুল",
            textBn = "Java তে + - * / এবং % (ভাগশেষ) দিয়ে অঙ্ক করা যায়। সাবধান: দুটি int ভাগ করলে ফল int হয়, তাই 7 / 2 হলো 3, 3.5 নয়।\n\nদশমিক ফল পেতে একটি পাশকে double বানাও। কাস্টিং (casting) মানে টাইপ বদলানো, যেমন (double) x।\n\nসাধারণ ভুল:\n- সেমিকোলন ভুলে যাওয়া।\n- int x = 3.5; লেখা (দশমিক int এ ঢোকে না)।\n- মান দেওয়ার আগে ভ্যারিয়েবল ব্যবহার করা।\n- String এর বদলে string লেখা (বড় হাতের S লাগবে)।\n\nঅনুশীলনের আইডিয়া: দুটি সংখ্যা রেখে তাদের যোগফল, বিয়োগফল ও গড় প্রিন্ট করো।"
        )
    ),
    "Conditions & Loops" to listOf(
        LessonPage(
            title = "Making Decisions",
            text = "Programs often need to choose. You do it every day: if it is raining, take an umbrella; otherwise, wear sunglasses.\n\nIn Java this is the if statement. You write a condition inside parentheses. If the condition is true, the block inside curly braces runs. If it is false, Java skips it.\n\nA condition is anything that gives true or false, such as age >= 18. Comparison operators are: == (equal), != (not equal), <, >, <=, >=.",
            code = """
                int age = 20;
                if (age >= 18) {
                    System.out.println("Adult");
                }
                // Output: Adult
            """.trimIndent(),
            titleBn = "সিদ্ধান্ত নেওয়া",
            textBn = "প্রোগ্রামকে প্রায়ই বেছে নিতে হয়। তুমি প্রতিদিন এটা করো: বৃষ্টি হলে ছাতা নাও, না হলে সানগ্লাস পরো।\n\nJava তে এটাই if স্টেটমেন্ট। বন্ধনীর ভেতরে একটি কন্ডিশন (condition) লেখো। কন্ডিশন true হলে কার্লি ব্রেসের ভেতরের ব্লক চলে, false হলে Java সেটা বাদ দেয়।\n\nকন্ডিশন হলো এমন কিছু যা true বা false দেয়, যেমন age >= 18। তুলনার চিহ্ন: == (সমান), != (সমান নয়), <, >, <=, >=।"
        ),
        LessonPage(
            title = "else, else if and Logic",
            text = "Use else for the 'otherwise' case, and else if for extra choices. Java checks from top to bottom and runs only the first block that is true.\n\nYou can combine conditions: && means AND (both must be true), || means OR (at least one true), ! means NOT.\n\nTrace with marks = 72: the first test (>= 80) is false, the second (>= 60) is true, so it prints 'Pass'. The else is skipped.\n\nCommon mistake: writing = instead of == inside a condition.",
            code = """
                int marks = 72;
                if (marks >= 80) {
                    System.out.println("A");
                } else if (marks >= 60) {
                    System.out.println("Pass");
                } else {
                    System.out.println("Fail");
                }
                // Output: Pass
            """.trimIndent(),
            titleBn = "else, else if ও লজিক",
            textBn = "'নাহলে' অবস্থার জন্য else, আর বাড়তি বিকল্পের জন্য else if ব্যবহার করো। Java উপর থেকে নিচে পরীক্ষা করে এবং প্রথম যে ব্লকটি true হয় শুধু সেটাই চালায়।\n\nকন্ডিশন জোড়া দেওয়া যায়: && মানে AND (দুটোই true), || মানে OR (অন্তত একটি true), ! মানে NOT।\n\nmarks = 72 হলে ট্রেস করো: প্রথম পরীক্ষা (>= 80) false, দ্বিতীয়টি (>= 60) true, তাই 'Pass' প্রিন্ট হয়। else বাদ যায়।\n\nসাধারণ ভুল: কন্ডিশনের ভেতরে == এর জায়গায় = লেখা।"
        ),
        LessonPage(
            title = "The for Loop",
            text = "A loop repeats code so you do not write it again and again. Imagine a teacher saying 'run 5 laps': you do not need five separate orders.\n\nA for loop has three parts inside the parentheses: a start (int i = 1), a stopping condition (i <= 5) and a step (i++ adds one each time).\n\nTrace: i is 1, check passes, print, i becomes 2... when i becomes 6 the condition is false and the loop ends.",
            code = """
                for (int i = 1; i <= 5; i++) {
                    System.out.println("Lap " + i);
                }
                // Output:
                // Lap 1
                // Lap 2
                // Lap 3
                // Lap 4
                // Lap 5
            """.trimIndent(),
            titleBn = "for লুপ",
            textBn = "লুপ (loop) একই কোড বারবার চালায়, যাতে বারবার লিখতে না হয়। ভাবো শিক্ষক বললেন '৫ চক্কর দৌড়াও': পাঁচটি আলাদা আদেশ লাগে না।\n\nfor লুপের বন্ধনীতে তিনটি অংশ থাকে: শুরু (int i = 1), থামার কন্ডিশন (i <= 5) এবং ধাপ (i++ প্রতিবার ১ যোগ করে)।\n\nট্রেস: i = 1, কন্ডিশন ঠিক, প্রিন্ট, i হয় 2... i যখন 6 হয় তখন কন্ডিশন false হয়ে লুপ শেষ হয়।"
        ),
        LessonPage(
            title = "while Loops and Common Mistakes",
            text = "A while loop repeats as long as its condition stays true. Use it when you do not know in advance how many times to repeat.\n\nThe example below halves a number until it reaches 1.\n\nCommon mistakes:\n- Infinite loop: forgetting to change the variable, so the condition never becomes false.\n- Off-by-one: using < when you meant <=.\n- Putting a semicolon right after the for (...) line.\n\nYou can use break to leave a loop early and continue to skip to the next round.\n\nPractice idea: print the sum of numbers 1 to 10.",
            code = """
                int n = 16;
                while (n > 1) {
                    System.out.println(n);
                    n = n / 2;
                }
                // Output:
                // 16
                // 8
                // 4
                // 2
            """.trimIndent(),
            titleBn = "while লুপ ও সাধারণ ভুল",
            textBn = "while লুপ ততক্ষণ চলে যতক্ষণ কন্ডিশন true থাকে। কতবার চলবে আগে থেকে জানা না থাকলে এটি ব্যবহার করো।\n\nনিচের উদাহরণে একটি সংখ্যাকে ১ এ পৌঁছানো পর্যন্ত অর্ধেক করা হয়েছে।\n\nসাধারণ ভুল:\n- অসীম লুপ (infinite loop): ভ্যারিয়েবল বদলাতে ভুলে গেলে কন্ডিশন কখনো false হয় না।\n- Off-by-one: <= বোঝাতে < লেখা।\n- for (...) লাইনের ঠিক পরে সেমিকোলন বসানো।\n\nলুপ আগে থামাতে break এবং পরের চক্করে যেতে continue ব্যবহার করা যায়।\n\nঅনুশীলনের আইডিয়া: ১ থেকে ১০ পর্যন্ত সংখ্যার যোগফল প্রিন্ট করো।"
        )
    ),
    "Arrays & Strings" to listOf(
        LessonPage(
            title = "What is an Array?",
            text = "An array is a row of boxes, all holding the same type, stored side by side. Think of an egg tray: one tray, many numbered slots.\n\nYou must say how many boxes you need, and that size can never change later.\n\nIndexes start at 0, not 1. In an array of 3 items the valid positions are 0, 1 and 2. The first item is at index 0.\n\nYou read or change an item with square brackets: scores[0].",
            code = """
                int[] scores = {80, 65, 90};
                System.out.println(scores[0]);
                scores[1] = 70;
                System.out.println(scores[1]);
                System.out.println(scores.length);
                // Output:
                // 80
                // 70
                // 3
            """.trimIndent(),
            titleBn = "অ্যারে (Array) কী?",
            textBn = "অ্যারে হলো একই টাইপের মানের একসারি বাক্স, পাশাপাশি সাজানো। ডিমের ট্রের কথা ভাবো: একটি ট্রে, অনেকগুলো নম্বর দেওয়া ঘর।\n\nকয়টি বাক্স লাগবে তা বলে দিতে হয়, এবং এই সাইজ পরে আর বদলানো যায় না।\n\nইনডেক্স (index) শুরু হয় 0 থেকে, 1 থেকে নয়। ৩টি আইটেমের অ্যারেতে বৈধ অবস্থান 0, 1 ও 2। প্রথম আইটেম index 0 এ থাকে।\n\nস্কয়ার ব্র্যাকেট দিয়ে আইটেম পড়া বা বদলানো যায়: scores[0]।"
        ),
        LessonPage(
            title = "Looping Over Arrays",
            text = "Arrays and loops are best friends. A for loop can visit every index from 0 up to length - 1.\n\nThe enhanced for loop (for-each) is simpler when you only need the values. Read it as 'for each number in the array'.\n\nTrace of the sum: total starts at 0, then becomes 80, then 145, then 235.\n\nCommon mistake: using i <= scores.length. That asks for an index that does not exist and crashes with ArrayIndexOutOfBoundsException.",
            code = """
                int[] scores = {80, 65, 90};
                int total = 0;
                for (int s : scores) {
                    total = total + s;
                }
                System.out.println("Total: " + total);
                // Output: Total: 235
            """.trimIndent(),
            titleBn = "অ্যারের ওপর লুপ চালানো",
            textBn = "অ্যারে আর লুপ ভালো বন্ধু। for লুপ index 0 থেকে length - 1 পর্যন্ত প্রতিটি ঘর দেখতে পারে।\n\nশুধু মান দরকার হলে enhanced for লুপ (for-each) সহজ। এটাকে পড়ো 'অ্যারের প্রতিটি সংখ্যার জন্য'।\n\nযোগফলের ট্রেস: total শুরুতে 0, তারপর 80, তারপর 145, তারপর 235।\n\nসাধারণ ভুল: i <= scores.length লেখা। এতে এমন index চাওয়া হয় যা নেই, ফলে ArrayIndexOutOfBoundsException দিয়ে প্রোগ্রাম ক্র্যাশ করে।"
        ),
        LessonPage(
            title = "Strings",
            text = "A String is text, like a necklace of characters. Each character has an index starting from 0, just like an array.\n\nUseful methods:\n- length(): how many characters\n- charAt(i): the character at position i\n- toUpperCase(): a capital version\n- substring(a, b): a slice from a up to (not including) b\n\nStrings are immutable: methods do not change the original, they return a new String. So you must save the result in a variable.",
            code = """
                String word = "Java";
                System.out.println(word.length());
                System.out.println(word.charAt(1));
                System.out.println(word.toUpperCase());
                System.out.println(word.substring(0, 2));
                // Output:
                // 4
                // a
                // JAVA
                // Ja
            """.trimIndent(),
            titleBn = "স্ট্রিং (String)",
            textBn = "String হলো লেখা, অক্ষরের মালার মতো। প্রতিটি অক্ষরের index আছে 0 থেকে শুরু, অ্যারের মতোই।\n\nদরকারি method:\n- length(): কয়টি অক্ষর\n- charAt(i): i নম্বর অবস্থানের অক্ষর\n- toUpperCase(): বড় হাতের রূপ\n- substring(a, b): a থেকে b এর আগ পর্যন্ত টুকরো\n\nString অপরিবর্তনীয় (immutable): method মূল String বদলায় না, নতুন String ফেরত দেয়। তাই ফলটি ভ্যারিয়েবলে রাখতে হবে।"
        ),
        LessonPage(
            title = "Comparing Strings and Common Mistakes",
            text = "To check whether two Strings have the same text, use equals(). Never use == for Strings. The == operator checks whether both names point to the same object, which can be false even when the words look identical.\n\nUse equalsIgnoreCase() to ignore capital letters.\n\nCommon mistakes:\n- Using == to compare Strings.\n- Forgetting that the last index is length() - 1.\n- Calling word.toUpperCase() and not saving the result.\n\nPractice idea: loop through a String and count how many times the letter 'a' appears.",
            code = """
                String a = "java";
                String b = "JAVA";
                System.out.println(a.equals(b));
                System.out.println(a.equalsIgnoreCase(b));
                // Output:
                // false
                // true
            """.trimIndent(),
            titleBn = "স্ট্রিং তুলনা ও সাধারণ ভুল",
            textBn = "দুটি String এর লেখা একই কি না দেখতে equals() ব্যবহার করো। String এর জন্য কখনো == ব্যবহার করো না। == দেখে দুটি নাম একই object কে নির্দেশ করছে কি না, যা শব্দ একরকম দেখালেও false হতে পারে।\n\nবড়-ছোট হাতের পার্থক্য উপেক্ষা করতে equalsIgnoreCase() ব্যবহার করো।\n\nসাধারণ ভুল:\n- String তুলনায় == ব্যবহার।\n- ভুলে যাওয়া যে শেষ index হলো length() - 1।\n- word.toUpperCase() ডাকা কিন্তু ফল সংরক্ষণ না করা।\n\nঅনুশীলনের আইডিয়া: একটি String এর ওপর লুপ চালিয়ে গুনো 'a' অক্ষরটি কতবার আছে।"
        )
    ),
    "Methods" to listOf(
        LessonPage(
            title = "What is a Method?",
            text = "A method is a named block of code you can run whenever you want. Think of a blender: you do not rebuild it each time, you just press the button.\n\nMethods save you from copying the same code again and again, and they give a clear name to a task.\n\nYou have already used methods: println is one. Now you will write your own.\n\nDefining a method only describes the task. Nothing happens until you call it by writing its name followed by parentheses.",
            code = """
                static void sayHello() {
                    System.out.println("Hello!");
                }

                public static void main(String[] args) {
                    sayHello();
                    sayHello();
                }
                // Output:
                // Hello!
                // Hello!
            """.trimIndent(),
            titleBn = "Method কী?",
            textBn = "Method হলো নাম দেওয়া একটি কোডের ব্লক, যা তুমি যখন খুশি চালাতে পারো। ব্লেন্ডারের কথা ভাবো: প্রতিবার সেটা নতুন করে বানাও না, শুধু বোতাম টেপো।\n\nMethod একই কোড বারবার কপি করা থেকে বাঁচায় এবং কাজটিকে একটি স্পষ্ট নাম দেয়।\n\nতুমি আগেই method ব্যবহার করেছ: println একটি method। এখন নিজে লিখবে।\n\nMethod সংজ্ঞায়িত করা মানে শুধু কাজটির বর্ণনা দেওয়া। নাম ও বন্ধনী লিখে call না করলে কিছুই ঘটে না।"
        ),
        LessonPage(
            title = "Parameters",
            text = "Parameters let a method accept input, like telling the blender which fruit to use.\n\nIn the definition you list each parameter with its type: String name. When you call the method, you pass a real value, called an argument.\n\nThe parameter is a temporary variable that exists only inside the method. Each call can use a different argument, so one method works for many cases.\n\nYou can have several parameters separated by commas, and the arguments must come in the same order.",
            code = """
                static void greet(String name, int times) {
                    for (int i = 0; i < times; i++) {
                        System.out.println("Hi " + name);
                    }
                }

                greet("Araf", 2);
                // Output:
                // Hi Araf
                // Hi Araf
            """.trimIndent(),
            titleBn = "প্যারামিটার (Parameter)",
            textBn = "প্যারামিটার দিয়ে method ইনপুট নিতে পারে, যেমন ব্লেন্ডারকে বলে দেওয়া কোন ফল ব্যবহার করবে।\n\nসংজ্ঞায় প্রতিটি প্যারামিটার টাইপসহ লেখা হয়: String name। method call করার সময় আসল মান দিতে হয়, যাকে আর্গুমেন্ট (argument) বলে।\n\nপ্যারামিটার একটি সাময়িক ভ্যারিয়েবল যা শুধু method এর ভেতরে থাকে। প্রতিবার আলাদা আর্গুমেন্ট দেওয়া যায়, তাই একটি method অনেক ক্ষেত্রে কাজ করে।\n\nকমা দিয়ে একাধিক প্যারামিটার রাখা যায়, আর আর্গুমেন্ট একই ক্রমে দিতে হবে।"
        ),
        LessonPage(
            title = "Return Values",
            text = "A method can hand back an answer using return. Instead of void (which means 'returns nothing'), you write the type of the answer.\n\nThink of a vending machine: you put in a coin (parameter) and get a snack (return value).\n\nTrace: add(3, 4) runs, a is 3, b is 4, return 7 sends 7 back to the caller, and the 7 is stored in result.\n\nThe moment return runs, the method ends. Any code after it in the same path is never reached.",
            code = """
                static int add(int a, int b) {
                    return a + b;
                }

                int result = add(3, 4);
                System.out.println(result);
                System.out.println(add(10, 5) * 2);
                // Output:
                // 7
                // 30
            """.trimIndent(),
            titleBn = "রিটার্ন ভ্যালু",
            textBn = "return দিয়ে method একটি উত্তর ফেরত দিতে পারে। void (মানে 'কিছু ফেরত দেয় না') এর জায়গায় উত্তরের টাইপ লিখতে হয়।\n\nভেন্ডিং মেশিনের কথা ভাবো: কয়েন দাও (প্যারামিটার), স্ন্যাক্স পাও (রিটার্ন ভ্যালু)।\n\nট্রেস: add(3, 4) চলে, a হয় 3, b হয় 4, return 7 কলারের কাছে 7 পাঠায়, আর সেটি result এ জমা হয়।\n\nreturn চলামাত্র method শেষ হয়ে যায়। একই পথে এর পরের কোড কখনো চলে না।"
        ),
        LessonPage(
            title = "Overloading and Common Mistakes",
            text = "Overloading means writing several methods with the same name but different parameters. Java picks the right one by looking at your arguments.\n\nCommon mistakes:\n- Forgetting return in a method that promises a value.\n- Passing arguments in the wrong order or with the wrong type.\n- Writing the method inside another method. Methods live directly inside the class.\n- Ignoring the returned value: add(2, 3); alone does nothing useful.\n\nPractice idea: write a method max(int a, int b) that returns the bigger number, then call it three times.",
            code = """
                static int area(int side) {
                    return side * side;
                }

                static int area(int w, int h) {
                    return w * h;
                }

                System.out.println(area(4));
                System.out.println(area(3, 5));
                // Output:
                // 16
                // 15
            """.trimIndent(),
            titleBn = "Overloading ও সাধারণ ভুল",
            textBn = "Overloading মানে একই নামে একাধিক method লেখা, কিন্তু প্যারামিটার আলাদা। তোমার আর্গুমেন্ট দেখে Java সঠিকটি বেছে নেয়।\n\nসাধারণ ভুল:\n- মান ফেরত দেওয়ার প্রতিশ্রুতি দিয়ে return ভুলে যাওয়া।\n- আর্গুমেন্ট ভুল ক্রমে বা ভুল টাইপে দেওয়া।\n- একটি method এর ভেতরে আরেকটি method লেখা। method সরাসরি class এর ভেতরে থাকে।\n- ফেরত আসা মান উপেক্ষা করা: শুধু add(2, 3); লিখলে কোনো কাজ হয় না।\n\nঅনুশীলনের আইডিয়া: max(int a, int b) method লেখো যা বড় সংখ্যাটি ফেরত দেয়, তারপর তিনবার call করো।"
        )
    ),
    "Classes & Inheritance" to listOf(
        LessonPage(
            title = "Classes and Objects",
            text = "A class is a blueprint. An object is a real thing built from that blueprint. A house plan is the class; each actual house is an object.\n\nA class describes two things: what data an object holds (fields) and what it can do (methods).\n\nYou build an object with the new keyword. Many objects can come from one class, and each has its own copy of the data.\n\nWe can model a Dog: it has a name, and it can bark.",
            code = """
                class Dog {
                    String name;

                    void bark() {
                        System.out.println(name + " says Woof");
                    }
                }

                Dog d = new Dog();
                d.name = "Tommy";
                d.bark();
                // Output: Tommy says Woof
            """.trimIndent(),
            titleBn = "Class ও Object",
            textBn = "class হলো নকশা (blueprint)। object হলো সেই নকশা থেকে বানানো আসল জিনিস। বাড়ির প্ল্যান হলো class; প্রতিটি আসল বাড়ি হলো object।\n\nএকটি class দুটি জিনিস বর্ণনা করে: object কী ডেটা রাখে (field) এবং কী করতে পারে (method)।\n\nnew কীওয়ার্ড দিয়ে object বানাতে হয়। একটি class থেকে অনেক object হতে পারে, প্রতিটির নিজস্ব ডেটা থাকে।\n\nচলো Dog মডেল করি: তার একটি name আছে এবং সে bark করতে পারে।"
        ),
        LessonPage(
            title = "Constructors and this",
            text = "Setting fields one by one is tedious and easy to forget. A constructor is a special method that runs automatically when you write new, so the object starts with proper values.\n\nIt has the same name as the class and no return type.\n\nInside it, this means 'the current object'. Writing this.name = name; says: put the incoming parameter into my own field.\n\nWithout this, Java would think both names are the parameter.",
            code = """
                class Dog {
                    String name;

                    Dog(String name) {
                        this.name = name;
                    }
                }

                Dog d = new Dog("Tommy");
                System.out.println(d.name);
                // Output: Tommy
            """.trimIndent(),
            titleBn = "Constructor ও this",
            textBn = "ফিল্ড একটি একটি করে সেট করা বিরক্তিকর এবং ভুলে যাওয়া সহজ। কনস্ট্রাক্টর (constructor) একটি বিশেষ method যা new লিখলেই নিজে থেকে চলে, ফলে object শুরু থেকেই সঠিক মান পায়।\n\nএর নাম class এর নামের মতোই এবং কোনো return type থাকে না।\n\nভেতরে this মানে 'বর্তমান object'। this.name = name; মানে: আসা প্যারামিটারটি আমার নিজের ফিল্ডে রাখো।\n\nthis ছাড়া Java মনে করবে দুটি নামই প্যারামিটার।"
        ),
        LessonPage(
            title = "Inheritance with extends",
            text = "Inheritance lets a new class reuse an existing class. A Puppy is a kind of Dog, and a Dog is a kind of Animal. This 'is-a' idea is the test: if it sounds right, inheritance fits.\n\nUse extends to inherit. The child class gets every field and method of the parent for free, and can add its own.\n\nThe parent is called the superclass and the child the subclass. This avoids copying the same code into many classes.",
            code = """
                class Animal {
                    void eat() {
                        System.out.println("Eating");
                    }
                }

                class Cat extends Animal {
                    void meow() {
                        System.out.println("Meow");
                    }
                }

                Cat c = new Cat();
                c.eat();
                c.meow();
                // Output:
                // Eating
                // Meow
            """.trimIndent(),
            titleBn = "extends দিয়ে Inheritance",
            textBn = "Inheritance এ নতুন class একটি বিদ্যমান class পুনরায় ব্যবহার করে। Puppy একধরনের Dog, আর Dog একধরনের Animal। এই 'is-a' ধারণাই পরীক্ষা: শুনতে ঠিক লাগলে inheritance মানানসই।\n\nউত্তরাধিকার পেতে extends ব্যবহার করো। চাইল্ড class বিনামূল্যে প্যারেন্টের সব field ও method পায়, এবং নিজের কিছু যোগও করতে পারে।\n\nপ্যারেন্টকে বলে superclass, চাইল্ডকে subclass। এতে অনেক class এ একই কোড কপি করতে হয় না।"
        ),
        LessonPage(
            title = "super, Overriding and Mistakes",
            text = "A child can replace a parent's method by writing the same method again. This is overriding. Add @Override above it so Java checks you spelled it right.\n\nUse super to reach the parent: super(name) calls the parent constructor, and super.speak() calls the parent's version.\n\nCommon mistakes:\n- Forgetting to call super(...) when the parent has a constructor with parameters.\n- Misspelling the method name, so it is not really an override.\n- Using inheritance when the relationship is not 'is-a'.\n\nPractice idea: make Bird extend Animal and override a speak method.",
            code = """
                class Animal {
                    void speak() { System.out.println("..."); }
                }

                class Dog extends Animal {
                    @Override
                    void speak() { System.out.println("Woof"); }
                }

                new Dog().speak();
                // Output: Woof
            """.trimIndent(),
            titleBn = "super, Overriding ও সাধারণ ভুল",
            textBn = "চাইল্ড একই method আবার লিখে প্যারেন্টের method বদলে দিতে পারে। একে overriding বলে। উপরে @Override লিখলে Java পরীক্ষা করে তুমি নাম ঠিক লিখেছ কি না।\n\nপ্যারেন্টকে ধরতে super ব্যবহার করো: super(name) প্যারেন্টের কনস্ট্রাক্টর call করে, আর super.speak() প্যারেন্টের সংস্করণ call করে।\n\nসাধারণ ভুল:\n- প্যারেন্টে প্যারামিটারসহ কনস্ট্রাক্টর থাকলে super(...) call ভুলে যাওয়া।\n- method এর নামে বানান ভুল, ফলে আসলে override হয় না।\n- সম্পর্ক 'is-a' না হলেও inheritance ব্যবহার করা।\n\nঅনুশীলনের আইডিয়া: Bird কে Animal থেকে extend করো এবং speak method override করো।"
        )
    ),
    "Collections & Exceptions" to listOf(
        LessonPage(
            title = "ArrayList: A Growing List",
            text = "Arrays have a fixed size. An ArrayList is like a stretchy shopping list: you can add and remove items whenever you want.\n\nYou must import it first, and you write the item type inside angle brackets: ArrayList<String> means a list of Strings.\n\nMain methods:\n- add(x): put an item at the end\n- get(i): read the item at index i\n- size(): how many items\n- remove(i): delete the item at index i\n\nIndexes start from 0, same as arrays.",
            code = """
                import java.util.ArrayList;

                ArrayList<String> fruits = new ArrayList<>();
                fruits.add("Mango");
                fruits.add("Banana");
                System.out.println(fruits.get(0));
                System.out.println(fruits.size());
                // Output:
                // Mango
                // 2
            """.trimIndent(),
            titleBn = "ArrayList: বাড়তে থাকা তালিকা",
            textBn = "অ্যারের সাইজ স্থির। ArrayList হলো টানলে বাড়ে এমন বাজারের ফর্দের মতো: যখন খুশি আইটেম যোগ বা মুছতে পারো।\n\nআগে import করতে হয়, আর অ্যাঙ্গেল ব্র্যাকেটে আইটেমের টাইপ লিখতে হয়: ArrayList<String> মানে String এর তালিকা।\n\nপ্রধান method:\n- add(x): শেষে আইটেম যোগ\n- get(i): index i এর আইটেম পড়া\n- size(): কয়টি আইটেম\n- remove(i): index i এর আইটেম মোছা\n\nইনডেক্স অ্যারের মতোই 0 থেকে শুরু।"
        ),
        LessonPage(
            title = "Looping and HashMap",
            text = "You can loop over a list with for-each, just like an array.\n\nA HashMap stores pairs: a key and a value. Think of a phone book: the name is the key, the number is the value. You look up by key, and it is fast.\n\nput(key, value) saves a pair. get(key) finds the value. If the key is missing, get returns null.\n\nKeys are unique: putting the same key again replaces the old value.",
            code = """
                import java.util.HashMap;

                HashMap<String, Integer> marks = new HashMap<>();
                marks.put("Rafi", 85);
                marks.put("Nila", 92);
                System.out.println(marks.get("Nila"));
                System.out.println(marks.containsKey("Sam"));
                // Output:
                // 92
                // false
            """.trimIndent(),
            titleBn = "লুপ ও HashMap",
            textBn = "অ্যারের মতোই for-each দিয়ে তালিকার ওপর লুপ চালানো যায়।\n\nHashMap জোড়া জোড়া জিনিস রাখে: একটি key ও একটি value। ফোনবুকের কথা ভাবো: নাম হলো key, নম্বর হলো value। key দিয়ে খুঁজলে দ্রুত পাওয়া যায়।\n\nput(key, value) একটি জোড়া সংরক্ষণ করে। get(key) value খুঁজে দেয়। key না থাকলে get null ফেরত দেয়।\n\nkey অনন্য: একই key আবার দিলে পুরনো value বদলে যায়।"
        ),
        LessonPage(
            title = "Exceptions: When Things Go Wrong",
            text = "An exception is Java's way of saying 'something went wrong while running'. For example, dividing by zero or reading a missing array index.\n\nIf you do nothing, the program crashes with an error message. Think of a fire alarm: it interrupts everything.\n\nWith try and catch you can handle the problem calmly. Code that might fail goes in try. If an exception happens, Java jumps to catch and continues the program.",
            code = """
                try {
                    int x = 10 / 0;
                    System.out.println("Not reached");
                } catch (ArithmeticException e) {
                    System.out.println("Cannot divide by zero");
                }
                System.out.println("Program continues");
                // Output:
                // Cannot divide by zero
                // Program continues
            """.trimIndent(),
            titleBn = "Exception: যখন কিছু ভুল হয়",
            textBn = "Exception হলো Java র বলার উপায় যে 'চলার সময় কিছু ভুল হয়েছে'। যেমন শূন্য দিয়ে ভাগ বা অ্যারের নেই এমন index পড়া।\n\nকিছু না করলে প্রোগ্রাম একটি এরর মেসেজ দিয়ে ক্র্যাশ করে। ফায়ার অ্যালার্মের মতো: সবকিছু থামিয়ে দেয়।\n\ntry ও catch দিয়ে শান্তভাবে সামলানো যায়। যে কোডে ভুল হতে পারে তা try তে রাখো। exception ঘটলে Java catch এ লাফ দেয় এবং প্রোগ্রাম চলতে থাকে।"
        ),
        LessonPage(
            title = "finally and Common Mistakes",
            text = "A finally block runs no matter what, whether an exception happened or not. It is perfect for cleanup, like closing a door behind you.\n\nYou can write several catch blocks for different exception types. Put the more specific type first.\n\nCommon mistakes:\n- An empty catch block that hides the problem. At least print a message.\n- Catching the wrong type, so the real exception still crashes the program.\n- Using ArrayList index equal to size(), which throws IndexOutOfBoundsException.\n\nPractice idea: ask for an index and catch the error when it is out of range.",
            code = """
                int[] nums = {1, 2, 3};
                try {
                    System.out.println(nums[5]);
                } catch (ArrayIndexOutOfBoundsException e) {
                    System.out.println("Bad index");
                } finally {
                    System.out.println("Done");
                }
                // Output:
                // Bad index
                // Done
            """.trimIndent(),
            titleBn = "finally ও সাধারণ ভুল",
            textBn = "finally ব্লক সবসময় চলে, exception হোক বা না হোক। পরিষ্কারের কাজে এটি দারুণ, যেমন বের হওয়ার সময় দরজা বন্ধ করা।\n\nভিন্ন exception এর জন্য একাধিক catch ব্লক লেখা যায়। আরও নির্দিষ্ট টাইপটি আগে রাখো।\n\nসাধারণ ভুল:\n- ফাঁকা catch ব্লক যা সমস্যা লুকিয়ে ফেলে। অন্তত একটি মেসেজ প্রিন্ট করো।\n- ভুল টাইপ ধরা, ফলে আসল exception এখনো প্রোগ্রাম ক্র্যাশ করায়।\n- ArrayList এ index কে size() এর সমান ধরা, যা IndexOutOfBoundsException দেয়।\n\nঅনুশীলনের আইডিয়া: একটি index চেয়ে নাও এবং সীমার বাইরে গেলে এরর ধরো।"
        )
    )
)
