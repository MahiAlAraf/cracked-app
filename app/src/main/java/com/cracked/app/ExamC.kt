package com.cracked.app

internal fun cExam(): List<Question> = listOf(
    ty("What does this print?", "0", "Comparisons chain left to right: 3 > 2 is 1, and then 1 > 1 is false, which is 0.", """
        printf("%d", 3 > 2 > 1);
    """.trimIndent()),
    ty("What does this print?", "1", "In 3u - 5 the int is converted to unsigned, so the subtraction wraps around to a huge positive number, which is greater than 0.", """
        unsigned int u = 3;
        printf("%d", u - 5 > 0);
    """.trimIndent()),
    ty("What does this print?", "d1", "No case matches 5, so execution starts at default and prints d. It then falls through into case 1, prints 1, and break stops it.", """
        int n = 5;
        switch (n) {
            default: printf("d");
            case 1: printf("1"); break;
            case 2: printf("2");
        }
    """.trimIndent()),
    ty("What does this print?", "123", "The condition i++ < 3 compares the old value and then increments, so the body sees 1, 2, 3. At the fourth test 3 < 3 fails.", """
        int i = 0;
        while (i++ < 3) printf("%d", i);
    """.trimIndent()),
    ty("What does this print?", "11", "*p++ = 9 stores 9 in a[0] and then moves p to a[1]. Then a[0] + *p is 9 + 2.", """
        int a[] = {1, 2, 3, 4};
        int *p = a;
        *p++ = 9;
        printf("%d", a[0] + *p);
    """.trimIndent()),
    mc("What does this program do?", "It has undefined behaviour, because string literals must not be modified", "It prints Hi", "It prints hi", "It does not compile", why = "s points to a read-only string literal. Use char s[] = \"hi\"; if you want to change the text.", code = """
        char *s = "hi";
        s[0] = 'H';
        printf("%s", s);
    """.trimIndent()),
    ty("What does this print?", "17", "sizeof s is 20 (the whole array) and strlen is 3, so the difference is 17.", """
        char s[20] = "abc";
        printf("%d", (int)(sizeof s - strlen(s)));
    """.trimIndent()),
    ty("What does this print?", "10", "The function adds the last digit and recurses on the rest: 4 + 3 + 2 + 1.", """
        int f(int n) {
            return n == 0 ? 0 : n % 10 + f(n / 10);
        }
        int main(void) {
            printf("%d", f(1234));
            return 0;
        }
    """.trimIndent()),
    ty("What does this print?", "7", "The macro has no brackets, so ADD(1,2)*3 becomes 1+2*3, which is 1 + 6.", """
        #define ADD(a, b) a + b
        int main(void) {
            printf("%d", ADD(1, 2) * 3);
            return 0;
        }
    """.trimIndent()),
    mc("What does this program do?", "It has undefined behaviour, because the same block is freed twice", "It prints nothing and is always safe", "free(p) the second time returns an error code", "It does not compile", why = "Freeing a pointer a second time is a double free, which is undefined.", code = """
        int *p = malloc(sizeof(int));
        free(p);
        free(p);
    """.trimIndent()),
    ty("What does this print?", "48", "0xF0 is 11110000 and 0x3C is 00111100. The common bits are 00110000, which is 48.", """
        printf("%d", 0xF0 & 0x3C);
    """.trimIndent()),
    ty("What does this print?", "17", "f receives a copy, so a.x stays 1 and prints 1. g changes the original through a pointer, so the second print is 7.", """
        struct P { int x; };
        void f(struct P p) { p.x = 5; }
        void g(struct P *p) { p->x = 7; }
        int main(void) {
            struct P a = {1};
            f(a);
            printf("%d", a.x);
            g(&a);
            printf("%d", a.x);
            return 0;
        }
    """.trimIndent()),
    mc("Is this code valid C?", "No, an int cannot be assigned to a pointer without a cast", "Yes, p points to address 5", "Yes, p points to the variable x", "Yes, but p is NULL", why = "To point at x you must write &x. Assigning a plain int to a pointer is a constraint violation.", code = """
        int x = 5;
        int *p = x;
    """.trimIndent()),
    ty("What does this print?", "24", "continue in a do-while jumps to the condition test. Odd values of i skip the printf, so only 2 and 4 are printed, and the loop ends when i is 5.", """
        int i = 0;
        do {
            i++;
            if (i % 2) continue;
            printf("%d", i);
        } while (i < 5);
    """.trimIndent())
)
