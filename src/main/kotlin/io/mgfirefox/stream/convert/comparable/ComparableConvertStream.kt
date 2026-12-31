package io.mgfirefox.stream.convert.comparable

import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.stream.convert.ConvertStream

interface ComparableConvertStream<ComparableT, out StreamT> : ConvertStream<ComparableT, StreamT>
// @formatter:off
    where ComparableT : Comparable<ComparableT>,
          StreamT : ComparableConvertStream<ComparableT, StreamT> // @formatter:on