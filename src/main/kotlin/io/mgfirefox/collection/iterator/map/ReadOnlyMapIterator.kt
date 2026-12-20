package io.mgfirefox.collection.iterator.map

import io.mgfirefox.collection.iterator.ReadOnlyCollectionIterator
import io.mgfirefox.data.pair.Pair

interface ReadOnlyMapIterator<out KeyT, out ValueT> : ReadOnlyCollectionIterator<Pair<KeyT, ValueT>>