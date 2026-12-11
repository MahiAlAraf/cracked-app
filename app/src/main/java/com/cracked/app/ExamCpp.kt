package com.cracked.app

internal fun cppExam(): List<Question> = listOf(
    ty("What does this print?", "4.5", "5 / 2 is 2, 5 % 2 is 1, and 1 * 2.5 is 2.5. Then 2 + 2.5 = 4.5.", """
        cout << 5 / 2 + 5 % 2 * 2.5;
    """.trimIndent()),
    ty("What does this print?", "Jlo", "The string becomes Jello, and erase(1, 2) removes the two characters el.", """
        string s = "hello";
        s[0] = 'J';
        s.erase(1, 2);
        cout << s;
    """.trimIndent()),
    mc("Does this compile?", "No, f(5) is ambiguous", "Yes, it prints L", "Yes, it prints D", "Yes, it prints LD", why = "int converts to both long and double with the same rank, so neither overload wins.", code = """
        void f(long) { cout << "L"; }
        void f(double) { cout << "D"; }

        int main() {
            f(5);
        }
    """.trimIndent()),
    ty("What does this print?", "23", "q - p is 2 elements, and p + 1 points at a[2], which is 3.", """
        int a[4] = {1, 2, 3, 4};
        int* p = a + 1;
        int* q = a + 3;
        cout << (q - p) << *(p + 1);
    """.trimIndent()),
    ty("What does this print?", "12", "auto& doubles the real elements to 2, 4, 6. The auto copy in the second loop changes nothing, so the sum is 12.", """
        vector<int> v = {1, 2, 3};
        for (auto& x : v) x *= 2;
        for (auto x : v) x += 1;
        cout << v[0] + v[1] + v[2];
    """.trimIndent()),
    mc("What does this print?", "c1c2d2c3d3|d1", "c1c2d2c3|d3d1", "c1c2c3|d3d2d1", "c1c2d2c3d3d1|", why = "b dies at the end of its block, the temporary T(3) dies at the end of its statement, and a dies when main ends.", code = """
        class T {
        public:
            int id;
            T(int i) : id(i) { cout << "c" << id; }
            ~T() { cout << "d" << id; }
        };

        int main() {
            T a(1);
            { T b(2); }
            T(3);
            cout << "|";
        }
    """.trimIndent()),
    ty("What does this print?", "13", "a adds 1, the copy b adds 10, and the array of two adds 1 each: 1 + 10 + 2 = 13.", """
        class C {
        public:
            static int n;
            C() { n++; }
            C(const C&) { n += 10; }
        };
        int C::n = 0;

        int main() {
            C a;
            C b = a;
            C c[2];
            cout << C::n;
        }
    """.trimIndent()),
    ty("What does this print?", "ABB", "While A is being built, the object is still only an A, so A::who runs. Afterwards both calls reach B::who.", """
        class A {
        public:
            A() { who(); }
            virtual void who() { cout << "A"; }
        };
        class B : public A {
        public:
            void who() override { cout << "B"; }
        };

        int main() {
            B b;
            b.who();
            A& r = b;
            r.who();
        }
    """.trimIndent()),
    ty("What does this print?", "1", "The unary minus binds first, so the sum is (-3) + 4 = 1.", """
        class M {
        public:
            int v;
            M(int x) : v(x) {}
            M operator-() const { return M(-v); }
            M operator+(const M& o) const { return M(v + o.v); }
        };

        int main() {
            M a(3), b(4);
            cout << (-a + b).v;
        }
    """.trimIndent()),
    ty("What does this print?", "itt", "A non-template function wins on an exact match: f(1) is i. For 1.5 and 'a' the template matches exactly while the int overload would need a conversion.", """
        void f(int) { cout << "i"; }
        template <typename T>
        void f(T) { cout << "t"; }

        int main() {
            f(1);
            f(1.5);
            f('a');
        }
    """.trimIndent()),
    ty("What does this print?", "21", "m[1] inserts 0, m[2]++ turns 0 into 1, count(3) is 0 so y is skipped, size() is 2 and m[2] is 1.", """
        map<int, int> m;
        m[1];
        m[2]++;
        if (m.count(3)) cout << "y";
        cout << m.size() << m[2];
    """.trimIndent()),
    ty("What does this print?", "2A", "f catches its own throw and returns 2. The thrown string does not match const char*, so catch (...) prints A.", """
        int f() {
            try {
                throw 1;
            } catch (int e) {
                return e + 1;
            }
            return 0;
        }

        int main() {
            try {
                cout << f();
                throw string("x");
            } catch (const char*) {
                cout << "C";
            } catch (...) {
                cout << "A";
            }
        }
    """.trimIndent()),
    ty("What does this print?", "103", "The lambda holds its own copy of q, so f() sees the 9 that p wrote and returns 10. Now p, q and the lambda's copy share the object: 3 owners.", """
        auto p = make_shared<int>(5);
        auto q = p;
        auto f = [q]() { return *q + 1; };
        *p = 9;
        cout << f() << p.use_count();
    """.trimIndent()),
    ty("What does this print?", "530", "getline reads 10 20 (5 characters), then in >> n reads the next number, 30.", """
        ofstream out("e.txt");
        out << "10 20\n30";
        out.close();
        ifstream in("e.txt");
        string a;
        getline(in, a);
        int n;
        in >> n;
        cout << a.size() << n;
    """.trimIndent())
)
