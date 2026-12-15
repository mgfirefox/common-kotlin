package io.mgfirefox.iterator.collection.map

import io.mgfirefox.data.pair.Pair
import io.mgfirefox.iterator.collection.WriteOnlyCollectionIterator

interface WriteOnlyMapIterator<in KeyT, in ValueT> : WriteOnlyCollectionIterator<Pair<KeyT, ValueT>>