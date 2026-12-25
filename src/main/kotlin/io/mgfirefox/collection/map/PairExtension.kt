@file:JvmName("PairUtility")

package io.mgfirefox.collection.map

import io.mgfirefox.data.pair.Pair

fun <KeyT, ValueT> Pair.Companion.fromMapEntry(
    mapEntry: KCReadOnlyMapEntry<KeyT, ValueT>
): Pair<KeyT, ValueT> {
    return Pair(mapEntry.key, mapEntry.value)
}