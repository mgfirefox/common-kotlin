package io.mgfirefox.iterator.collection.array

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.iterator.collection.ReadOnlyCollectionIterator

interface ReadOnlyArrayIterator<out ElementT> : ReadOnlyCollectionIterator<ElementT> {
    fun hasPrevious(): Boolean
    fun getPrevious(): ElementT

    fun getNextIndex(): Integer32
    fun getPreviousIndex(): Integer32

    fun unwrapReadOnlyArrayIterator(): KCReadOnlyArrayIterator<ElementT>
}