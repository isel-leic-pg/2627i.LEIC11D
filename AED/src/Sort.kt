fun main() {
    val l = List(10){ (1..99).random() }
    println(l)
    val sl = l.sorted()
    println(sl)

    val a = l.toTypedArray()
    sort(a)
    for(i in a.indices) println(a[i])
}

fun sort(a: Array<Int>) {
    for(p in 1 ..< a.size) {
        val tmp = a[p]
        var i = p
        while (i>0 && tmp < a[i-1]) {
            a[i] = a[i-1]
            i--
        }
        a[i] = tmp
    }
}

fun sort1(a: Array<Int>) {
    for(p in 1 ..< a.size)
        for(i in p downTo 1) {
            if (a[i] < a[i-1]) {
                val tmp = a[i]
                a[i] = a[i-1]
                a[i-1] = tmp
            } else break
        }
}


