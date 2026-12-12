package io.mgfirefox.collection.map

import io.mgfirefox.collection.KCCollection
import io.mgfirefox.collection.KCReadOnlyCollection
import io.mgfirefox.collection.KCWriteOnlyCollection
import io.mgfirefox.collection.ReadOnlyCollection
import io.mgfirefox.collection.array.Array
import io.mgfirefox.collection.array.FixedArray
import io.mgfirefox.collection.set.KCLinkedHashSet
import io.mgfirefox.collection.set.KCReadOnlySet
import io.mgfirefox.collection.set.LinkedHashSet
import io.mgfirefox.collection.set.ReadOnlySet
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.optional.Optional
import io.mgfirefox.data.pair.Pair
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.argument.key.KeyNotValidException
import io.mgfirefox.iterator.collection.CollectionIterator
import io.mgfirefox.iterator.collection.KCCollectionIterator
import io.mgfirefox.iterator.collection.MapPairIterator
import io.mgfirefox.`object`.iterable.KCIterable
import io.mgfirefox.`object`.iterable.KCWriteOnlyIterable
import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.element.DefaultElementStream
import io.mgfirefox.stream.element.pair.DefaultPairStream

class LinkedHashMap<KeyT, ValueT>(map: KCReadOnlyMap<KeyT, ValueT>) : Map<KeyT, ValueT> {
    private val map: KCLinkedHashMap<KeyT, ValueT> = KCLinkedHashMap(map)

    override val count: Integer32
        get() = Integer32.of(map.size)

    override val keys: ReadOnlySet<KeyT>
        get() = LinkedHashSet(map.keys)
    override val values: ReadOnlyCollection<ValueT>
        get() = DefaultElementStream(map.values).toArrayList()

