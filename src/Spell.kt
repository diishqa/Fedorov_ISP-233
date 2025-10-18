class Spell(
    val name: String = "",
    val width: Int = 0,
    val height: Int = 0,
    val symbol: String = ""
) {
    constructor(name: String, size: Int,symbol: String):
            this(name,size, size, symbol)

    constructor(): this("", 0, 0)

     }


