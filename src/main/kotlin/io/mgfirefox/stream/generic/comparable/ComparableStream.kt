@file:JvmName("ComparableStreamUtility")

package io.mgfirefox.stream.generic.comparable

import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.stream.convert.comparable.ComparableConvertStream
import io.mgfirefox.stream.filter.comparable.ComparableFilterStream
import io.mgfirefox.stream.generic.GenericStream
import io.mgfirefox.stream.order.comparable.ComparableOrderStream
import io.mgfirefox.stream.transform.comparable.ComparableTransformStream

interface ComparableStream<ElementT> : GenericStream<ElementT, ComparableStream<ElementT>>,
    ComparableTransformStream<ElementT, ComparableStream<ElementT>>,
    ComparableFilterStream<ElementT, ComparableStream<ElementT>>,
    ComparableOrderStream<ElementT, ComparableStream<ElementT>>,
    ComparableConvertStream<ElementT, ComparableStream<ElementT>>
// @formatter:off
    where ElementT : Comparable<ElementT> // @formatter:on