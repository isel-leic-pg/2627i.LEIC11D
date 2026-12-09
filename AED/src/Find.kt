fun main() {
    val l = generateList(20, 1..99)
    println(l)
    val idx = indexOf(50, l)
    println(idx)
    val lo = l.sorted()
    println(lo)
    val idx2 = indexOfSorted(50, lo)
    println(idx2)
}

fun indexOf(e: Int, l: List<Int>): Int {
    for(i in l.indices){
        if (l[i] == e) return i
    }
    return -1
}

fun indexOfSorted(e: Int, lst: List<Int>): Int {
    var l = 0
    var r = lst.size-1
    while (l <= r) {
        val m = (l+r)/2
        val p = lst[m]
        if (p == e) return m
        if (e < p) r = m-1
        else l = m+1
    }
    return -1
}