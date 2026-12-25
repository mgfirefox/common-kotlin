package io.mgfirefox.collection.iterator.map

import io.mgfirefox.collection.iterator.WriteOnlyCollectionIterator
import io.mgfirefox.data.pair.Pair

interface WriteOnlyMapIterator<in KeyT, in ValueT> :
    WriteOnlyCollectionIterator<Pair<KeyT, ValueT>> {
    fun set(value: ValueT)
}