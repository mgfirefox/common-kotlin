package io.mgfirefox.collection.iterator.array

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.`object`.iterator.WriteOnlyIterator

interface WriteOnlyArrayIterator<in ElementT> : WriteOnlyIterator<ElementT> {
    fun set(element: ElementT)

    fun hasPrevious(): Boolean

    fun getNextIndex(): Integer32
    fun getPreviousIndex(): Integer32

    fun moveToPrevious()

    fun unwrapWriteOnlyArrayIterator(): KCWriteOnlyArrayIterator<ElementT>
}