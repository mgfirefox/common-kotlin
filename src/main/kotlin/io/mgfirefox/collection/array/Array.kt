package io.mgfirefox.collection.array

import io.mgfirefox.collection.iterator.array.ArrayIterator
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.`object`.accessor.index.IndexAccessor

interface Array<ElementT> : Iterable<ElementT>, IndexAccessor<ElementT>, ReadOnlyArray<ElementT>,
    WriteOnlyArray<ElementT> {
    override fun set(
        index: Integer32, @Suppress("PARAMETER_NAME_CHANGED_ON_OVERRIDE") element: ElementT
    )

    override fun getIterator(): ArrayIterator<ElementT>
    override fun getIterator(index: Integer32): ArrayIterator<ElementT>

    fun unwrapArray(): KCArray<ElementT>

    companion object {
        @JvmField
        val EMPTY: ReadOnlyArray<Nothing> = EmptyArray.INSTANCE

        @JvmStatic
        fun <ElementT> ofEmpty(): ReadOnlyArray<ElementT> {
            return EMPTY
        }
    }
}