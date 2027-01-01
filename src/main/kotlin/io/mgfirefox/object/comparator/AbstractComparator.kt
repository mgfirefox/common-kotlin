package io.mgfirefox.`object`.comparator

import io.mgfirefox.data.number.Integer32
import io.mgfirefox.function.mapper.comparable.ComparableMapper
import io.mgfirefox.function.mapper.comparable.unwrapComparableMapper

abstract class AbstractComparator<ElementT>(private val comparator: KComparator<ElementT>) :
    Comparator<ElementT> {
    final override fun compare(element: ElementT, other: ElementT): Integer32 {
        return Integer32.of(comparator.compare(element, other))
    }

    final override fun thenCompareWith(comparator: Comparator<ElementT>): Comparator<ElementT> {
        return createComparator(this.comparator.then(comparator.unwrapComparator()))
    }

    final override fun then(comparator: Comparator<ElementT>): Comparator<ElementT> {
        return super.then(comparator)
    }

    final override fun <KeyT> thenCompareByAscending(
        keyMapper: ComparableMapper<ElementT, KeyT>
    ): Comparator<ElementT> {
        val comparator = createComparator(comparator.thenBy(keyMapper.unwrapComparableMapper()))

        return comparator
    }

    final override fun <KeyT> thenByAsc(
        keyMapper: ComparableMapper<ElementT, KeyT>
    ): Comparator<ElementT> {
        return super.thenByAsc(keyMapper)
    }

    final override fun <KeyT> thenCompareByDescending(
        keyMapper: ComparableMapper<ElementT, KeyT>
    ): Comparator<ElementT> {
        return createComparator(comparator.thenByDescending(keyMapper.unwrapComparableMapper()))
    }

    final override fun <KeyT> thenByDesc(
        keyMapper: ComparableMapper<ElementT, KeyT>
    ): Comparator<ElementT> {
        return super.thenByDesc(keyMapper)
    }

    final override fun unwrapComparator(): KComparator<ElementT> {
        return comparator
    }

    protected abstract fun createComparator(comparator: KComparator<ElementT>): Comparator<ElementT>
}