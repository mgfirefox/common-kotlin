package io.mgfirefox.stream.filter

import io.mgfirefox.data.number.Integer32
import io.mgfirefox.function.predicate.Predicate
import io.mgfirefox.stream.Stream

interface FilterStream<out ElementT, out StreamT> : Stream<ElementT, StreamT>
// @formatter:off
    where StreamT : FilterStream<ElementT, StreamT> { // @formatter:on
    fun filter(predicate: Predicate<ElementT>): StreamT
    fun exclude(predicate: Predicate<ElementT>): StreamT
    fun distinct(): StreamT

    fun take(count: Integer32): StreamT
    fun takeWhile(predicate: Predicate<ElementT>): StreamT
    fun takeUntil(predicate: Predicate<ElementT>): StreamT

    fun drop(count: Integer32): StreamT
    fun dropWhile(predicate: Predicate<ElementT>): StreamT
    fun dropUntil(predicate: Predicate<ElementT>): StreamT
}