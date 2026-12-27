package io.mgfirefox.data.range.open

import io.mgfirefox.data.range.AbstractRange
import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.interval.open.LeftOpenInterval
import io.mgfirefox.`object`.operand.arithmetic.Addend

class LeftOpenRange<ElementT>(
    first: ElementT, last: ElementT, difference: ElementT
) : AbstractRange<ElementT>(first, last, difference), LeftOpenInterval<ElementT>
// @formatter:off
    where ElementT : Comparable<ElementT>, ElementT : Addend<ElementT, ElementT> // @formatter:on