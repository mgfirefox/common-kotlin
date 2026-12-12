package io.mgfirefox.iterator.collection

import io.mgfirefox.collection.map.KCMapEntry
import io.mgfirefox.collection.map.fromMapEntry
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.pair.Pair
import io.mgfirefox.iterator.KCIterator
import io.mgfirefox.iterator.KCReadOnlyIterator
import io.mgfirefox.iterator.KCWriteOnlyIterator

class MapPairIterator<KeyT, ValueT>(
    private val iterator: KCCollectionIterator<KCMapEntry<KeyT, ValueT>>
) : CollectionIterator<Pair<KeyT, ValueT>> {
    override fun hasNext(): Boolean {
        return Boolean.of(iterator.hasNext())
    }

    override fun getNext(): Pair<KeyT, ValueT> {
        val nextEntry: KCMapEntry<KeyT, ValueT> = iterator.next()

        return Pair(nextEntry.key, nextEntry.value)
    }

    override fun moveToNext() {
        getNext()
    }

    override fun remove() {
        iterator.remove()
    }

    override fun unwrapReadOnlyIterator(): KCReadOnlyIterator<Pair<KeyT, ValueT>> {
        return unwrapIterator()
    }

    override fun unwrapWriteOnlyIterator(): KCWriteOnlyIterator<*> {
        return unwrapIterator()
    }

    override fun unwrapIterator(): KCIterator<Pair<KeyT, ValueT>> {
        return unwrapCollectionIterator()
    }

    override fun unwrapReadOnlyCollectionIterator(): KCReadOnlyCollectionIterator<Pair<KeyT, ValueT>> {
        return unwrapCollectionIterator()
    }

    override fun unwrapWriteOnlyCollectionIterator(): KCWriteOnlyCollectionIterator<Pair<KeyT, ValueT>> {
        return unwrapCollectionIterator()
    }

    override fun unwrapCollectionIterator(): KCCollectionIterator<Pair<KeyT, ValueT>> {
        return MapPairIteratorWrapper(iterator)
    }
}

private class MapPairIteratorWrapper<KeyT, ValueT>(
    private val iterator: KCCollectionIterator<KCMapEntry<KeyT, ValueT>>
) : KCCollectionIterator<Pair<KeyT, ValueT>> {
    override fun hasNext(): KBoolean {
        return iterator.hasNext()
    }

    override fun next(): Pair<KeyT, ValueT> {
        return Pair.fromMapEntry(iterator.next())
    }

    override fun remove() {
        iterator.remove()
    }
}