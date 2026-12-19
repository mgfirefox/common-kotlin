package io.mgfirefox.collection.array

import io.mgfirefox.collection.KCReadOnlyCollection
import io.mgfirefox.data.array.`object`.KArray
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.optional.Optional
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.iterator.CursorNotValidIteratorException
import io.mgfirefox.exception.iterator.EmptyElementIteratorException
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.function.initializer.array.ArrayInitializer
import io.mgfirefox.function.predicate.JUFPredicate
import io.mgfirefox.iterator.KCIterator
import io.mgfirefox.iterator.KCReadOnlyIterator
import io.mgfirefox.iterator.KCWriteOnlyIterator
import io.mgfirefox.iterator.collection.KCCollectionIterator
import io.mgfirefox.iterator.collection.KCReadOnlyCollectionIterator
import io.mgfirefox.iterator.collection.array.ArrayIterator
import io.mgfirefox.iterator.collection.array.KCArrayIterator
import io.mgfirefox.iterator.collection.array.KCReadOnlyArrayIterator
import io.mgfirefox.iterator.collection.array.KCWriteOnlyArrayIterator
import io.mgfirefox.marker.collection.KCRandomAccess
import io.mgfirefox.`object`.iterable.KCReadOnlyIterable
import io.mgfirefox.`object`.iterable.KCWriteOnlyIterable
import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.element.DefaultElementStream
import io.mgfirefox.stream.element.JUSElementStream
import io.mgfirefox.utility.hash.HashCodeBuilder
import io.mgfirefox.utility.validation.validateIndex
import java.util.Spliterator
import java.util.function.Consumer
import java.util.function.IntFunction
import java.util.function.UnaryOperator
import io.mgfirefox.data.array.`object`.Array as ObjectArray

