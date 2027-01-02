package io.mgfirefox.`object`.comparator

class DefaultComparator<ElementT>(comparator: KWriteOnlyComparator<ElementT>) :
    AbstractComparator<ElementT>(comparator) {
    override fun createComparator(
        comparator: KWriteOnlyComparator<ElementT>
    ): Comparator<ElementT> {
        return DefaultComparator(comparator)
    }
}