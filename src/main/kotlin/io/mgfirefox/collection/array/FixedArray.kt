package io.mgfirefox.collection.array

import io.mgfirefox.collection.KCReadOnlyCollection
import io.mgfirefox.collection.iterable.ReadOnlyIterable
import io.mgfirefox.collection.iterator.ElementReadOnlyIterator
import io.mgfirefox.collection.iterator.ReadOnlyIterator
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.optional.Optional
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.function.initializer.Initializer
import io.mgfirefox.stream.KCStream
import io.mgfirefox.stream.element.DefaultElementStream
import io.mgfirefox.stream.element.ElementStream
import io.mgfirefox.data.array.`object`.Array as ObjectArray

class FixedArray<ElementT> private constructor(private val array: ObjectArray<ElementT>) :
    Array<ElementT> {
    override val count: Integer32
        get() = array.count

    constructor(count: Integer32, initializer: Initializer<ElementT>) : this(
        ObjectArray(count, initializer))

    override fun isEqual(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }
        if (other !is Array<*>) {
            return Boolean.FALSE
        }

        if (unwrapArray() != other.unwrapArray()) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    override fun equals(other: Any?): KBoolean {
        return isEqual(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        return Integer32.of(array.hashCode())
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun get(index: Integer32): ElementT {
        if (!isIndexValid(index) == Boolean.TRUE) {
            throw IndexNotValidException(index, count)
        }

        return array[index]
    }

    override fun set(index: Integer32, element: ElementT) {
        if (!isIndexValid(index) == Boolean.TRUE) {
            throw IndexNotValidException(index, count)
        }

        array[index] = element
    }

    override fun isContaining(element: ElementT): Boolean {
        return Boolean.of(element in array)
    }

    private fun isIndexValid(index: Integer32): Boolean {
        return Boolean.of(index.unwrapInteger32() in array.unwrapArray().indices)
    }

    override fun getIterator(): ReadOnlyIterator<ElementT> {
        return ElementReadOnlyIterator(array.unwrapArray().iterator())
    }

    override fun getIndexOf(element: ElementT): Optional<Integer32> {
        val index = Integer32.of(array.unwrapArray().indexOf(element))
        if (index == Integer32.of(-1)) {
            return Optional.ofEmpty()
        }

        return Optional.of(index)
    }

    override fun getLastIndexOf(element: ElementT): Optional<Integer32> {
        val index = Integer32.of(array.unwrapArray().lastIndexOf(element))
        if (index == Integer32.of(-1)) {
            return Optional.ofEmpty()
        }

        return Optional.of(index)
    }

    override fun unwrapReadOnlyCollection(): KCReadOnlyCollection<ElementT> {
        val stream: KCStream<ElementT> = array.unwrapArray().toList()

        val collection = DefaultElementStream(stream).toArrayList().unwrapReadOnlyCollection()

        return collection
    }

    override fun unwrapReadOnlyArray(): KReadOnlyArray<ElementT> {
        return unwrapArray()
    }

    override fun unwrapWriteOnlyArray(): KWriteOnlyArray<ElementT> {
        return unwrapArray()
    }

    override fun unwrapArray(): KArray<ElementT> {
        return unwrapFixedArray()
    }

    fun unwrapFixedArray(): KFixedArray<ElementT> {
        return KFixedArray(array.unwrapArray().toList())
    }

    override fun toUtf16String(): Utf16String {
        return Utf16String.of(array.toString())
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    companion object {
        @JvmStatic
        fun <ElementT> of(vararg elements: ElementT): FixedArray<ElementT> {
            return FixedArray(
                Integer32.of(elements.size)) { index -> elements[index.unwrapInteger32()] }
        }

        @JvmStatic
        fun <ElementT> ofNulls(count: Integer32): FixedArray<ElementT?> {
            return FixedArray(count) { null }
        }

        @JvmStatic
        fun <ElementT> from(iterable: ReadOnlyIterable<ElementT>): FixedArray<ElementT> {
            val elementStream: ElementStream<ElementT> = DefaultElementStream(iterable)

            return elementStream.toFixedArray()
        }
    }
}