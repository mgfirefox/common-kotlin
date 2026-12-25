package io.mgfirefox.collection.set

import io.mgfirefox.collection.Collection
import io.mgfirefox.collection.iterator.set.SetIterator

interface Set<ElementT> : Collection<ElementT>, ReadOnlySet<ElementT>, WriteOnlySet<ElementT> {
    override fun getIterator(): SetIterator<ElementT>

    fun unwrapSet(): KCSet<ElementT>

    companion object {
        @JvmField
        val EMPTY: ReadOnlySet<Nothing> = EmptySet.INSTANCE

        @JvmStatic
        fun <ElementT> ofEmpty(): ReadOnlySet<ElementT> {
            return EMPTY
        }
    }
}