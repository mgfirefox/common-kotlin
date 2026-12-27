package io.mgfirefox.data.interval.open

import io.mgfirefox.data.interval.AbstractInterval
import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.interval.open.OpenInterval

class OpenInterval<ElementT>(left: ElementT, right: ElementT) :
    AbstractInterval<ElementT>(left, right), OpenInterval<ElementT>
// @formatter:off
    where ElementT : Comparable<ElementT> // @formatter:on