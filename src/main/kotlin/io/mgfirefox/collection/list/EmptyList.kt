package io.mgfirefox.collection.list

import io.mgfirefox.collection.iterator.list.KCReadOnlyListIterator
import io.mgfirefox.collection.iterator.list.ReadOnlyListIterator
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.`object`.accessor.index.indexes
import io.mgfirefox.utility.validation.validateIndexForInsert

internal class EmptyList private constructor() : AbstractEmptyList<Nothing>() {
    override fun getIterator(): ReadOnlyListIterator<Nothing> {
        return ITERATOR
    }

    override fun getIterator(index: Integer32): ReadOnlyListIterator<Nothing> {
        validateIndexForInsert(index, indexes)

        return ITERATOR
    }

    override fun unwrapReadOnlyList(): KCReadOnlyList<Nothing> {
        return WRAPPER
    }

    companion object {
        @JvmField
        internal val INSTANCE: EmptyList = EmptyList()

        private val ITERATOR: Iterator = INSTANCE.Iterator()
        private val ITERATOR_WRAPPER: Iterator.Wrapper = ITERATOR.Wrapper()

        private val WRAPPER: Wrapper = INSTANCE.Wrapper()
    }

    private inner class Iterator : AbstractEmptyList<Nothing>.Iterator() {
        override fun unwrapReadOnlyListIterator(): KCReadOnlyListIterator<Nothing> {
            return ITERATOR_WRAPPER
        }

        inner class Wrapper : AbstractEmptyList<Nothing>.Iterator.Wrapper()
    }

    private inner class Wrapper : AbstractEmptyList<Nothing>.Wrapper()
}