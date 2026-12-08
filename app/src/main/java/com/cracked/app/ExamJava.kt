package com.cracked.app

internal fun javaExam(): List<Question> = listOf(
    ty("What does this print?", "false", "new String always creates a new object, and == compares references.", """
        String a = "hi";
        String b = new String("hi");
        System.out.println(a == b);
    """.trimIndent()),
    ty("What does this print?", "12", "x++ gives 5 and x becomes 6, then ++x makes it 7. 5 + 7 = 12.", """
        int x = 5;
        x = x++ + ++x;
        System.out.println(x);
    """.trimIndent()),
    ty("What does this print?", "3345", "1 + 2 is 3, then + \"3\" starts string joining: \"33\", \"334\", \"3345\".", """System.out.println(1 + 2 + "3" + 4 + 5);"""),
    mc("What does System.out.println('a' + 1); print?", "98", "a1", "b", "It does not compile",
        why = "A char plus an int is an int. 'a' is 97."),
    ty("What does this print?", "9", "Arrays are objects. b points to the same array as a.", """
        int[] a = {1, 2, 3};
        int[] b = a;
        b[0] = 9;
        System.out.println(a[0]);
    """.trimIndent()),
    mc("What does final mean on a reference variable?", "The variable cannot point to another object, but the object can change", "The object can never change", "The variable cannot be read", "The object is deleted after use",
        why = "final fixes the reference, not the state of the object it points to."),
    ty("What does this print?", "4.0", "10 / 4 is integer division and gives 2. Then 2 * 2.0 is 4.0.", "System.out.println(10 / 4 * 2.0);"),
    mc("Which collection does NOT allow duplicate elements?", "HashSet", "ArrayList", "LinkedList", "ArrayDeque", why = "A Set holds each element at most once."),
    ty("What does this print? (no spaces)", "ABC", "The catch runs after the throw, and finally always runs last.", """
        try {
            System.out.print("A");
            throw new RuntimeException();
        } catch (Exception e) {
            System.out.print("B");
        } finally {
            System.out.print("C");
        }
    """.trimIndent()),
    ty("What does this print?", "false", "Integers outside the cache range -128 to 127 are separate objects, so == is false.", """
        Integer a = 128, b = 128;
        System.out.println(a == b);
    """.trimIndent()),
    ty("What does this print?", "dcba", "append returns the same builder, then reverse flips it.", """
        StringBuilder sb = new StringBuilder("ab");
        sb.append("cd").reverse();
        System.out.println(sb);
    """.trimIndent()),
    mc("Which keyword stops a method from being overridden in a subclass?", "final", "static", "abstract", "private protected", why = "final methods cannot be overridden."),
    ty("What does this print?", "0", "Casting to int truncates toward zero: 3 + (-3).", "System.out.println((int) 3.99 + (int) -3.99);"),
    mc("Which of these can hold instance fields with state?", "An abstract class", "An interface (before default state tricks)", "An enum constant list only", "A lambda",
        why = "Interfaces only hold constants. Abstract classes can have normal fields.")
)
