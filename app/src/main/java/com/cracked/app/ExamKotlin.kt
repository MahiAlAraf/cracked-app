package com.cracked.app

internal fun kotlinExam(): List<Question> = listOf(
    ty("What does this print?", "18", "i takes the values 10, 6 and 2, and their sum is 18.", """
        var s = 0
        for (i in 10 downTo 1 step 4) s += i
        println(s)
    """.trimIndent()),
    mc("Does this compile?", "No, s?.length is Int? and cannot be stored in an Int", "Yes, n is 1", "Yes, n is null", "Only if s is a var", why = "A safe call gives a nullable result. Add ?: 0 or declare n as Int?.", code = """
        val s: String? = "a"
        val n: Int = s?.length
    """.trimIndent()),
    ty("What does this print?", "12", "y defaults to x + 1 = 4, so the result is 3 * 4.", """
        fun f(x: Int = 1, y: Int = x + 1) = x * y
        println(f(3))
    """.trimIndent()),
    mc("What does this print?", "o", "i", "s", "It does not compile", why = "5L is a Long, so neither is String nor is Int matches and else is chosen.", code = """
        val x: Any = 5L
        val r = when (x) {
            is String -> "s"
            is Int -> "i"
            else -> "o"
        }
        println(r)
    """.trimIndent()),
    ty("What does this print?", "3", "associateWith maps each word to its length, so the key ccc maps to 3.", """
        val m = listOf("a", "bb", "ccc").associateWith { it.length }
        println(m["ccc"])
    """.trimIndent()),
    mc("What does this print?", "false true", "true true", "true false", "false false", why = "A plain class compares by identity, a data class compares by properties.", code = """
        class A(val x: Int)
        data class B(val x: Int)
        println((A(1) == A(1)).toString() + " " + (B(1) == B(1)))
    """.trimIndent()),
    ty("What does this print?", "3", "i++ gives the old value: 0, 1, 2. Then the lambda returns null and the sequence ends.", """
        var i = 0
        val r = generateSequence { if (i < 3) i++ else null }.toList()
        println(r.size)
    """.trimIndent()),
    ty("What does this print?", "-4", "unaryMinus is called by the leading minus and builds M(-4).", """
        data class M(val v: Int) {
            operator fun unaryMinus() = M(-v)
        }
        println((-M(4)).v)
    """.trimIndent()),
    ty("What does this print?", "3", "apply and also both return the StringBuilder, which holds abc.", """
        val x = StringBuilder("a").apply { append("b") }.also { it.append("c") }.length
        println(x)
    """.trimIndent()),
    mc("What does this print?", "PC", "CP", "P", "C", why = "The parent constructor and its init block run before the child init block.", code = """
        open class P {
            init { print("P") }
        }
        class C : P() {
            init { print("C") }
        }
        fun main() {
            C()
        }
    """.trimIndent()),
    ty("What does this print?", "21", "The lazy block runs once on the first read (calls becomes 1). Then 10 + 10 + 1 = 21.", """
        var calls = 0
        val v by lazy { calls++; 10 }
        println(v + v + calls)
    """.trimIndent()),
    mc("In what order are the lines printed?", "parent, child, end", "child, parent, end", "parent, end, child", "end, parent, child", why = "launch starts a coroutine that waits 50 ms. The parent prints first, then join waits for the child, then end is printed.", code = """
        fun main() = runBlocking {
            val job = launch {
                delay(50)
                println("child")
            }
            println("parent")
            job.join()
            println("end")
        }
    """.trimIndent()),
    mc("Does this compile?", "No, the when is not exhaustive: B is missing", "Yes, f returns Int", "Yes, f returns Int?", "Only with an else comment", why = "A when used as an expression over a sealed class must cover every subclass or have an else.", code = """
        sealed class S
        class A : S()
        class B : S()
        fun f(s: S) = when (s) {
            is A -> 1
        }
    """.trimIndent()),
    ty("What does this print?", "-5", "toInt fails, so getOrElse runs its lambda and returns -5.", """
        val r = runCatching { "x".toInt() }.getOrElse { -5 }
        println(r)
    """.trimIndent())
)
