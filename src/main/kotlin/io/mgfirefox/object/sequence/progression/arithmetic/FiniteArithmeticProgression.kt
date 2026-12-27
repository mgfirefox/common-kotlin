package io.mgfirefox.`object`.sequence.progression.arithmetic

import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.operand.arithmetic.Addend
import io.mgfirefox.`object`.sequence.progression.FiniteProgression

interface FiniteArithmeticProgression<ElementT> : FiniteProgression<ElementT>,
    ArithmeticProgression<ElementT>
// @formatter:off
    where ElementT : Comparable<ElementT>, ElementT : Addend<ElementT, ElementT> // @formatter:on