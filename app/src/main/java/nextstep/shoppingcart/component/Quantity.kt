package nextstep.shoppingcart.component

@JvmInline
value class Quantity(val value: Int) {
    init {
        require(value in MIN..MAX) { "Quantity must be between $MIN and $MAX" }
    }

    fun isMin(): Boolean = value == MIN

    fun isMax(): Boolean = value == MAX

    operator fun plus(other: Quantity): Quantity = Quantity(value + other.value)

    operator fun minus(other: Quantity): Quantity = Quantity(value - other.value)

    operator fun plus(other: Int): Quantity = Quantity(value + other)

    operator fun minus(other: Int): Quantity = Quantity(value - other)

    companion object {
        private const val MIN = 1
        private const val MAX = 9
    }
}
