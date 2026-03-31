fun countdown(start: Int): String {
    var result = ""
    for (i in start downTo 1) {
        result = result + "$i "
    }
    return result
}