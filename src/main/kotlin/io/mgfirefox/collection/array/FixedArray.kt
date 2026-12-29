package io.mgfirefox.collection.array

import io.mgfirefox.collection.iterator.array.ArrayIterator
import io.mgfirefox.collection.iterator.array.KCArrayIterator
import io.mgfirefox.data.array.generic.Array
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.function.initializer.array.ArrayInitializer
import io.mgfirefox.`object`.accessor.index.indexes
import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.generic.element.DefaultElementStream
import io.mgfirefox.utility.validation.validateIndex

class FixedArray<ElementT> private constructor(private val data: Array<ElementT>) :
    AbstractArray<ElementT>() {
    override val count: Integer32
        get() = data.count

    constructor(count: Integer32, initializer: ArrayInitializer<ElementT>) : this(
        Array(count, initializer))

    constructor(array: KCReadOnlyArray<ElementT>) : this(Integer32.of(array.size),
        { index -> array[index.unwrapInteger32()] })

    override fun get(index: Integer32): ElementT {
        validateIndex(index, indexes)

        return data[index]
    }

    override fun set(index: Integer32, element: ElementT) {
        validateIndex(index, indexes)

        data[index] = element
    }

    override fun getIterator(): ArrayIterator<ElementT> {
        return Iterator()
    }

    override fun getIterator(index: Integer32): ArrayIterator<ElementT> {
        validateIndex(index, indexes)

        return Iterator(index)
    }

    override fun unwrapArray(): KCArray<ElementT> {
        return Wrapper()
    }

    companion object {
        @JvmStatic
        fun <ElementT> of(vararg elements: ElementT): FixedArray<ElementT> {
            val fixedArray = FixedArray(arrayListOf(*elements))

            return fixedArray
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

    private inner class Iterator : AbstractArray<ElementT>.Iterator {
        constructor() : super()

        constructor(index: Integer32) : super(index)

        override fun unwrapArrayIterator(): KCArrayIterator<ElementT> {
            return Wrapper()
        }

        private inner class Wrapper : AbstractArray<ElementT>.Iterator.Wrapper()
    }

    private inner class Wrapper : AbstractArray<ElementT>.Wrapper()
}