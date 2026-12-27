package io.mgfirefox.data.range.open

import io.mgfirefox.data.range.AbstractRange
import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.interval.open.OpenInterval
import io.mgfirefox.`object`.operand.arithmetic.Addend

class OpenRange<ElementT>(
    first: ElementT, last: ElementT, difference: ElementT
) : AbstractRange<ElementT>(first, last, difference), OpenInterval<ElementT>
// @formatter:off
    where ElementT : Comparable<ElementT>, ElementT : Addend<ElementT, ElementT> // @formatter:on