fun main() {
    val values:List<Int> = generateList(10, 1..20)
    val sortedValues = values.sorted()
    println(sortedValues)
    val uniqueValues = generateUniqueList(10, 1..20)
    println(uniqueValues)
    val uniqueValues2 = generateUniqueList(10, 1..5)
    println(uniqueValues2)
    val uniqueValues3 = generateUniqueList(10, 0..9)
    println(uniqueValues3)
    println((1..20).shuffled())
}

fun generateList(n: Int, r: IntRange): List<Int> {
    var l = emptyList<Int>()
    for (i in 0..<n) {
        val e = r.random()
        l = l + e
    }
    return l
}

fun generateUniqueList(n: Int, r: IntRange): List<Int>? {
    if (n > (r.last-r.first +1)) return null
/*
    var l = emptyList<Int>()
    while (l.size < n) {
        val e = r.random()
        if (e !in l)
            l = l + e
    }
    return l
*/
//    return r.shuffled().take(n)
    var l = emptyList<Int>()
    var lr = r.toList()
    while (l.size < n) {
        val e = lr[lr.indices.random()]
        l = l + e
        lr = lr - e
    }
    return l
}
