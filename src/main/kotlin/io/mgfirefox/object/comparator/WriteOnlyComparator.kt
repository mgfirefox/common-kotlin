package io.mgfirefox.`object`.comparator

import io.mgfirefox.data.number.Integer32

interface WriteOnlyComparator<in ElementT> {
    fun compare(element: ElementT, other: ElementT): Integer32

    fun unwrapWriteOnlyComparator(): KWriteOnlyComparator<ElementT>
}