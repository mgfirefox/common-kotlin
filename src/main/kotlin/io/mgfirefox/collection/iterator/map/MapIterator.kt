package io.mgfirefox.collection.iterator.map

import io.mgfirefox.collection.iterator.CollectionIterator
import io.mgfirefox.data.pair.Pair

interface MapIterator<KeyT, ValueT> : CollectionIterator<Pair<KeyT, ValueT>>,
    ReadOnlyMapIterator<KeyT, ValueT>, WriteOnlyMapIterator<KeyT, ValueT>