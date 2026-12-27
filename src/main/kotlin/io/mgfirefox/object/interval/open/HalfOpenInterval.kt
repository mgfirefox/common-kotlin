package io.mgfirefox.`object`.interval.open

import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.interval.Interval

interface HalfOpenInterval<ElementT> : Interval<ElementT>
// @formatter:off
    where ElementT : Comparable<ElementT> // @formatter:on