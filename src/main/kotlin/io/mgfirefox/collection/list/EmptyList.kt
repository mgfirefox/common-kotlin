package io.mgfirefox.collection.list

import io.mgfirefox.collection.KCReadOnlyCollection
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.optional.Optional
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.iterator.EmptyElementIteratorException
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.iterator.KCReadOnlyIterator
import io.mgfirefox.iterator.collection.KCReadOnlyCollectionIterator
import io.mgfirefox.iterator.collection.list.KCReadOnlyListIterator
import io.mgfirefox.iterator.collection.list.ReadOnlyListIterator
import io.mgfirefox.marker.collection.RandomAccess
import io.mgfirefox.`object`.iterable.KCReadOnlyIterable
import io.mgfirefox.utility.hash.HashCodeBuilder

internal object EmptyList : ReadOnlyList<Nothing>, RandomAccess {
    override val count: Integer32 = Integer32.P0

    override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is ReadOnlyList<*>) {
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

    override fun get(index: Integer32): Nothing {
        throw IndexNotValidException(index, count)
    }

    override fun isContaining(element: Nothing): Boolean {
        return Boolean.FALSE
    }

    override fun getIterator(): ReadOnlyListIterator<Nothing> {
        return Iterator
    }

    override fun getIndexOf(element: Nothing): Optional<Integer32> {
        return Optional.EMPTY
    }

    override fun getLastIndexOf(element: Nothing): Optional<Integer32> {
        return Optional.EMPTY
    }

    override fun unwrapReadOnlyIterable(): KCReadOnlyIterable<Nothing> {
        return unwrapReadOnlyCollection()
    }

    override fun unwrapReadOnlyCollection(): KCReadOnlyCollection<Nothing> {
        return unwrapReadOnlyList()
    }

    override fun unwrapReadOnlyList(): KCReadOnlyList<Nothing> {
        val list = emptyList<Nothing>()

        return list
    }

    override fun toUtf16String(): Utf16String {
        val utf16String = Utf16String.of("[]")

        return utf16String
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    private object Iterator : ReadOnlyListIterator<Nothing> {
        override fun hasNext(): Boolean {
            return Boolean.FALSE
        }

        override fun hasPrevious(): Boolean {
            return Boolean.FALSE
        }

        override fun getNext(): Nothing {
            throw EmptyElementIteratorException()
        }

        override fun getPrevious(): Nothing {
            throw EmptyElementIteratorException()
        }

        override fun getNextIndex(): Integer32 {
            return Integer32.P0
        }

        override fun getPreviousIndex(): Integer32 {
            return Integer32.M1
        }

        override fun unwrapReadOnlyIterator(): KCReadOnlyIterator<Nothing> {
            return unwrapReadOnlyCollectionIterator()
        }

        override fun unwrapReadOnlyCollectionIterator(): KCReadOnlyCollectionIterator<Nothing> {
            return unwrapReadOnlyListIterator()
        }

        override fun unwrapReadOnlyListIterator(): KCReadOnlyListIterator<Nothing> {
            val iterator = unwrapReadOnlyList().listIterator()

            return iterator
        }
    }
}