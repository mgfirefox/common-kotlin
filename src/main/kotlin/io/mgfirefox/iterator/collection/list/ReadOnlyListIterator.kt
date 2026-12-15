package io.mgfirefox.iterator.collection.list

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.iterator.collection.ReadOnlyCollectionIterator

interface ReadOnlyListIterator<out ElementT> : ReadOnlyCollectionIterator<ElementT> {
    fun hasPrevious(): Boolean
    fun getPrevious(): ElementT

    fun getNextIndex(): Integer32
    fun getPreviousIndex(): Integer32

    fun unwrapReadOnlyListIterator(): KCReadOnlyListIterator<ElementT>
}