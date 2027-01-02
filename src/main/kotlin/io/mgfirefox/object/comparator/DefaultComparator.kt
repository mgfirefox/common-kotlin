package io.mgfirefox.`object`.comparator

import io.mgfirefox.function.comparer.Comparer

class DefaultComparator<ElementT> : AbstractComparator<ElementT> {
    constructor(comparer: Comparer<ElementT>) : super(comparer)

    constructor(comparator: KWriteOnlyComparator<ElementT>) : super(comparator)

    override fun createComparator(
        comparator: KWriteOnlyComparator<ElementT>
    ): Comparator<ElementT> {
        return DefaultComparator(comparator)
    }
}