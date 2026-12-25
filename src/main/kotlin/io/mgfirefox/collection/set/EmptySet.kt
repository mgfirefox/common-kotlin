package io.mgfirefox.collection.set

import io.mgfirefox.collection.iterator.KCReadOnlyCollectionIterator
import io.mgfirefox.collection.iterator.set.ReadOnlySetIterator

internal class EmptySet private constructor() : AbstractEmptySet<Nothing>() {
    override fun getIterator(): ReadOnlySetIterator<Nothing> {
        return ITERATOR
    }

    override fun unwrapReadOnlySet(): KCReadOnlySet<Nothing> {
        return WRAPPER
    }

    companion object {
        @JvmField
        internal val INSTANCE: EmptySet = EmptySet()

        private val ITERATOR: Iterator = INSTANCE.Iterator()
        private val ITERATOR_WRAPPER: Iterator.Wrapper = ITERATOR.Wrapper()

        private val WRAPPER: Wrapper = INSTANCE.Wrapper()
    }

    private inner class Iterator : AbstractEmptySet<Nothing>.Iterator() {
        override fun unwrapReadOnlyCollectionIterator(): KCReadOnlyCollectionIterator<Nothing> {
            return ITERATOR_WRAPPER
        }

        inner class Wrapper : AbstractEmptySet<Nothing>.Iterator.Wrapper()
    }

    private inner class Wrapper : AbstractEmptySet<Nothing>.Wrapper()
}