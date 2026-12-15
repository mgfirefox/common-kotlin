package io.mgfirefox.iterator.collection.map

import io.mgfirefox.data.pair.Pair
import io.mgfirefox.iterator.collection.ReadOnlyCollectionIterator

interface ReadOnlyMapIterator<out KeyT, out ValueT> : ReadOnlyCollectionIterator<Pair<KeyT, ValueT>>