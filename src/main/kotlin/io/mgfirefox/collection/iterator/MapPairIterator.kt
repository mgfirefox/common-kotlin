package io.mgfirefox.collection.iterator

import io.mgfirefox.collection.map.KCMapEntry
import io.mgfirefox.collection.map.fromMapEntry
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.pair.Pair

class MapPairIterator<KeyT, ValueT>(
    private val iterator: KCIterator<KCMapEntry<KeyT, ValueT>>
) : Iterator<Pair<KeyT, ValueT>> {
    override fun hasNext(): Boolean {
        return Boolean.of(iterator.hasNext())
    }

    override fun getNext(): Pair<KeyT, ValueT> {
        val nextEntry: KCMapEntry<KeyT, ValueT> = iterator.next()

        return Pair(nextEntry.key, nextEntry.value)
    }

    override fun advance(): Boolean {
        if (!hasNext() == Boolean.TRUE) {
            return Boolean.FALSE
        }

        getNext()

        return Boolean.TRUE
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
        return MapPairIteratorWrapper(iterator)
    }
}

private class MapPairIteratorWrapper<KeyT, ValueT>(
    private val iterator: KCIterator<KCMapEntry<KeyT, ValueT>>
) : KCIterator<Pair<KeyT, ValueT>> {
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