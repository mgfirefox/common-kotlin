package io.mgfirefox.`object`.sequence.progression.arithmetic

import io.mgfirefox.`object`.operand.arithmetic.Addend
import io.mgfirefox.`object`.sequence.progression.Progression

interface ArithmeticProgression<ElementT> : Progression<ElementT>
// @formatter:off
    where ElementT : Addend<ElementT, ElementT> { // @formatter:on
    val difference: ElementT
}