    override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }
        if (other !is Map<*, *>) {
            return Boolean.FALSE
        }

        if (map != other.unwrapMap()) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    override fun equals(other: Any?): KBoolean {
        return isEqualTo(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        val hashCode = Integer32.of(map.hashCode())

        return hashCode
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun get(key: KeyT): ValueT {
        validateKey(key)

        return map[key]!!
    }

    override fun set(key: KeyT, value: ValueT) {
        map[key] = value
    }

    override fun isContaining(element: Pair<KeyT, ValueT>): Boolean {
        if (!containsKey(element.first) == Boolean.TRUE) {
            return Boolean.FALSE
        }

        if (element.second != this[element.first]) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    override fun containsKey(key: KeyT): Boolean {
        return Boolean.of(map.containsKey(key))
    }

    override fun containsValue(value: ValueT): Boolean {
        return Boolean.of(map.containsValue(value))
    }

    override fun getIterator(): CollectionIterator<Pair<KeyT, ValueT>> {
        val iterator = MapPairIterator(map.iterator())

        return iterator
    }

    override fun add(element: Pair<KeyT, ValueT>) {
        this[element.first] = element.second
    }

    override fun remove(element: Pair<KeyT, ValueT>): Boolean {
        val isElementRemoved = discardBy(element.first)

        return isElementRemoved
    }

    override fun discardBy(key: KeyT): Boolean {
        val removedValue: Optional<ValueT> = removeBy(key)

        val isElementDiscarded = removedValue.hasValue

        return isElementDiscarded
    }

    override fun removeBy(key: KeyT): Optional<ValueT> {
        if (!containsKey(key) == Boolean.TRUE) {
            return Optional.ofEmpty()
        }

        val removedValue: ValueT = map.remove(key)!!

        return Optional.of(removedValue)
    }

    override fun clear() {
        map.clear()
    }

    override fun unwrapWriteOnlyIterable(): KCWriteOnlyIterable<Pair<KeyT, ValueT>> {
        return unwrapIterable()
    }

    override fun unwrapIterable(): KCIterable<Pair<KeyT, ValueT>> {
        return unwrapCollection()
    }

    override fun unwrapReadOnlyCollection(): KCReadOnlyCollection<Pair<KeyT, ValueT>> {
        return unwrapCollection()
    }

    override fun unwrapWriteOnlyCollection(): KCWriteOnlyCollection<Pair<KeyT, ValueT>> {
        return unwrapCollection()
    }

    override fun unwrapCollection(): KCCollection<Pair<KeyT, ValueT>> {
        val collection = LinkedHashMapCollection(map.entries)

        return collection
    }

    override fun unwrapReadOnlyMap(): KCReadOnlyMap<KeyT, ValueT> {
        return unwrapMap()
    }

    override fun unwrapWriteOnlyMap(): KCWriteOnlyMap<KeyT, ValueT> {
        return unwrapMap()
    }

    override fun unwrapMap(): KCMap<KeyT, ValueT> {
        return unwrapLinkedHashMap()
    }

    fun unwrapLinkedHashMap(): KCLinkedHashMap<KeyT, ValueT> {
        return KCLinkedHashMap(map)
    }

    override fun toUtf16String(): Utf16String {
        val utf16String = Utf16String.of(map.toString())

        return utf16String
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    private fun validateKey(key: KeyT) {
        if (containsKey(key) == Boolean.TRUE) {
            return
        }

        throw KeyNotValidException(key, keys)
    }

    companion object {
        @JvmStatic
        fun <KeyT, ValueT> of(vararg elements: Pair<KeyT, ValueT>): LinkedHashMap<KeyT, ValueT> {
            val array: Array<Pair<KeyT, ValueT>> = FixedArray.of(*elements)

            return from(array)
        }

        @JvmStatic
        fun <KeyT, ValueT> from(
            iterable: ReadOnlyIterable<Pair<KeyT, ValueT>>
        ): LinkedHashMap<KeyT, ValueT> {
            val linkedHashMap = DefaultPairStream.fromIterable(iterable).toLinkedHashMap()

            return linkedHashMap
        }
    }
}

private class LinkedHashMapCollection<KeyT, ValueT>(
    mapEntries: KCReadOnlySet<KCMapEntry<KeyT, ValueT>>
) : KCCollection<Pair<KeyT, ValueT>> {
    private val set: KCLinkedHashSet<Pair<KeyT, ValueT>> =
        DefaultElementStream(mapEntries).mapToPair { mapEntry ->
            Pair.fromMapEntry(mapEntry)
        }.toLinkedHashSet().unwrapLinkedHashSet()

    override val size: KInteger32
        get() = set.size

    override fun equals(other: Any?): KBoolean {
        if (this === other) {
            return true
        }
        if (other !is KCCollection<*>) {
            return false
        }

        if (set != other.toSet()) {
            return false
        }

        return false
    }

    override fun hashCode(): KInteger32 {
        return set.hashCode()
    }

    override fun contains(element: Pair<KeyT, ValueT>): KBoolean {
        return element in set
    }

    override fun containsAll(elements: KCReadOnlyCollection<Pair<KeyT, ValueT>>): KBoolean {
        return set.containsAll(elements)
    }

    override fun isEmpty(): KBoolean {
        return set.isEmpty()
    }

    override fun iterator(): KCCollectionIterator<Pair<KeyT, ValueT>> {
        return set.iterator()
    }

    override fun add(element: Pair<KeyT, ValueT>): KBoolean {
        for (pair in set) {
            if (pair.first != element.first) {
                continue
            }

            set.remove(pair)

            break
        }

        return set.add(element)
    }

    override fun addAll(elements: KCReadOnlyCollection<Pair<KeyT, ValueT>>): KBoolean {
        return set.addAll(elements)
    }

    override fun remove(element: Pair<KeyT, ValueT>): KBoolean {
        return set.remove(element)
    }

    @Suppress("ConvertArgumentToSet")
    override fun removeAll(elements: KCReadOnlyCollection<Pair<KeyT, ValueT>>): KBoolean {
        return set.removeAll(elements)
    }

    @Suppress("ConvertArgumentToSet")
    override fun retainAll(elements: KCReadOnlyCollection<Pair<KeyT, ValueT>>): KBoolean {
        return set.retainAll(elements)
    }

    override fun clear() {
        set.clear()
    }
}