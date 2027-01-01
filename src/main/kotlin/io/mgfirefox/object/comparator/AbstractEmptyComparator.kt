package io.mgfirefox.`object`.comparator

abstract class AbstractEmptyComparator<ElementT> :
    AbstractComparator<ElementT>(KComparator { _, _ -> 0 }) {
    final override fun createComparator(comparator: KComparator<ElementT>): Comparator<ElementT> {
        return DefaultComparator(comparator)
    }
}