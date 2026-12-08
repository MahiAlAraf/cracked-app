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
            ),
            simple = "Think of a variable as a labeled box that only fits one kind of thing: an int box holds whole numbers and a String box holds text. In Java you write the kind of box before its name, and every program starts at main, like the front door of a house.",
            quiz = listOf(
                ty("What does this print?", "2.0", "a / b is integer division giving 2, which is then stored as the double 2.0.", """
                    int a = 10;
                    int b = 4;
                    double c = a / b;
                    System.out.println(c);
                """.trimIndent()),
                ty("What does this print?", "3x12", "Evaluation goes left to right: 1 + 2 is 3, then the String x joins, then 1 and 2 are appended as text.", """
                    System.out.println(1 + 2 + "x" + 1 + 2);
                """.trimIndent()),
                mc("What does this print?", "b", "98", "a1", "It does not compile",
                    why = "c++ moves the char to the next character, and println prints a char as a letter.",
                    code = """
                    char c = 'a';
                    c++;
                    System.out.println(c);
                    """.trimIndent()),
                mc("Which line fails to compile?", "int x = 3.5;", "double d = 3;", "long l = 5;", "float f = 2;",
                    why = "A double cannot be stored in an int without a cast; the other lines widen safely.")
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
            ),
            simple = "A loop is like running laps on a track: you keep going around until a rule tells you to stop. In Java, for counts the laps, while checks the rule before each lap, and an if picks a path at a fork.",
            quiz = listOf(
                ty("What does this print?", "4", "i takes the values 0, 3, 6, 9, so the body runs four times.", """
                    int count = 0;
                    for (int i = 0; i < 10; i += 3) {
                        count++;
                    }
                    System.out.println(count);
                """.trimIndent()),
                ty("What does this print?", "120", "r becomes 5, then 20, then 60, then 120.", """
                    int n = 5;
                    int r = 1;
                    while (n > 1) {
                        r *= n;
                        n--;
                    }
                    System.out.println(r);
                """.trimIndent()),
                mc("What does this print?", "0 2", "0 1 2", "0 2 4", "2 3",
                    why = "continue skips i = 1, and break stops the loop at i = 3.",
                    code = """
                    for (int i = 0; i < 5; i++) {
                        if (i == 1) continue;
                        if (i == 3) break;
                        System.out.print(i + " ");
                    }
                    """.trimIndent()),
                mc("What is the final value printed?", "11", "10", "3", "12",
                    why = "A do-while runs its body once before testing, so x goes from 10 to 11 and then the test fails.",
                    code = """
                    int x = 10;
                    do {
                        x++;
                    } while (x < 3);
                    System.out.println(x);
                    """.trimIndent())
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
            ),
            simple = "An array is like an egg carton with numbered slots that start at 0, and the carton never gets bigger. A String is a necklace of letters you can measure and ask questions about. In Java you read a slot with a[0] and compare necklaces with equals.",
            quiz = listOf(
                ty("What does this print?", "12", "Only 3, 4 and 5 are greater than 2, and 3 + 4 + 5 is 12.", """
                    int[] a = {3, 1, 4, 1, 5};
                    int sum = 0;
                    for (int x : a) {
                        if (x > 2) sum += x;
                    }
                    System.out.println(sum);
                """.trimIndent()),
                ty("What does this print?", "2", "Indexes: b=0, a=1, n=2. indexOf returns the first match.", """
                    String s = "banana";
                    System.out.println(s.indexOf("n"));
                """.trimIndent()),
                mc("What happens when this runs?", "ArrayIndexOutOfBoundsException", "It prints 0", "It prints null", "It does not compile",
                    why = "A 3-element array has indexes 0 to 2, so index 3 is out of range.",
                    code = """
                    int[] a = new int[3];
                    System.out.println(a[3]);
                    """.trimIndent()),
                mc("What does this print?", "false true", "true true", "true false", "false false",
                    why = "new String always creates a separate object, so == is false, but the text is equal.",
                    code = """
                    String a = new String("hi");
                    String b = new String("hi");
                    System.out.println((a == b) + " " + a.equals(b));
                    """.trimIndent())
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
            ),
            simple = "A method is like a recipe card: you give it ingredients (parameters), it follows the steps, and it hands back a dish (the return value). In Java you write the card once and use it as many times as you like. void means the card does something but gives nothing back.",
            quiz = listOf(
                ty("What does this print?", "11", "f(2) is 5, then f(5) is 11.", """
                    static int f(int x) { return x * 2 + 1; }
                    // call:
                    System.out.println(f(f(2)));
                """.trimIndent()),
                ty("What does this print?", "5", "Java passes a copy of the int, so the original v is unchanged.", """
                    static void change(int n) { n = 99; }
                    // call:
                    int v = 5;
                    change(v);
                    System.out.println(v);
                """.trimIndent()),
                mc("What does this print?", "intdouble", "intint", "doubledouble", "It does not compile",
                    why = "Overload resolution picks the version matching the argument types: 3 is an int and 3.0 is a double.",
                    code = """
                    static String show(int x) { return "int"; }
                    static String show(double x) { return "double"; }
                    // call:
                    System.out.println(show(3) + show(3.0));
                    """.trimIndent()),
                mc("Why does this method not compile?", "It has no return on the path where x <= 0", "Methods cannot contain if", "int cannot be returned", "x must be final",
                    why = "Every path of a non-void method must return a value.",
                    code = """
                    static int f(int x) {
                        if (x > 0) {
                            return 1;
                        }
                    }
                    """.trimIndent())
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
            ),
            simple = "A class is a cookie cutter and the objects are the cookies you stamp out with it. Every cookie has the same shape but can have its own icing. In Java, extends lets a new cutter start from an old one and add or change a few things.",
            quiz = listOf(
                ty("What does this print?", "2", "b and a point to the same object, so both inc() calls change the same n.", """
                    class Counter { int n; void inc() { n++; } }
                    // call:
                    Counter a = new Counter();
                    Counter b = a;
                    a.inc();
                    b.inc();
                    System.out.println(a.n);
                """.trimIndent()),
                mc("What does this print?", "AB", "BA", "A", "B",
                    why = "A subclass constructor first runs the parent constructor, then its own body.",
                    code = """
                    class A { A() { System.out.print("A"); } }
                    class B extends A { B() { System.out.print("B"); } }
                    new B();
                    """.trimIndent()),
                ty("What does this print?", "C", "The object really is a C, so the overridden method runs.", """
                    class P { String who() { return "P"; } }
                    class C extends P { String who() { return "C"; } }
                    // call:
                    P p = new C();
                    System.out.println(p.who());
                """.trimIndent()),
                mc("Inside a subclass method, what does super.who() do?", "Calls the parent class version of who()", "Calls the same method again", "Creates a new parent object", "Deletes the method",
                    why = "super refers to the parent part of the object.")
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
            ),
            simple = "An ArrayList is a shopping list that grows as you add items, and a HashMap is a phone book that finds a number from a name. try / catch is a safety net under a trapeze: if something goes wrong, you land in catch instead of crashing. In Java, finally is the cleanup crew that always comes.",
            quiz = listOf(
                ty("What does this print?", "6", "add(1, 6) inserts at index 1, giving [5, 6, 7].", """
                    ArrayList<Integer> l = new ArrayList<>();
                    l.add(5);
                    l.add(7);
                    l.add(1, 6);
                    System.out.println(l.get(1));
                """.trimIndent()),
                ty("What does this print?", "1 2", "Putting the same key twice replaces the old value, so size stays 1 and the value is 2.", """
                    HashMap<String, Integer> m = new HashMap<>();
                    m.put("a", 1);
                    m.put("a", 2);
                    System.out.println(m.size() + " " + m.get("a"));
                """.trimIndent()),
                mc("What does this print?", "ACD", "ABD", "ABCD", "AD",
                    why = "1/0 throws before B prints, catch prints C, and finally always prints D.",
                    code = """
                    try {
                        System.out.print("A");
                        int x = 1 / 0;
                        System.out.print("B");
                    } catch (ArithmeticException e) {
                        System.out.print("C");
                    } finally {
                        System.out.print("D");
                    }
                    """.trimIndent()),
                mc("What happens when you call remove(0) on an empty ArrayList?", "IndexOutOfBoundsException", "It returns null", "It returns 0", "Nothing happens",
                    why = "There is no element at index 0, so the list throws.")
            )
        ),
        Lesson(
            "Strings & StringBuilder", 15,
            "A String is immutable: once created it never changes. Methods such as toUpperCase or replace return a NEW String, so you must store the result.\n\nUseful methods: length, charAt, substring(start, end) where end is excluded, indexOf, trim, split, replace, equals, compareTo, and String.join.\n\nLiterals with the same text share one object, which is why == can seem to work by accident. Always use equals to compare content.\n\nBuilding text with + in a loop creates many temporary Strings. StringBuilder keeps one mutable buffer: append, insert, reverse, setLength and toString are the main tools.",
            """
            String s = "  Java Rocks  ";
            String t = s.trim();
            System.out.println(t.length());
            System.out.println(t.substring(0, 4));
            System.out.println(t.toUpperCase().replace("O", "0"));
            String[] parts = "a,b,c".split(",");
            System.out.println(parts.length + " " + String.join("-", parts));
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 3; i++) {
                sb.append(i).append(",");
            }
            sb.setLength(sb.length() - 1);
            System.out.println(sb.reverse());
            """.trimIndent(),
            listOf(
                ty("What does this print?", "hello", "Strings are immutable: toUpperCase returned a new String that was thrown away.", """
                    String s = "hello";
                    s.toUpperCase();
                    System.out.println(s);
                """.trimIndent()),
                mc("Why use StringBuilder to build text in a loop?", "It edits one buffer instead of creating a new String each time", "It makes the text uppercase", "It compares Strings faster", "It prevents null values",
                    why = "Each + on Strings creates a new object; StringBuilder appends in place.")
            ),
            simple = "A String is like a sentence printed in ink: you cannot erase a letter, you can only print a fresh copy with the change. A StringBuilder is a whiteboard where you can add, insert and flip text freely. In Java you build on the whiteboard and call toString when you want the final printed copy.",
            quiz = listOf(
                ty("What does this print?", "gram", "substring(3, 7) takes indexes 3 to 6: g, r, a, m.", """
                    System.out.println("programming".substring(3, 7));
                """.trimIndent()),
                ty("What does this print?", "aXbc3", "insert(1, X) gives aXbc, then append(1 + 2) appends the number 3.", """
                    StringBuilder sb = new StringBuilder("abc");
                    sb.insert(1, "X");
                    sb.append(1 + 2);
                    System.out.println(sb);
                """.trimIndent()),
                mc("What does this print?", "true false true", "true true true", "false false true", "true false false",
                    why = "Equal literals share one object, new String makes a separate one, and equals compares the text.",
                    code = """
                    String a = "hi";
                    String b = "hi";
                    String c = new String("hi");
                    System.out.println((a == b) + " " + (a == c) + " " + a.equals(c));
                    """.trimIndent()),
                mc("What is the length of the array returned by this call?", "4", "3", "5", "2",
                    why = "The pieces are a, b, an empty String, and c.",
                    code = """
                    "a,b,,c".split(",")
                    """.trimIndent())
            )
        ),
        Lesson(
            "Objects: Encapsulation & static", 15,
            "Encapsulation means hiding the data inside an object. Mark fields private and give controlled access through methods (getters and setters), so the object can reject invalid values.\n\nA constructor has the class name and no return type. You can write several with different parameters (overloading), and this(...) lets one constructor call another.\n\nInside a method, this is the current object. It is most often used to tell a field apart from a parameter with the same name: this.balance = balance.\n\nA static member belongs to the class itself, not to any single object. All objects share one static field, and a static method cannot use this or instance fields directly.",
            """
            class Account {
                private double balance;
                private static int count = 0;
                Account(double balance) { this.balance = balance; count++; }
                Account() { this(0); }
                void deposit(double amt) { if (amt > 0) { balance += amt; } }
                double getBalance() { return balance; }
                static int getCount() { return count; }
            }
            Account a = new Account(50);
            Account b = new Account();
            a.deposit(25);
            b.deposit(-5);
            System.out.println(a.getBalance() + " " + b.getBalance());
            System.out.println(Account.getCount());
            """.trimIndent(),
            listOf(
                ty("What does this print?", "3", "made is one shared static field, incremented by each of the three constructors.", """
                    class Box { static int made = 0; Box() { made++; } }
                    // call:
                    new Box();
                    new Box();
                    new Box();
                    System.out.println(Box.made);
                """.trimIndent()),
                mc("Why make fields private and use methods?", "So the class can validate and control changes to its data", "To make the program run faster", "Because Java forbids public fields", "To avoid writing constructors",
                    why = "Encapsulation lets the class protect its own rules, like rejecting a negative deposit.")
            ),
            simple = "An object is like an ATM: you cannot reach inside and grab the cash, you can only press buttons that follow the bank's rules. That is encapsulation. A static field is like the sign on the shop door that everyone shares, such as how many customers came today, while this means just me, this particular object.",
            quiz = listOf(
                ty("What does this print?", "0", "In the constructor x = x assigns the parameter to itself; without this.x the field stays at its default 0.", """
                    class P { int x; P(int x) { x = x; } }
                    // call:
                    System.out.println(new P(5).x);
                """.trimIndent()),
                ty("What does this print?", "9", "The ids are 1, 2 and 3 (sum 6) and n ends at 3, so 6 + 3 = 9.", """
                    class C {
                        static int n = 0;
                        int id;
                        C() { n++; id = n; }
                    }
                    // call:
                    C a = new C();
                    C b = new C();
                    C c = new C();
                    System.out.println(a.id + b.id + c.id + C.n);
                """.trimIndent()),
                mc("Which statement about a static method is true?", "It cannot use this or instance fields directly", "It can only be called on an object", "It must return void", "It cannot take parameters",
                    why = "A static method belongs to the class, so there is no current object for this."),
                mc("What does this print?", "12", "21", "1", "2",
                    why = "this() runs the no-argument constructor first (prints 1), then the rest of T(int) prints 2.",
                    code = """
                    class T {
                        T() { System.out.print("1"); }
                        T(int a) { this(); System.out.print("2"); }
                    }
                    new T(5);
                    """.trimIndent())
            )
        ),
        Lesson(
            "Inheritance & Polymorphism", 20,
            "A subclass inherits the fields and methods of its parent with extends, and can replace a method by overriding it with @Override. super.method() calls the parent version and super(...) calls the parent constructor.\n\nA constructor chain always runs from the top: the parent constructor completes before the child body starts. If you write no super call, Java inserts super().\n\nPolymorphism means a variable of the parent type can hold any child object. When you call a method, Java runs the version of the ACTUAL object (dynamic dispatch), not of the variable type.\n\nOverloading (same name, different parameters, chosen at compile time) is different from overriding (same signature in a subclass, chosen at run time). final stops a method from being overridden, and instanceof checks an object's type.",
            """
            class Shape {
                String name() { return "shape"; }
                void describe() { System.out.println("I am a " + name()); }
            }
            class Circle extends Shape {
                @Override String name() { return "circle"; }
            }
            class Square extends Shape {
                @Override String name() { return "square, not a " + super.name(); }
            }
            Shape[] all = { new Shape(), new Circle(), new Square() };
            for (Shape s : all) {
                s.describe();
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "true", "The object is a String, which is also an Object.", """
                    Object o = "hi";
                    System.out.println(o instanceof String);
                """.trimIndent()),
                mc("What decides which overridden method runs?", "The actual type of the object at run time", "The declared type of the variable", "The order of the methods in the file", "The name of the parameter",
                    why = "This is dynamic dispatch, the heart of polymorphism.")
            ),
            simple = "Think of a family recipe: a child may rewrite grandma's recipe but can still say do grandma's steps first, which is super. Polymorphism is like a TV remote whose play button works on any device you point it at. In Java the parent-typed variable is the remote, and the real object decides what happens.",
            quiz = listOf(
                ty("What does this print?", "abc", "Constructors run from the top of the chain down to the child.", """
                    class A { A() { System.out.print("a"); } }
                    class B extends A { B() { System.out.print("b"); } }
                    class C extends B { C() { System.out.print("c"); } }
                    // call:
                    new C();
                """.trimIndent()),
                mc("What does this print?", "B", "A", "AB", "Nothing",
                    why = "g() calls f(), and since the object is a B, the overridden f() runs.",
                    code = """
                    class A {
                        void f() { System.out.print("A"); }
                        void g() { f(); }
                    }
                    class B extends A {
                        void f() { System.out.print("B"); }
                    }
                    new B().g();
                    """.trimIndent()),
                ty("What does this print?", "A", "Fields are not polymorphic: the variable type A decides which n is read.", """
                    class A { String n = "A"; }
                    class B extends A { String n = "B"; }
                    // call:
                    A x = new B();
                    System.out.println(x.n);
                """.trimIndent()),
                mc("What does final on a method mean?", "Subclasses cannot override it", "It cannot be called", "It runs last", "It must return a value",
                    why = "final methods are locked against overriding.")
            )
        ),
        Lesson(
            "Abstract Classes & Interfaces", 20,
            "An abstract class cannot be instantiated. It can hold fields, normal methods, constructors and abstract methods (no body) that subclasses must implement.\n\nAn interface is a pure contract: a list of methods a class promises to provide. A class uses implements and may implement many interfaces, but it can extend only one class.\n\nSince Java 8 an interface can offer default methods with a body, and static methods. Interface fields are always public static final constants.\n\nChoose an abstract class for shared state and code among related classes, and an interface for a capability that unrelated classes can share, such as Comparable or Runnable. Programming to the interface keeps code flexible.",
            """
            interface Flyer {
                void fly();
                default String kind() { return "flyer"; }
            }
            abstract class Bird implements Flyer {
                abstract String sound();
                public void fly() { System.out.println(sound() + " and flap"); }
            }
            class Crow extends Bird {
                String sound() { return "Caw"; }
            }
            Flyer f = new Crow();
            f.fly();
            System.out.println(f.kind());
            """.trimIndent(),
            listOf(
                ty("What does this print?", "hi", "P inherits the default method from the interface.", """
                    interface Greeter { default String hi() { return "hi"; } }
                    class P implements Greeter {}
                    // call:
                    System.out.println(new P().hi());
                """.trimIndent()),
                mc("How many classes can one Java class extend directly?", "One", "Two", "As many as needed", "None",
                    why = "Java has single class inheritance, but a class can implement many interfaces.")
            ),
            simple = "An interface is like a job posting: it says must be able to fly and does not care who applies. An abstract class is a half-built house plan: some rooms are finished and some are marked you must build this. In Java, you cannot move into the plan itself, only into a finished house made from it.",
            quiz = listOf(
                ty("What does this print?", "42", "twice() calls the subclass v() which returns 21, then doubles it.", """
                    abstract class A {
                        abstract int v();
                        int twice() { return v() * 2; }
                    }
                    class B extends A { int v() { return 21; } }
                    // call:
                    System.out.println(new B().twice());
                """.trimIndent()),
                mc("Given abstract class Shape, which line does NOT compile?", "Shape s = new Shape();", "Shape s = null;", "Shape[] arr = new Shape[2];", "class Sq extends Shape { }",
                    why = "You cannot instantiate an abstract class; an array of that type or a null reference is fine."),
                ty("What does this print?", "8", "Interface fields are implicit public static final constants.", """
                    interface X { int V = 7; }
                    // call:
                    System.out.println(X.V + 1);
                """.trimIndent()),
                mc("What does this print?", "BA", "AB", "A", "B",
                    why = "B overrides w() and calls the A version through A.super.w(), giving B followed by A.",
                    code = """
                    interface A { default String w() { return "A"; } }
                    interface B extends A {
                        default String w() { return "B" + A.super.w(); }
                    }
                    class C implements B {}
                    System.out.println(new C().w());
                    """.trimIndent())
            )
        ),
        Lesson(
            "Enums & Records", 15,
            "An enum is a fixed set of named constants, such as days or levels. Constants are objects: an enum can have fields, a constructor and methods. values() lists them, valueOf(name) looks one up, and ordinal() gives its position starting at 0.\n\nenums work well in switch statements and are safer than int or String codes because the compiler checks them.\n\nA record (Java 16+) is a short way to declare an immutable data class. The header record Point(int x, int y) generates private final fields, a constructor, accessors x() and y(), equals, hashCode and toString.\n\nYou can still add methods to a record, but its fields cannot change after creation.",
            """
            enum Level {
                LOW(1), MEDIUM(5), HIGH(10);
                private final int weight;
                Level(int weight) { this.weight = weight; }
                int weight() { return weight; }
            }
            record Point(int x, int y) {
                int sum() { return x + y; }
            }
            Level l = Level.MEDIUM;
            System.out.println(l + " " + l.weight() + " " + l.ordinal());
            Point p = new Point(3, 4);
            System.out.println(p + " " + p.x() + " " + p.sum());
            System.out.println(p.equals(new Point(3, 4)));
            """.trimIndent(),
            listOf(
                ty("What does this print?", "2", "ordinal() counts from 0: MON=0, TUE=1, WED=2.", """
                    enum Day { MON, TUE, WED }
                    // call:
                    System.out.println(Day.WED.ordinal());
                """.trimIndent()),
                mc("What does a record generate automatically?", "Constructor, accessors, equals, hashCode and toString", "Only a constructor", "Setters for every field", "A main method",
                    why = "Records are compact immutable data holders.")
            ),
            simple = "An enum is like a traffic light: it can only ever be red, yellow or green, never purple. A record is like a postcard with fixed boxes for the address: you fill it in once and nobody can scribble over it. In Java both save you from typos and boilerplate.",
            quiz = listOf(
                ty("What does this print?", "4", "valueOf(G) is the constant at index 1, and values() has length 3, so 1 + 3 = 4.", """
                    enum C { R, G, B }
                    // call:
                    System.out.println(C.valueOf("G").ordinal() + C.values().length);
                """.trimIndent()),
                ty("What does this print?", "10", "The accessors a() and b() return 2 and 5.", """
                    record P(int a, int b) {}
                    // call:
                    P p = new P(2, 5);
                    System.out.println(p.a() * p.b());
                """.trimIndent()),
                mc("What does this print?", "23", "2", "3", "234",
                    why = "case B has no break, so execution falls through into case C, which then breaks.",
                    code = """
                    enum S { A, B, C }
                    S s = S.B;
                    switch (s) {
                        case A: System.out.print("1");
                        case B: System.out.print("2");
                        case C: System.out.print("3"); break;
                        default: System.out.print("4");
                    }
                    """.trimIndent()),
                mc("Which is true about the fields of a record?", "They are final and cannot be changed after construction", "They are public and mutable", "They must be static", "They can only be Strings",
                    why = "Records are immutable by design.")
            )
        ),
        Lesson(
            "Generics", 15,
            "Generics let a class or method work with many types while the compiler still checks them. List<String> is a list that can only hold Strings, so no casts are needed and mistakes show up at compile time.\n\nYou declare a type parameter in angle brackets: class Box<T>. T is replaced by a real type when you use it, such as Box<String>. The diamond <> lets the compiler infer it on the right side.\n\nA generic method declares its own parameter before the return type: static <T> T first(List<T> list). A bound such as <T extends Comparable<T>> allows you to call compareTo.\n\nGenerics work only with reference types, so use Integer, not int. Also, List<Integer> is NOT a List<Object>: generics are invariant.",
            """
            class Box<T> {
                private T item;
                Box(T item) { this.item = item; }
                T get() { return item; }
            }
            static <T extends Comparable<T>> T max(T a, T b) {
                return a.compareTo(b) >= 0 ? a : b;
            }
            Box<String> b = new Box<>("hi");
            String s = b.get();
            System.out.println(s + " " + max(3, 9) + " " + max("pear", "apple"));
            List<Integer> nums = new ArrayList<>();
            nums.add(4);
            System.out.println(nums.get(0) + 1);
            """.trimIndent(),
            listOf(
                ty("What does this print?", "5", "get(0) returns an Integer, which unboxes so that 4 + 1 is 5.", """
                    List<Integer> nums = new ArrayList<>();
                    nums.add(4);
                    System.out.println(nums.get(0) + 1);
                """.trimIndent()),
                mc("What problem do generics solve?", "They catch wrong-type errors at compile time and remove casts", "They make code run faster", "They allow multiple inheritance", "They replace interfaces",
                    why = "The compiler enforces the element type for you.")
            ),
            simple = "A generic class is like a labeled storage box: the same box design works for apples or shoes, but once you label it Box of apples, the compiler stops you from putting shoes in. In Java the label goes in angle brackets, like List<String>.",
            quiz = listOf(
                ty("What does this print?", "xx", "first returns the element at index 0 of the list, which is x, twice.", """
                    static <T> T first(List<T> l) { return l.get(0); }
                    // call:
                    List<String> w = List.of("x", "y");
                    System.out.println(first(w) + first(w));
                """.trimIndent()),
                mc("Which declaration does NOT compile?", "List<int> a = new ArrayList<>();", "List<Integer> a = new ArrayList<>();", "List<String> a = new ArrayList<String>();", "Map<String, Integer> a = new HashMap<>();",
                    why = "Type arguments must be reference types; use Integer instead of int."),
                ty("What does this print?", "12", "max(7, 3) is 7 and max(2, 5) is 5; the two Integers are added to 12.", """
                    static <T extends Comparable<T>> T max(T a, T b) {
                        return a.compareTo(b) > 0 ? a : b;
                    }
                    // call:
                    System.out.println(max(7, 3) + max(2, 5));
                """.trimIndent()),
                mc("Why does the last line not compile?", "A List<Integer> is not a List<Object>; generics are invariant", "add is missing", "Integer cannot be stored in a list", "Diamond is not allowed",
                    why = "If it were allowed, you could add a String through b and break a.",
                    code = """
                    List<Integer> a = new ArrayList<>();
                    a.add(1);
                    List<Object> b = a;
                    """.trimIndent())
            )
        ),
        Lesson(
            "Collections Framework", 20,
            "The Collections Framework gives ready-made data structures behind interfaces. List keeps order and allows duplicates (ArrayList), Set rejects duplicates (HashSet, or TreeSet which keeps sorted order), and Map stores key-value pairs (HashMap, or TreeMap sorted by key).\n\nDeque (ArrayDeque) works at both ends: push and pop make a stack, addLast and pollFirst make a queue. Collections.sort sorts a list.\n\nDeclare variables with the interface type, for example List<String> list = new ArrayList<>(), so you can swap the implementation later.\n\nTo remove while looping, use an Iterator and its remove method. Removing from a list inside a for-each loop can throw ConcurrentModificationException. Also note that List.of creates an immutable list.",
            """
            List<String> list = new ArrayList<>(List.of("b", "a", "c", "a"));
            Set<String> set = new HashSet<>(list);
            Map<String, Integer> counts = new HashMap<>();
            for (String s : list) {
                counts.put(s, counts.getOrDefault(s, 0) + 1);
            }
            System.out.println(set.size() + " " + counts.get("a"));
            Collections.sort(list);
            System.out.println(list);
            Deque<Integer> stack = new ArrayDeque<>();
            stack.push(1);
            stack.push(2);
            System.out.println(stack.pop());
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().equals("a")) it.remove();
            }
            System.out.println(list);
            """.trimIndent(),
            listOf(
                ty("What does this print?", "2", "A Set ignores the duplicate 1.", """
                    Set<Integer> s = new HashSet<>();
                    s.add(1);
                    s.add(2);
                    s.add(1);
                    System.out.println(s.size());
                """.trimIndent()),
                mc("Which collection never holds duplicates?", "HashSet", "ArrayList", "ArrayDeque", "LinkedList",
                    why = "A Set is defined by uniqueness.")
            ),
            simple = "An ArrayList is a row of numbered lockers, a HashSet is a club list where each name can appear only once, and a HashMap is a dictionary that finds a meaning from a word. A Deque is a stack of plates you can take from either end. In Java you pick the container that matches how you want to store and find things.",
            quiz = listOf(
                ty("What does this print?", "cb", "The deque is c, a, b. pollFirst gives c and pollLast gives b.", """
                    Deque<String> q = new ArrayDeque<>();
                    q.addLast("a");
                    q.addLast("b");
                    q.addFirst("c");
                    System.out.println(q.pollFirst() + q.pollLast());
                """.trimIndent()),
                ty("What does this print?", "[a, m, z]", "A TreeMap keeps its keys sorted.", """
                    Map<String, Integer> m = new TreeMap<>();
                    m.put("z", 1);
                    m.put("a", 2);
                    m.put("m", 3);
                    System.out.println(m.keySet());
                """.trimIndent()),
                mc("What does this print?", "[1, 3]", "[1, 2, 3]", "[2, 3]", "[1, 3, 4]",
                    why = "remove(1) removes the element at index 1 (the 2); remove(Integer.valueOf(4)) removes the value 4.",
                    code = """
                    List<Integer> l = new ArrayList<>(List.of(1, 2, 3, 4));
                    l.remove(1);
                    l.remove(Integer.valueOf(4));
                    System.out.println(l);
                    """.trimIndent()),
                mc("What happens when this line runs?", "UnsupportedOperationException", "The list becomes [1, 2, 3, 4]", "It prints 4", "It does not compile",
                    why = "List.of returns an immutable list, so add is not allowed.",
                    code = """
                    List<Integer> l = List.of(1, 2, 3);
                    l.add(4);
                    """.trimIndent())
            )
        ),
        Lesson(
            "Exceptions in Depth", 20,
            "Exceptions form a hierarchy under Throwable. Checked exceptions (such as IOException) extend Exception and the compiler forces you to catch them or declare them with throws. Unchecked exceptions extend RuntimeException (NullPointerException, IllegalArgumentException) and signal programming bugs.\n\nYou raise an error with throw new SomeException(message). To create your own, extend Exception (checked) or RuntimeException (unchecked) and pass the message to super.\n\nOrder catch blocks from most specific to most general. finally always runs, even after a return.\n\ntry-with-resources declares resources in parentheses. Anything that implements AutoCloseable is closed automatically, in reverse order, even when an exception happens.",
            """
            class LowFundsException extends Exception {
                LowFundsException(String msg) { super(msg); }
            }
            static void withdraw(int bal, int amt) throws LowFundsException {
                if (amt > bal) throw new LowFundsException("need " + (amt - bal) + " more");
                System.out.println("ok");
            }
            try {
                withdraw(50, 20);
                withdraw(50, 80);
            } catch (LowFundsException e) {
                System.out.println("Error: " + e.getMessage());
            } finally {
                System.out.println("done");
            }
            try (Scanner sc = new Scanner("7 8")) {
                System.out.println(sc.nextInt() + sc.nextInt());
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "caught", "Index 2 does not exist in a 2-element array.", """
                    int[] a = new int[2];
                    try {
                        a[2] = 1;
                    } catch (ArrayIndexOutOfBoundsException e) {
                        System.out.println("caught");
                    }
                """.trimIndent()),
                mc("Which kind of exception must be caught or declared with throws?", "Checked exceptions", "Unchecked exceptions", "RuntimeException only", "None of them",
                    why = "The compiler enforces handling of checked exceptions.")
            ),
            simple = "Exceptions are like a fire alarm in a building: something goes wrong, the alarm rings, and the normal work stops until someone handles it. try is the room you are working in, catch is the person who responds, and finally is the check that you always turn off the lights. In Java, throws is a warning sign on the door saying this method may set off the alarm.",
            quiz = listOf(
                ty("What does this print?", "F1", "The finally block prints F before the returned value 1 is printed by println.", """
                    static int f() {
                        try {
                            return 1;
                        } finally {
                            System.out.print("F");
                        }
                    }
                    // call:
                    System.out.println(f());
                """.trimIndent()),
                mc("Which of these is a checked exception?", "IOException", "NullPointerException", "ArithmeticException", "IllegalArgumentException",
                    why = "The other three extend RuntimeException and are unchecked."),
                mc("What does this print?", "13", "23", "123", "3",
                    why = "The cast fails with ClassCastException, which the first matching catch handles; then 3 prints.",
                    code = """
                    try {
                        Object o = "s";
                        Integer i = (Integer) o;
                    } catch (ClassCastException e) {
                        System.out.print("1");
                    } catch (RuntimeException e) {
                        System.out.print("2");
                    }
                    System.out.print("3");
                    """.trimIndent()),
                mc("What is printed (each token is separated by a space)?", "open1 open2 body close2 close1", "open1 open2 body close1 close2", "open1 body close1 open2 close2", "body open1 open2 close1 close2",
                    why = "Resources open in order and close in reverse order after the body.",
                    code = """
                    class R implements AutoCloseable {
                        String n;
                        R(String n) { this.n = n; System.out.print("open" + n + " "); }
                        public void close() { System.out.print("close" + n + " "); }
                    }
                    try (R a = new R("1"); R b = new R("2")) {
                        System.out.print("body ");
                    }
                    """.trimIndent())
            )
        ),
        Lesson(
            "File I/O", 15,
            "Modern Java reads and writes files with java.nio.file. A Path names a file or folder (Path.of(\"notes.txt\")), and the Files class does the work: Files.write, Files.readAllLines, Files.readString, Files.exists.\n\nFor large files, read line by line with a BufferedReader (Files.newBufferedReader(path)) and its readLine method, which returns null at the end. A Scanner can also read from a Path or from a String, with nextLine, nextInt and hasNextInt.\n\nMost file methods throw the checked IOException, so you must catch it or declare throws IOException. Wrap readers and writers in try-with-resources so the file is closed even when something fails.",
            """
            static void demo() throws IOException {
                Path path = Path.of("notes.txt");
                Files.write(path, List.of("alpha", "beta", "gamma"));
                try (BufferedReader br = Files.newBufferedReader(path)) {
                    String line;
                    int n = 0;
                    while ((line = br.readLine()) != null) {
                        n++;
                        System.out.println(n + ": " + line);
                    }
                }
                try (Scanner sc = new Scanner(path)) {
                    System.out.println(sc.nextLine().length());
                }
                System.out.println(Files.readAllLines(path).size());
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "12", "hasNextInt keeps the loop going for 3, 4 and 5: the total is 12.", """
                    Scanner sc = new Scanner("3 4 5");
                    int total = 0;
                    while (sc.hasNextInt()) {
                        total += sc.nextInt();
                    }
                    System.out.println(total);
                """.trimIndent()),
                mc("Why use try-with-resources with files?", "The file is closed automatically even if an error occurs", "It makes the file larger", "It avoids using Path", "It skips the IOException",
                    why = "Readers and writers implement AutoCloseable.")
            ),
            simple = "A file is like a notebook in a drawer: you find it by its address (the Path), open it, read or write, and put it back. If you forget to close the drawer, things get messy, so try-with-resources shuts it for you. In Java, reading line by line is like running your finger down the page.",
            quiz = listOf(
                ty("What does this print?", "30", "hasNextInt becomes false at abc, so only 10 and 20 are summed.", """
                    Scanner sc = new Scanner("10 20 abc 30");
                    int sum = 0;
                    while (sc.hasNextInt()) {
                        sum += sc.nextInt();
                    }
                    System.out.println(sum);
                """.trimIndent()),
                mc("What happens when the file does not exist?", "It throws NoSuchFileException (an IOException)", "It returns an empty list", "It returns null", "It creates the file",
                    why = "readAllLines does not create files; it reports the problem with an IOException.",
                    code = """
                    List<String> lines = Files.readAllLines(Path.of("missing.txt"));
                    """.trimIndent()),
                ty("What does this print?", "a.txt", "getFileName returns only the last part of the path.", """
                    Path p = Path.of("data", "logs", "a.txt");
                    System.out.println(p.getFileName());
                """.trimIndent()),
                mc("What does this print?", "3", "2", "4", "1",
                    why = "The text has three lines: x, an empty line, and y; readLine returns the empty one as an empty String, not null.",
                    code = """
                    BufferedReader br = new BufferedReader(new StringReader("x\n\ny"));
                    int c = 0;
                    String l;
                    while ((l = br.readLine()) != null) {
                        c++;
                    }
                    System.out.println(c);
                    """.trimIndent())
            )
        ),
        Lesson(
            "Lambdas & Functional Interfaces", 20,
            "A functional interface has exactly one abstract method. A lambda is a short way to write an implementation of it: (parameters) -> expression.\n\nThe java.util.function package supplies common ones: Function<T,R> (apply), Predicate<T> (test, returns boolean), Consumer<T> (accept, returns nothing), Supplier<T> (get, takes nothing), BiFunction<A,B,R>. Runnable and Comparator are functional interfaces too.\n\nLambdas make sorting and loops short: list.sort((a, b) -> a.length() - b.length()) and list.forEach(System.out::println). A method reference such as String::length is a shortcut for a lambda that only calls one method.\n\nA lambda can read local variables only if they are final or effectively final (never reassigned).",
            """
            Function<Integer, Integer> twice = x -> x * 2;
            Predicate<String> isLong = s -> s.length() > 3;
            BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
            Supplier<String> hello = () -> "hello";
            Consumer<String> shout = s -> System.out.println(s.toUpperCase());
            System.out.println(twice.apply(5));
            System.out.println(isLong.test("tree") + " " + isLong.test("fig"));
            System.out.println(add.apply(2, 3));
            shout.accept(hello.get());
            List<String> names = new ArrayList<>(List.of("bob", "alexandra", "eve"));
            names.sort((a, b) -> a.length() - b.length());
            names.forEach(System.out::println);
            Runnable r = () -> System.out.println("run");
            r.run();
            """.trimIndent(),
            listOf(
                ty("What does this print?", "36", "The lambda squares its input.", """
                    Function<Integer, Integer> sq = n -> n * n;
                    System.out.println(sq.apply(6));
                """.trimIndent()),
                mc("What is a functional interface?", "An interface with exactly one abstract method", "An interface with no methods", "A class with only static methods", "An interface that cannot be implemented",
                    why = "That single method is what a lambda implements.")
            ),
            simple = "A lambda is like a sticky note with one tiny instruction, such as double this number, that you can hand to someone else to run later. A functional interface is the blank form that says what kind of note is allowed: one input, one output. In Java you pass the note into methods like sort or forEach instead of writing a whole class.",
            quiz = listOf(
                ty("What does this print?", "30", "andThen runs f first (2 + 1 = 3) and then g (3 * 10 = 30).", """
                    Function<Integer, Integer> f = x -> x + 1;
                    Function<Integer, Integer> g = x -> x * 10;
                    System.out.println(f.andThen(g).apply(2));
                """.trimIndent()),
                ty("What does this print?", "false", "negate flips the result of the predicate: 4 is even, so the negation is false.", """
                    Predicate<Integer> even = n -> n % 2 == 0;
                    System.out.println(even.negate().test(4));
                """.trimIndent()),
                mc("Why does this code not compile?", "A lambda cannot modify a local variable of the enclosing method", "Runnable needs a parameter", "count must be a double", "Lambdas cannot use ++",
                    why = "Captured locals must be effectively final.",
                    code = """
                    int count = 0;
                    Runnable r = () -> count++;
                    """.trimIndent()),
                mc("What does this print?", "14", "7", "12", "9",
                    why = "s.get() is 3 + 4 = 7, and m multiplies 7 by 2.",
                    code = """
                    Supplier<Integer> s = () -> 3 + 4;
                    BiFunction<Integer, Integer, Integer> m = (a, b) -> a * b;
                    System.out.println(m.apply(s.get(), 2));
                    """.trimIndent())
            )
        ),
        Lesson(
            "Streams API", 20,
            "A stream is a pipeline for processing a sequence of values without loops. You create it (list.stream(), Stream.of(...)), add intermediate steps, and finish with one terminal step.\n\nCommon intermediate operations: filter keeps matching elements, map transforms each element, sorted orders them, distinct removes duplicates, limit takes the first few. Common terminal operations: collect, toList, count, sum, reduce, anyMatch, forEach.\n\nStreams are lazy: nothing runs until a terminal operation is called. A stream does not change the original list, and it can be used only once.\n\nCollectors build results such as Collectors.toList, Collectors.joining and Collectors.groupingBy.",
            """
            List<Integer> nums = List.of(5, 2, 8, 1, 9, 4);
            List<Integer> evens = nums.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * 10)
                .collect(Collectors.toList());
            System.out.println(evens);
            int sum = nums.stream().mapToInt(Integer::intValue).sum();
            System.out.println(sum);
            System.out.println(nums.stream().sorted().limit(3).toList());
            System.out.println(nums.stream().anyMatch(n -> n > 8));
            String joined = Stream.of("a", "b", "c").collect(Collectors.joining("-"));
            System.out.println(joined);
            """.trimIndent(),
            listOf(
                ty("What does this print?", "2", "Only 3 and 4 are greater than 2.", """
                    List<Integer> l = List.of(1, 2, 3, 4);
                    System.out.println(l.stream().filter(n -> n > 2).count());
                """.trimIndent()),
                mc("What does the map operation do?", "Transforms each element into another value", "Removes elements", "Sorts the elements", "Ends the stream",
                    why = "map applies a function to every element.")
            ),
            simple = "A stream is like a factory conveyor belt: items roll past stations, one station throws away the bad ones (filter), another paints each one (map), and at the end everything is packed into a box (collect). In Java the original list stays untouched, and nothing moves until the final station asks for the result.",
            quiz = listOf(
                ty("What does this print?", "9", "The odd numbers are 1, 3 and 5, and they sum to 9.", """
                    System.out.println(Stream.of(1, 2, 3, 4, 5)
                        .filter(n -> n % 2 == 1)
                        .mapToInt(n -> n)
                        .sum());
                """.trimIndent()),
                ty("What does this print?", "6", "The lengths are 1, 2 and 3, reduced by addition starting from 0.", """
                    System.out.println(Stream.of("a", "bb", "ccc")
                        .map(String::length)
                        .reduce(0, Integer::sum));
                """.trimIndent()),
                mc("What does this print?", "end", "xyend", "endxy", "xend",
                    why = "Streams are lazy: with no terminal operation the peek step never runs.",
                    code = """
                    Stream<String> s = Stream.of("x", "y").peek(v -> System.out.print(v));
                    System.out.println("end");
                    """.trimIndent()),
                mc("What does the last line print?", "[hi, yo]", "[hey]", "[hi, yo, hey]", "2",
                    why = "groupingBy collects the Strings into lists keyed by their length; length 2 holds hi and yo.",
                    code = """
                    Map<Integer, List<String>> m = Stream.of("hi", "yo", "hey")
                        .collect(Collectors.groupingBy(String::length));
                    System.out.println(m.get(2));
                    """.trimIndent())
            )
        ),
        Lesson(
            "Concurrency", 20,
            "A Thread runs code at the same time as other threads. Create one with new Thread(runnable), call start() to launch it (calling run() directly would just run on the current thread), and join() to wait until it finishes.\n\nWhen several threads change the same data, updates can be lost: count++ is really read, add, write, so two threads can overwrite each other (a race condition). Mark a method synchronized so only one thread at a time can enter it.\n\nManaging raw threads gets tedious, so use an ExecutorService: Executors.newFixedThreadPool(n) creates a pool, submit(task) returns a Future, future.get() waits for the result, and shutdown() ends the pool.\n\nBoth join and get can throw InterruptedException, a checked exception.",
            """
            class Counter {
                private int n = 0;
                synchronized void inc() { n++; }
                int get() { return n; }
            }
            static void demo() throws Exception {
                Counter c = new Counter();
                Runnable job = () -> { for (int i = 0; i < 1000; i++) c.inc(); };
                Thread t1 = new Thread(job);
                Thread t2 = new Thread(job);
                t1.start(); t2.start();
                t1.join(); t2.join();
                System.out.println(c.get());
                ExecutorService pool = Executors.newFixedThreadPool(2);
                Future<Integer> f = pool.submit(() -> 6 * 7);
                System.out.println(f.get());
                pool.shutdown();
            }
            """.trimIndent(),
            listOf(
                ty("What does this print?", "ok", "get() waits for the task and returns its result.", """
                    ExecutorService p = Executors.newSingleThreadExecutor();
                    Future<String> f = p.submit(() -> "ok");
                    System.out.println(f.get());
                    p.shutdown();
                """.trimIndent()),
                mc("What does t.join() do?", "Waits until thread t has finished", "Starts thread t", "Stops thread t immediately", "Merges two threads into one",
                    why = "The calling thread blocks until t ends.")
            ),
            simple = "Threads are like several cooks sharing one kitchen: they can all work at once, but if two grab the same stove at the same time, the dish gets ruined. synchronized is the sign saying one cook at a time. In Java an ExecutorService is the manager who hands each task to a free cook so you do not hire them yourself.",
            quiz = listOf(
                mc("What does this print?", "hi then bye, always in that order", "bye then hi", "Either order", "Only hi",
                    why = "join makes the main thread wait for t, so hi is always printed before bye.",
                    code = """
                    Thread t = new Thread(() -> System.out.println("hi"));
                    t.start();
                    t.join();
                    System.out.println("bye");
                    """.trimIndent()),
                ty("What does this print?", "6", "join guarantees the thread finished, so total[0] is 5 and 5 + 1 is 6.", """
                    int[] total = {0};
                    Thread t = new Thread(() -> total[0] = 5);
                    t.start();
                    t.join();
                    System.out.println(total[0] + 1);
                """.trimIndent()),
                mc("Why can two threads running count++ without synchronization give a wrong total?", "count++ is read, add, write, so updates can be lost", "Threads cannot share variables", "count++ is not allowed in a thread", "The JVM runs only one thread at a time",
                    why = "Interleaving can make both threads read the same old value."),
                ty("What does this print?", "main", "Calling run() directly does not start a thread; it runs on the current thread, named main.", """
                    Thread t = new Thread(() -> System.out.println(Thread.currentThread().getName()));
                    t.run();
                """.trimIndent())
            )
        )
    ),
    extra = listOf(
        mc("Which of these is NOT a primitive type?", "String", "int", "boolean", "double", why = "String is a class."),
        mc("Java source code is compiled into what?", "Bytecode", "HTML", "Assembly for one CPU only", "Plain text", why = "The JVM runs bytecode."),
        ty("What does this print?", "1", "% gives the remainder.", "System.out.println(10 % 3);"),
        mc("What is the default value of an int field?", "0", "null", "1", "undefined", why = "Numeric fields default to zero."),
        mc("Which class lets you modify text without creating new objects each time?", "StringBuilder", "String", "Integer", "Math", why = "StringBuilder is mutable."),
        mc("Which collection stores key-value pairs?", "HashMap", "HashSet", "ArrayList", "ArrayDeque", why = "A Map links keys to values."),
        ty("What does this print?", "4", "java has four letters.", "System.out.println(\"java\".length());"),
        mc("Which keyword is used by a class to adopt an interface?", "implements", "extends", "inherits", "uses", why = "extends is for a parent class."),
        mc("Which method launches a new thread?", "start()", "run()", "begin()", "launch()", why = "start() creates the thread; run() would just run on the current one."),
        ty("What does this print?", "3", "The list has three elements.", "System.out.println(List.of(7, 8, 9).size());")
    )
)
