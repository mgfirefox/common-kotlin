package io.mgfirefox.collection.list

import io.mgfirefox.collection.KCCollection
import io.mgfirefox.collection.KCReadOnlyCollection
import io.mgfirefox.collection.KCWriteOnlyCollection
import io.mgfirefox.collection.iterable.KCWriteOnlyIterable
import io.mgfirefox.collection.iterable.ReadOnlyIterable
import io.mgfirefox.collection.iterator.ElementIterator
import io.mgfirefox.collection.iterator.Iterator
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.optional.Optional
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.stream.element.DefaultElementStream
import io.mgfirefox.stream.element.ElementStream

class ArrayList<ElementT>(list: KCReadOnlyList<ElementT>) : List<ElementT> {
    private val list: KCArrayList<ElementT> = KCArrayList(list)

    override val count: Integer32
        get() = Integer32.of(list.size)

    override fun isEqual(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }
        if (other !is List<*>) {
            return Boolean.FALSE
        }

        if (list != other.unwrapList()) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    override fun equals(other: Any?): KBoolean {
        return isEqual(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        return Integer32.of(list.hashCode())
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun get(index: Integer32): ElementT {
        if (!isIndexValid(index) == Boolean.TRUE) {
            throw IndexNotValidException(index, count)
        }

        return list[index.unwrapInteger32()]
    }

    override fun set(index: Integer32, element: ElementT) {
        if (!isIndexValid(index) == Boolean.TRUE) {
            throw IndexNotValidException(index, count)
        }

        list[index.unwrapInteger32()] = element
    }

    override fun isContaining(element: ElementT): Boolean {
        return Boolean.of(element in list)
    }

    private fun isIndexValid(index: Integer32): Boolean {
        return Boolean.of(index.unwrapInteger32() in list.indices)
    }

    override fun getIterator(): Iterator<ElementT> {
        return ElementIterator(list.iterator())
    }

    override fun getIndexOf(element: ElementT): Optional<Integer32> {
        val index = Integer32.of(list.indexOf(element))
        if (index == Integer32.of(-1)) {
            return Optional.ofEmpty()
        }

        return Optional.of(index)
    }

    override fun getLastIndexOf(element: ElementT): Optional<Integer32> {
        val index = Integer32.of(list.lastIndexOf(element))
        if (index == Integer32.of(-1)) {
            return Optional.ofEmpty()
        }

        return Optional.of(index)
    }

    override fun add(element: ElementT) {
        list.add(element)
    }

    override fun insertAt(index: Integer32, element: ElementT) {
        if (index == count) {
            add(element)

            return
        }
        if (!isIndexValid(index) == Boolean.TRUE) {
            throw IndexNotValidException(index, count)
        }

        list.add(index.unwrapInteger32(), element)
    }

    override fun remove(element: ElementT): Boolean {
        return Boolean.of(list.remove(element))
    }

    override fun removeAt(index: Integer32): ElementT {
        if (!isIndexValid(index) == Boolean.TRUE) {
            throw IndexNotValidException(index, count)
        }

        return list.removeAt(index.unwrapInteger32())
    }

    override fun clear() {
        list.clear()
    }

    override fun unwrapWriteOnlyIterable(): KCWriteOnlyIterable<ElementT> {
        return unwrapCollection()
    }

    override fun unwrapReadOnlyCollection(): KCReadOnlyCollection<ElementT> {
        return unwrapCollection()
    }

    override fun unwrapWriteOnlyCollection(): KCWriteOnlyCollection<ElementT> {
        return unwrapCollection()
    }

    override fun unwrapCollection(): KCCollection<ElementT> {
        return unwrapList()
    }

    override fun unwrapReadOnlyList(): KCReadOnlyList<ElementT> {
        return unwrapList()
    }

    override fun unwrapWriteOnlyList(): KCWriteOnlyList<ElementT> {
        return unwrapList()
    }

    override fun unwrapList(): KCList<ElementT> {
        return unwrapArrayList()
    }

    fun unwrapArrayList(): KCArrayList<ElementT> {
        return KCArrayList(list)
    }

    override fun toUtf16String(): Utf16String {
        return Utf16String.of(list.toString())
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    companion object {
        @JvmStatic
        fun <ElementT> of(vararg elements: ElementT): ArrayList<ElementT> {
            val list: KCReadOnlyList<ElementT> = listOf(*elements)

            return ArrayList(list)
        }

        @JvmStatic
        fun <ElementT> from(iterable: ReadOnlyIterable<ElementT>): ArrayList<ElementT> {
            val stream: ElementStream<ElementT> = DefaultElementStream(iterable)

            return stream.toArrayList()
        }
    }
}