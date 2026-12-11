package com.cracked.app

internal val PAGES_JAVA_3: Map<String, List<LessonPage>> = mapOf(
    "Collections Framework" to listOf(
        LessonPage(
            title = "Why a Framework of Collections?",
            text = "A collection is an object that holds many other objects. Java ships with a ready-made toolbox called the Collections Framework, so you do not build lists and sets from scratch.\n\nThe main three are:\n- List: ordered, duplicates allowed (a queue of students with names that may repeat)\n- Set: no duplicates (a club membership register)\n- Map: key and value pairs (a dictionary)\n\nAll live in java.util. Choosing the right one makes your code shorter and faster.",
            code = """
                import java.util.*;

                List<String> list = new ArrayList<>();
                Set<String> set = new HashSet<>();
                Map<String, Integer> map = new HashMap<>();
                System.out.println(list.size() + " " + set.size() + " " + map.size());
                // Output: 0 0 0
            """.trimIndent(),
            titleBn = "Collections Framework কেন?",
            textBn = "collection হলো এমন object যা অনেক object ধরে রাখে। Java তে Collections Framework নামে তৈরি টুলবক্স আছে, তাই list বা set গোড়া থেকে বানাতে হয় না।\n\nপ্রধান তিনটি:\n- List: ক্রমবদ্ধ, ডুপ্লিকেট চলে (ছাত্রদের লাইন যেখানে নাম একই হতে পারে)\n- Set: ডুপ্লিকেট নেই (ক্লাবের সদস্য খাতা)\n- Map: key ও value এর জোড়া (অভিধান)\n\nসব java.util এ থাকে। সঠিকটি বাছলে কোড ছোট ও দ্রুত হয়।"
        ),
        LessonPage(
            title = "List and Set in Action",
            text = "A List remembers order and keeps duplicates. A Set throws duplicates away.\n\nTrace: we add 'a', 'b' and 'a' again to both. The List now holds three items. The Set ignores the second 'a' and holds two.\n\nHashSet does not promise any order. If you want insertion order use LinkedHashSet, and for sorted order use TreeSet.\n\nUseful: contains(x) asks 'is it in there?'. It is very fast on a HashSet.",
            code = """
                List<String> list = new ArrayList<>();
                Set<String> set = new HashSet<>();
                for (String s : new String[] {"a", "b", "a"}) {
                    list.add(s);
                    set.add(s);
                }
                System.out.println(list);
                System.out.println(set.size());
                System.out.println(set.contains("b"));
                // Output:
                // [a, b, a]
                // 2
                // true
            """.trimIndent(),
            titleBn = "List ও Set এর কাজ",
            textBn = "List ক্রম মনে রাখে এবং ডুপ্লিকেট রাখে। Set ডুপ্লিকেট ফেলে দেয়।\n\nট্রেস: দুটিতেই 'a', 'b' ও আবার 'a' যোগ করি। List এ এখন তিনটি আইটেম। Set দ্বিতীয় 'a' উপেক্ষা করে, তাই দুটি আইটেম।\n\nHashSet কোনো ক্রমের নিশ্চয়তা দেয় না। ঢোকানোর ক্রম চাইলে LinkedHashSet, সাজানো ক্রম চাইলে TreeSet ব্যবহার করো।\n\nদরকারি: contains(x) জিজ্ঞেস করে 'এটি কি ভেতরে আছে?'। HashSet এ এটি খুব দ্রুত।"
        ),
        LessonPage(
            title = "Map and Iteration",
            text = "A Map links keys to values. Use it when you look things up by a label, like counting how many times each word appears.\n\ngetOrDefault(key, 0) returns the stored value, or 0 if the key is missing. That makes counting easy.\n\nTo loop over a Map use entrySet(). Each entry has getKey() and getValue().\n\nTrace: the word 'hi' appears twice, so its count goes 1, then 2.",
            code = """
                Map<String, Integer> count = new HashMap<>();
                for (String w : new String[] {"hi", "yo", "hi"}) {
                    count.put(w, count.getOrDefault(w, 0) + 1);
                }
                for (Map.Entry<String, Integer> e : count.entrySet()) {
                    System.out.println(e.getKey() + "=" + e.getValue());
                }
                // Output (order may vary):
                // yo=1
                // hi=2
            """.trimIndent(),
            titleBn = "Map ও পুনরাবৃত্তি",
            textBn = "Map, key কে value এর সঙ্গে জুড়ে দেয়। কোনো লেবেল ধরে খুঁজতে হলে এটি ব্যবহার করো, যেমন প্রতিটি শব্দ কতবার এসেছে গোনা।\n\ngetOrDefault(key, 0) সংরক্ষিত মান দেয়, key না থাকলে 0 দেয়। এতে গণনা সহজ হয়।\n\nMap এর ওপর লুপ চালাতে entrySet() ব্যবহার করো। প্রতিটি entry তে getKey() ও getValue() আছে।\n\nট্রেস: 'hi' শব্দটি দুবার আসে, তাই তার গণনা হয় 1, তারপর 2।"
        ),
        LessonPage(
            title = "Sorting and Common Mistakes",
            text = "Collections.sort(list) sorts a list in ascending order. Collections.reverse(list) flips it. Collections.max() and min() find extremes.\n\nCommon mistakes:\n- Expecting a HashMap or HashSet to keep order. It does not.\n- Changing a list while looping over it with for-each. This throws ConcurrentModificationException.\n- Using a primitive: List<int> is invalid. Use List<Integer>.\n- Getting null from map.get(key) and then using it.\n\nPractice idea: read a sentence, split it into words, and print each distinct word with its count.",
            code = """
                List<Integer> nums = new ArrayList<>();
                nums.add(30);
                nums.add(10);
                nums.add(20);
                Collections.sort(nums);
                System.out.println(nums);
                System.out.println(Collections.max(nums));
                // Output:
                // [10, 20, 30]
                // 30
            """.trimIndent(),
            titleBn = "সাজানো ও সাধারণ ভুল",
            textBn = "Collections.sort(list) তালিকা ছোট থেকে বড় সাজায়। Collections.reverse(list) উল্টে দেয়। Collections.max() ও min() সর্বোচ্চ ও সর্বনিম্ন খোঁজে।\n\nসাধারণ ভুল:\n- HashMap বা HashSet ক্রম রাখবে ভাবা। রাখে না।\n- for-each লুপ চলার সময় তালিকা বদলানো। এতে ConcurrentModificationException হয়।\n- primitive ব্যবহার: List<int> অবৈধ। List<Integer> ব্যবহার করো।\n- map.get(key) থেকে null পেয়ে সেটি ব্যবহার করা।\n\nঅনুশীলনের আইডিয়া: একটি বাক্য নিয়ে শব্দে ভাগ করো এবং প্রতিটি আলাদা শব্দ ও তার গণনা প্রিন্ট করো।"
        )
    ),
    "Exceptions in Depth" to listOf(
        LessonPage(
            title = "The Exception Family",
            text = "All errors in Java are objects, arranged in a family tree. At the top is Throwable. It has two branches: Error (serious, like running out of memory, you usually cannot fix it) and Exception (problems your program can handle).\n\nException has two kinds:\n- Checked: the compiler forces you to handle them, such as IOException.\n- Unchecked (RuntimeException): mistakes like NullPointerException or ArithmeticException.\n\nThink of checked exceptions as warnings printed on the road sign, and unchecked ones as surprises you avoid by careful driving.",
            code = """
                // Throwable
                //  |-- Error
                //  |-- Exception
                //       |-- IOException        (checked)
                //       |-- RuntimeException   (unchecked)
                //            |-- NullPointerException
                //            |-- ArithmeticException
            """.trimIndent(),
            titleBn = "Exception এর পরিবার",
            textBn = "Java র সব এরর object, এবং একটি বংশবৃক্ষে সাজানো। সবার ওপরে Throwable। এর দুটি শাখা: Error (গুরুতর, যেমন মেমরি শেষ, সাধারণত ঠিক করা যায় না) এবং Exception (যে সমস্যা প্রোগ্রাম সামলাতে পারে)।\n\nException দুই রকম:\n- Checked: কম্পাইলার সামলাতে বাধ্য করে, যেমন IOException।\n- Unchecked (RuntimeException): ভুল যেমন NullPointerException বা ArithmeticException।\n\nChecked কে রাস্তার সাইনবোর্ডের সতর্কতা ভাবো, আর unchecked হলো আকস্মিক ঘটনা যা সাবধানে চালালে এড়ানো যায়।"
        ),
        LessonPage(
            title = "throw and throws",
            text = "You can raise an exception yourself with throw. Use it when your method receives something invalid.\n\nIf a method might throw a checked exception and does not handle it, it must announce that with throws in its signature. This is like a label: 'caution, may raise an exception'.\n\nThe caller then has to use try/catch or pass the warning further up.\n\nTrace: setAge(-5) hits throw, the method stops immediately, and the catch block prints the message.",
            code = """
                static void setAge(int age) {
                    if (age < 0) {
                        throw new IllegalArgumentException("Age cannot be negative");
                    }
                    System.out.println("Age set to " + age);
                }

                try {
                    setAge(-5);
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
                // Output: Age cannot be negative
            """.trimIndent(),
            titleBn = "throw ও throws",
            textBn = "throw দিয়ে তুমি নিজেই exception তুলতে পারো। method অবৈধ কিছু পেলে এটি ব্যবহার করো।\n\nকোনো method checked exception ছুড়তে পারলে এবং নিজে না সামলালে, signature এ throws দিয়ে তা জানাতে হয়। এটি লেবেলের মতো: 'সাবধান, exception উঠতে পারে'।\n\nতখন কলারকে try/catch ব্যবহার করতে হয় বা সতর্কতা আরও ওপরে পাঠাতে হয়।\n\nট্রেস: setAge(-5) throw এ পৌঁছায়, method সঙ্গে সঙ্গে থামে, আর catch ব্লক মেসেজ প্রিন্ট করে।"
        ),
        LessonPage(
            title = "Custom Exceptions and try-with-resources",
            text = "You can create your own exception by extending Exception (checked) or RuntimeException (unchecked). A good name like InsufficientFundsException explains the problem at a glance.\n\nFor things that must be closed, like files, use try-with-resources. Put the resource in parentheses after try. Java closes it automatically, even if an error happens, so you never forget.\n\nMultiple catch blocks are checked from top to bottom, so write the specific ones before the general one.",
            code = """
                class LowBalanceException extends Exception {
                    LowBalanceException(String msg) { super(msg); }
                }

                try {
                    throw new LowBalanceException("Need more money");
                } catch (LowBalanceException e) {
                    System.out.println("Caught: " + e.getMessage());
                }
                // Output: Caught: Need more money
            """.trimIndent(),
            titleBn = "Custom Exception ও try-with-resources",
            textBn = "Exception (checked) বা RuntimeException (unchecked) extend করে নিজের exception বানানো যায়। InsufficientFundsException এর মতো ভালো নাম এক নজরে সমস্যা বোঝায়।\n\nযা বন্ধ করতে হয়, যেমন ফাইল, তার জন্য try-with-resources ব্যবহার করো। try এর পরে বন্ধনীতে resource রাখো। এরর হলেও Java নিজে বন্ধ করে দেয়, তাই ভুলে যাওয়ার সুযোগ নেই।\n\nএকাধিক catch ব্লক উপর থেকে নিচে পরীক্ষা হয়, তাই নির্দিষ্টগুলো আগে এবং সাধারণটি পরে লেখো।"
        ),
        LessonPage(
            title = "Good Habits and Common Mistakes",
            text = "Common mistakes:\n- Catching Exception everywhere and ignoring it. That hides real bugs.\n- An empty catch block. At least log the message.\n- Putting too much code in try. Keep it small.\n- Putting general catch before specific catch, which will not compile.\n- Forgetting finally or try-with-resources, leaving files open.\n\nGood habits: throw early with a clear message, catch only what you can handle, and let other errors travel upward.\n\nPractice idea: write withdraw(balance, amount) that throws IllegalArgumentException when amount is bigger than balance.",
            code = """
                try {
                    String s = null;
                    System.out.println(s.length());
                } catch (NullPointerException e) {
                    System.out.println("s was null");
                } finally {
                    System.out.println("cleanup");
                }
                // Output:
                // s was null
                // cleanup
            """.trimIndent(),
            titleBn = "ভালো অভ্যাস ও সাধারণ ভুল",
            textBn = "সাধারণ ভুল:\n- সব জায়গায় Exception ধরে উপেক্ষা করা। এতে আসল বাগ লুকায়।\n- ফাঁকা catch ব্লক। অন্তত মেসেজ লগ করো।\n- try তে অনেক বেশি কোড রাখা। ছোট রাখো।\n- নির্দিষ্ট catch এর আগে সাধারণ catch রাখা, যা কম্পাইল হবে না।\n- finally বা try-with-resources ভুলে ফাইল খোলা রেখে দেওয়া।\n\nভালো অভ্যাস: আগেই স্পষ্ট মেসেজসহ throw করো, শুধু যা সামলাতে পারো তাই ধরো, বাকি এরর ওপরে যেতে দাও।\n\nঅনুশীলনের আইডিয়া: withdraw(balance, amount) লেখো যা amount, balance এর বেশি হলে IllegalArgumentException ছোড়ে।"
        )
    ),
    "File I/O" to listOf(
        LessonPage(
            title = "Why Files?",
            text = "Variables vanish when your program ends, like writing on a whiteboard that is wiped at night. Files let you save data permanently on disk, so you can use it next time.\n\nI/O means Input and Output. Reading a file is input; writing is output.\n\nJava offers many ways. The modern and simple way uses the Files and Path classes from java.nio.file. Path points to a file location, and Files has handy methods to read and write.\n\nBecause disks can fail, file code can throw IOException, so we wrap it in try/catch.",
            code = """
                import java.nio.file.*;

                Path p = Path.of("notes.txt");
                System.out.println(p);
                System.out.println(Files.exists(p));
                // Output:
                // notes.txt
                // false   (if the file is not there yet)
            """.trimIndent(),
            titleBn = "ফাইল কেন?",
            textBn = "প্রোগ্রাম শেষ হলে ভ্যারিয়েবল মুছে যায়, রাতে মুছে ফেলা হোয়াইটবোর্ডের মতো। ফাইল ডেটা ডিস্কে স্থায়ীভাবে রাখে, যাতে পরের বার ব্যবহার করা যায়।\n\nI/O মানে Input ও Output। ফাইল পড়া হলো input, লেখা হলো output।\n\nJava তে অনেক উপায় আছে। আধুনিক ও সহজ উপায় java.nio.file এর Files ও Path class ব্যবহার করে। Path ফাইলের অবস্থান নির্দেশ করে, আর Files এ পড়া-লেখার সুবিধাজনক method আছে।\n\nডিস্ক ব্যর্থ হতে পারে বলে ফাইলের কোড IOException ছুড়তে পারে, তাই try/catch এ রাখি।"
        ),
        LessonPage(
            title = "Writing a File",
            text = "Files.writeString(path, text) creates the file if needed and writes the text. If the file already exists, it is replaced.\n\nTo add lines without erasing, give the option StandardOpenOption.APPEND. For writing many lines, Files.write(path, listOfLines) works nicely.\n\nTrace: the file is created, 'Hello file' is written, and the program prints 'Saved'. If the folder is missing or protected, IOException is thrown and the catch block runs instead.",
            code = """
                try {
                    Path p = Path.of("hello.txt");
                    Files.writeString(p, "Hello file");
                    System.out.println("Saved");
                } catch (IOException e) {
                    System.out.println("Error: " + e.getMessage());
                }
                // Output: Saved
            """.trimIndent(),
            titleBn = "ফাইলে লেখা",
            textBn = "Files.writeString(path, text) দরকার হলে ফাইল বানায় এবং লেখা লেখে। ফাইল আগে থেকে থাকলে বদলে যায়।\n\nমুছে না ফেলে লাইন যোগ করতে StandardOpenOption.APPEND অপশন দাও। অনেক লাইন লিখতে Files.write(path, লাইনের তালিকা) ভালো কাজ করে।\n\nট্রেস: ফাইল তৈরি হয়, 'Hello file' লেখা হয়, আর প্রোগ্রাম 'Saved' প্রিন্ট করে। ফোল্ডার না থাকলে বা সুরক্ষিত হলে IOException ওঠে এবং catch ব্লক চলে।"
        ),
        LessonPage(
            title = "Reading a File",
            text = "To read everything as one String use Files.readString(path). To get each line separately use Files.readAllLines(path), which gives a List of Strings.\n\nYou can then loop over the lines like any list. This is great for small files. For huge files, reading line by line with BufferedReader is better, because it does not load everything into memory at once.\n\nIf the file does not exist, a NoSuchFileException (a kind of IOException) is thrown.",
            code = """
                try {
                    List<String> lines = Files.readAllLines(Path.of("hello.txt"));
                    for (String line : lines) {
                        System.out.println("Line: " + line);
                    }
                } catch (IOException e) {
                    System.out.println("Cannot read");
                }
                // Output: Line: Hello file
            """.trimIndent(),
            titleBn = "ফাইল থেকে পড়া",
            textBn = "সবকিছু একটি String হিসেবে পড়তে Files.readString(path) ব্যবহার করো। প্রতিটি লাইন আলাদা পেতে Files.readAllLines(path) ব্যবহার করো, যা String এর List দেয়।\n\nতারপর যেকোনো তালিকার মতো লাইনগুলোর ওপর লুপ চালানো যায়। ছোট ফাইলের জন্য এটি দারুণ। বিশাল ফাইলের জন্য BufferedReader দিয়ে লাইন ধরে পড়া ভালো, কারণ এটি একবারে সব মেমরিতে নেয় না।\n\nফাইল না থাকলে NoSuchFileException (এক ধরনের IOException) ওঠে।"
        ),
        LessonPage(
            title = "Common Mistakes and Practice",
            text = "Common mistakes:\n- Forgetting to handle IOException. The compiler will refuse to build.\n- Using a wrong path. A relative path like notes.txt is resolved from the folder where the program runs.\n- Writing with writeString and being surprised that old content vanished.\n- Forgetting to close streams. Prefer try-with-resources when using readers and writers.\n- Windows paths: a backslash needs escaping, so write \"C:\\\\data\\\\a.txt\" or use forward slashes.\n\nPractice idea: write three names to a file, then read them back and print how many lines there are.",
            code = """
                try (BufferedReader br = new BufferedReader(new FileReader("hello.txt"))) {
                    String line = br.readLine();
                    System.out.println(line);
                } catch (IOException e) {
                    System.out.println("Problem");
                }
                // Output: Hello file
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলন",
            textBn = "সাধারণ ভুল:\n- IOException সামলাতে ভুলে যাওয়া। কম্পাইলার বিল্ড করতে অস্বীকার করবে।\n- ভুল path দেওয়া। notes.txt এর মতো relative path প্রোগ্রাম যেখান থেকে চলে সেই ফোল্ডার থেকে খোঁজা হয়।\n- writeString দিয়ে লিখে পুরনো লেখা হারিয়ে অবাক হওয়া।\n- stream বন্ধ করতে ভুলে যাওয়া। reader ও writer এ try-with-resources ব্যবহার করো।\n- Windows path: ব্যাকস্ল্যাশ escape করতে হয়, তাই \"C:\\\\data\\\\a.txt\" লেখো বা সামনের স্ল্যাশ ব্যবহার করো।\n\nঅনুশীলনের আইডিয়া: একটি ফাইলে তিনটি নাম লেখো, তারপর পড়ে কয়টি লাইন আছে প্রিন্ট করো।"
        )
    ),
    "Lambdas & Functional Interfaces" to listOf(
        LessonPage(
            title = "Passing Behavior Around",
            text = "Usually we pass data into methods. Sometimes we want to pass an action, such as 'sort by length' or 'print each item'. A lambda is a tiny, nameless method you can hand around like a value.\n\nSyntax: (parameters) -> result. Read the arrow as 'goes to'.\n\nx -> x * 2 means: take x and give back x times 2.\n\nBefore lambdas you needed a whole extra class for this. Now it is one short line, which makes code much cleaner.",
            code = """
                Runnable r = () -> System.out.println("Running");
                r.run();

                Comparator<String> byLen = (a, b) -> a.length() - b.length();
                System.out.println(byLen.compare("hi", "hello"));
                // Output:
                // Running
                // -3
            """.trimIndent(),
            titleBn = "আচরণ হাতবদল করা",
            textBn = "সাধারণত আমরা method এ ডেটা পাঠাই। কখনো একটি কাজ পাঠাতে চাই, যেমন 'দৈর্ঘ্য অনুযায়ী সাজাও' বা 'প্রতিটি আইটেম প্রিন্ট করো'। lambda হলো ছোট, নামহীন method যা মানের মতো হাতবদল করা যায়।\n\nগঠন: (parameters) -> result। তীরটিকে পড়ো 'যায়'।\n\nx -> x * 2 মানে: x নাও আর x গুণ 2 ফেরত দাও।\n\nlambda এর আগে এর জন্য আলাদা পুরো class লাগত। এখন এক ছোট লাইন, ফলে কোড অনেক পরিষ্কার।"
        ),
        LessonPage(
            title = "Functional Interfaces",
            text = "A lambda needs a place to live. That place is a functional interface: an interface with exactly one abstract method. The lambda becomes that method's body.\n\nJava gives ready-made ones in java.util.function:\n- Predicate<T>: takes T, returns boolean (a yes/no test)\n- Function<T, R>: takes T, returns R (a converter)\n- Consumer<T>: takes T, returns nothing (an action)\n- Supplier<T>: takes nothing, returns T (a producer)",
            code = """
                Predicate<Integer> isEven = n -> n % 2 == 0;
                Function<String, Integer> len = s -> s.length();
                Consumer<String> show = s -> System.out.println(s);

                System.out.println(isEven.test(4));
                System.out.println(len.apply("Java"));
                show.accept("Hi");
                // Output:
                // true
                // 4
                // Hi
            """.trimIndent(),
            titleBn = "Functional Interface",
            textBn = "lambda এর থাকার জায়গা দরকার। সেই জায়গা হলো functional interface: ঠিক একটি abstract method সহ interface। lambda সেই method এর বডি হয়ে যায়।\n\nJava র java.util.function এ তৈরি কিছু আছে:\n- Predicate<T>: T নেয়, boolean দেয় (হ্যাঁ/না পরীক্ষা)\n- Function<T, R>: T নেয়, R দেয় (রূপান্তরকারী)\n- Consumer<T>: T নেয়, কিছু ফেরত দেয় না (একটি কাজ)\n- Supplier<T>: কিছু নেয় না, T দেয় (উৎপাদক)"
        ),
        LessonPage(
            title = "Lambdas in Everyday Code",
            text = "Lambdas shine with collections. list.forEach(...) runs an action on every item. list.removeIf(...) deletes items that pass a test. list.sort(...) sorts with your own rule.\n\nA method reference is a shortcut when the lambda only calls one method: System.out::println means the same as x -> System.out.println(x).\n\nTrace: the list is [3, 1, 2]. sort with (a, b) -> a - b arranges it ascending as [1, 2, 3]; forEach then prints each on its own line.",
            code = """
                List<Integer> nums = new ArrayList<>(List.of(3, 1, 2));
                nums.sort((a, b) -> a - b);
                nums.removeIf(n -> n == 2);
                nums.forEach(System.out::println);
                // Output:
                // 1
                // 3
            """.trimIndent(),
            titleBn = "দৈনন্দিন কোডে lambda",
            textBn = "collection এর সঙ্গে lambda দারুণ। list.forEach(...) প্রতিটি আইটেমে একটি কাজ চালায়। list.removeIf(...) পরীক্ষায় পাস করা আইটেম মোছে। list.sort(...) তোমার নিজের নিয়মে সাজায়।\n\nlambda শুধু একটি method ডাকলে method reference শর্টকাট: System.out::println মানে x -> System.out.println(x) এর সমান।\n\nট্রেস: তালিকা [3, 1, 2]। (a, b) -> a - b দিয়ে sort করলে [1, 2, 3] হয়; তারপর forEach প্রতিটি আলাদা লাইনে প্রিন্ট করে।"
        ),
        LessonPage(
            title = "Common Mistakes and Practice",
            text = "Common mistakes:\n- Using a lambda where the interface has more than one abstract method. It must be a functional interface.\n- Changing a local variable from inside a lambda. Captured variables must be final or effectively final.\n- Mixing up Predicate (returns boolean) and Function (returns any type).\n- Writing very long lambdas. If it grows past a few lines, move it into a normal method.\n- Forgetting braces and return when the body has several statements.\n\nPractice idea: from a list of names, use removeIf to drop names shorter than 4 letters, then forEach to print the rest.",
            code = """
                Function<Integer, Integer> square = x -> {
                    int result = x * x;
                    return result;
                };
                System.out.println(square.apply(5));

                int base = 10;
                // base = 20;  // Error if used inside a lambda
                Supplier<Integer> s = () -> base + 1;
                System.out.println(s.get());
                // Output:
                // 25
                // 11
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলন",
            textBn = "সাধারণ ভুল:\n- একাধিক abstract method আছে এমন interface এ lambda ব্যবহার। এটি functional interface হতে হবে।\n- lambda এর ভেতর থেকে লোকাল ভ্যারিয়েবল বদলানো। ধরা ভ্যারিয়েবল final বা effectively final হতে হয়।\n- Predicate (boolean দেয়) ও Function (যেকোনো টাইপ দেয়) গুলিয়ে ফেলা।\n- খুব লম্বা lambda লেখা। কয়েক লাইনের বেশি হলে সাধারণ method এ সরাও।\n- বডিতে একাধিক স্টেটমেন্ট থাকলে ব্রেস ও return ভুলে যাওয়া।\n\nঅনুশীলনের আইডিয়া: নামের তালিকা থেকে removeIf দিয়ে ৪ অক্ষরের ছোট নাম বাদ দাও, তারপর forEach দিয়ে বাকিগুলো প্রিন্ট করো।"
        )
    ),
    "Streams API" to listOf(
        LessonPage(
            title = "What is a Stream?",
            text = "A stream is a conveyor belt of items. You place data on the belt (from a list), then send it through stations that filter, change or count it, and finally collect the result.\n\nA stream does not store data and does not change the original list. It describes a pipeline of steps.\n\nEvery pipeline has three parts:\n1. Source: list.stream()\n2. Intermediate steps: filter, map, sorted\n3. Terminal step: collect, count, forEach, sum\n\nNothing runs until the terminal step is reached.",
            code = """
                List<Integer> nums = List.of(1, 2, 3, 4, 5, 6);
                long count = nums.stream()
                                 .filter(n -> n % 2 == 0)
                                 .count();
                System.out.println(count);
                // Output: 3
            """.trimIndent(),
            titleBn = "Stream কী?",
            textBn = "stream হলো আইটেমের কনভেয়ার বেল্ট। তুমি ডেটা (তালিকা থেকে) বেল্টে রাখো, তারপর এমন স্টেশনের মধ্য দিয়ে পাঠাও যা ছাঁকে, বদলায় বা গোনে, আর শেষে ফল সংগ্রহ করো।\n\nstream ডেটা জমা রাখে না এবং মূল তালিকা বদলায় না। এটি ধাপের একটি পাইপলাইন বর্ণনা করে।\n\nপ্রতিটি পাইপলাইনে তিনটি অংশ:\n১. উৎস (Source): list.stream()\n২. মাঝের ধাপ: filter, map, sorted\n৩. শেষ ধাপ (Terminal): collect, count, forEach, sum\n\nশেষ ধাপে না পৌঁছানো পর্যন্ত কিছুই চলে না।"
        ),
        LessonPage(
            title = "filter and map",
            text = "filter keeps only items that pass a test (a Predicate). map converts each item into something else (a Function).\n\nTrace with [1, 2, 3, 4]:\n- filter even keeps [2, 4]\n- map n * n turns them into [4, 16]\n- collect gathers the result into a new List\n\nThe original list is untouched. Use toList() (Java 16+) or collect(Collectors.toList()) to finish.",
            code = """
                List<Integer> nums = List.of(1, 2, 3, 4);
                List<Integer> result = nums.stream()
                        .filter(n -> n % 2 == 0)
                        .map(n -> n * n)
                        .toList();
                System.out.println(result);
                System.out.println(nums);
                // Output:
                // [4, 16]
                // [1, 2, 3, 4]
            """.trimIndent(),
            titleBn = "filter ও map",
            textBn = "filter শুধু পরীক্ষায় পাস করা আইটেম রাখে (Predicate)। map প্রতিটি আইটেমকে অন্য কিছুতে বদলায় (Function)।\n\n[1, 2, 3, 4] দিয়ে ট্রেস:\n- জোড় filter করলে থাকে [2, 4]\n- map n * n করলে হয় [4, 16]\n- collect ফলটি একটি নতুন List এ জমা করে\n\nমূল তালিকা অক্ষত থাকে। শেষ করতে toList() (Java 16+) বা collect(Collectors.toList()) ব্যবহার করো।"
        ),
        LessonPage(
            title = "Sorting, Counting and Reducing",
            text = "More useful steps:\n- sorted(): puts items in order\n- distinct(): removes duplicates\n- limit(n): takes the first n items\n- mapToInt(...).sum(): adds numbers\n- anyMatch / allMatch: yes/no questions about items\n\nThe example sorts names by length, takes two, and joins them into one String with Collectors.joining. Read the chain from top to bottom like a recipe.",
            code = """
                List<String> names = List.of("Rafi", "Al", "Nila", "Sam");
                String out = names.stream()
                        .sorted((a, b) -> a.length() - b.length())
                        .limit(2)
                        .collect(Collectors.joining(", "));
                System.out.println(out);
                int total = List.of(5, 10, 15).stream().mapToInt(n -> n).sum();
                System.out.println(total);
                // Output:
                // Al, Sam
                // 30
            """.trimIndent(),
            titleBn = "সাজানো, গোনা ও যোগ করা",
            textBn = "আরও কিছু কাজের ধাপ:\n- sorted(): আইটেম ক্রমে সাজায়\n- distinct(): ডুপ্লিকেট সরায়\n- limit(n): প্রথম n টি আইটেম নেয়\n- mapToInt(...).sum(): সংখ্যা যোগ করে\n- anyMatch / allMatch: আইটেম নিয়ে হ্যাঁ/না প্রশ্ন\n\nউদাহরণে নামগুলো দৈর্ঘ্য অনুযায়ী সাজিয়ে দুটি নিয়ে Collectors.joining দিয়ে একটি String এ জোড়া হয়েছে। রেসিপির মতো চেইনটি উপর থেকে নিচে পড়ো।"
        ),
        LessonPage(
            title = "Common Mistakes and Practice",
            text = "Common mistakes:\n- Forgetting the terminal step. Without it, nothing happens at all.\n- Reusing a stream. A stream can be used only once; making a second use throws IllegalStateException.\n- Expecting the original list to change. Streams give a new result.\n- Changing outside variables inside lambdas. Keep steps free of side effects.\n- Using streams for tiny tasks where a simple loop is clearer.\n\nPractice idea: from a list of numbers, print the sum of the squares of only the odd ones.",
            code = """
                List<Integer> nums = List.of(1, 2, 3, 4, 5);
                int sum = nums.stream()
                        .filter(n -> n % 2 == 1)
                        .mapToInt(n -> n * n)
                        .sum();
                System.out.println(sum);
                // Output: 35   (1 + 9 + 25)
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও অনুশীলন",
            textBn = "সাধারণ ভুল:\n- শেষ ধাপ ভুলে যাওয়া। এটি ছাড়া কিছুই ঘটে না।\n- stream পুনরায় ব্যবহার। একটি stream একবারই ব্যবহার করা যায়; দ্বিতীয়বার করলে IllegalStateException হয়।\n- মূল তালিকা বদলাবে আশা করা। stream নতুন ফল দেয়।\n- lambda এর ভেতরে বাইরের ভ্যারিয়েবল বদলানো। ধাপগুলো পার্শ্বপ্রতিক্রিয়া মুক্ত রাখো।\n- ছোট কাজে stream ব্যবহার করা যেখানে সাধারণ লুপ বেশি স্পষ্ট।\n\nঅনুশীলনের আইডিয়া: সংখ্যার তালিকা থেকে শুধু বিজোড় সংখ্যাগুলোর বর্গের যোগফল প্রিন্ট করো।"
        )
    ),
    "Concurrency" to listOf(
        LessonPage(
            title = "Doing Many Things at Once",
            text = "Concurrency means making progress on several tasks at the same time. Picture a kitchen: one cook can boil rice while another fries fish. Both finish sooner than a single cook doing everything in order.\n\nIn Java each worker is a thread. Every program already has one thread, the main thread. You can start more to do slow jobs, like downloading a file, without freezing everything else.\n\nThat is why apps stay responsive while loading data in the background.",
            code = """
                Thread t = new Thread(() -> {
                    System.out.println("Hello from another thread");
                });
                t.start();
                System.out.println("Hello from main");
                // Output (order can vary):
                // Hello from main
                // Hello from another thread
            """.trimIndent(),
            titleBn = "একসঙ্গে অনেক কাজ",
            textBn = "Concurrency মানে একসঙ্গে কয়েকটি কাজে অগ্রগতি করা। রান্নাঘরের কথা ভাবো: একজন বাবুর্চি ভাত ফোটায়, আরেকজন মাছ ভাজে। একজনের সব কাজ ক্রমে করার চেয়ে দুজনেই আগে শেষ করে।\n\nJava তে প্রতিটি কর্মী হলো thread। প্রতিটি প্রোগ্রামে আগেই একটি thread আছে, main thread। ধীর কাজ, যেমন ফাইল ডাউনলোড, করতে আরও thread চালু করা যায় যাতে বাকি সব আটকে না যায়।\n\nএজন্যই অ্যাপ ব্যাকগ্রাউন্ডে ডেটা লোড করার সময়ও সাড়া দেয়।"
        ),
        LessonPage(
            title = "Starting and Joining Threads",
            text = "Create a Thread, give it a task (a lambda), then call start(). Calling run() directly is a mistake: it runs on the current thread and nothing new starts.\n\nBecause threads run independently, main may finish first. Call join() to wait until a thread has completed.\n\nsleep(ms) pauses a thread for some milliseconds, and it can throw InterruptedException, so wrap it in try/catch.\n\nTrace: main starts t, then join() makes main wait. After t finishes, main prints 'Done'.",
            code = """
                Thread t = new Thread(() -> {
                    System.out.println("Working...");
                });
                t.start();
                try {
                    t.join();
                } catch (InterruptedException e) {
                    System.out.println("Interrupted");
                }
                System.out.println("Done");
                // Output:
                // Working...
                // Done
            """.trimIndent(),
            titleBn = "Thread চালু করা ও join করা",
            textBn = "একটি Thread বানাও, তাকে কাজ (lambda) দাও, তারপর start() ডাকো। সরাসরি run() ডাকা ভুল: এটি বর্তমান thread এই চলে, নতুন কিছু শুরু হয় না।\n\nthread গুলো স্বাধীনভাবে চলে, তাই main আগে শেষ হয়ে যেতে পারে। কোনো thread শেষ হওয়া পর্যন্ত অপেক্ষা করতে join() ডাকো।\n\nsleep(ms) কয়েক মিলিসেকেন্ড thread থামায়, এবং এটি InterruptedException ছুড়তে পারে, তাই try/catch এ রাখো।\n\nট্রেস: main, t চালু করে, তারপর join() main কে অপেক্ষা করায়। t শেষ হলে main 'Done' প্রিন্ট করে।"
        ),
        LessonPage(
            title = "Race Conditions and synchronized",
            text = "Danger appears when two threads change the same variable. count++ looks like one step but is really three: read, add, write. Two threads can read the same old value and one update gets lost. This is a race condition, like two people editing the same paper at once.\n\nThe fix is synchronized. Only one thread at a time may enter a synchronized method, like a single-person bathroom with a lock.\n\nWith the lock, two threads adding 1000 each always give exactly 2000.",
            code = """
                class Counter {
                    private int count = 0;

                    synchronized void increment() {
                        count++;
                    }

                    int get() { return count; }
                }
                // Two threads call increment() 1000 times each.
                // get() -> 2000 every time
            """.trimIndent(),
            titleBn = "Race Condition ও synchronized",
            textBn = "বিপদ আসে যখন দুটি thread একই ভ্যারিয়েবল বদলায়। count++ একটি ধাপ মনে হয় কিন্তু আসলে তিনটি: পড়া, যোগ, লেখা। দুটি thread একই পুরনো মান পড়তে পারে এবং একটি আপডেট হারিয়ে যায়। একে race condition বলে, যেন দুজন একই কাগজে একসঙ্গে লিখছে।\n\nসমাধান হলো synchronized। একসময়ে শুধু একটি thread synchronized method এ ঢুকতে পারে, তালা দেওয়া একজনের বাথরুমের মতো।\n\nতালা থাকলে দুটি thread প্রতিটি ১০০০ বার যোগ করলে ফল সবসময় ঠিক ২০০০ হয়।"
        ),
        LessonPage(
            title = "Executors and Common Mistakes",
            text = "Creating threads by hand gets messy. An ExecutorService manages a pool of workers for you: you submit tasks, and the pool runs them. It is like a restaurant where waiters pick up orders instead of hiring a new waiter for each customer.\n\nAlways call shutdown() when finished, or the program may never exit.\n\nCommon mistakes:\n- Calling run() instead of start().\n- Sharing a variable between threads without protection.\n- Forgetting shutdown() on an executor.\n- Deadlock: two threads each waiting for the other's lock forever.\n\nPractice idea: submit three tasks that each print their number, then shut the executor down.",
            code = """
                ExecutorService pool = Executors.newFixedThreadPool(2);
                for (int i = 1; i <= 3; i++) {
                    int id = i;
                    pool.submit(() -> System.out.println("Task " + id));
                }
                pool.shutdown();
                // Output (order may vary):
                // Task 1
                // Task 2
                // Task 3
            """.trimIndent(),
            titleBn = "Executor ও সাধারণ ভুল",
            textBn = "হাতে হাতে thread বানানো অগোছালো হয়ে যায়। ExecutorService তোমার জন্য কর্মীদের একটি পুল সামলায়: তুমি কাজ জমা দাও, পুল সেগুলো চালায়। এটি এমন রেস্টুরেন্টের মতো যেখানে ওয়েটাররা অর্ডার তুলে নেয়, প্রতিটি গ্রাহকের জন্য নতুন ওয়েটার নিয়োগ হয় না।\n\nশেষে সবসময় shutdown() ডাকো, নইলে প্রোগ্রাম হয়তো কখনো বন্ধ হবে না।\n\nসাধারণ ভুল:\n- start() এর বদলে run() ডাকা।\n- সুরক্ষা ছাড়া thread গুলোর মধ্যে ভ্যারিয়েবল ভাগ করা।\n- executor এ shutdown() ভুলে যাওয়া।\n- Deadlock: দুটি thread চিরকাল একে অপরের তালার জন্য অপেক্ষা করছে।\n\nঅনুশীলনের আইডিয়া: তিনটি কাজ জমা দাও যারা নিজের নম্বর প্রিন্ট করে, তারপর executor বন্ধ করো।"
        )
    )
)
