package io.mgfirefox.collection.array

import io.mgfirefox.collection.iterator.array.KCReadOnlyArrayIterator
import io.mgfirefox.collection.iterator.array.ReadOnlyArrayIterator
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.`object`.accessor.index.indexes
import io.mgfirefox.utility.validation.validateIndexForInsert

internal class EmptyArray private constructor() : AbstractEmptyArray<Nothing>() {
    override fun getIterator(): ReadOnlyArrayIterator<Nothing> {
        return ITERATOR
    }

    override fun getIterator(index: Integer32): ReadOnlyArrayIterator<Nothing> {
        validateIndexForInsert(index, indexes)

        return ITERATOR
    }

    override fun unwrapReadOnlyArray(): KCReadOnlyArray<Nothing> {
        return WRAPPER
    }

    companion object {
        @JvmField
        internal val INSTANCE: EmptyArray = EmptyArray()

        private val ITERATOR: Iterator = INSTANCE.Iterator()
        private val ITERATOR_WRAPPER: Iterator.Wrapper = ITERATOR.Wrapper()

        private val WRAPPER: Wrapper = INSTANCE.Wrapper()
    }

    private inner class Iterator : AbstractEmptyArray<Nothing>.Iterator() {
        override fun unwrapReadOnlyArrayIterator(): KCReadOnlyArrayIterator<Nothing> {
            return ITERATOR_WRAPPER
        }

        inner class Wrapper : AbstractEmptyArray<Nothing>.Iterator.Wrapper()
    }

    private inner class Wrapper : AbstractEmptyArray<Nothing>.Wrapper()
}