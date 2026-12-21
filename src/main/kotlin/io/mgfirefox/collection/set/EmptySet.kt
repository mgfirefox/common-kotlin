package io.mgfirefox.collection.set

import io.mgfirefox.collection.KCReadOnlyCollection
import io.mgfirefox.collection.iterator.KCReadOnlyCollectionIterator
import io.mgfirefox.collection.iterator.set.ReadOnlySetIterator
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.iterator.EmptyElementException
import io.mgfirefox.`object`.iterable.KCReadOnlyIterable
import io.mgfirefox.`object`.iterator.KCReadOnlyIterator
import io.mgfirefox.utility.hash.HashCodeBuilder

internal object EmptySet : ReadOnlySet<Nothing> {
    override val count: Integer32
        get() = Integer32.U0

    override fun isEqualTo(other: Any?): io.mgfirefox.data.bool.Boolean {
        if (this === other) {
            return io.mgfirefox.data.bool.Boolean.TRUE
        }

        if (other !is ReadOnlySet<*>) {
            return io.mgfirefox.data.bool.Boolean.FALSE
        }

        if (count != other.count) {
            return io.mgfirefox.data.bool.Boolean.FALSE
        }

        return io.mgfirefox.data.bool.Boolean.TRUE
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

    override fun isContaining(element: Nothing): io.mgfirefox.data.bool.Boolean {
        return io.mgfirefox.data.bool.Boolean.FALSE
    }

    override fun getIterator(): ReadOnlySetIterator<Nothing> {
        return Iterator
    }

    override fun unwrapReadOnlyIterable(): KCReadOnlyIterable<Nothing> {
        return unwrapReadOnlyCollection()
    }

    override fun unwrapReadOnlyCollection(): KCReadOnlyCollection<Nothing> {
        return unwrapReadOnlySet()
    }

    override fun unwrapReadOnlySet(): KCReadOnlySet<Nothing> {
        val set = emptySet<Nothing>()

        return set
    }

    override fun toUtf16String(): Utf16String {
        val utf16String = Utf16String.of("[]")

        return utf16String
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    private object Iterator : ReadOnlySetIterator<Nothing> {
        override fun hasNext(): io.mgfirefox.data.bool.Boolean {
            return io.mgfirefox.data.bool.Boolean.FALSE
        }

        override fun getNext(): Nothing {
            throw EmptyElementException()
        }

        override fun unwrapReadOnlyIterator(): KCReadOnlyIterator<Nothing> {
            return unwrapReadOnlyCollectionIterator()
        }

        override fun unwrapReadOnlyCollectionIterator(): KCReadOnlyCollectionIterator<Nothing> {
            val iterator = unwrapReadOnlySet().iterator()

            return iterator
        }
    }
}