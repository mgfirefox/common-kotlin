package io.mgfirefox.collection.array

import io.mgfirefox.collection.KCReadOnlyCollection
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.optional.Optional
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.function.initializer.array.ArrayInitializer
import io.mgfirefox.iterator.collection.ElementReadOnlyIterator
import io.mgfirefox.iterator.collection.ReadOnlyCollectionIterator
import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.KCStream
import io.mgfirefox.stream.element.DefaultElementStream
import io.mgfirefox.data.array.`object`.Array as ObjectArray

class FixedArray<ElementT> private constructor(private val array: ObjectArray<ElementT>) :
    Array<ElementT> {
    override val count: Integer32
        get() = array.count

    constructor(count: Integer32, initializer: ArrayInitializer<ElementT>) : this(
        ObjectArray(count, initializer))

    constructor(array: KCReadOnlyArray<ElementT>) : this(Integer32.of(array.size),
        { index -> array[index.unwrapInteger32()] })

    override fun isEqualTo(other: Any?): Boolean {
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
        return isEqualTo(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        val hashCode = Integer32.of(array.hashCode())

        return hashCode
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun get(index: Integer32): ElementT {
        validateIndex(index)

        return array[index]
    }

    override fun set(index: Integer32, element: ElementT) {
        validateIndex(index)

        array[index] = element
    }

    override fun isContaining(element: ElementT): Boolean {
        return Boolean.of(element in array.unwrapArray())
    }

    override fun getIterator(): ReadOnlyCollectionIterator<ElementT> {
        val iterator = ElementReadOnlyIterator(array.unwrapArray().iterator())

        return iterator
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

    override fun unwrapReadOnlyArray(): KCReadOnlyArray<ElementT> {
        return unwrapArray()
    }

    override fun unwrapWriteOnlyArray(): KCWriteOnlyArray<ElementT> {
        return unwrapArray()
    }

    override fun unwrapArray(): KCArray<ElementT> {
        return unwrapFixedArray()
    }

    fun unwrapFixedArray(): KCFixedArray<ElementT> {
        return KCFixedArray(array.unwrapArray().toList())
    }

    override fun toUtf16String(): Utf16String {
        val utf16String = Utf16String.of(array.toString())

        return utf16String
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    private fun validateIndex(index: Integer32) {
        if (index.unwrapInteger32() in array.unwrapArray().indices) {
            return
        }

        throw IndexNotValidException(index, count)
    }

    companion object {
        @JvmStatic
        fun <ElementT> of(vararg elements: ElementT): FixedArray<ElementT> {
            val array: KCReadOnlyArray<ElementT> = listOf(*elements)

            return FixedArray(array)
        }

        @JvmStatic
        fun <ElementT> ofNulls(count: Integer32): FixedArray<ElementT?> {
            return FixedArray(count) { null }
        }

        @JvmStatic
        fun <ElementT> from(iterable: ReadOnlyIterable<ElementT>): FixedArray<ElementT> {
            val fixedArray = DefaultElementStream.fromIterable(iterable).toFixedArray()

            return fixedArray
        }
    }
}