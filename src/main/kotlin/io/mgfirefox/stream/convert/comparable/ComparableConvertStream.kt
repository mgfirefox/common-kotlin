package io.mgfirefox.stream.convert.comparable

import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.stream.convert.ConvertStream

interface ComparableConvertStream<ElementT, out StreamT> : ConvertStream<ElementT, StreamT>
// @formatter:off
    where ElementT : Comparable<ElementT>,
          StreamT : ComparableConvertStream<ElementT, StreamT> // @formatter:on