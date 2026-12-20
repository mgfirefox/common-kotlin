package io.mgfirefox.collection.iterator.list

import io.mgfirefox.collection.iterator.ReadOnlyCollectionIterator
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.number.Integer32

interface ReadOnlyListIterator<out ElementT> : ReadOnlyCollectionIterator<ElementT> {
    fun hasPrevious(): Boolean
    fun getPrevious(): ElementT

    fun getNextIndex(): Integer32
    fun getPreviousIndex(): Integer32

    fun unwrapReadOnlyListIterator(): KCReadOnlyListIterator<ElementT>
}