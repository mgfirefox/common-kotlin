package io.mgfirefox.collection.map

import kotlin.collections.LinkedHashMap
import kotlin.collections.Map

typealias KCReadOnlyMap<KeyT, ValueT> = Map<KeyT, ValueT>
typealias KCWriteOnlyMap<KeyT, ValueT> = KCMap<in KeyT, in ValueT>
typealias KCMap<KeyT, ValueT> = MutableMap<KeyT, ValueT>

typealias KCReadOnlyMapEntry<KeyT, ValueT> = Map.Entry<KeyT, ValueT>
typealias KCMapEntry<KeyT, ValueT> = MutableMap.MutableEntry<KeyT, ValueT>

typealias KCLinkedHashMap<KeyT, ValueT> = LinkedHashMap<KeyT, ValueT>