package io.mgfirefox.`object`.comparator

class DefaultComparator<ElementT>(comparator: KComparator<in ElementT>) :
    AbstractComparator<ElementT>(comparator) {
    override fun createComparator(comparator: KComparator<in ElementT>): Comparator<ElementT> {
        return DefaultComparator(comparator)
    }
}