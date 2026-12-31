package io.mgfirefox.stream.filter.comparable

import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.stream.filter.FilterStream

interface ComparableFilterStream<ComparableT, out StreamT> : FilterStream<ComparableT, StreamT>
// @formatter:off
    where ComparableT : Comparable<ComparableT>,
          StreamT : ComparableFilterStream<ComparableT, StreamT> // @formatter:on