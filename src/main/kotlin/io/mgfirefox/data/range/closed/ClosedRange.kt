package io.mgfirefox.data.range.closed

import io.mgfirefox.data.range.AbstractRange
import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.interval.closed.ClosedInterval
import io.mgfirefox.`object`.operand.arithmetic.Addend

class ClosedRange<ElementT>(
    first: ElementT, last: ElementT, difference: ElementT
) : AbstractRange<ElementT>(first, last, difference), ClosedInterval<ElementT>
// @formatter:off
    where ElementT : Comparable<ElementT>, ElementT : Addend<ElementT, ElementT> // @formatter:on