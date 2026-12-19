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
import io.mgfirefox.exception.iterator.CursorNotValidIteratorException
import io.mgfirefox.exception.iterator.EmptyElementIteratorException
import io.mgfirefox.iterator.KCIterator
import io.mgfirefox.iterator.KCReadOnlyIterator
import io.mgfirefox.iterator.KCWriteOnlyIterator
import io.mgfirefox.iterator.collection.KCCollectionIterator
import io.mgfirefox.iterator.collection.KCReadOnlyCollectionIterator
import io.mgfirefox.iterator.collection.KCWriteOnlyCollectionIterator
import io.mgfirefox.iterator.collection.set.SetIterator
import io.mgfirefox.`object`.iterable.KCIterable
import io.mgfirefox.`object`.iterable.KCReadOnlyIterable
import io.mgfirefox.`object`.iterable.KCWriteOnlyIterable
import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.element.DefaultElementStream
import io.mgfirefox.utility.hash.HashCodeBuilder

class LinkedHashSet<ElementT>(private val linkedHashSet: KCLinkedHashSet<ElementT>) :
    Set<ElementT> {
    constructor(capacity: Integer32) : this(KCLinkedHashSet(capacity.unwrapInteger32()))

    constructor(set: KCReadOnlySet<ElementT>) : this(KCLinkedHashSet(set))

    override val count: Integer32
        get() = Integer32.of(linkedHashSet.size)

    override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is ReadOnlySet<*>) {
            return Boolean.FALSE
        }

        when (other) {
            is LinkedHashSet<*> -> {
                if (linkedHashSet != other.linkedHashSet) {
                    return Boolean.FALSE
                }
            }

            else -> {
                if (linkedHashSet != other.unwrapReadOnlySet()) {
                    return Boolean.FALSE
                }
            }
        }

        return Boolean.TRUE
    }

    override fun equals(other: Any?): KBoolean {
        return isEqualTo(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        val builder = HashCodeBuilder()

        buildHashCode(builder)

        val hashCode = builder.build()

        return hashCode
    }

    private fun buildHashCode(builder: HashCodeBuilder) {
        val iterator: SetIterator<ElementT> = getIterator()
        while (iterator.hasNext().unwrapBoolean()) {
            val element: ElementT = iterator.getNext()

            builder.add(element)
        }
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun isContaining(element: ElementT): Boolean {
        return Boolean.of(element in linkedHashSet)
    }

    override fun getIterator(): SetIterator<ElementT> {
        val iterator = Iterator(linkedHashSet.iterator())

        return iterator
    }

    override fun add(element: ElementT) {
        insert(element)
    }

    override fun insert(element: ElementT): Boolean {
        val isElementInserted = Boolean.of(linkedHashSet.add(element))

        return isElementInserted
    }

    override fun remove(element: ElementT): Boolean {
        return Boolean.of(linkedHashSet.remove(element))
    }

    override fun clear() {
        linkedHashSet.clear()
    }

    override fun unwrapReadOnlyIterable(): KCReadOnlyIterable<ElementT> {
        return unwrapIterable()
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
        return linkedHashSet
    }

    override fun toUtf16String(): Utf16String {
        val utf16String = Utf16String.of(linkedHashSet.toString())

        return utf16String
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    companion object {
        @JvmStatic
        fun <ElementT> of(vararg elements: ElementT): LinkedHashSet<ElementT> {
            val linkedHashSet = LinkedHashSet(linkedSetOf(*elements))

            return linkedHashSet
        }

        @JvmStatic
        fun <ElementT> from(iterable: ReadOnlyIterable<ElementT>): LinkedHashSet<ElementT> {
            val linkedHashSet = DefaultElementStream.fromIterable(iterable)

            return linkedHashSet.toLinkedHashSet()
        }
    }

    private inner class Iterator(private val iterator: KCCollectionIterator<ElementT>) :
        SetIterator<ElementT> {
        private val isCursorValid: Boolean
            get() = Boolean.of(isStarted.unwrapBoolean() && !isElementRemoved.unwrapBoolean())

        private var isStarted: Boolean = Boolean.FALSE
        private var isElementRemoved: Boolean = Boolean.FALSE

        override fun hasNext(): Boolean {
            return Boolean.of(iterator.hasNext())
        }

        override fun getNext(): ElementT {
            if (!hasNext().unwrapBoolean()) {
                throw EmptyElementIteratorException()
            }

            val nextElement = iterator.next()

            isStarted = Boolean.TRUE
            isElementRemoved = Boolean.FALSE

            return nextElement
        }

        override fun moveToNext() {
            getNext()
        }

        override fun remove() {
            if (!isCursorValid.unwrapBoolean()) {
                throw CursorNotValidIteratorException(Utf16String.of(
                    "Iterator cursor is not valid. Reason: getNext method must be called first"))
            }

            iterator.remove()

            isElementRemoved = Boolean.TRUE
        }

        override fun unwrapReadOnlyIterator(): KCReadOnlyIterator<ElementT> {
            return unwrapIterator()
        }

        override fun unwrapWriteOnlyIterator(): KCWriteOnlyIterator<ElementT> {
            return unwrapIterator()
        }

        override fun unwrapIterator(): KCIterator<ElementT> {
            return unwrapCollectionIterator()
        }

        override fun unwrapReadOnlyCollectionIterator(): KCReadOnlyCollectionIterator<ElementT> {
            return unwrapCollectionIterator()
        }

        override fun unwrapWriteOnlyCollectionIterator(): KCWriteOnlyCollectionIterator<ElementT> {
            return unwrapCollectionIterator()
        }

        override fun unwrapCollectionIterator(): KCCollectionIterator<ElementT> {
            return iterator
        }
    }
}