class FixedArray<ElementT> private constructor(private val data: ObjectArray<ElementT>) :
    Array<ElementT> {
    override val count: Integer32 = data.count

    constructor(count: Integer32, initializer: ArrayInitializer<ElementT>) : this(
        ObjectArray(count, initializer))

    constructor(array: KCReadOnlyArray<ElementT>) : this(Integer32.of(array.size),
        { index -> array[index.unwrapInteger32()] })

    override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is ReadOnlyArray<*>) {
            return Boolean.FALSE
        }

        when (other) {
            is FixedArray<*> -> {
                if (data != other.data) {
                    return Boolean.FALSE
                }
            }

            else -> {
                if (!equalsArray(other).unwrapBoolean()) {
                    return Boolean.FALSE
                }
            }
        }

        return Boolean.TRUE
    }

    private fun equalsArray(other: ReadOnlyArray<*>): Boolean {
        if (count != other.count) {
            return Boolean.FALSE
        }

        for (index in 0 until count.unwrapInteger32()) {
            val index32 = Integer32.of(index)

            val element: ElementT = this@FixedArray[index32]
            val otherElement: Any? = other[index32]

            if (element != otherElement) {
                return Boolean.FALSE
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
        builder.add(data)
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun get(index: Integer32): ElementT {
        validateIndex(index, count)

        return data[index]
    }

    override fun set(index: Integer32, element: ElementT) {
        validateIndex(index, count)

        data[index] = element
    }

    override fun isContaining(element: ElementT): Boolean {
        return Boolean.of(element in data.unwrapArray())
    }

    override fun getIterator(): ArrayIterator<ElementT> {
        return Iterator()
    }

    override fun getIndexOf(element: ElementT): Optional<Integer32> {
        val index = Integer32.of(data.unwrapArray().indexOf(element))
        if (index == Integer32.M1) {
            return Optional.EMPTY
        }

        return Optional.of(index)
    }

    override fun getLastIndexOf(element: ElementT): Optional<Integer32> {
        val index = Integer32.of(data.unwrapArray().lastIndexOf(element))
        if (index == Integer32.M1) {
            return Optional.EMPTY
        }

        return Optional.of(index)
    }

    override fun unwrapReadOnlyIterable(): KCReadOnlyIterable<ElementT> {
        return unwrapReadOnlyCollection()
    }

    override fun unwrapWriteOnlyIterable(): KCWriteOnlyIterable<ElementT> {
        return unwrapWriteOnlyArray()
    }

    override fun unwrapReadOnlyCollection(): KCReadOnlyCollection<ElementT> {
        return unwrapReadOnlyArray()
    }

    override fun unwrapReadOnlyArray(): KCReadOnlyArray<ElementT> {
        return unwrapArray()
    }

    override fun unwrapWriteOnlyArray(): KCWriteOnlyArray<ElementT> {
        return unwrapArray()
    }

    override fun unwrapArray(): KCArray<ElementT> {
        return Wrapper()
    }

    override fun toUtf16String(): Utf16String {
        val utf16String = Utf16String.of(data.toString())

        return utf16String
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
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

    private inner class Iterator : ArrayIterator<ElementT> {
        private var cursor: Integer32 = Integer32.P0
        private val isCursorValid: Boolean
            get() = Boolean.of(cursor > Integer32.P0)

        override fun set(element: ElementT) {
            if (!isCursorValid.unwrapBoolean()) {
                throw CursorNotValidIteratorException(Utf16String.of(
                    "Iterator cursor is not valid. Reason: getNext method must be called first"))
            }

            this@FixedArray[cursor - Integer32.P1] = element
        }

        override fun hasNext(): Boolean {
            if (cursor >= count) {
                return Boolean.FALSE
            }

            return Boolean.TRUE
        }

        override fun hasPrevious(): Boolean {
            if (cursor <= Integer32.P0) {
                return Boolean.FALSE
            }

            return Boolean.TRUE
        }

        override fun getNext(): ElementT {
            if (!hasNext().unwrapBoolean()) {
                throw EmptyElementIteratorException()
            }

            val nextElement = this@FixedArray[cursor]

            cursor++

            return nextElement
        }

        override fun getPrevious(): ElementT {
            if (!hasPrevious().unwrapBoolean()) {
                throw EmptyElementIteratorException()
            }

            cursor--

            return this@FixedArray[cursor]
        }

        override fun getNextIndex(): Integer32 {
            return cursor
        }

        override fun getPreviousIndex(): Integer32 {
            return cursor - Integer32.P1
        }

        override fun moveToNext() {
            getNext()
        }

        override fun moveToPrevious() {
            getPrevious()
        }

        override fun unwrapReadOnlyIterator(): KCReadOnlyIterator<ElementT> {
            return unwrapIterator()
        }

        override fun unwrapWriteOnlyIterator(): KCWriteOnlyIterator<ElementT> {
            return unwrapIterator()
        }

        override fun unwrapIterator(): KCIterator<ElementT> {
            return unwrapArrayIterator()
        }

        override fun unwrapReadOnlyCollectionIterator(): KCReadOnlyCollectionIterator<ElementT> {
            return unwrapReadOnlyArrayIterator()
        }

        override fun unwrapReadOnlyArrayIterator(): KCReadOnlyArrayIterator<ElementT> {
            return unwrapArrayIterator()
        }

        override fun unwrapWriteOnlyArrayIterator(): KCWriteOnlyArrayIterator<ElementT> {
            return unwrapArrayIterator()
        }

        override fun unwrapArrayIterator(): KCArrayIterator<ElementT> {
            return Wrapper()
        }

        private inner class Wrapper : KCArrayIterator<ElementT> {
            override fun set(element: ElementT) {
                try {
                    return this@Iterator.set(element)
                } catch (e: CursorNotValidIteratorException) {
                    throw e.unwrapStateNotValidIteratorException()
                }
            }

            override fun hasNext(): KBoolean {
                return this@Iterator.hasNext().unwrapBoolean()
            }

            override fun hasPrevious(): KBoolean {
                return this@Iterator.hasNext().unwrapBoolean()
            }

            override fun next(): ElementT {
                try {
                    return getNext()
                } catch (e: EmptyElementIteratorException) {
                    throw e.unwrapEmptyElementIteratorException()
                }
            }

            override fun previous(): ElementT {
                try {
                    return getPrevious()
                } catch (e: EmptyElementIteratorException) {
                    throw e.unwrapEmptyElementIteratorException()
                }
            }

            override fun nextIndex(): KInteger32 {
                return getNextIndex().unwrapInteger32()
            }

            override fun previousIndex(): KInteger32 {
                return getPreviousIndex().unwrapInteger32()
            }

            override fun add(element: ElementT) {
                throw UnsupportedOperationException()
            }

            override fun remove() {
                throw UnsupportedOperationException()
            }

            override fun forEachRemaining(action: Consumer<in ElementT>) {
                while (this@Iterator.hasNext().unwrapBoolean()) {
                    val element: ElementT = getNext()

                    action.accept(element)
                }
            }
        }
    }

    private inner class Wrapper : KCArray<ElementT>, KCRandomAccess {
        override val size: KInteger32 = count.unwrapInteger32()

        override fun equals(other: Any?): KBoolean {
            if (this === other) {
                return true
            }
            if (other !is KCReadOnlyArray<*>) {
                return false
            }

            val otherFixedArray = FixedArray(other)

            return this@FixedArray == otherFixedArray
        }

        override fun hashCode(): KInteger32 {
            return getHashCode().unwrapInteger32()
        }

        override fun get(index: KInteger32): ElementT {
            try {
                return this@FixedArray[Integer32.of(index)]
            } catch (e: IndexNotValidException) {
                throw e.unwrapIndexNotValidException()
            }
        }

        @Suppress("OVERRIDE_DEPRECATION")
        override fun getFirst(): ElementT {
            try {
                val firstElement = this@FixedArray[Integer32.P0]

                return firstElement
            } catch (_: IndexNotValidException) {
                throw NoSuchElementException()
            }
        }

        @Suppress("OVERRIDE_DEPRECATION")
        override fun getLast(): ElementT {
            try {
                val lastElement = this@FixedArray[count - Integer32.P1]

                return lastElement
            } catch (_: IndexNotValidException) {
                throw NoSuchElementException()
            }
        }

        override fun set(index: KInteger32, element: ElementT): ElementT {
            try {
                val index32 = Integer32.of(index)

                val oldElement = this@FixedArray[index32]

                this@FixedArray[index32] = element

                return oldElement
            } catch (e: IndexNotValidException) {
                throw e.unwrapIndexNotValidException()
            }
        }

        override fun contains(element: ElementT): KBoolean {
            return element in this@FixedArray
        }

        override fun containsAll(elements: KCReadOnlyCollection<ElementT>): KBoolean {
            for (element in elements) {
                if (element !in this@FixedArray) {
                    return false
                }
            }

            return true
        }

        override fun isEmpty(): KBoolean {
            return count == Integer32.P0
        }

        override fun iterator(): KCCollectionIterator<ElementT> {
            return getIterator().unwrapArrayIterator()
        }

        override fun spliterator(): Spliterator<ElementT?> {
            TODO("Wrap with Unsupported Write Operations")
        }

        override fun listIterator(): KCArrayIterator<ElementT> {
            return getIterator().unwrapArrayIterator()
        }

        override fun listIterator(index: KInteger32): KCArrayIterator<ElementT> {
            try {
                validateIndex(Integer32.of(index), count)
            } catch (e: IndexNotValidException) {
                throw e.unwrapIndexNotValidException()
            }

            val iterator: ArrayIterator<ElementT> = getIterator()
            for (index in 0 until index) {
                iterator.getNext()
            }

            return iterator.unwrapArrayIterator()
        }

        override fun subList(fromIndex: KInteger32, toIndex: KInteger32): KCArray<ElementT> {
            TODO("Wrap with Unsupported Write Operations")
        }

        override fun stream(): JUSElementStream<ElementT> {
            val stream =
                DefaultElementStream.fromIterable(this@FixedArray).unwrapJavaElementStream()

            return stream
        }

        override fun parallelStream(): JUSElementStream<ElementT> {
            val parallelStream = data.unwrapArray().toList().parallelStream()

            return parallelStream
        }

        override fun reversed(): KCArray<ElementT?> {
            TODO("Wrap with Unsupported Write Operations")
        }

        override fun indexOf(element: ElementT): KInteger32 {
            val index: Optional<Integer32> = getIndexOf(element)
            if (!index.hasValue.unwrapBoolean()) {
                return -1
            }

            return index.value.unwrapInteger32()
        }

        override fun lastIndexOf(element: ElementT): KInteger32 {
            val index: Optional<Integer32> = getLastIndexOf(element)
            if (!index.hasValue.unwrapBoolean()) {
                return -1
            }

            return index.value.unwrapInteger32()
        }

        override fun add(element: ElementT): KBoolean {
            throw UnsupportedOperationException()
        }

        override fun addAll(elements: KCReadOnlyCollection<ElementT>): KBoolean {
            throw UnsupportedOperationException()
        }

        override fun addAll(
            index: KInteger32, elements: KCReadOnlyCollection<ElementT>
        ): KBoolean {
            throw UnsupportedOperationException()
        }

        override fun add(index: KInteger32, element: ElementT) {
            throw UnsupportedOperationException()
        }

        override fun addFirst(element: ElementT) {
            throw UnsupportedOperationException()
        }

        override fun addLast(element: ElementT) {
            throw UnsupportedOperationException()
        }

        override fun remove(element: ElementT): KBoolean {
            throw UnsupportedOperationException()
        }

        override fun removeAll(elements: KCReadOnlyCollection<ElementT>): KBoolean {
            throw UnsupportedOperationException()
        }

        override fun removeAt(index: KInteger32): ElementT {
            throw UnsupportedOperationException()
        }

        override fun removeFirst(): ElementT {
            throw UnsupportedOperationException()
        }

        override fun removeLast(): ElementT {
            throw UnsupportedOperationException()
        }

        override fun removeIf(filter: JUFPredicate<ElementT>): KBoolean {
            throw UnsupportedOperationException()
        }

        override fun clear() {
            throw UnsupportedOperationException()
        }

        override fun retainAll(elements: KCReadOnlyCollection<ElementT>): KBoolean {
            throw UnsupportedOperationException()
        }

        override fun replaceAll(operator: UnaryOperator<ElementT>) {
            for (index in 0 until count.unwrapInteger32()) {
                val index32 = Integer32.of(index)
                val element = this@FixedArray[index32]

                val newElement = operator.apply(element)

                this@FixedArray[index32] = newElement
            }
        }

        override fun sort(c: Comparator<in ElementT>?) {
            if (c == null) {
                data.unwrapArray().sort()

                return
            }

            data.unwrapArray().sortWith { element1, element2 -> c.compare(element1, element2) }
        }

        override fun forEach(action: Consumer<in ElementT>) {
            data.unwrapArray().forEach { element -> action.accept(element) }
        }

        override fun toString(): String {
            return toUtf16String().unwrapUtf16String()
        }

        @Suppress("OVERRIDE_DEPRECATION")
        override fun <ResultT> toArray(
            generator: IntFunction<KArray<out ResultT>>
        ): KArray<out ResultT> {
            val array = KCFixedArray(data.unwrapArray().toList()).toArray(generator.apply(0))

            return array
        }
    }
}