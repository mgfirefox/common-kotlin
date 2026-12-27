package io.mgfirefox.data.interval.closed

import io.mgfirefox.data.interval.AbstractInterval
import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.interval.closed.ClosedInterval

class ClosedInterval<ElementT>(left: ElementT, right: ElementT) :
    AbstractInterval<ElementT>(left, right), ClosedInterval<ElementT>
// @formatter:off
    where ElementT : Comparable<ElementT> // @formatter:on