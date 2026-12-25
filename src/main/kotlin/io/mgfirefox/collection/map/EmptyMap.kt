package io.mgfirefox.collection.map

import io.mgfirefox.collection.KCReadOnlyCollection
import io.mgfirefox.collection.iterator.KCReadOnlyCollectionIterator
import io.mgfirefox.collection.iterator.map.ReadOnlyMapIterator
import io.mgfirefox.data.pair.Pair

internal class EmptyMap : AbstractEmptyMap<Any?, Nothing>() {
    override fun getIterator(): ReadOnlyMapIterator<Any?, Nothing> {
        return ITERATOR
    }

    override fun unwrapReadOnlyCollection(): KCReadOnlyCollection<Pair<Any?, Nothing>> {
        return WRAPPER
    }

    override fun unwrapReadOnlyMap(): KCReadOnlyMap<Any?, Nothing> {
        return WRAPPER
    }

    companion object {
        @JvmField
        internal val INSTANCE: EmptyMap = EmptyMap()

        private val ITERATOR: Iterator = INSTANCE.Iterator()
        private val ITERATOR_WRAPPER: Iterator.Wrapper = ITERATOR.Wrapper()

        private val WRAPPER: Wrapper = INSTANCE.Wrapper()
    }

    private inner class Iterator : AbstractEmptyMap<Any?, Nothing>.Iterator() {
        override fun unwrapReadOnlyCollectionIterator(): KCReadOnlyCollectionIterator<Pair<Any?, Nothing>> {
            return ITERATOR_WRAPPER
        }

        inner class Wrapper : AbstractEmptyMap<Any?, Nothing>.Iterator.Wrapper()
    }

    private inner class Wrapper : AbstractEmptyMap<Any?, Nothing>.Wrapper()
}