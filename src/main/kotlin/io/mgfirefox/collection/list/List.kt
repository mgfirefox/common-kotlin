package io.mgfirefox.collection.list

import io.mgfirefox.collection.Collection
import io.mgfirefox.collection.iterator.list.ListIterator
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.`object`.accessor.index.IndexAccessor

interface List<ElementT> : Collection<ElementT>, IndexAccessor<ElementT>, ReadOnlyList<ElementT>,
    WriteOnlyList<ElementT> {
    override fun set(
        index: Integer32, @Suppress("PARAMETER_NAME_CHANGED_ON_OVERRIDE") element: ElementT
    )

    override fun getIterator(): ListIterator<ElementT>
    override fun getIterator(index: Integer32): ListIterator<ElementT>

    fun unwrapList(): KCList<ElementT>

    companion object {
        @JvmField
        val EMPTY: ReadOnlyList<Nothing> = EmptyList.INSTANCE

        @JvmStatic
        fun <ElementT> ofEmpty(): ReadOnlyList<ElementT> {
            return EMPTY
        }
    }
}