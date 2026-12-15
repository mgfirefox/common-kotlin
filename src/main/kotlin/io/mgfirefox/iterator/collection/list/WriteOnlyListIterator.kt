package io.mgfirefox.iterator.collection.list

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.iterator.collection.WriteOnlyCollectionIterator

interface WriteOnlyListIterator<in ElementT> : WriteOnlyCollectionIterator<ElementT> {
    fun set(element: ElementT)

    fun hasPrevious(): Boolean

    fun getNextIndex(): Integer32
    fun getPreviousIndex(): Integer32

    fun moveToPrevious()

    fun insert(element: ElementT)

    fun unwrapWriteOnlyListIterator(): KCWriteOnlyListIterator<ElementT>
}