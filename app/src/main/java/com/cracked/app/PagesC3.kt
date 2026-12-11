package com.cracked.app

internal val PAGES_C_3: Map<String, List<LessonPage>> = mapOf(
    "Structures" to listOf(
        LessonPage(
            title = "What is a structure?",
            text = "An array holds many values of the same type. But what if you want to describe one student with a name, an age and marks? These are different types. A structure (struct) lets you bundle different variables into one package.\n\nThink of a student ID card: one card, many fields (name, age, marks). The struct is the blank card design, and each real card is a variable made from it.\n\nYou first describe the design with struct, then create variables of that type. You reach each field with a dot.\n\nOutput:\nMia is 19",
            code = """
            #include <stdio.h>

            struct Student {
                char name[20];
                int age;
            };

            int main(void) {
                struct Student s = {"Mia", 19};
                printf("%s is %d\n", s.name, s.age);
                return 0;
            }
            """.trimIndent(),
            titleBn = "স্ট্রাকচার (structure) কী?",
            textBn = "অ্যারে একই টাইপের অনেক মান রাখে। কিন্তু একজন ছাত্রের নাম, বয়স আর নম্বর একসাথে রাখতে চাইলে? এগুলো আলাদা টাইপ। স্ট্রাকচার (struct) আলাদা আলাদা ভ্যারিয়েবলকে একটা প্যাকেজে জোড়া লাগায়।\n\nভাবো ছাত্রের আইডি কার্ড: একটা কার্ডে অনেক ঘর (নাম, বয়স, নম্বর)। struct হলো কার্ডের খালি নকশা, আর প্রতিটা আসল কার্ড হলো সেই নকশায় বানানো ভ্যারিয়েবল।\n\nআগে struct দিয়ে নকশা বর্ণনা করো, তারপর সেই টাইপের ভ্যারিয়েবল বানাও। প্রতিটা ঘরে ডট (.) দিয়ে পৌঁছাতে হয়।\n\nআউটপুট:\nMia is 19"
        ),
        LessonPage(
            title = "Using and changing fields",
            text = "Each field behaves like a normal variable. You can read it, assign to it, or pass it to printf.\n\nYou can create many variables from the same struct, and each one has its own separate copy of the fields. Changing one card does not change another.\n\nYou can also shorten the typing with typedef, which gives the struct a nicer name so you can write Point instead of struct Point.\n\nTrace:\n1. a starts as (1, 2) and b is (5, 6).\n2. a.x = 10 changes only a.\n3. b is untouched.\n\nOutput:\na = (10, 2)\nb = (5, 6)",
            code = """
            #include <stdio.h>
            typedef struct {
                int x;
                int y;
            } Point;
            int main(void) {
                Point a = {1, 2}, b = {5, 6};
                a.x = 10;
                printf("a = (%d, %d)\n", a.x, a.y);
                printf("b = (%d, %d)\n", b.x, b.y);
                return 0;
            }
            """.trimIndent(),
            titleBn = "ঘর ব্যবহার ও বদলানো",
            textBn = "প্রতিটা ঘর সাধারণ ভ্যারিয়েবলের মতোই কাজ করে। পড়া যায়, মান দেওয়া যায়, printf-এ দেওয়া যায়।\n\nএকই struct থেকে অনেক ভ্যারিয়েবল বানানো যায়, আর প্রতিটার ঘরগুলোর নিজস্ব আলাদা কপি থাকে। একটা কার্ড বদলালে অন্যটা বদলায় না।\n\ntypedef দিয়ে লেখা ছোট করা যায়। এতে struct-কে সুন্দর নাম দেওয়া হয়, তাই struct Point-এর বদলে শুধু Point লেখা যায়।\n\nধাপে ধাপে:\n1. a শুরুতে (1, 2), আর b হলো (5, 6)।\n2. a.x = 10 শুধু a বদলায়।\n3. b অক্ষত থাকে।\n\nআউটপুট:\na = (10, 2)\nb = (5, 6)"
        ),
        LessonPage(
            title = "Arrays of structures and pointers to structures",
            text = "Real programs often keep a list of records, so you can make an array of structs, like a class register. Use a loop and a dot to visit each record.\n\nWhen you have a pointer to a struct, use the arrow -> to reach a field. p->age is just a short way of writing (*p).age.\n\nFunctions get a copy of a struct, which can be big. Passing a pointer is faster and also lets the function change the original.\n\nOutput:\nAna 20\nBo 22\nAge is now 21",
            code = """
            #include <stdio.h>
            struct P { char n[10]; int age; };
            int main(void) {
                struct P list[2] = {{"Ana", 20}, {"Bo", 22}};
                for (int i = 0; i < 2; i++)
                    printf("%s %d\n", list[i].n, list[i].age);
                struct P *p = &list[0];
                p->age = 21;
                printf("Age is now %d\n", list[0].age);
                return 0;
            }
            """.trimIndent(),
            titleBn = "স্ট্রাকচারের অ্যারে ও স্ট্রাকচারের পয়েন্টার",
            textBn = "আসল প্রোগ্রামে প্রায়ই রেকর্ডের তালিকা রাখতে হয়, তাই struct-এর অ্যারে বানানো যায়, যেমন ক্লাসের হাজিরা খাতা। প্রতিটা রেকর্ডে যেতে লুপ ও ডট ব্যবহার করো।\n\nstruct-এর পয়েন্টার থাকলে ঘরে পৌঁছাতে তীর (->) ব্যবহার করো। p->age হলো (*p).age লেখার ছোট রূপ।\n\nফাংশন struct-এর কপি পায়, যা বড় হতে পারে। পয়েন্টার পাঠালে দ্রুত হয় আর ফাংশন আসলটাও বদলাতে পারে।\n\nআউটপুট:\nAna 20\nBo 22\nAge is now 21"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Typical errors:\n\n1. Forgetting the semicolon after the closing brace of a struct definition.\n2. Using -> on a normal variable, or . on a pointer. Dot for a variable, arrow for a pointer.\n3. Trying to assign a text with s.name = \"Mia\". A char array must be filled with strcpy.\n4. Comparing two structs with ==. It is not allowed. Compare field by field.\n\nHere strcpy fills the name properly.\n\nOutput:\nLeo\n\nRecap: a struct bundles different fields into one type, a dot reaches a field, an arrow reaches a field through a pointer, and typedef gives it a short name.",
            code = """
            #include <stdio.h>
            #include <string.h>

            struct S { char name[10]; };

            int main(void) {
                struct S s;
                strcpy(s.name, "Leo");
                printf("%s\n", s.name);
                return 0;
            }
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সারকথা",
            textBn = "সাধারণ ভুল:\n\n1. struct সংজ্ঞার শেষ ব্রেসের পরে সেমিকোলন ভুলে যাওয়া।\n2. সাধারণ ভ্যারিয়েবলে -> বা পয়েন্টারে . ব্যবহার। ভ্যারিয়েবলে ডট, পয়েন্টারে তীর।\n3. s.name = \"Mia\" দিয়ে লেখা বসানোর চেষ্টা। char অ্যারেতে strcpy দিয়ে ভরতে হয়।\n4. দুটো struct == দিয়ে তুলনা করা। এটা অনুমোদিত নয়। ঘর ধরে ধরে তুলনা করো।\n\nএখানে strcpy ঠিকভাবে নাম ভরে।\n\nআউটপুট:\nLeo\n\nসারকথা: struct আলাদা ঘরগুলোকে এক টাইপে জোড়ে, ডট ঘরে পৌঁছায়, তীর পয়েন্টার দিয়ে ঘরে পৌঁছায়, আর typedef ছোট নাম দেয়।"
        )
    ),
    "Dynamic Memory" to listOf(
        LessonPage(
            title = "Why dynamic memory?",
            text = "With a normal array like int a[5] you must decide the size while writing the program. But what if you only learn the size when the program runs, for example how many students the user wants to enter?\n\nDynamic memory means asking the computer for memory while the program is running. Think of a restaurant: a fixed array is a table booked in advance for exactly 5 people. Dynamic memory is telling the host \"we are n people\" when you arrive and getting a table of the right size.\n\nThe function malloc(bytes) asks for a block and returns its address, which you keep in a pointer. sizeof tells how many bytes one item needs.\n\nOutput:\n5 10 15",
            code = """
            #include <stdio.h>
            #include <stdlib.h>

            int main(void) {
                int *a = malloc(3 * sizeof(int));
                for (int i = 0; i < 3; i++) a[i] = (i + 1) * 5;
                printf("%d %d %d\n", a[0], a[1], a[2]);
                free(a);
                return 0;
            }
            """.trimIndent(),
            titleBn = "ডাইনামিক মেমরি কেন?",
            textBn = "int a[5]-এর মতো সাধারণ অ্যারেতে প্রোগ্রাম লেখার সময়ই আকার ঠিক করতে হয়। কিন্তু আকার যদি প্রোগ্রাম চলার সময়ই জানা যায়, যেমন ব্যবহারকারী কতজন ছাত্রের তথ্য দেবে?\n\nডাইনামিক মেমরি মানে প্রোগ্রাম চলার সময় কম্পিউটারের কাছে মেমরি চাওয়া। ভাবো রেস্তোরাঁ: নির্দিষ্ট অ্যারে হলো ঠিক 5 জনের জন্য আগে থেকে বুক করা টেবিল। ডাইনামিক মেমরি হলো পৌঁছে বলা \"আমরা n জন\" আর সঠিক মাপের টেবিল পাওয়া।\n\nmalloc(bytes) ফাংশন একটা ব্লক চায় আর তার ঠিকানা ফেরত দেয়, যা পয়েন্টারে রাখতে হয়। sizeof বলে একটা আইটেমে কত বাইট লাগে।\n\nআউটপুট:\n5 10 15"
        ),
        LessonPage(
            title = "malloc, free and checking for NULL",
            text = "Three rules to remember:\n\n1. malloc can fail. When the computer has no memory left it returns NULL, so always check before using the pointer.\n2. Memory from malloc is not cleared, it holds garbage. (calloc gives zeros.)\n3. When you finish, give the memory back with free(p). Forgetting this is a memory leak: like borrowing library books and never returning them. Small leaks in a long-running program eventually fill the memory.\n\nThe bytes needed = number of items * sizeof(type).\n\nOutput:\nSum = 6",
            code = """
            #include <stdio.h>
            #include <stdlib.h>

            int main(void) {
                int n = 3;
                int *a = calloc(n, sizeof(int));
                if (a == NULL) return 1;
                for (int i = 0; i < n; i++) a[i] = i + 1;
                printf("Sum = %d\n", a[0] + a[1] + a[2]);
                free(a);
                return 0;
            }
            """.trimIndent(),
            titleBn = "malloc, free এবং NULL যাচাই",
            textBn = "তিনটা নিয়ম মনে রাখো:\n\n1. malloc ব্যর্থ হতে পারে। মেমরি না থাকলে সে NULL ফেরত দেয়, তাই পয়েন্টার ব্যবহারের আগে সবসময় যাচাই করো।\n2. malloc-এর মেমরি পরিষ্কার থাকে না, আজেবাজে মান থাকে। (calloc শূন্য ভরে দেয়।)\n3. কাজ শেষে free(p) দিয়ে মেমরি ফেরত দাও। ভুলে গেলে হয় মেমরি লিক (memory leak): লাইব্রেরির বই ধার নিয়ে আর ফেরত না দেওয়ার মতো। অনেকক্ষণ চলা প্রোগ্রামে ছোট লিকও শেষে মেমরি ভরে ফেলে।\n\nদরকারি বাইট = আইটেমের সংখ্যা * sizeof(টাইপ)।\n\nআউটপুট:\nSum = 6"
        ),
        LessonPage(
            title = "Resizing with realloc",
            text = "What if you need more room later, like a notebook that fills up? realloc(p, newBytes) tries to enlarge (or shrink) the block, keeping the old contents, and returns the address of the resized block, which may be a different place.\n\nSo always store the result in a pointer, and ideally check it for NULL.\n\nTrace:\n1. Start with 2 items: 1, 2.\n2. realloc grows to 4 items. The first two are still 1, 2.\n3. We fill the new items with 3 and 4.\n\nOutput:\n1 2 3 4",
            code = """
            #include <stdio.h>
            #include <stdlib.h>
            int main(void) {
                int *a = malloc(2 * sizeof(int));
                a[0] = 1; a[1] = 2;
                a = realloc(a, 4 * sizeof(int));
                a[2] = 3; a[3] = 4;
                for (int i = 0; i < 4; i++) printf("%d ", a[i]);
                printf("\n");
                free(a);
                return 0;
            }
            """.trimIndent(),
            titleBn = "realloc দিয়ে আকার বদলানো",
            textBn = "পরে আরও জায়গা লাগলে? যেমন খাতার পাতা ফুরিয়ে গেলে। realloc(p, newBytes) ব্লক বড় (বা ছোট) করার চেষ্টা করে, পুরোনো মান রেখে দেয়, আর নতুন ব্লকের ঠিকানা ফেরত দেয়, যা অন্য জায়গাও হতে পারে।\n\nতাই ফলটা সবসময় পয়েন্টারে রাখো, আর সম্ভব হলে NULL যাচাই করো।\n\nধাপে ধাপে:\n1. শুরুতে 2টা আইটেম: 1, 2।\n2. realloc বাড়িয়ে 4টা করে। প্রথম দুটো এখনও 1, 2।\n3. নতুন আইটেমে 3 ও 4 ভরি।\n\nআউটপুট:\n1 2 3 4"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "The classic dynamic memory bugs:\n\n1. Forgetting free: a memory leak.\n2. Using memory after free: the pointer is dangling, the data may be gone. Good habit: set p = NULL after free(p).\n3. Calling free twice on the same pointer, which can crash.\n4. Not checking whether malloc returned NULL.\n5. Allocating too few bytes, for example malloc(n) instead of malloc(n * sizeof(int)).\n\nThe safe pattern is: allocate, check, use, free, set to NULL.\n\nOutput:\nFreed and cleared\n\nRecap: malloc or calloc asks for memory at run time, realloc resizes it, free returns it, and every malloc needs a matching free.",
            code = """
            #include <stdio.h>
            #include <stdlib.h>

            int main(void) {
                int *p = malloc(sizeof(int));
                if (p == NULL) return 1;
                *p = 42;
                free(p);
                p = NULL;
                printf("Freed and cleared\n");
                return 0;
            }
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সারকথা",
            textBn = "ডাইনামিক মেমরির পরিচিত বাগ:\n\n1. free ভুলে যাওয়া: মেমরি লিক।\n2. free করার পরে মেমরি ব্যবহার: পয়েন্টার ঝুলে থাকে (dangling), ডেটা চলে যেতে পারে। ভালো অভ্যাস: free(p)-এর পর p = NULL করো।\n3. একই পয়েন্টারে দুবার free করা, এতে ক্র্যাশ হতে পারে।\n4. malloc NULL ফেরত দিয়েছে কি না যাচাই না করা।\n5. কম বাইট চাওয়া, যেমন malloc(n * sizeof(int))-এর বদলে malloc(n)।\n\nনিরাপদ ধরন: চাও, যাচাই করো, ব্যবহার করো, free করো, NULL বসাও।\n\nআউটপুট:\nFreed and cleared\n\nসারকথা: malloc বা calloc চলার সময় মেমরি চায়, realloc আকার বদলায়, free ফেরত দেয়, আর প্রতিটা malloc-এর একটা free থাকতে হবে।"
        )
    ),
    "File Handling" to listOf(
        LessonPage(
            title = "Why files?",
            text = "Variables vanish when the program ends. If you want data to survive, for example saving scores, you must put it in a file on the disk, like writing in a notebook instead of just remembering.\n\nWorking with a file in C follows three steps, like using a book:\n1. Open it with fopen (get a FILE pointer)\n2. Read or write\n3. Close it with fclose\n\nfopen takes the file name and a mode: \"w\" write (creates or erases), \"r\" read, \"a\" append (adds at the end).\n\nThis program writes a file called demo.txt. Nothing appears on the screen.\n\nOutput:\n(file demo.txt now contains: Hello file)",
            code = """
            #include <stdio.h>

            int main(void) {
                FILE *f = fopen("demo.txt", "w");
                if (f == NULL) {
                    printf("Cannot open\n");
                    return 1;
                }
                fprintf(f, "Hello file\n");
                fclose(f);
                return 0;
            }
            """.trimIndent(),
            titleBn = "ফাইল কেন?",
            textBn = "প্রোগ্রাম শেষ হলে ভ্যারিয়েবল হারিয়ে যায়। তথ্য টিকিয়ে রাখতে চাইলে, যেমন স্কোর সেভ করতে, ডিস্কের ফাইলে রাখতে হয়, যেন শুধু মনে না রেখে খাতায় লিখে রাখা।\n\nC-তে ফাইলের কাজ তিন ধাপে, বই ব্যবহারের মতো:\n1. fopen দিয়ে খোলো (একটা FILE পয়েন্টার পাও)\n2. পড়ো বা লেখো\n3. fclose দিয়ে বন্ধ করো\n\nfopen ফাইলের নাম আর একটা মোড নেয়: \"w\" লেখা (নতুন বানায় বা মুছে ফেলে), \"r\" পড়া, \"a\" যোগ করা (শেষে জুড়ে)।\n\nএই প্রোগ্রাম demo.txt নামে ফাইল লেখে। স্ক্রিনে কিছু আসে না।\n\nআউটপুট:\n(ফাইল demo.txt-এ এখন আছে: Hello file)"
        ),
        LessonPage(
            title = "Reading from a file",
            text = "To read, open the file with mode \"r\". Then use functions that look like the ones you know:\n\n- fprintf(f, ...) is like printf but writes into the file\n- fscanf(f, ...) is like scanf but reads from the file\n- fgets(buf, size, f) reads one whole line\n\nTrace: a file nums.txt holds the numbers 10 and 20. fscanf reads 10 into a, then reads 20 into b. Their sum is 30.\n\nAlways check that fopen did not return NULL, for example when the file does not exist.\n\nOutput:\nSum = 30",
            code = """
            #include <stdio.h>

            int main(void) {
                FILE *f = fopen("nums.txt", "r");
                if (f == NULL) { printf("No file\n"); return 1; }
                int a, b;
                fscanf(f, "%d %d", &a, &b);
                fclose(f);
                printf("Sum = %d\n", a + b);
                return 0;
            }
            """.trimIndent(),
            titleBn = "ফাইল থেকে পড়া",
            textBn = "পড়তে হলে ফাইল \"r\" মোডে খোলো। তারপর চেনা ফাংশনের মতো ফাংশন ব্যবহার করো:\n\n- fprintf(f, ...) হলো printf-এর মতো, কিন্তু ফাইলে লেখে\n- fscanf(f, ...) হলো scanf-এর মতো, কিন্তু ফাইল থেকে পড়ে\n- fgets(buf, size, f) পুরো একটা লাইন পড়ে\n\nধাপে ধাপে: nums.txt ফাইলে 10 আর 20 আছে। fscanf প্রথমে a-তে 10, তারপর b-তে 20 পড়ে। যোগফল 30।\n\nসবসময় যাচাই করো fopen NULL ফেরত দেয়নি, যেমন ফাইল না থাকলে দেয়।\n\nআউটপুট:\nSum = 30"
        ),
        LessonPage(
            title = "Appending and reading line by line",
            text = "Mode \"w\" erases old content. To keep it and add more at the end, use \"a\" (append). It is like adding a new page to the end of a diary instead of tearing out all the pages.\n\nTo read a whole file, use a loop with fgets. It returns NULL when there is nothing left, which ends the loop.\n\nTrace with a file that has two lines, \"one\" and \"two\":\n1. fgets reads \"one\\n\", printf shows it.\n2. fgets reads \"two\\n\", printf shows it.\n3. fgets returns NULL, the loop ends.\n\nOutput:\none\ntwo",
            code = """
            #include <stdio.h>

            int main(void) {
                FILE *f = fopen("list.txt", "r");
                char line[50];
                if (f == NULL) return 1;
                while (fgets(line, 50, f) != NULL) {
                    printf("%s", line);
                }
                fclose(f);
                return 0;
            }
            """.trimIndent(),
            titleBn = "শেষে যোগ করা ও লাইন ধরে পড়া",
            textBn = "\"w\" মোড পুরোনো বিষয়বস্তু মুছে দেয়। পুরোনোটা রেখে শেষে আরও জুড়তে \"a\" (append) ব্যবহার করো। ব্যাপারটা যেন ডায়েরির সব পাতা ছিঁড়ে না ফেলে শেষে নতুন পাতা জোড়া।\n\nপুরো ফাইল পড়তে fgets সহ লুপ ব্যবহার করো। কিছু বাকি না থাকলে সে NULL ফেরত দেয়, আর তাতে লুপ শেষ হয়।\n\nযে ফাইলে দুটো লাইন \"one\" ও \"two\" আছে তা নিয়ে ধাপে ধাপে:\n1. fgets \"one\\n\" পড়ে, printf দেখায়।\n2. fgets \"two\\n\" পড়ে, printf দেখায়।\n3. fgets NULL ফেরত দেয়, লুপ শেষ।\n\nআউটপুট:\none\ntwo"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Watch out:\n\n1. Not checking for NULL after fopen. If the file is missing, using it crashes the program.\n2. Forgetting fclose. Data may stay in a buffer and never reach the disk.\n3. Using \"w\" when you wanted \"a\", which wipes the old data.\n4. Mixing up printf (screen) with fprintf (file).\n5. A wrong path. The file name is searched relative to where the program runs.\n\nSafe habit: open, check, work, close.\n\nHere fopen fails on a missing file, so the check protects us.\n\nOutput:\nMissing file\n\nRecap: fopen opens, fprintf and fscanf and fgets work with the file, fclose closes, and modes \"r\", \"w\", \"a\" decide what you can do.",
            code = """
            #include <stdio.h>

            int main(void) {
                FILE *f = fopen("no_such_file.txt", "r");
                if (f == NULL) {
                    printf("Missing file\n");
                    return 1;
                }
                fclose(f);
                return 0;
            }
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সারকথা",
            textBn = "সাবধান:\n\n1. fopen-এর পরে NULL যাচাই না করা। ফাইল না থাকলে ব্যবহার করলে প্রোগ্রাম ক্র্যাশ করে।\n2. fclose ভুলে যাওয়া। ডেটা বাফারে থেকে যেতে পারে, ডিস্কে নাও পৌঁছাতে পারে।\n3. \"a\" চাওয়ার জায়গায় \"w\" ব্যবহার, এতে পুরোনো ডেটা মুছে যায়।\n4. printf (স্ক্রিন) আর fprintf (ফাইল) গুলিয়ে ফেলা।\n5. ভুল পথ (path)। ফাইলের নাম খোঁজা হয় প্রোগ্রাম যেখান থেকে চলছে সেখান থেকে।\n\nনিরাপদ অভ্যাস: খোলো, যাচাই করো, কাজ করো, বন্ধ করো।\n\nএখানে ফাইল না থাকায় fopen ব্যর্থ হয়, আর যাচাই আমাদের বাঁচায়।\n\nআউটপুট:\nMissing file\n\nসারকথা: fopen খোলে, fprintf, fscanf ও fgets ফাইলে কাজ করে, fclose বন্ধ করে, আর \"r\", \"w\", \"a\" মোড ঠিক করে তুমি কী করতে পারবে।"
        )
    ),
    "Preprocessor & Macros" to listOf(
        LessonPage(
            title = "What is the preprocessor?",
            text = "Before the compiler translates your C code, a helper called the preprocessor reads it first and does text editing. It obeys every line that starts with #.\n\nYou already know one: #include <stdio.h> pastes the contents of a header file into your program.\n\nAnother is #define, which creates a macro: a name that is replaced with some text everywhere in the program before compiling. Think of the Find and Replace tool in a word processor.\n\nUsing a named constant like MAX is better than scattering the number 100 everywhere, because to change it you edit only one line.\n\nOutput:\nMax is 100",
            code = """
            #include <stdio.h>

            #define MAX 100

            int main(void) {
                printf("Max is %d\n", MAX);
                return 0;
            }
            """.trimIndent(),
            titleBn = "প্রিপ্রসেসর (preprocessor) কী?",
            textBn = "কম্পাইলার তোমার C কোড অনুবাদ করার আগে প্রিপ্রসেসর নামে একজন সহকারী আগে কোডটা পড়ে আর লেখা সম্পাদনার কাজ করে। # দিয়ে শুরু হওয়া প্রতিটা লাইন সে মেনে চলে।\n\nএকটা তুমি আগেই চেনো: #include <stdio.h> হেডার ফাইলের বিষয়বস্তু তোমার প্রোগ্রামে বসিয়ে দেয়।\n\nআরেকটা #define, যা ম্যাক্রো (macro) বানায়: একটা নাম, যাকে কম্পাইলের আগে প্রোগ্রামের সব জায়গায় নির্দিষ্ট লেখা দিয়ে বদলে দেওয়া হয়। ভাবো ওয়ার্ড প্রসেসরের Find and Replace।\n\nসব জায়গায় 100 ছড়িয়ে রাখার চেয়ে MAX-এর মতো নামওয়ালা ধ্রুবক ভালো, কারণ বদলাতে শুধু এক লাইন সম্পাদনা করতে হয়।\n\nআউটপুট:\nMax is 100"
        ),
        LessonPage(
            title = "Function-like macros",
            text = "A macro can take parameters, so it looks like a function. For example SQUARE(x) is replaced by the text you describe.\n\nBut a macro is only text replacement. It does not calculate by itself, and that is dangerous. Always wrap each parameter, and the whole body, in brackets.\n\nLook at the difference with SQUARE(1 + 2):\n- Without brackets: x * x becomes 1 + 2 * 1 + 2 = 5 (wrong).\n- With brackets: ((1 + 2) * (1 + 2)) = 9 (right).\n\nOutput:\n9",
            code = """
            #include <stdio.h>

            #define SQUARE(x) ((x) * (x))

            int main(void) {
                printf("%d\n", SQUARE(1 + 2));
                return 0;
            }
            """.trimIndent(),
            titleBn = "ফাংশনের মতো ম্যাক্রো",
            textBn = "ম্যাক্রো প্যারামিটার নিতে পারে, তাই দেখতে ফাংশনের মতো লাগে। যেমন SQUARE(x) তুমি যে লেখা বর্ণনা করেছ তা দিয়ে বদলে যায়।\n\nকিন্তু ম্যাক্রো শুধু লেখা বদলানো। সে নিজে হিসাব করে না, আর এটাই বিপজ্জনক। সবসময় প্রতিটা প্যারামিটার ও পুরো বডি বন্ধনীতে রাখো।\n\nSQUARE(1 + 2) নিয়ে পার্থক্য দেখো:\n- বন্ধনী ছাড়া: x * x হয়ে যায় 1 + 2 * 1 + 2 = 5 (ভুল)।\n- বন্ধনীসহ: ((1 + 2) * (1 + 2)) = 9 (সঠিক)।\n\nআউটপুট:\n9"
        ),
        LessonPage(
            title = "Conditional compilation",
            text = "The preprocessor can also decide which pieces of code are kept. #ifdef NAME keeps the code only if NAME has been defined, and #endif closes it. It is like packing a bag: you include the umbrella only if rain is forecast.\n\nProgrammers use this to switch debug messages on and off, or to write code for different systems.\n\nTrace: DEBUG is defined, so the line between #ifdef and #endif is kept. Delete the #define DEBUG line and the debug message disappears from the final program.\n\nOutput:\nDebug mode\nDone",
            code = """
            #include <stdio.h>

            #define DEBUG

            int main(void) {
            #ifdef DEBUG
                printf("Debug mode\n");
            #endif
                printf("Done\n");
                return 0;
            }
            """.trimIndent(),
            titleBn = "শর্তসাপেক্ষ কম্পাইল",
            textBn = "প্রিপ্রসেসর ঠিক করতে পারে কোডের কোন অংশ রাখা হবে। #ifdef NAME শুধু তখনই কোড রাখে যখন NAME ডিফাইন করা আছে, আর #endif সেটা বন্ধ করে। ব্যাপারটা ব্যাগ গোছানোর মতো: বৃষ্টির পূর্বাভাস থাকলেই ছাতা নাও।\n\nপ্রোগ্রামাররা এটা দিয়ে ডিবাগ বার্তা চালু বা বন্ধ করে, বা ভিন্ন সিস্টেমের জন্য কোড লেখে।\n\nধাপে ধাপে: DEBUG ডিফাইন করা, তাই #ifdef ও #endif-এর মাঝের লাইন থাকে। #define DEBUG লাইনটা মুছলে ডিবাগ বার্তা চূড়ান্ত প্রোগ্রাম থেকে চলে যায়।\n\nআউটপুট:\nDebug mode\nDone"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Common traps:\n\n1. Writing a semicolon or an equals sign after #define. #define MAX = 100; replaces MAX with = 100; and breaks your code.\n2. Missing brackets in function-like macros.\n3. Side effects: SQUARE(i++) would run i++ twice, because the text is copied twice.\n4. A space between the macro name and its bracket, which changes the meaning.\n5. Forgetting that macros have no type checking, unlike real functions.\n\nThe correct form has no equals sign and no semicolon.\n\nOutput:\nTax is 15\n\nRecap: the preprocessor edits text before compiling, #include pastes files, #define makes macros, always wrap macro parameters in brackets, and #ifdef keeps code conditionally.",
            code = """
            #include <stdio.h>

            #define RATE 5

            int main(void) {
                int tax = 3 * RATE;
                printf("Tax is %d\n", tax);
                return 0;
            }
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সারকথা",
            textBn = "সাধারণ ফাঁদ:\n\n1. #define-এর পরে সেমিকোলন বা সমান চিহ্ন লেখা। #define MAX = 100; লিখলে MAX বদলে হয় = 100; আর কোড ভেঙে যায়।\n2. ফাংশনের মতো ম্যাক্রোতে বন্ধনী না দেওয়া।\n3. পার্শ্বপ্রতিক্রিয়া: SQUARE(i++) লিখলে i++ দুবার চলে, কারণ লেখা দুবার কপি হয়।\n4. ম্যাক্রোর নাম আর বন্ধনীর মাঝে স্পেস দেওয়া, এতে মানে বদলে যায়।\n5. ভুলে যাওয়া যে আসল ফাংশনের মতো ম্যাক্রোতে টাইপ যাচাই নেই।\n\nসঠিক রূপে সমান চিহ্নও নেই, সেমিকোলনও নেই।\n\nআউটপুট:\nTax is 15\n\nসারকথা: প্রিপ্রসেসর কম্পাইলের আগে লেখা সম্পাদনা করে, #include ফাইল বসায়, #define ম্যাক্রো বানায়, ম্যাক্রোর প্যারামিটার সবসময় বন্ধনীতে রাখো, আর #ifdef শর্ত অনুযায়ী কোড রাখে।"
        )
    ),
    "Enums, Unions & Bit Operations" to listOf(
        LessonPage(
            title = "What is an enum?",
            text = "Sometimes a variable should hold one choice from a small fixed list: the days of the week, the traffic light colours, the game state. You could use numbers like 0 for red and 1 for green, but then nobody remembers what 1 means.\n\nAn enum (enumeration) gives readable names to those choices. Behind the scenes the names are just int numbers, counting from 0 unless you say otherwise.\n\nThink of a restaurant menu with numbered dishes: you can order by the dish name, while the kitchen uses the numbers.\n\nOutput:\nLight is 1\nGo",
            code = """
            #include <stdio.h>

            enum Light { RED, GREEN, YELLOW };

            int main(void) {
                enum Light now = GREEN;
                printf("Light is %d\n", now);
                if (now == GREEN) printf("Go\n");
                return 0;
            }
            """.trimIndent(),
            titleBn = "enum কী?",
            textBn = "কখনো একটা ভ্যারিয়েবলকে ছোট নির্দিষ্ট তালিকা থেকে একটা বিকল্প রাখতে হয়: সপ্তাহের দিন, ট্রাফিক বাতির রং, খেলার অবস্থা। 0 মানে লাল আর 1 মানে সবুজ ধরে সংখ্যা ব্যবহার করা যায়, কিন্তু তখন কেউ মনে রাখে না 1 মানে কী।\n\nenum (enumeration) ওই বিকল্পগুলোকে পাঠযোগ্য নাম দেয়। পর্দার আড়ালে নামগুলো আসলে int সংখ্যা, নিজে না বললে 0 থেকে গোনা শুরু হয়।\n\nভাবো নম্বরওয়ালা খাবারের মেনু: তুমি খাবারের নাম ধরে অর্ডার করো, আর রান্নাঘর নম্বর ব্যবহার করে।\n\nআউটপুট:\nLight is 1\nGo"
        ),
        LessonPage(
            title = "What is a union?",
            text = "A struct gives every field its own room. A union is different: all fields share the same room in memory, so only one of them is valid at a time. Writing a new field overwrites the old one.\n\nWhy? To save memory when you know you need only one of several options at once. Picture a single parking slot: a car or a bike can use it, but never both together.\n\nThe size of a union equals its largest member.\n\nTrace:\n1. u.i = 65 stores the number 65 in the shared room.\n2. Reading u.c now reinterprets the same bytes as a char, which is 'A' (code 65).\n\nOutput:\n65 A",
            code = """
            #include <stdio.h>
            union Box {
                int i;
                char c;
            };
            int main(void) {
                union Box u;
                u.i = 65;
                printf("%d %c\n", u.i, u.c);
                return 0;
            }
            """.trimIndent(),
            titleBn = "ইউনিয়ন (union) কী?",
            textBn = "struct প্রতিটা ঘরকে আলাদা কামরা দেয়। union আলাদা: সব ঘর মেমরির একই কামরা ভাগ করে, তাই একসময়ে শুধু একটাই বৈধ। নতুন ঘরে লিখলে পুরোনোটা মুছে যায়।\n\nকেন? একসাথে কয়েকটার মধ্যে মাত্র একটা দরকার জানা থাকলে মেমরি বাঁচাতে। ভাবো একটা পার্কিং স্লট: একটা গাড়ি বা একটা বাইক রাখা যায়, কিন্তু দুটো একসাথে নয়।\n\nunion-এর আকার তার সবচেয়ে বড় সদস্যের সমান।\n\nধাপে ধাপে:\n1. u.i = 65 ভাগ করা কামরায় 65 রাখে।\n2. এখন u.c পড়লে একই বাইট char হিসেবে পড়া হয়, যা 'A' (কোড 65)।\n\nআউটপুট:\n65 A"
        ),
        LessonPage(
            title = "Bit operations",
            text = "Inside the computer every number is a row of bits, each 0 or 1. C lets you work on bits directly:\n\n- & (AND): 1 only if both bits are 1\n- | (OR): 1 if at least one bit is 1\n- ^ (XOR): 1 if the bits differ\n- ~ (NOT): flips every bit\n- << shifts bits left (doubles the number), >> shifts right (halves it)\n\nTrace with 6 (binary 110) and 3 (binary 011):\n- 6 & 3 = 010 = 2\n- 6 | 3 = 111 = 7\n- 6 ^ 3 = 101 = 5\n- 6 << 1 = 1100 = 12\n\nOutput:\n2 7 5 12",
            code = """
            #include <stdio.h>

            int main(void) {
                int a = 6, b = 3;
                printf("%d %d %d %d\n", a & b, a | b, a ^ b, a << 1);
                return 0;
            }
            """.trimIndent(),
            titleBn = "বিট অপারেশন",
            textBn = "কম্পিউটারের ভেতরে প্রতিটা সংখ্যা বিটের (bit) সারি, প্রতিটা 0 বা 1। C সরাসরি বিটে কাজ করতে দেয়:\n\n- & (AND): দুটো বিট 1 হলেই কেবল 1\n- | (OR): অন্তত একটা বিট 1 হলে 1\n- ^ (XOR): বিট দুটো আলাদা হলে 1\n- ~ (NOT): প্রতিটা বিট উল্টে দেয়\n- << বিট বাঁয়ে সরায় (সংখ্যা দ্বিগুণ), >> ডানে সরায় (অর্ধেক)\n\n6 (বাইনারি 110) আর 3 (বাইনারি 011) নিয়ে ধাপে ধাপে:\n- 6 & 3 = 010 = 2\n- 6 | 3 = 111 = 7\n- 6 ^ 3 = 101 = 5\n- 6 << 1 = 1100 = 12\n\nআউটপুট:\n2 7 5 12"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Typical mix-ups:\n\n1. Confusing & with &&. Single & works on bits, double && works on true/false conditions. 6 & 1 is 0, but 6 && 1 is 1.\n2. Reading a union field that is not the last one you wrote.\n3. Assuming enum names are strings. RED is a number, so printf(\"%d\", RED) prints 0, not the word.\n4. Forgetting that << 1 multiplies by 2 only while the number fits in its type.\n\nA neat use of bits: n & 1 tells if n is odd (the lowest bit is 1).\n\nOutput:\n7 is odd\n6 is even\n\nRecap: enum gives names to numbers, a union shares one memory room, and the bit operators & | ^ ~ << >> work on individual bits.",
            code = """
            #include <stdio.h>

            int main(void) {
                int nums[2] = {7, 6};
                for (int i = 0; i < 2; i++) {
                    if (nums[i] & 1) printf("%d is odd\n", nums[i]);
                    else printf("%d is even\n", nums[i]);
                }
                return 0;
            }
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সারকথা",
            textBn = "সাধারণ গোলমাল:\n\n1. & আর && গুলিয়ে ফেলা। একক & বিটে কাজ করে, দুটো && সত্য/মিথ্যা শর্তে কাজ করে। 6 & 1 হলো 0, কিন্তু 6 && 1 হলো 1।\n2. যে union ঘরে শেষে লেখোনি সেটা পড়া।\n3. ভাবা যে enum-এর নাম স্ট্রিং। RED একটা সংখ্যা, তাই printf(\"%d\", RED) শব্দ নয়, 0 ছাপে।\n4. ভুলে যাওয়া যে << 1 শুধু তখনই 2 দিয়ে গুণ করে যখন সংখ্যাটা তার টাইপে আঁটে।\n\nবিটের একটা সুন্দর ব্যবহার: n & 1 বলে দেয় n বিজোড় কি না (সবচেয়ে নিচের বিট 1)।\n\nআউটপুট:\n7 is odd\n6 is even\n\nসারকথা: enum সংখ্যাকে নাম দেয়, union একটা মেমরি কামরা ভাগ করে, আর & | ^ ~ << >> বিট অপারেটর আলাদা আলাদা বিটে কাজ করে।"
        )
    ),
    "Sorting & Searching" to listOf(
        LessonPage(
            title = "Why sort and search?",
            text = "Searching means finding one item in a collection, and sorting means putting items in order. Both are everywhere: contacts in your phone, a dictionary, a list of marks from high to low.\n\nThe simplest search is linear search: look at the first item, then the second, then the third, until you find it or run out. It is like looking for a friend by walking along a queue from the front.\n\nIt works on any array, sorted or not. If the item is far away or missing, you check every item.\n\nTrace for target 8 in {5, 3, 8, 1}: i = 0 gives 5, i = 1 gives 3, i = 2 gives 8, found at index 2.\n\nOutput:\nFound at index 2",
            code = """
            #include <stdio.h>

            int main(void) {
                int a[4] = {5, 3, 8, 1};
                int target = 8, pos = -1;
                for (int i = 0; i < 4; i++) {
                    if (a[i] == target) { pos = i; break; }
                }
                printf("Found at index %d\n", pos);
                return 0;
            }
            """.trimIndent(),
            titleBn = "সর্ট ও সার্চ কেন?",
            textBn = "সার্চ (searching) মানে একটা সংগ্রহ থেকে একটা আইটেম খুঁজে বের করা, আর সর্ট (sorting) মানে আইটেমগুলো ক্রমে সাজানো। দুটোই সর্বত্র আছে: ফোনের কন্টাক্ট, অভিধান, বেশি থেকে কম নম্বরের তালিকা।\n\nসবচেয়ে সহজ সার্চ হলো লিনিয়ার সার্চ (linear search): প্রথম আইটেম দেখো, তারপর দ্বিতীয়, তারপর তৃতীয়, যতক্ষণ না পাও বা শেষ হয়। ব্যাপারটা যেন লাইনের সামনে থেকে হেঁটে বন্ধুকে খোঁজা।\n\nএটা সাজানো বা না সাজানো যেকোনো অ্যারেতে কাজ করে। আইটেম অনেক দূরে বা না থাকলে সবগুলো দেখতে হয়।\n\n{5, 3, 8, 1}-এ টার্গেট 8 ধরে ধাপে ধাপে: i = 0 এ 5, i = 1 এ 3, i = 2 এ 8, ইনডেক্স 2-এ পাওয়া গেল।\n\nআউটপুট:\nFound at index 2"
        ),
        LessonPage(
            title = "Bubble sort",
            text = "Bubble sort is the easiest sorting idea. Walk through the array and compare each pair of neighbours; if they are in the wrong order, swap them. After one full pass the biggest item has \"bubbled up\" to the end, like a bubble rising in water. Repeat until everything is in place.\n\nTrace on {4, 2, 3}, pass 1:\n1. Compare 4 and 2: swap, giving 2 4 3\n2. Compare 4 and 3: swap, giving 2 3 4\nThe biggest, 4, is at the end. Pass 2 compares 2 and 3: already fine.\n\nEach pass can ignore the sorted tail, so the inner loop shrinks.\n\nOutput:\n2 3 4",
            code = """
            #include <stdio.h>

            int main(void) {
                int a[3] = {4, 2, 3};
                for (int i = 0; i < 2; i++)
                    for (int j = 0; j < 2 - i; j++)
                        if (a[j] > a[j + 1]) {
                            int t = a[j]; a[j] = a[j + 1]; a[j + 1] = t;
                        }
                printf("%d %d %d\n", a[0], a[1], a[2]);
                return 0;
            }
            """.trimIndent(),
            titleBn = "বাবল সর্ট (bubble sort)",
            textBn = "বাবল সর্ট সবচেয়ে সহজ সর্টিং ধারণা। অ্যারেতে হেঁটে প্রতিটা পাশাপাশি জোড়া তুলনা করো; ক্রম ভুল হলে অদলবদল করো। এক পুরো পাক শেষে সবচেয়ে বড় আইটেম পানিতে ওঠা বুদবুদের মতো শেষে \"ভেসে\" যায়। সবকিছু জায়গামতো না হওয়া পর্যন্ত পুনরাবৃত্তি করো।\n\n{4, 2, 3}-এর পাক 1 ধাপে ধাপে:\n1. 4 আর 2 তুলনা: অদলবদল, হয় 2 4 3\n2. 4 আর 3 তুলনা: অদলবদল, হয় 2 3 4\nসবচেয়ে বড় 4 শেষে চলে গেছে। পাক 2-এ 2 আর 3 তুলনা: আগেই ঠিক।\n\nপ্রতি পাকে সাজানো লেজ বাদ দেওয়া যায়, তাই ভেতরের লুপ ছোট হয়।\n\nআউটপুট:\n2 3 4"
        ),
        LessonPage(
            title = "Binary search",
            text = "If the array is already sorted, you can search far faster. Binary search is how you look up a word in a dictionary: open the middle, decide whether your word is before or after, and throw away the half you do not need. Repeat with the remaining half.\n\nTrace for 7 in {1, 3, 5, 7, 9} (indexes 0 to 4):\n1. low = 0, high = 4, mid = 2: value 5 is smaller than 7, so low = 3\n2. low = 3, high = 4, mid = 3: value 7 matches, found at 3.\n\nOnly 2 checks instead of up to 5. With a million items you need about 20 checks.\n\nOutput:\nFound at index 3",
            code = """
            #include <stdio.h>
            int main(void) {
                int a[5] = {1, 3, 5, 7, 9};
                int low = 0, high = 4, pos = -1, target = 7;
                while (low <= high) {
                    int mid = (low + high) / 2;
                    if (a[mid] == target) { pos = mid; break; }
                    if (a[mid] < target) low = mid + 1; else high = mid - 1;
                }
                printf("Found at index %d\n", pos);
                return 0;
            }
            """.trimIndent(),
            titleBn = "বাইনারি সার্চ (binary search)",
            textBn = "অ্যারে আগে থেকে সাজানো থাকলে অনেক দ্রুত খোঁজা যায়। বাইনারি সার্চ হলো অভিধানে শব্দ খোঁজার পদ্ধতি: মাঝখানটা খোলো, ঠিক করো শব্দটা আগে না পরে, আর যে অর্ধেক দরকার নেই তা বাদ দাও। বাকি অর্ধেক নিয়ে আবার করো।\n\n{1, 3, 5, 7, 9}-এ 7 খোঁজার ধাপ (ইনডেক্স 0 থেকে 4):\n1. low = 0, high = 4, mid = 2: মান 5, 7-এর চেয়ে ছোট, তাই low = 3\n2. low = 3, high = 4, mid = 3: মান 7 মিলল, 3-এ পাওয়া গেল।\n\nসর্বোচ্চ 5-এর বদলে মাত্র 2 বার যাচাই। দশ লাখ আইটেমে লাগে প্রায় 20 বার যাচাই।\n\nআউটপুট:\nFound at index 3"
        ),
        LessonPage(
            title = "Common mistakes and recap",
            text = "Watch out:\n\n1. Using binary search on an unsorted array. It gives wrong answers, so sort first.\n2. Off-by-one errors in the loop bounds: bubble sort inner loop must stop before the last item, or it reads past the array.\n3. Forgetting to handle \"not found\". Return something like -1 and check for it.\n4. Swapping without a temporary variable, which loses a value.\n\nRemember that built-in qsort exists in stdlib.h for real projects, but writing your own teaches how it works.\n\nTrace of a not-found search for 6 in {1, 2, 3}: every item is checked, none match, pos stays -1.\n\nOutput:\nNot found\n\nRecap: linear search checks one by one, bubble sort swaps neighbours, binary search halves a sorted array each step.",
            code = """
            #include <stdio.h>

            int main(void) {
                int a[3] = {1, 2, 3};
                int pos = -1;
                for (int i = 0; i < 3; i++) {
                    if (a[i] == 6) pos = i;
                }
                if (pos == -1) printf("Not found\n");
                return 0;
            }
            """.trimIndent(),
            titleBn = "সাধারণ ভুল ও সারকথা",
            textBn = "সাবধান:\n\n1. না সাজানো অ্যারেতে বাইনারি সার্চ চালানো। উত্তর ভুল আসে, তাই আগে সর্ট করো।\n2. লুপের সীমায় এক-ভুল: বাবল সর্টের ভেতরের লুপ শেষ আইটেমের আগে থামতে হবে, নইলে অ্যারের বাইরে পড়ে।\n3. \"পাওয়া যায়নি\" সামলাতে ভুলে যাওয়া। -1-এর মতো কিছু ফেরত দাও আর সেটা যাচাই করো।\n4. অস্থায়ী ভ্যারিয়েবল ছাড়া অদলবদল করা, এতে একটা মান হারিয়ে যায়।\n\nমনে রেখো, বাস্তব প্রকল্পের জন্য stdlib.h-এ qsort আছে, তবে নিজে লিখলে ভেতরের কাজ শেখা যায়।\n\n{1, 2, 3}-এ 6 না পাওয়ার ধাপ: প্রতিটা আইটেম দেখা হয়, কোনোটা মেলে না, pos থেকে যায় -1।\n\nআউটপুট:\nNot found\n\nসারকথা: লিনিয়ার সার্চ একটা একটা করে দেখে, বাবল সর্ট পাশের জনের সাথে অদলবদল করে, আর বাইনারি সার্চ সাজানো অ্যারেকে প্রতি ধাপে অর্ধেক করে।"
        )
    )
)
