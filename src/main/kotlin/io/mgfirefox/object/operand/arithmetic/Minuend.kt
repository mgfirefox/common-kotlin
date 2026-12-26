package io.mgfirefox.`object`.operand.arithmetic

interface Minuend<in SubtrahendT, out DifferenceT>
// @formatter:off
    where DifferenceT : Minuend<SubtrahendT, DifferenceT> { // @formatter:on
    fun subtract(subtrahend: SubtrahendT): DifferenceT
    fun subtractP1(): DifferenceT

    operator fun minus(subtrahend: SubtrahendT): DifferenceT {
        return subtract(subtrahend)
    }

    operator fun dec(): DifferenceT {
        return subtractP1()
    }
}