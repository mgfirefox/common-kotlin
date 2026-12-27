package io.mgfirefox.`object`.sequence.progression

import io.mgfirefox.`object`.comparable.Comparable

interface FiniteProgression<ElementT> : Progression<ElementT>
// @formatter:off
    where ElementT : Comparable<ElementT> { // @formatter:on
    val last: ElementT
}