fun main(params: Array<String>) {
    if (params.size > 1)
        params[1] = "OK"
    //val elems = params.toList()
    //println(elems)
    params.forEach { s -> println(s) }
    val words = params.toMutableList()
    words.remove("OK")
    words.add("LEIC")
    println(words)
}