package io.mgfirefox.collection.map

import io.mgfirefox.collection.KCReadOnlyCollection
import io.mgfirefox.collection.ReadOnlyCollection
import io.mgfirefox.collection.array.Array
import io.mgfirefox.collection.iterator.KCReadOnlyCollectionIterator
import io.mgfirefox.collection.iterator.map.ReadOnlyMapIterator
import io.mgfirefox.collection.set.ReadOnlySet
import io.mgfirefox.collection.set.Set
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.pair.Pair
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.iterator.EmptyElementException
import io.mgfirefox.exception.valid.argument.key.KeyNotValidException
import io.mgfirefox.`object`.iterable.KCReadOnlyIterable
import io.mgfirefox.`object`.iterator.KCReadOnlyIterator
import io.mgfirefox.utility.hash.HashCodeBuilder

internal object EmptyMap : ReadOnlyMap<Any?, Nothing> {
    override val count: Integer32
        get() = Integer32.U0

    override val keys: ReadOnlySet<Any?>
        get() = Set.EMPTY
    override val values: ReadOnlyCollection<Nothing>
        get() = Array.EMPTY

    override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is ReadOnlyMap<*, *>) {
            return Boolean.FALSE
        }

        if (count != other.count) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    override fun equals(other: Any?): KBoolean {
        return isEqualTo(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        val hashCode = HashCodeBuilder.INITIAL_VALUE

        return hashCode
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun get(key: Any?): Nothing {
        throw KeyNotValidException(key, keys)
    }

    override fun isContaining(element: Pair<Any?, Nothing>): Boolean {
        return Boolean.FALSE
    }

    override fun containsKey(key: Any?): Boolean {
        return Boolean.FALSE
    }

    override fun containsValue(value: Nothing): Boolean {
        return Boolean.FALSE
    }

    override fun getIterator(): ReadOnlyMapIterator<Any?, Nothing> {
        return Iterator
    }

    override fun unwrapReadOnlyIterable(): KCReadOnlyIterable<Pair<Any?, Nothing>> {
        return unwrapReadOnlyCollection()
    }

    override fun unwrapReadOnlyCollection(): KCReadOnlyCollection<Pair<Any?, Nothing>> {
        val collection = emptyList<Pair<Any?, Nothing>>()

        return collection
    }

    override fun unwrapReadOnlyMap(): KCReadOnlyMap<Any?, Nothing> {
        val map = emptyMap<Any?, Nothing>()

        return map
    }

    override fun toUtf16String(): Utf16String {
        val utf16String = Utf16String.of("{}")

        return utf16String
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    private object Iterator : ReadOnlyMapIterator<Any?, Nothing> {
        override fun hasNext(): Boolean {
            return Boolean.FALSE
        }

        override fun getNext(): Pair<Any?, Nothing> {
            throw EmptyElementException()
        }

        override fun unwrapReadOnlyIterator(): KCReadOnlyIterator<Pair<Any?, Nothing>> {
            return unwrapReadOnlyCollectionIterator()
        }

        override fun unwrapReadOnlyCollectionIterator(): KCReadOnlyCollectionIterator<Pair<Any?, Nothing>> {
            val iterator = unwrapReadOnlyCollection().iterator()

            return iterator
        }
    }
}