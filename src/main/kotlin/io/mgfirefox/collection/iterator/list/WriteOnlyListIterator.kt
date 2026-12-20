package io.mgfirefox.collection.iterator.list

import io.mgfirefox.collection.iterator.WriteOnlyCollectionIterator
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.number.Integer32

interface WriteOnlyListIterator<in ElementT> : WriteOnlyCollectionIterator<ElementT> {
    fun set(element: ElementT)

    fun hasPrevious(): Boolean

    fun getNextIndex(): Integer32
    fun getPreviousIndex(): Integer32

    fun moveToPrevious()

    fun insert(element: ElementT)

    fun unwrapWriteOnlyListIterator(): KCWriteOnlyListIterator<ElementT>
}