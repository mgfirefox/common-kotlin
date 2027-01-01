package io.mgfirefox.`object`.comparator

class DefaultComparator<ElementT>(comparator: KComparator<ElementT>) :
    AbstractComparator<ElementT>(comparator) {
    override fun createComparator(comparator: KComparator<ElementT>): Comparator<ElementT> {
        return DefaultComparator(comparator)
    }
}