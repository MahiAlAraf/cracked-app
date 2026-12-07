package com.cracked.app

internal fun javaCourse() = Course(
    id = "java",
    name = "Java",
    tagline = "Typed, structured, everywhere",
    lessons = listOf(
        Lesson(
            "Hello World & Types", 5,
            "Every Java program starts in a main method inside a class. Variables need a declared type: int, double, boolean, char, String.\n\nSystem.out.println prints a line. Dividing two ints gives an int, so the decimals are dropped.",
            """
            public class Main {
                public static void main(String[] args) {
                    int age = 20;
                    String name = "Sam";
                    System.out.println(name + " is " + age);
                }
            }
            """.trimIndent(),
            listOf(
                mc("Which method is the entry point of a Java program?", "public static void main(String[] args)", "void start()", "static main()", "public void run()",
                    why = "The JVM looks for exactly this signature."),
                ty("What does this print?", "3", "Integer division drops the decimals.", """
                    int a = 7;
                    int b = 2;
                    System.out.println(a / b);
                """.trimIndent())
            )
        ),
        Lesson(
            "Conditions & Loops", 5,
            "if / else if / else choose a path. for loops count, while loops test first, do-while loops run the body once before testing.",
            """
            for (int i = 1; i <= 3; i++) {
                if (i % 2 == 0) {
                    System.out.println(i + " even");
                } else {
                    System.out.println(i + " odd");
                }
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "6", "1 + 2 + 3.", """
                    int s = 0;
                    for (int i = 1; i <= 3; i++) {
                        s += i;
                    }
                    System.out.println(s);
                """.trimIndent()),
                mc("Which loop checks its condition AFTER running the body once?", "do-while", "while", "for", "for-each",
                    why = "do-while always runs at least once.")
            )
        ),
        Lesson(
            "Arrays & Strings", 10,
            "An array has a fixed size: int[] a = {4, 8, 15}; a.length gives the size. Strings are objects with many methods: length(), toUpperCase(), equals().\n\nCompare string contents with equals, not ==.",
            """
            int[] scores = {4, 8, 15};
            System.out.println(scores[0] + " " + scores.length);
            String s = "hello";
            System.out.println(s.toUpperCase());
            System.out.println(s.equals("hello"));
            """.trimIndent(),
            listOf(
                ty("What does this print?", "3", "length is the number of elements.", """
                    int[] a = {4, 8, 15};
                    System.out.println(a.length);
                """.trimIndent()),
                mc("How do you compare the content of two Strings?", "a.equals(b)", "a == b", "a = b", "a.same(b)",
                    why = "== compares references, equals compares the text.")
            )
        ),
        Lesson(
            "Methods", 10,
            "A method has a return type, a name and parameters. void means it returns nothing. static methods belong to the class, not to an object.",
            """
            static int square(int n) {
                return n * n;
            }

            System.out.println(square(5));
            """.trimIndent(),
            listOf(
                ty("What does this print?", "25", "5 * 5.", """
                    static int sq(int n) { return n * n; }
                    // call:
                    System.out.println(sq(5));
                """.trimIndent()),
                mc("What does 'void' mean as a return type?", "The method returns nothing", "It returns null", "It returns 0", "The method is private",
                    why = "void methods do not hand back a value.")
            )
        ),
        Lesson(
            "Classes & Inheritance", 15,
            "A class describes objects. new creates one and runs its constructor. extends makes a subclass that inherits fields and methods; @Override replaces a method.",
            """
            class Animal {
                String sound() { return "..."; }
            }
            class Dog extends Animal {
                @Override
                String sound() { return "Woof"; }
            }
            Animal a = new Dog();
            System.out.println(a.sound());
            """.trimIndent(),
            listOf(
                mc("Which keyword is used to inherit from a class?", "extends", "implements", "inherits", "super",
                    why = "implements is for interfaces; extends is for classes."),
                mc("What does the new keyword do?", "Creates an object and calls its constructor", "Declares a variable", "Imports a class", "Creates a package",
                    why = "new allocates the object and runs the constructor.")
            )
        ),
        Lesson(
            "Collections & Exceptions", 15,
            "ArrayList grows as you add items. HashMap stores key-value pairs. try / catch handles errors; finally always runs.",
            """
            ArrayList<String> names = new ArrayList<>();
            names.add("Sam");
            names.add("Lee");
            System.out.println(names.size());
            try {
                int x = Integer.parseInt("abc");
            } catch (NumberFormatException e) {
                System.out.println("not a number");
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "2", "Two items were added.", """
                    ArrayList<Integer> list = new ArrayList<>();
                    list.add(3);
                    list.add(9);
                    System.out.println(list.size());
                """.trimIndent()),
                mc("Which block handles an exception?", "catch", "handle", "rescue", "except", why = "Java uses try / catch.")
            )
        )
    ),
    extra = listOf(
        mc("Which of these is NOT a primitive type?", "String", "int", "boolean", "double", why = "String is a class."),
        mc("Java source code is compiled into what?", "Bytecode", "HTML", "Assembly for one CPU only", "Plain text", why = "The JVM runs bytecode."),
        ty("What does this print?", "1", "% gives the remainder.", "System.out.println(10 % 3);"),
        mc("What is the default value of an int field?", "0", "null", "1", "undefined", why = "Numeric fields default to zero.")
    )
)
