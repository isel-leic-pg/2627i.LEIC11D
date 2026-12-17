fun main() {
    println(fact(5))
    println(fib(9))
    hanoi(3, Tower.A, Tower.C, Tower.B)
}

fun fact(n: Int): Int =
    if (n==0) 1
    else n * fact(n-1)

fun fib(n: Int): Int =
    if (n <= 1) n
    else fib(n - 1) + fib(n - 2)


enum class Tower { A, B, C }

fun hanoi(n: Int, from: Tower, to: Tower, aux: Tower) {
    if (n == 1) println("$from --> $to")
    else {
        hanoi(n-1, from, aux, to)
        hanoi(1, from, to , aux)
        hanoi(n-1, aux , to , from)
    }
}