package io.mgfirefox.`object`.comparator

import io.mgfirefox.data.number.Integer32

abstract class AbstractEmptyComparator<ElementT> :
    AbstractComparator<ElementT>(KComparator { _, _ -> Integer32.U0.unwrapInteger32() }) {
    final override fun createComparator(comparator: KComparator<ElementT>): Comparator<ElementT> {
        return DefaultComparator(comparator)
    }
}