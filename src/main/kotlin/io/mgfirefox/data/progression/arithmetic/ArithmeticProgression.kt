package io.mgfirefox.data.progression.arithmetic

import io.mgfirefox.`object`.operand.arithmetic.Addend
import io.mgfirefox.`object`.iterator.Iterator as ObjectIterator

class ArithmeticProgression<ElementT>(first: ElementT, difference: ElementT) :
    AbstractArithmeticProgression<ElementT>(first, difference)
// @formatter:off
    where ElementT : Addend<ElementT, ElementT> { // @formatter:on
    override fun getIterator(): ObjectIterator<ElementT> {
        return Iterator()
    }

    private inner class Iterator : AbstractArithmeticProgression<ElementT>.Iterator()
}