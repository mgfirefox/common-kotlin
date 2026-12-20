package io.mgfirefox.collection.array

import io.mgfirefox.collection.iterator.array.ArrayIterator
import io.mgfirefox.marker.collection.RandomAccess
import io.mgfirefox.`object`.accessor.index.IndexAccessor

interface Array<ElementT> : Iterable<ElementT>, IndexAccessor<ElementT>, ReadOnlyArray<ElementT>,
    WriteOnlyArray<ElementT>, RandomAccess {
    override fun getIterator(): ArrayIterator<ElementT>

    fun unwrapArray(): KCArray<ElementT>

    companion object {
        @JvmField
        val EMPTY: ReadOnlyArray<Nothing> = EmptyArray

        @JvmStatic
        fun <ElementT> ofEmpty(): ReadOnlyArray<ElementT> {
            return EMPTY
        }
    }
}