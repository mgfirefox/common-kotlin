package io.mgfirefox.collection.set

import io.mgfirefox.collection.KCCollection
import io.mgfirefox.collection.KCReadOnlyCollection
import io.mgfirefox.collection.KCWriteOnlyCollection
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.iterator.collection.CollectionIterator
import io.mgfirefox.iterator.collection.ElementIterator
import io.mgfirefox.`object`.iterable.KCIterable
import io.mgfirefox.`object`.iterable.KCWriteOnlyIterable
import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.element.DefaultElementStream

class LinkedHashSet<ElementT>(set: KCReadOnlySet<ElementT>) : Set<ElementT> {
    private val set: KCLinkedHashSet<ElementT> = KCLinkedHashSet(set)

    override val count: Integer32
        get() = Integer32.of(set.size)

    override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }
        if (other !is Set<*>) {
            return Boolean.FALSE
        }

        if (set != other.unwrapSet()) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    override fun equals(other: Any?): KBoolean {
        return isEqualTo(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        val hashCode = Integer32.of(set.hashCode())

        return hashCode
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun isContaining(element: ElementT): Boolean {
        return Boolean.of(element in set)
    }

    override fun getIterator(): CollectionIterator<ElementT> {
        val iterator = ElementIterator(set.iterator())

        return iterator
    }

    override fun add(element: ElementT) {
        insert(element)
    }

    override fun insert(element: ElementT): Boolean {
        val isElementInserted = Boolean.of(set.add(element))

        return isElementInserted
    }

    override fun remove(element: ElementT): Boolean {
        return Boolean.of(set.remove(element))
    }

    override fun clear() {
        set.clear()
    }

    override fun unwrapWriteOnlyIterable(): KCWriteOnlyIterable<ElementT> {
        return unwrapIterable()
    }

    override fun unwrapIterable(): KCIterable<ElementT> {
        return unwrapCollection()
    }

    override fun unwrapReadOnlyCollection(): KCReadOnlyCollection<ElementT> {
        return unwrapCollection()
    }

    override fun unwrapWriteOnlyCollection(): KCWriteOnlyCollection<ElementT> {
        return unwrapCollection()
    }

    override fun unwrapCollection(): KCCollection<ElementT> {
        return unwrapSet()
    }

    override fun unwrapReadOnlySet(): KCReadOnlySet<ElementT> {
        return unwrapSet()
    }

    override fun unwrapWriteOnlySet(): KCWriteOnlySet<ElementT> {
        return unwrapSet()
    }

    override fun unwrapSet(): KCSet<ElementT> {
        return unwrapLinkedHashSet()
    }

    fun unwrapLinkedHashSet(): KCLinkedHashSet<ElementT> {
        return KCLinkedHashSet(set)
    }

    override fun toUtf16String(): Utf16String {
        val utf16String = Utf16String.of(set.toString())

        return utf16String
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    companion object {
        @JvmStatic
        fun <ElementT> of(vararg elements: ElementT): LinkedHashSet<ElementT> {
            val set: KCReadOnlySet<ElementT> = setOf(*elements)

            return LinkedHashSet(set)
        }

        @JvmStatic
        fun <ElementT> from(iterable: ReadOnlyIterable<ElementT>): LinkedHashSet<ElementT> {
            val linkedHashSet = DefaultElementStream.fromIterable(iterable)

            return linkedHashSet.toLinkedHashSet()
        }
    }
}