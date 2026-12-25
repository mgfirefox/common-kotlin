package io.mgfirefox.collection.map

import io.mgfirefox.collection.Collection
import io.mgfirefox.collection.iterator.map.MapIterator
import io.mgfirefox.data.optional.Optional
import io.mgfirefox.data.pair.Pair
import io.mgfirefox.`object`.accessor.key.KeyAccessor

interface Map<KeyT, ValueT> : Collection<Pair<KeyT, ValueT>>, KeyAccessor<KeyT, ValueT>,
    ReadOnlyMap<KeyT, ValueT>, WriteOnlyMap<KeyT, ValueT> {
    override fun getIterator(): MapIterator<KeyT, ValueT>

    override fun set(key: KeyT, @Suppress("PARAMETER_NAME_CHANGED_ON_OVERRIDE") value: ValueT)

    fun removeBy(key: KeyT): Optional<ValueT>

    fun unwrapMap(): KCMap<KeyT, ValueT>

    companion object {
        private val EMPTY: ReadOnlyMap<Any?, Nothing> = EmptyMap.INSTANCE

        @JvmStatic
        fun <KeyT, ValueT> ofEmpty(): ReadOnlyMap<KeyT, ValueT> {
            @Suppress("UNCHECKED_CAST") return EMPTY as ReadOnlyMap<KeyT, ValueT>
        }
    }
}