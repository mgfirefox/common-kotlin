package io.mgfirefox.iterator.collection.map

import io.mgfirefox.data.pair.Pair
import io.mgfirefox.iterator.collection.CollectionIterator

interface MapIterator<KeyT, ValueT> : CollectionIterator<Pair<KeyT, ValueT>>,
    ReadOnlyMapIterator<KeyT, ValueT>, WriteOnlyMapIterator<KeyT, ValueT>