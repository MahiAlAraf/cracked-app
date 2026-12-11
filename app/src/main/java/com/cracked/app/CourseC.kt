package com.cracked.app

internal fun cCourse() = Course(
    id = "c",
    name = "C",
    tagline = "The language that runs everything",
    lessons = listOf(
        Lesson(
            "Hello, World & Output", 5,
            "Every C program starts at the function main. You include header files such as stdio.h to get ready-made functions, and printf is the main way to print text to the screen.\n\nInside a printf string, the characters \\n mean new line. Format specifiers start with a percent sign and are replaced by the values you pass: %d for int, %f for double, %c for a single character and %s for a string.\n\nEach statement ends with a semicolon. main returns 0 to tell the operating system that everything went fine.",
            """
            #include <stdio.h>

            int main(void) {
                printf("Hello, World!\n");
                printf("%d + %d = %d\n", 2, 3, 2 + 3);
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "13", "Multiplication happens before addition: 3 * 2 = 6, then 7 + 6 = 13.", """
                    printf("%d", 7 + 3 * 2);
                """.trimIndent()),
                mc("Which header file declares printf?", "stdio.h", "stdlib.h", "string.h", "math.h", why = "stdio.h holds the standard input and output functions such as printf and scanf.")
            ),
            simple = "Think of printf as a printer with blanks to fill in. The text is the template, and each percent sign is an empty slot that gets filled with the values you hand over, in order. The \\n is the paper feeding to the next line.",
            quiz = listOf(
                ty("What does this print?", "12", "Two separate %d slots are filled with 1 and 2 and nothing is put between them.", """
                    printf("%d%d", 1, 2);
                """.trimIndent()),
                ty("What does this print?", "abc3", "printf returns the number of characters it printed. The first call prints abc and returns 3, then 3 is printed.", """
                    int n = printf("abc");
                    printf("%d", n);
                """.trimIndent()),
                mc("What is the difference between puts(\"Go\") and printf(\"Go\")?", "puts adds a new line at the end, printf does not", "printf adds a new line, puts does not", "puts cannot print letters", "There is no difference at all", why = "puts always finishes with a newline, while printf prints exactly what you give it."),
                ty("What does this print?", "C", "'A' + 2 is the int 67, and %c shows the character with code 67, which is C.", """
                    printf("%c", 'A' + 2);
                """.trimIndent())
            )
        ),
        Lesson(
            "Variables & Data Types", 5,
            "A variable is a named place in memory with a type. The basic types are int for whole numbers, double (and float) for decimals, and char for a single character such as 'A'.\n\nYou declare a variable by writing its type and name, and you should give it a value right away: int age = 20;. Reading a variable that was never given a value is a bug.\n\nWhen both operands are int, division throws away the fraction: 7 / 2 is 3. A char is really a small integer, so 'a' + 1 is the code of 'b'. The keyword const makes a variable read-only.",
            """
            #include <stdio.h>

            int main(void) {
                int age = 20;
                double pi = 3.14159;
                char grade = 'A';
                printf("%d %.2f %c\n", age, pi, grade);
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "3", "Both operands are int, so 7 / 2 is an integer division and the .5 is dropped.", """
                    int x = 7 / 2;
                    printf("%d", x);
                """.trimIndent()),
                mc("Which type is the best fit for the value 3.5?", "double", "int", "char", "void", why = "int cannot hold a fraction. double is the usual type for decimals.")
            ),
            simple = "A variable is a box with a label and a shape. An int box only fits whole numbers, a double box fits decimals, and a char box fits one letter. If you push 3.99 into an int box it simply chops off the part that does not fit.",
            quiz = listOf(
                ty("What does this print?", "3.0", "7 / 2 is an integer division and gives 3. That 3 is then stored in the double as 3.0.", """
                    double d = 7 / 2;
                    printf("%.1f", d);
                """.trimIndent()),
                ty("What does this print?", "3", "Converting a double to an int cuts off the fraction without rounding.", """
                    int x = 3.99;
                    printf("%d", x);
                """.trimIndent()),
                ty("What does this print?", "b", "A char is a small integer, so adding 1 moves from 'a' to the next code, 'b'.", """
                    char c = 'a';
                    c = c + 1;
                    printf("%c", c);
                """.trimIndent()),
                mc("Does this compile?", "No, a const variable cannot be assigned to", "Yes, it prints 6", "Yes, it prints 5", "Only with a warning", why = "n is const, so the assignment n = 6 is an error.", code = """
                    const int n = 5;
                    n = 6;
                    printf("%d", n);
                """.trimIndent())
            )
        ),
        Lesson(
            "Operators & Expressions", 5,
            "Arithmetic operators are + - * / and %, where % gives the remainder. Relational operators (< > <= >= == !=) and logical operators (&& || !) give 1 for true and 0 for false, because C has no separate boolean in its basic form.\n\nx++ adds one after the value is used, ++x adds one before. Compound operators such as += and *= shorten x = x + ... .\n\n* and / bind tighter than + and -. Operators of equal rank are evaluated left to right. && and || are short-circuit: the right side is skipped when the left side already decides the answer.",
            """
            #include <stdio.h>

            int main(void) {
                int a = 10, b = 3;
                printf("%d %d %d\n", a / b, a % b, a > b && b > 0);
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "2", "17 divided by 5 is 3 with a remainder of 2, and % returns that remainder.", """
                    printf("%d", 17 % 5);
                """.trimIndent()),
                mc("Which int value does the expression 3 < 5 give in C?", "1", "0", "3", "5", why = "A true comparison gives the int 1 and a false one gives 0.")
            ),
            simple = "Operators are the buttons on a calculator. The percent sign is the button that shows only what is left over after sharing out equally, like the last cookies when 17 cookies are shared among 5 friends. && is a security guard who checks both IDs, but stops checking as soon as the first one fails.",
            quiz = listOf(
                ty("What does this print?", "10", "i++ hands over the old value 5 to the multiplication, and only afterwards i becomes 6. So j is 5 * 2.", """
                    int i = 5;
                    int j = i++ * 2;
                    printf("%d", j);
                """.trimIndent()),
                ty("What does this print?", "-3", "C99 integer division truncates towards zero, so -7 / 2 is -3 and not -4.", """
                    printf("%d", -7 / 2);
                """.trimIndent()),
                ty("What does this print?", "1", "The first x++ gives 0 (false) and x becomes 1. Because of short-circuiting, the second x++ never runs.", """
                    int x = 0;
                    if (x++ && x++) {
                    }
                    printf("%d", x);
                """.trimIndent()),
                mc("What does this print?", "3", "9", "-3", "7", why = "Subtraction is evaluated left to right: (10 - 4) - 3 = 3.", code = """
                    printf("%d", 10 - 4 - 3);
                """.trimIndent())
            )
        ),
        Lesson(
            "Input with scanf", 5,
            "scanf reads values typed by the user. You give it a format string and the address of each variable, which you write with the & operator: scanf(\"%d\", &age);.\n\nUse %d for int, %lf for double, %f for float, %c for one char and %s for a word. Several values can be read at once: scanf(\"%d %d\", &a, &b);.\n\nscanf returns how many values it read successfully, so a result of 0 means the input did not match. Pressing Enter leaves a newline in the buffer, which a following %c would read; writing a space before it, as in \" %c\", skips that whitespace.",
            """
            #include <stdio.h>

            int main(void) {
                int a, b;
                printf("Enter two numbers: ");
                scanf("%d %d", &a, &b);
                printf("Sum = %d\n", a + b);
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("The user types 4 6 and presses Enter. What does this print?", "24", "a becomes 4 and b becomes 6, so a * b is 24.", """
                    int a, b;
                    scanf("%d %d", &a, &b);
                    printf("%d", a * b);
                """.trimIndent()),
                mc("Which format specifier reads a double with scanf?", "%lf", "%f", "%d", "%c", why = "scanf needs %lf for double, while %f is for float. printf accepts %f for a double.")
            ),
            simple = "scanf is a waiter taking your order. He needs to know the kind of dish (the format) and which table to bring it to (the address, written with &). If you give him no table, he will deliver the food to some random place.",
            quiz = listOf(
                ty("The user types hello. What does this print?", "0", "scanf could not read an int, so it returns 0, the number of values it managed to read.", """
                    int x;
                    int r = scanf("%d", &x);
                    printf("%d", r);
                """.trimIndent()),
                mc("What is wrong with this call?", "x is passed without &, so scanf gets a value instead of an address (undefined behaviour)", "Nothing, it is fine", "%d cannot read an int", "x must be a double", why = "scanf stores into memory, so it needs the address of x.", code = """
                    int x;
                    scanf("%d", x);
                """.trimIndent()),
                ty("The user types 5 7. What does this print?", "-2", "The first scanf reads 5, the second reads 7, and 5 - 7 is -2.", """
                    int a, b;
                    scanf("%d", &a);
                    scanf("%d", &b);
                    printf("%d", a - b);
                """.trimIndent()),
                mc("The user types 5 and presses Enter. What does the second scanf read?", "The newline character left in the buffer", "The next key the user types", "The digit 5 again", "Nothing, it always waits", why = "%d leaves the newline in the input, and %c happily takes it. Use \" %c\" to skip it.", code = """
                    int n;
                    char ch;
                    scanf("%d", &n);
                    scanf("%c", &ch);
                """.trimIndent())
            )
        ),
        Lesson(
            "Decisions: if, else, switch", 5,
            "if runs a block when its condition is non-zero, else handles the other case, and else if chains more tests. Always write == to compare; a single = assigns.\n\nswitch picks a branch by comparing an integer or char against case labels, which must be constants. Without break, execution falls through into the next case. default runs when nothing matched.\n\nThe ternary operator condition ? a : b gives a value in one line. An else always belongs to the nearest if before it.",
            """
            #include <stdio.h>

            int main(void) {
                int score = 85;
                if (score >= 90) {
                    printf("A\n");
                } else if (score >= 80) {
                    printf("B\n");
                } else {
                    printf("C\n");
                }
                switch (score / 10) {
                    case 10:
                    case 9: printf("top\n"); break;
                    case 8: printf("good\n"); break;
                    default: printf("keep going\n");
                }
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "big", "x is 5, which is greater than 3, so the if branch runs.", """
                    int x = 5;
                    if (x > 3) printf("big");
                    else printf("small");
                """.trimIndent()),
                mc("Which statement stops a switch from running into the next case?", "break", "continue", "exit", "stop", why = "break leaves the switch. Without it, execution falls through.")
            ),
            simple = "if and else are a fork in a path, and switch is an elevator panel: you press a floor number and jump straight there. But this elevator has no automatic stop, so unless you press break, it keeps going down through every floor below.",
            quiz = listOf(
                ty("What does this print?", "bc", "n is 2, so case 2 prints b. There is no break, so it falls through into case 3, prints c, and then break ends the switch.", """
                    int n = 2;
                    switch (n) {
                        case 1: printf("a");
                        case 2: printf("b");
                        case 3: printf("c"); break;
                        default: printf("d");
                    }
                """.trimIndent()),
                ty("What does this print?", "no", "x = 0 is an assignment whose value is 0, which counts as false, so the else branch runs.", """
                    int x = 3;
                    if (x = 0) printf("yes");
                    else printf("no");
                """.trimIndent()),
                ty("What does this print?", "Y", "The else belongs to the nearest if, which is if (b). Since a is true and b is false, that else runs.", """
                    int a = 1, b = 0;
                    if (a)
                        if (b) printf("X");
                        else printf("Y");
                """.trimIndent()),
                mc("What may follow the word case in a switch?", "A constant integer or char value", "Any int variable", "A double", "A string", why = "Case labels must be constant expressions of an integer type, so variables, doubles and strings are not allowed.")
            )
        ),
        Lesson(
            "Loops", 5,
            "for (init; condition; step) is perfect when you know how many times to repeat. while checks the condition first, and do-while checks it at the end so the body always runs at least once.\n\nbreak leaves the loop immediately, continue skips to the next round. Loops can be nested, and the inner loop finishes completely for each step of the outer one.\n\nA semicolon straight after the closing bracket of for or while is an empty body, a classic bug.",
            """
            #include <stdio.h>

            int main(void) {
                int sum = 0;
                for (int i = 1; i <= 5; i++) {
                    sum += i;
                }
                printf("%d\n", sum);
                int n = 3;
                while (n > 0) {
                    printf("%d ", n);
                    n--;
                }
                printf("\n");
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "10", "The loop adds 1, 2, 3 and 4, which makes 10.", """
                    int s = 0;
                    for (int i = 1; i <= 4; i++) s += i;
                    printf("%d", s);
                """.trimIndent()),
                mc("Which loop always runs its body at least once?", "do-while", "for", "while", "none of them", why = "do-while tests the condition after the body.")
            ),
            simple = "A for loop is a runner doing laps with a lap counter in hand. A while loop is a guard who asks 'may I keep going?' before every lap, and do-while is a guard who lets you run the first lap and only then asks.",
            quiz = listOf(
                ty("What does this print?", "0134", "When i is 2, continue skips the printf, so every number from 0 to 4 except 2 is printed.", """
                    for (int i = 0; i < 5; i++) {
                        if (i == 2) continue;
                        printf("%d", i);
                    }
                """.trimIndent()),
                ty("What does this print?", "3", "i grows 0, 1, 2 and the loop ends when i reaches 3.", """
                    int i = 0;
                    while (i < 3) i++;
                    printf("%d", i);
                """.trimIndent()),
                ty("What does this print?", "3", "The inner loop runs 0, 1 and 2 times for i = 0, 1, 2. That is 0 + 1 + 2 = 3 increments.", """
                    int c = 0;
                    for (int i = 0; i < 3; i++)
                        for (int j = 0; j < i; j++)
                            c++;
                    printf("%d", c);
                """.trimIndent()),
                mc("What does this print?", "a", "aaa", "012", "Nothing", why = "The semicolon after the for header is an empty loop body, so printf runs only once, after the loop.", code = """
                    for (int i = 0; i < 3; i++);
                    printf("a");
                """.trimIndent())
            )
        ),
        Lesson(
            "Arrays", 5,
            "An array holds several values of the same type in one row of memory: int a[5];. Indexes start at 0, so the last valid index of a 5-element array is 4.\n\nYou can fill an array when you declare it: int a[] = {4, 8, 15};. If you give fewer values than the size, the rest become 0. C does not check bounds, so reading or writing outside an array is undefined behaviour.\n\nsizeof a / sizeof a[0] gives the number of elements of a real array. Two-dimensional arrays like int m[2][3] work like a table of rows and columns.",
            """
            #include <stdio.h>

            int main(void) {
                int a[] = {4, 8, 15, 16};
                int n = sizeof a / sizeof a[0];
                int sum = 0;
                for (int i = 0; i < n; i++) {
                    sum += a[i];
                }
                printf("%d items, sum %d\n", n, sum);
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "23", "a[1] is 8 and a[2] is 15, so the sum is 23.", """
                    int a[] = {4, 8, 15};
                    printf("%d", a[1] + a[2]);
                """.trimIndent()),
                mc("What is the index of the first element of an array?", "0", "1", "-1", "It depends on the type", why = "C arrays are zero-based.")
            ),
            simple = "An array is a row of lockers with consecutive numbers starting at 0. Each locker holds the same kind of thing. If you ask for locker 5 in a row of five, C will not stop you, it just opens whatever is standing there, and that is trouble.",
            quiz = listOf(
                ty("What does this print?", "3", "The unspecified elements are zero, so a is {1, 2, 0, 0, 0} and the sum is 1 + 2 + 0.", """
                    int a[5] = {1, 2};
                    printf("%d", a[0] + a[1] + a[4]);
                """.trimIndent()),
                ty("What does this print?", "4", "The whole array takes 4 times the size of one element, so the division gives the element count.", """
                    int a[] = {10, 20, 30, 40};
                    printf("%d", (int)(sizeof a / sizeof a[0]));
                """.trimIndent()),
                ty("What does this print?", "8", "m[1][2] is 6 (row 1, column 2) and m[0][1] is 2.", """
                    int m[2][3] = {{1, 2, 3}, {4, 5, 6}};
                    printf("%d", m[1][2] + m[0][1]);
                """.trimIndent()),
                mc("What happens here?", "Undefined behaviour; the compiler is not required to complain", "A compile error", "The array grows automatically", "It safely does nothing", why = "Valid indexes are 0 to 2. Writing a[3] goes outside the array.", code = """
                    int a[3];
                    a[3] = 1;
                """.trimIndent())
            )
        ),
        Lesson(
            "Strings", 5,
            "C has no string type. A string is a char array that ends with the null character '\\0'. \"Hi\" therefore needs 3 bytes: H, i and the terminator.\n\nstring.h gives helpers: strlen counts the characters before '\\0', strcpy copies, strcat appends and strcmp compares (it returns 0 when the strings are equal). Print with %s and read a line safely with fgets.\n\nNever compare strings with ==, because that compares addresses, not contents. A string literal such as \"hi\" must not be modified; copy it into an array first.",
            """
            #include <stdio.h>
            #include <string.h>

            int main(void) {
                char s[20] = "Hello";
                strcat(s, " C");
                printf("%s has %zu chars\n", s, strlen(s));
                if (strcmp(s, "Hello C") == 0) {
                    printf("equal\n");
                }
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "4", "strlen counts the letters C, o, d, e and not the terminator.", """
                    printf("%d", (int)strlen("Code"));
                """.trimIndent()),
                mc("Which character marks the end of a C string?", "'\\0'", "'\\n'", "' '", "';'", why = "The null character '\\0' terminates every string.")
            ),
            simple = "A C string is a train of letter wagons, and the very last wagon is a special red one marked '\\0' that tells every function 'the train ends here'. strlen walks along the train counting wagons until it sees the red one.",
            quiz = listOf(
                ty("What does this print?", "4", "The array holds a, b, c and the hidden terminator, so sizeof is 4 while strlen would be 3.", """
                    char s[] = "abc";
                    printf("%zu", sizeof s);
                """.trimIndent()),
                ty("What does this print?", "2", "The array has 10 slots, but strlen stops at the first '\\0', after hi.", """
                    char s[10] = "hi";
                    printf("%zu", strlen(s));
                """.trimIndent()),
                ty("What does this print?", "he", "Putting '\\0' at index 2 ends the string early, so only h and e remain.", """
                    char s[] = "hello";
                    s[2] = '\0';
                    printf("%s", s);
                """.trimIndent()),
                mc("Why is if (s1 == s2) a bad way to compare two strings?", "It compares addresses, not the characters", "It only compares the first letter", "It does not compile", "It ignores upper case", why = "Use strcmp(s1, s2) == 0 to compare contents.")
            )
        ),
        Lesson(
            "Functions", 5,
            "A function packages code under a name: return_type name(parameters) { ... }. Call it with its name and arguments, and send a value back with return. A function with no result has the return type void.\n\nC passes arguments by value, so the function works on copies and cannot change the caller's variables. A prototype such as int square(int n); placed above main tells the compiler the signature before the function is defined.\n\nVariables declared inside a function are local to it. A local marked static keeps its value between calls.",
            """
            #include <stdio.h>

            int square(int n);

            int main(void) {
                printf("%d\n", square(7));
                return 0;
            }

            int square(int n) {
                return n * n;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "10", "add(2, 3) is 5 and 5 * 2 is 10.", """
                    int add(int a, int b) { return a + b; }
                    printf("%d", add(2, 3) * 2);
                """.trimIndent()),
                mc("What does the return type void mean?", "The function returns no value", "The function returns 0", "The function cannot be called", "The function returns anything", why = "void is used for functions that only do something and give nothing back.")
            ),
            simple = "A function is a recipe card. You give it ingredients (the arguments), it follows its steps in its own kitchen, and hands back a dish (the return value). It cooks with photocopies of your ingredients, so your originals stay untouched.",
            quiz = listOf(
                ty("What does this print?", "1", "f receives a copy of n, so setting x to 10 inside f does not change n in main.", """
                    void f(int x) { x = 10; }
                    int main(void) {
                        int n = 1;
                        f(n);
                        printf("%d", n);
                        return 0;
                    }
                """.trimIndent()),
                ty("What does this print?", "123", "A static local keeps its value, so the calls print 1, then 2, then 3.", """
                    void c(void) {
                        static int n = 0;
                        n++;
                        printf("%d", n);
                    }
                    int main(void) {
                        c(); c(); c();
                        return 0;
                    }
                """.trimIndent()),
                ty("What does this print?", "5", "g(1,5) is 5, g(4,2) is 4, and g(5,4) is 5.", """
                    int g(int a, int b) { return a > b ? a : b; }
                    int main(void) {
                        printf("%d", g(g(1, 5), g(4, 2)));
                        return 0;
                    }
                """.trimIndent()),
                mc("Why do we write a function prototype above main?", "So the compiler knows the function's signature before it is called", "To make the function run faster", "To make the function private", "To allocate memory for it", why = "A prototype lets main call a function that is defined further down in the file.")
            )
        ),
        Lesson(
            "Recursion", 5,
            "A recursive function calls itself on a smaller version of the problem. It needs a base case that stops the recursion and a recursive case that moves towards the base case.\n\nEach call gets its own stack frame with its own parameters. The calls pile up on the way down and return in reverse order on the way up. Missing or unreachable base cases cause endless recursion and a stack overflow.\n\nFactorial and Fibonacci are the classic examples. Fibonacci written naively is slow because it recomputes the same values again and again.",
            """
            #include <stdio.h>

            int fact(int n) {
                if (n <= 1) {
                    return 1;
                }
                return n * fact(n - 1);
            }

            int main(void) {
                printf("%d\n", fact(5));
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "24", "fact(4) = 4 * 3 * 2 * 1 = 24.", """
                    int fact(int n) {
                        if (n <= 1) return 1;
                        return n * fact(n - 1);
                    }
                    int main(void) {
                        printf("%d", fact(4));
                        return 0;
                    }
                """.trimIndent()),
                mc("What must every recursive function have?", "A base case that stops the calls", "A global variable", "A loop inside it", "A void return type", why = "Without a base case the function calls itself forever.")
            ),
            simple = "Recursion is like Russian nesting dolls: to know what is inside, you open a doll and ask the same question about the smaller doll within. The smallest doll, which has nothing inside, is the base case, and the answers are passed back out one doll at a time.",
            quiz = listOf(
                ty("What does this print?", "8", "With f(0) = f(1) = 1 the values are 1, 1, 2, 3, 5, 8, so f(5) is 8.", """
                    int f(int n) {
                        if (n <= 1) return 1;
                        return f(n - 1) + f(n - 2);
                    }
                    int main(void) {
                        printf("%d", f(5));
                        return 0;
                    }
                """.trimIndent()),
                ty("What does this print?", "321", "Printing happens before the recursive call, so the numbers come out in the order 3, 2, 1.", """
                    void p(int n) {
                        if (n == 0) return;
                        printf("%d", n);
                        p(n - 1);
                    }
                    int main(void) {
                        p(3);
                        return 0;
                    }
                """.trimIndent()),
                ty("What does this print?", "123", "Now the printf waits until the deeper calls have returned, so the numbers come out in reverse.", """
                    void p(int n) {
                        if (n == 0) return;
                        p(n - 1);
                        printf("%d", n);
                    }
                    int main(void) {
                        p(3);
                        return 0;
                    }
                """.trimIndent()),
                mc("What happens when f(3) is called?", "It never stops and eventually overflows the stack", "It returns 6", "It returns 0", "It does not compile", why = "There is no base case, so the calls never end.", code = """
                    int f(int n) {
                        return n * f(n - 1);
                    }
                """.trimIndent())
            )
        ),
        Lesson(
            "Pointers", 5,
            "A pointer is a variable that stores the memory address of another variable. &x gives the address of x, and *p (dereferencing) reaches the value that p points to.\n\nYou declare a pointer with a star: int *p = &x;. Writing *p = 20; changes x itself. A pointer that points to nothing should be set to NULL, and dereferencing NULL is undefined behaviour.\n\nBecause C passes by value, you pass a pointer to let a function change the caller's variable. The famous example is swap. A pointer to a pointer, int **q, is also allowed.",
            """
            #include <stdio.h>

            void swap(int *a, int *b) {
                int t = *a;
                *a = *b;
                *b = t;
            }

            int main(void) {
                int x = 1, y = 2;
                swap(&x, &y);
                printf("%d %d\n", x, y);
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "6", "*p is x itself, so *p = *p + 1 raises x from 5 to 6.", """
                    int x = 5;
                    int *p = &x;
                    *p = *p + 1;
                    printf("%d", x);
                """.trimIndent()),
                mc("What does the * operator do in the expression *p ?", "Reads or writes the value that p points to", "Multiplies p by itself", "Gives the address of p", "Declares a new variable", why = "Dereferencing follows the address stored in p.")
            ),
            simple = "A variable is a house, and a pointer is a piece of paper with the house's address written on it. Giving someone the paper (instead of a copy of the house) lets them walk in and rearrange the furniture. NULL is a paper that says 'no address', and knocking on that door is a crash.",
            quiz = listOf(
                ty("What does this print?", "21", "swap exchanges the values through the pointers, so x is 2 and y is 1. Then 2 * 10 + 1 is 21.", """
                    void swap(int *a, int *b) {
                        int t = *a; *a = *b; *b = t;
                    }
                    int main(void) {
                        int x = 1, y = 2;
                        swap(&x, &y);
                        printf("%d", x * 10 + y);
                        return 0;
                    }
                """.trimIndent()),
                ty("What does this print?", "9", "q points to p and p points to x, so **q = 9 writes into x.", """
                    int x = 3;
                    int *p = &x;
                    int **q = &p;
                    **q = 9;
                    printf("%d", x);
                """.trimIndent()),
                mc("What happens when you dereference a NULL pointer?", "Undefined behaviour, usually a crash", "It returns 0", "It allocates memory", "The compiler fixes it", why = "NULL points to no valid object, so reading or writing through it is undefined."),
                ty("What does this print?", "17", "p first points to a, then is moved to b. *p = 7 therefore changes b, and a stays 1.", """
                    int a = 1, b = 2;
                    int *p = &a;
                    p = &b;
                    *p = 7;
                    printf("%d", a * 10 + b);
                """.trimIndent())
            )
        ),
        Lesson(
            "Pointers & Arrays", 5,
            "The name of an array turns into a pointer to its first element in most expressions. That is why a[i] means exactly the same as *(a + i).\n\nPointer arithmetic is scaled by the element size: p + 1 moves to the next element, not the next byte. Subtracting two pointers into the same array gives the number of elements between them.\n\nWhen you pass an array to a function, only a pointer is passed, so sizeof inside the function gives the size of a pointer and the function needs the length as a separate parameter.",
            """
            #include <stdio.h>

            int sum(int *p, int n) {
                int total = 0;
                for (int i = 0; i < n; i++) {
                    total += *(p + i);
                }
                return total;
            }

            int main(void) {
                int a[] = {2, 4, 6, 8};
                printf("%d\n", sum(a, 4));
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "7", "*(a + 2) is the same as a[2], which is 7.", """
                    int a[] = {5, 6, 7};
                    printf("%d", *(a + 2));
                """.trimIndent()),
                mc("a[i] is exactly the same as which expression?", "*(a + i)", "&a + i", "*a + i", "a * i", why = "Indexing is defined through pointer arithmetic.")
            ),
            simple = "An array is a street of identical houses, and the array name is the address of the first house. Writing p + 1 means 'walk to the next house', no matter how wide each house is, so C does the measuring for you.",
            quiz = listOf(
                ty("What does this print?", "30", "p starts at a[0], and p += 2 moves it two elements forward to a[2].", """
                    int a[] = {10, 20, 30, 40};
                    int *p = a;
                    p += 2;
                    printf("%d", *p);
                """.trimIndent()),
                ty("What does this print?", "3", "Subtracting pointers counts elements: index 4 minus index 1 is 3.", """
                    int a[] = {1, 2, 3, 4, 5};
                    int *p = &a[4];
                    int *q = &a[1];
                    printf("%d", (int)(p - q));
                """.trimIndent()),
                ty("What does this print?", "5", "After p++ it points to a[1], so *p is 2 and p[1] is a[2] = 3.", """
                    int a[] = {1, 2, 3};
                    int *p = a;
                    p++;
                    printf("%d", *p + p[1]);
                """.trimIndent()),
                mc("Inside f, what does sizeof(arr) give?", "The size of a pointer, not of the whole array", "The size of the whole array", "Always 0", "A compile error", why = "An array parameter is really a pointer, so the length is lost. Pass it separately.", code = """
                    void f(int arr[]) {
                        printf("%zu", sizeof(arr));
                    }
                """.trimIndent())
            )
        ),
        Lesson(
            "Structures", 5,
            "A struct groups different variables, called members, into one new type: struct Point { int x; int y; };. You read a member with a dot: p.x.\n\nWith a pointer to a struct you use the arrow instead: ptr->x is the short form of (*ptr).x. typedef lets you drop the word struct by giving the type a short name.\n\nAssigning one struct to another copies every member. Passing a struct to a function also copies it, so pass a pointer if the function must change it or to avoid copying big data. Structs can be put into arrays.",
            """
            #include <stdio.h>

            struct Student {
                int id;
                double gpa;
            };

            int main(void) {
                struct Student s = {101, 3.5};
                struct Student *p = &s;
                p->gpa = 3.8;
                printf("%d %.1f\n", s.id, s.gpa);
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "12", "p.x is 3 and p.y is 4, so the product is 12.", """
                    struct P { int x; int y; };
                    struct P p = {3, 4};
                    printf("%d", p.x * p.y);
                """.trimIndent()),
                mc("Which operator reaches a member through a pointer to a struct?", "->", ".", "::", "&", why = "ptr->member is shorthand for (*ptr).member.")
            ),
            simple = "A struct is a form with several labelled fields, like a student card with a name line, an ID line and a grade line. Photocopying the card gives you an independent copy, but handing someone the card's address lets them write on your original.",
            quiz = listOf(
                ty("What does this print?", "1", "p2 = p1 copies the members, so changing p2 later does not touch p1.", """
                    struct S { int x; };
                    struct S p1 = {1};
                    struct S p2 = p1;
                    p2.x = 9;
                    printf("%d", p1.x);
                """.trimIndent()),
                ty("What does this print?", "7", "p points to s, so p->v += 5 changes s.v from 2 to 7.", """
                    struct S { int v; };
                    struct S s = {2};
                    struct S *p = &s;
                    p->v += 5;
                    printf("%d", s.v);
                """.trimIndent()),
                ty("What does this print?", "6", "The loop adds the v member of each element: 1 + 2 + 3.", """
                    struct S { int v; };
                    struct S arr[3] = {{1}, {2}, {3}};
                    int t = 0;
                    for (int i = 0; i < 3; i++) t += arr[i].v;
                    printf("%d", t);
                """.trimIndent()),
                mc("Why can two structs not be compared with ==?", "C does not define == for structs, so you compare member by member", "Structs are always equal", "== only works on strings", "Structs are stored on the heap", why = "Compare the members yourself, for example a.x == b.x && a.y == b.y.")
            )
        ),
        Lesson(
            "Dynamic Memory", 5,
            "Normal variables live on the stack and disappear when their function ends. For memory whose size or lifetime you control, you ask the heap with malloc from stdlib.h: int *p = malloc(n * sizeof(int));.\n\ncalloc(n, size) does the same but fills the memory with zeros. realloc resizes a block. Always check that the result is not NULL, and release the block with free(p) when you are done.\n\nForgetting free is a memory leak. Using memory after free, or freeing the same pointer twice, is undefined behaviour.",
            """
            #include <stdio.h>
            #include <stdlib.h>

            int main(void) {
                int n = 4;
                int *a = malloc(n * sizeof(int));
                if (a == NULL) {
                    return 1;
                }
                for (int i = 0; i < n; i++) {
                    a[i] = i * i;
                }
                printf("%d\n", a[3]);
                free(a);
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "16", "The allocated int holds 8, and 8 * 2 is 16.", """
                    int *p = malloc(sizeof(int));
                    *p = 8;
                    printf("%d", *p * 2);
                    free(p);
                """.trimIndent()),
                mc("Which function gives heap memory back?", "free", "delete", "release", "malloc", why = "Every successful malloc should be paired with exactly one free.")
            ),
            simple = "malloc is renting a storage unit. You tell the manager how big you need, he hands you a key (the pointer), and the unit is yours until you return it with free. If you lose the key without returning the unit, you keep paying for it forever, and that is a leak.",
            quiz = listOf(
                ty("What does this print?", "0", "calloc fills the memory with zeros, so the sum is 0.", """
                    int *a = calloc(3, sizeof(int));
                    printf("%d", a[0] + a[1] + a[2]);
                    free(a);
                """.trimIndent()),
                ty("What does this print?", "15", "realloc keeps the first three values 1, 2, 3 and the new elements 4 and 5 are added, so the sum is 15.", """
                    int *a = malloc(3 * sizeof(int));
                    for (int i = 0; i < 3; i++) a[i] = i + 1;
                    a = realloc(a, 5 * sizeof(int));
                    a[3] = 4;
                    a[4] = 5;
                    int s = 0;
                    for (int i = 0; i < 5; i++) s += a[i];
                    printf("%d", s);
                    free(a);
                """.trimIndent()),
                mc("What is a memory leak?", "Heap memory that is allocated but never freed", "Writing outside an array", "Freeing memory twice", "Using an uninitialised variable", why = "The program loses the pointer to the block, so the memory can no longer be released."),
                mc("What happens if you read *p after free(p)?", "Undefined behaviour", "It safely returns 0", "It returns the old value always", "The compiler refuses", why = "The block no longer belongs to you. Set the pointer to NULL after freeing it.")
            )
        ),
        Lesson(
            "File Handling", 5,
            "You work with files through a FILE pointer. fopen(name, mode) opens a file and returns NULL if it fails, so always check it. The modes are \"r\" to read, \"w\" to write (erasing old content) and \"a\" to append.\n\nfprintf and fscanf work like printf and scanf but take the file as first argument. fgets reads a line and fputs writes one. fscanf returns the number of values it read, which makes loops like while (fscanf(...) == 1) possible.\n\nAlways call fclose when you are finished so the buffered data is really written to disk.",
            """
            #include <stdio.h>

            int main(void) {
                FILE *f = fopen("notes.txt", "w");
                if (f == NULL) {
                    printf("cannot open\n");
                    return 1;
                }
                fprintf(f, "Score: %d\n", 95);
                fclose(f);
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("Which fopen mode letter opens a file for writing and erases its old content?", "w", "\"w\" creates or empties the file. \"a\" would keep the old content and add at the end.", ""),
                mc("What does fopen return when the file cannot be opened?", "NULL", "0 as an int", "-1", "An empty file", why = "A NULL FILE pointer means failure, so check it before using the file.")
            ),
            simple = "A file is a notebook in a locker. fopen is signing it out at the desk, and the clerk says 'not found' (NULL) if it does not exist. You write or read through the FILE pointer, and fclose is handing it back so your last notes are really saved.",
            quiz = listOf(
                mc("What does opening a file with mode \"a\" do?", "Writes new data at the end and keeps the old content", "Erases the file first", "Opens it read-only", "Fails if the file exists", why = "\"a\" stands for append."),
                ty("What does this print?", "60", "The numbers 10, 20 and 30 are written and then read back, and their sum is 60.", """
                    FILE *f = fopen("n.txt", "w");
                    fprintf(f, "%d %d %d", 10, 20, 30);
                    fclose(f);
                    f = fopen("n.txt", "r");
                    int a, b, c;
                    fscanf(f, "%d %d %d", &a, &b, &c);
                    fclose(f);
                    printf("%d", a + b + c);
                """.trimIndent()),
                mc("Why should you call fclose?", "To flush the buffered data and release the file", "To delete the file", "To make the file read-only", "To rewind to the start", why = "Data may stay in a buffer until the file is closed."),
                ty("The file data.txt contains the text 7 8 9. What does this print?", "3", "fscanf succeeds three times, and at the end of the file it no longer returns 1, so count is 3.", """
                    FILE *f = fopen("data.txt", "r");
                    int v, count = 0;
                    while (fscanf(f, "%d", &v) == 1) {
                        count++;
                    }
                    fclose(f);
                    printf("%d", count);
                """.trimIndent())
            )
        ),
        Lesson(
            "Preprocessor & Macros", 5,
            "Before compiling, the preprocessor handles every line that starts with #. #include pastes a header file in, and #define creates a macro, which is plain text replacement: #define PI 3.14159.\n\nMacros can take arguments, like #define SQ(x) ((x) * (x)). The extra brackets matter, because the replacement is pure text and operator precedence can break it. A macro argument with side effects may even run twice.\n\n#ifdef, #ifndef, #else and #endif include code only if a macro is defined. Header files use #ifndef include guards so they are not included twice.",
            """
            #include <stdio.h>

            #define PI 3.14159
            #define SQ(x) ((x) * (x))
            #define DEBUG

            int main(void) {
                printf("%.2f\n", PI * SQ(2));
            #ifdef DEBUG
                printf("debug on\n");
            #endif
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "9", "SQ(3) expands to ((3) * (3)), which is 9.", """
                    #define SQ(x) ((x) * (x))
                    int main(void) {
                        printf("%d", SQ(3));
                        return 0;
                    }
                """.trimIndent()),
                mc("What does #define PI 3.14 do?", "Replaces the text PI with 3.14 before compiling", "Creates a variable in memory", "Creates a function", "Declares a constant of type double", why = "A macro is substituted as text by the preprocessor, and no variable exists at run time.")
            ),
            simple = "The preprocessor is an editor who goes through your page with find-and-replace before anyone reads it. It does not understand maths, it just swaps text, which is why a macro without protective brackets can come out as something you did not mean.",
            quiz = listOf(
                ty("What does this print?", "5", "The macro expands to 3+1*2, and multiplication goes first: 3 + 2 = 5.", """
                    #define DOUBLE(x) x*2
                    int main(void) {
                        printf("%d", DOUBLE(3+1));
                        return 0;
                    }
                """.trimIndent()),
                ty("What does this print?", "16", "MAX(3, 8) becomes 8 and 8 * 2 is 16.", """
                    #define MAX(a, b) ((a) > (b) ? (a) : (b))
                    int main(void) {
                        printf("%d", MAX(3, 8) * 2);
                        return 0;
                    }
                """.trimIndent()),
                mc("DEBUG is never defined. What does this print?", "end", "dbg end", "dbg", "Nothing", why = "The block between #ifdef and #endif is removed when DEBUG is not defined.", code = """
                    int main(void) {
                    #ifdef DEBUG
                        printf("dbg ");
                    #endif
                        printf("end");
                        return 0;
                    }
                """.trimIndent()),
                mc("What is an include guard (#ifndef ... #define ... #endif) for?", "To stop a header from being included twice", "To make code run faster", "To hide code from the linker", "To check types", why = "Including the same declarations twice can cause redefinition errors.")
            )
        ),
        Lesson(
            "Enums, Unions & Bit Operations", 5,
            "An enum gives names to integer constants. Without explicit values they count up from 0, and a value after an explicit one continues from it: enum { A = 5, B } makes B equal to 6.\n\nA union looks like a struct, but all of its members share the same memory, so only one member holds a meaningful value at a time.\n\nBitwise operators work on the individual bits of integers: & (and), | (or), ^ (xor), ~ (not), << (shift left) and >> (shift right). x << n multiplies by 2 to the power n, and flags are set, cleared and tested with masks.",
            """
            #include <stdio.h>

            enum Color { RED, GREEN, BLUE };

            union Data {
                int i;
                float f;
            };

            int main(void) {
                enum Color c = BLUE;
                int flags = 0;
                flags |= (1 << 2);
                union Data d;
                d.i = 42;
                printf("%d %d %d\n", c, flags, d.i);
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "2", "RED is 0, GREEN is 1 and BLUE is 2.", """
                    enum Color { RED, GREEN, BLUE };
                    printf("%d", BLUE);
                """.trimIndent()),
                mc("What does x << 1 do to a small positive int x?", "Doubles it", "Halves it", "Adds 1", "Negates it", why = "Shifting left by one place multiplies by 2.")
            ),
            simple = "An enum is a menu where every dish has a number you do not have to remember. A union is a single hotel room that several guests may book, but only one can sleep there at a time. Bit operations are a row of light switches: you can flip or check one switch without touching the others.",
            quiz = listOf(
                ty("What does this print?", "9", "B follows A = 5, so B is 6. E follows D = 2, so E is 3. And 6 + 3 is 9.", """
                    enum C { A = 5, B, D = 2, E };
                    printf("%d", B + E);
                """.trimIndent()),
                ty("What does this print?", "8", "12 is 1100 and 10 is 1010 in binary. Only the highest bit is set in both, giving 1000, which is 8.", """
                    printf("%d", 12 & 10);
                """.trimIndent()),
                ty("What does this print?", "6", "5 is 101 and 3 is 011. XOR keeps the bits that differ, which gives 110, so 6.", """
                    printf("%d", 5 ^ 3);
                """.trimIndent()),
                mc("What is true about the members of a union?", "They share the same memory", "Each has its own separate memory", "They are all stored on the heap", "Only int members are allowed", why = "Writing one member overwrites the others, because they overlap.")
            )
        ),
        Lesson(
            "Sorting & Searching", 5,
            "Linear search checks the elements one by one and works on any array. Binary search needs a sorted array: it compares with the middle element and throws away half of the array each step, so it takes about log2(n) steps.\n\nBubble sort repeatedly swaps neighbouring elements that are in the wrong order. Selection sort finds the smallest element and swaps it to the front. Insertion sort builds a sorted part one element at a time. All three take about n squared steps for n elements.\n\nIn real programs you can call qsort from stdlib.h, which sorts any array using a comparison function you provide.",
            """
            #include <stdio.h>

            int main(void) {
                int a[] = {5, 2, 9, 1};
                int n = 4;
                for (int i = 0; i < n - 1; i++) {
                    for (int j = 0; j < n - 1 - i; j++) {
                        if (a[j] > a[j + 1]) {
                            int t = a[j];
                            a[j] = a[j + 1];
                            a[j + 1] = t;
                        }
                    }
                }
                int lo = 0, hi = n - 1, target = 5, found = -1;
                while (lo <= hi) {
                    int mid = (lo + hi) / 2;
                    if (a[mid] == target) { found = mid; break; }
                    if (a[mid] < target) lo = mid + 1;
                    else hi = mid - 1;
                }
                printf("index %d\n", found);
                return 0;
            }
            """.trimIndent(),
            listOf(
                ty("What index does this print?", "1", "Linear search finds 7 at the second position, which is index 1.", """
                    int a[] = {4, 7, 9};
                    int idx = -1;
                    for (int i = 0; i < 3; i++) {
                        if (a[i] == 7) { idx = i; break; }
                    }
                    printf("%d", idx);
                """.trimIndent()),
                mc("What must be true before you use binary search?", "The array must be sorted", "The array must have an even length", "The values must be positive", "The array must be on the heap", why = "Binary search decides which half to drop by assuming the order.")
            ),
            simple = "Linear search is looking for a name by reading every line of a phone book from the top. Binary search is opening the book in the middle, seeing you are too far, and ripping away the wrong half, again and again. It only works because the names are already in alphabetical order.",
            quiz = listOf(
                ty("What does this print?", "321", "One bubble pass turns 4 3 2 1 into 3 2 1 4, so the first three elements read 3, 2, 1.", """
                    int a[] = {4, 3, 2, 1};
                    for (int j = 0; j < 3; j++) {
                        if (a[j] > a[j + 1]) {
                            int t = a[j]; a[j] = a[j + 1]; a[j + 1] = t;
                        }
                    }
                    printf("%d", a[0] * 100 + a[1] * 10 + a[2]);
                """.trimIndent()),
                ty("What does this print?", "5", "The smallest value, 1, is swapped with the first element, so the array becomes 1 2 9 5.", """
                    int a[] = {5, 2, 9, 1};
                    int min = 0;
                    for (int i = 1; i < 4; i++) {
                        if (a[i] < a[min]) min = i;
                    }
                    int t = a[0]; a[0] = a[min]; a[min] = t;
                    printf("%d", a[3]);
                """.trimIndent()),
                ty("What does this print?", "2", "The first middle is index 3 (value 7), which is too small, so lo becomes 4. The next middle is index 5 (value 11), a hit after 2 rounds.", """
                    int a[] = {1, 3, 5, 7, 9, 11, 13};
                    int lo = 0, hi = 6, steps = 0;
                    while (lo <= hi) {
                        int mid = (lo + hi) / 2;
                        steps++;
                        if (a[mid] == 11) break;
                        if (a[mid] < 11) lo = mid + 1;
                        else hi = mid - 1;
                    }
                    printf("%d", steps);
                """.trimIndent()),
                mc("What is the worst-case time of binary search on n sorted elements?", "O(log n)", "O(n)", "O(n squared)", "O(1)", why = "The search range is halved at every step.")
            )
        )
    ),
    extra = emptyList()
)
