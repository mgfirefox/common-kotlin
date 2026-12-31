@file:JvmName("ComparableStreamUtility")

package io.mgfirefox.stream.generic.comparable

import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.stream.convert.comparable.ComparableConvertStream
import io.mgfirefox.stream.filter.comparable.ComparableFilterStream
import io.mgfirefox.stream.generic.GenericStream
import io.mgfirefox.stream.order.comparable.ComparableOrderStream
import io.mgfirefox.stream.transform.comparable.ComparableTransformStream

interface ComparableStream<ComparableT> : GenericStream<ComparableT, ComparableStream<ComparableT>>,
    ComparableTransformStream<ComparableT, ComparableStream<ComparableT>>,
    ComparableFilterStream<ComparableT, ComparableStream<ComparableT>>,
    ComparableOrderStream<ComparableT, ComparableStream<ComparableT>>,
    ComparableConvertStream<ComparableT, ComparableStream<ComparableT>>
// @formatter:off
    where ComparableT : Comparable<ComparableT> // @formatter:on