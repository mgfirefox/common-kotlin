package io.mgfirefox.data.progression.arithmetic

import io.mgfirefox.data.optional.Optional
import io.mgfirefox.data.progression.AbstractProgression
import io.mgfirefox.`object`.operand.arithmetic.Addend
import io.mgfirefox.`object`.sequence.progression.arithmetic.ArithmeticProgression

abstract class AbstractArithmeticProgression<ElementT> protected constructor(
    first: ElementT, final override val difference: ElementT
) : AbstractProgression<ElementT>(first), ArithmeticProgression<ElementT>
// @formatter:off
    where ElementT : Addend<ElementT, ElementT> { // @formatter:on
    protected abstract inner class Iterator : AbstractProgression<ElementT>.Iterator() {
        override fun onNextRetrieved(): Optional<ElementT> {
            super.onNextRetrieved()

            val nextElement: ElementT = element

            element += this@AbstractArithmeticProgression.difference

            return Optional.of(nextElement)
        }
    }
}