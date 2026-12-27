package io.mgfirefox.data.interval.open

import io.mgfirefox.data.interval.AbstractInterval
import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.interval.open.LeftOpenInterval

class LeftOpenInterval<ElementT>(left: ElementT, right: ElementT) :
    AbstractInterval<ElementT>(left, right), LeftOpenInterval<ElementT>
// @formatter:off
    where ElementT : Comparable<ElementT> // @formatter:on