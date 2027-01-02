package io.mgfirefox.`object`.comparator

import io.mgfirefox.function.mapper.comparable.ComparableMapper

interface Comparator<ElementT> : WriteOnlyComparator<ElementT> {
    fun thenCompareWith(comparator: WriteOnlyComparator<ElementT>): Comparator<ElementT>
    fun <KeyT> thenCompareByAscending(
        keyMapper: ComparableMapper<ElementT, KeyT>
    ): Comparator<ElementT>
    // @formatter:off
    fun <KeyT> thenCompareByDescending(
        keyMapper: ComparableMapper<ElementT, KeyT>
    ): Comparator<ElementT> // @formatter:on

    fun unwrapComparator(): KComparator<ElementT>

    infix fun then(comparator: WriteOnlyComparator<ElementT>): Comparator<ElementT> {
        return thenCompareWith(comparator)
    }

    infix fun <KeyT> thenByAsc(keyMapper: ComparableMapper<ElementT, KeyT>): Comparator<ElementT> {
        return thenCompareByAscending(keyMapper)
    }

    infix fun <KeyT> thenByDesc(keyMapper: ComparableMapper<ElementT, KeyT>): Comparator<ElementT> {
        return thenCompareByDescending(keyMapper)
    }

    companion object {
        private val EMPTY: Comparator<Any?> = EmptyComparator.INSTANCE

        @JvmStatic
        fun <ElementT> ofEmpty(): Comparator<ElementT> {
            @Suppress("UNCHECKED_CAST") return EMPTY as Comparator<ElementT>
        }
    }
}