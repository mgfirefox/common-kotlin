package io.mgfirefox.`object`.arithmetic

interface Minuend<in SubtrahendT, out DifferenceT>
// @formatter:off
    where DifferenceT : Minuend<SubtrahendT, DifferenceT> { // @formatter:on
    operator fun minus(subtrahend: SubtrahendT): DifferenceT
    fun minus1(): DifferenceT

    operator fun dec(): DifferenceT {
        return minus1()
    }
}