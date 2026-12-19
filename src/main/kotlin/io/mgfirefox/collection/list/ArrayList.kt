package io.mgfirefox.collection.list

import io.mgfirefox.collection.KCCollection
import io.mgfirefox.collection.KCReadOnlyCollection
import io.mgfirefox.collection.KCWriteOnlyCollection
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.optional.Optional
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
import io.mgfirefox.iterator.collection.list.KCListIterator
import io.mgfirefox.iterator.collection.list.KCReadOnlyListIterator
import io.mgfirefox.iterator.collection.list.KCWriteOnlyListIterator
import io.mgfirefox.iterator.collection.list.ListIterator
import io.mgfirefox.iterator.collection.list.ReadOnlyListIterator
import io.mgfirefox.marker.collection.RandomAccess
import io.mgfirefox.`object`.iterable.KCIterable
import io.mgfirefox.`object`.iterable.KCReadOnlyIterable
import io.mgfirefox.`object`.iterable.KCWriteOnlyIterable
import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.element.DefaultElementStream
import io.mgfirefox.utility.hash.HashCodeBuilder
import io.mgfirefox.utility.validation.validateIndex
import io.mgfirefox.utility.validation.validateIndexForInsert
import java.util.function.Consumer

class ArrayList<ElementT>(private val arrayList: KCArrayList<ElementT>) : List<ElementT>,
    RandomAccess {
    constructor(capacity: Integer32) : this(KCArrayList(capacity.unwrapInteger32()))

    constructor(list: KCReadOnlyList<ElementT>) : this(KCArrayList(list))

    override val count: Integer32
        get() = Integer32.of(arrayList.size)

    override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is ReadOnlyList<*>) {
            return Boolean.FALSE
        }

        when (other) {
            is ArrayList<*> -> {
                if (arrayList != other.arrayList) {
                    return Boolean.FALSE
                }
            }

            is RandomAccess -> {
                if (!equalsRandomAccessList(other).unwrapBoolean()) {
                    return Boolean.FALSE
                }
            }

            else -> {
                if (!equalsIterableList(other).unwrapBoolean()) {
                    return Boolean.FALSE
                }
            }
        }

        return Boolean.TRUE
    }

    private fun equalsRandomAccessList(other: ReadOnlyList<*>): Boolean {
        if (count != other.count) {
            return Boolean.FALSE
        }

        for (index in 0 until count.unwrapInteger32()) {
            val index32 = Integer32.of(index)

            val element: ElementT = this@ArrayList[index32]
            val otherElement: Any? = other[index32]

            if (element != otherElement) {
                return Boolean.FALSE
            }
        }

        return Boolean.TRUE
    }

    private fun equalsIterableList(other: ReadOnlyList<*>): Boolean {
        if (count != other.count) {
            return Boolean.FALSE
        }

        val iterator: ReadOnlyListIterator<*> = other.getIterator()
        for (index in 0 until count.unwrapInteger32()) {
            val index32 = Integer32.of(index)

            val element: ElementT = this@ArrayList[index32]
            val otherElement: Any? = iterator.getNext()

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
        for (index in 0 until count.unwrapInteger32()) {
            val index32 = Integer32.of(index)

            val element: ElementT = this[index32]

            builder.add(element)
        }
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun get(index: Integer32): ElementT {
        validateIndex(index, count)

        return arrayList[index.unwrapInteger32()]
    }

    override fun set(index: Integer32, element: ElementT) {
        validateIndex(index, count)

        arrayList[index.unwrapInteger32()] = element
    }

    override fun isContaining(element: ElementT): Boolean {
        return Boolean.of(element in arrayList)
    }

    override fun getIterator(): ListIterator<ElementT> {
        return Iterator()
    }

    override fun getIndexOf(element: ElementT): Optional<Integer32> {
        val index = Integer32.of(arrayList.indexOf(element))
        if (index == Integer32.M1) {
            return Optional.EMPTY
        }

        return Optional.of(index)
    }

    override fun getLastIndexOf(element: ElementT): Optional<Integer32> {
        val index = Integer32.of(arrayList.lastIndexOf(element))
        if (index == Integer32.M1) {
            return Optional.EMPTY
        }

        return Optional.of(index)
    }

    override fun add(element: ElementT) {
        arrayList.add(element)
    }

    override fun insertAt(index: Integer32, element: ElementT) {
        validateIndexForInsert(index, count)

        arrayList.add(index.unwrapInteger32(), element)
    }

    override fun remove(element: ElementT): Boolean {
        return Boolean.of(arrayList.remove(element))
    }

    override fun removeAt(index: Integer32): ElementT {
        validateIndex(index, count)

        return arrayList.removeAt(index.unwrapInteger32())
    }

    override fun clear() {
        arrayList.clear()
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
        return unwrapList()
    }

    override fun unwrapReadOnlyList(): KCReadOnlyList<ElementT> {
        return unwrapList()
    }

    override fun unwrapWriteOnlyList(): KCWriteOnlyList<ElementT> {
        return unwrapList()
    }

    override fun unwrapList(): KCList<ElementT> {
        return arrayList
    }

    override fun toUtf16String(): Utf16String {
        val utf16String = Utf16String.of(arrayList.toString())

        return utf16String
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    companion object {
        @JvmStatic
        fun <ElementT> of(vararg elements: ElementT): ArrayList<ElementT> {
            val arrayList = ArrayList(arrayListOf(*elements))

            return arrayList
        }

        @JvmStatic
        fun <ElementT> from(iterable: ReadOnlyIterable<ElementT>): ArrayList<ElementT> {
            val arrayList = DefaultElementStream.fromIterable(iterable).toArrayList()

            return arrayList
        }
    }

    private inner class Iterator : ListIterator<ElementT> {
        private var cursor: Integer32 = Integer32.P0
        private val isCursorValid: Boolean
            get() = Boolean.of(
                hasPrevious().unwrapBoolean() && !isElementInserted.unwrapBoolean() && !isElementRemoved.unwrapBoolean())

        private var isElementInserted: Boolean = Boolean.FALSE
        private var isElementRemoved: Boolean = Boolean.FALSE

        override fun set(element: ElementT) {
            if (!isCursorValid.unwrapBoolean()) {
                throw CursorNotValidIteratorException(Utf16String.of(
                    "Iterator cursor is not valid. Reason: getNext method must be called first"))
            }

            this@ArrayList[cursor - Integer32.P1] = element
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

            val nextElement = this@ArrayList[cursor]

            cursor++

            resetFlags()

            return nextElement
        }

        override fun getPrevious(): ElementT {
            if (!hasPrevious().unwrapBoolean()) {
                throw EmptyElementIteratorException()
            }

            cursor--

            resetFlags()

            return this@ArrayList[cursor]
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

        override fun insert(element: ElementT) {
            insertAt(cursor, element)

            isElementInserted = Boolean.TRUE
        }

        override fun remove() {
            if (!isCursorValid.unwrapBoolean()) {
                throw CursorNotValidIteratorException(Utf16String.of(
                    "Iterator cursor is not valid. Reason: getNext or getPrevious method must be called first"))
            }

            cursor--

            removeAt(cursor)

            isElementRemoved = Boolean.TRUE
        }

        override fun unwrapReadOnlyIterator(): KCReadOnlyIterator<ElementT> {
            return unwrapIterator()
        }

        override fun unwrapWriteOnlyIterator(): KCWriteOnlyIterator<ElementT> {
            return unwrapIterator()
        }

        override fun unwrapIterator(): KCIterator<ElementT> {
            return unwrapListIterator()
        }

        override fun unwrapReadOnlyCollectionIterator(): KCReadOnlyCollectionIterator<ElementT> {
            return unwrapCollectionIterator()
        }

        override fun unwrapWriteOnlyCollectionIterator(): KCWriteOnlyCollectionIterator<ElementT> {
            return unwrapCollectionIterator()
        }

        override fun unwrapCollectionIterator(): KCCollectionIterator<ElementT> {
            return unwrapListIterator()
        }

        override fun unwrapReadOnlyListIterator(): KCReadOnlyListIterator<ElementT> {
            return unwrapListIterator()
        }

        override fun unwrapWriteOnlyListIterator(): KCWriteOnlyListIterator<ElementT> {
            return unwrapListIterator()
        }

        override fun unwrapListIterator(): KCListIterator<ElementT> {
            return Wrapper()
        }

        private fun resetFlags() {
            isElementInserted = Boolean.FALSE
            isElementRemoved = Boolean.FALSE
        }

        private inner class Wrapper : KCListIterator<ElementT> {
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
                insert(element)
            }

            override fun remove() {
                try {
                    this@Iterator.remove()
                } catch (e: CursorNotValidIteratorException) {
                    throw e.unwrapStateNotValidIteratorException()
                }
            }

            override fun forEachRemaining(action: Consumer<in ElementT>) {
                while (this@Iterator.hasNext().unwrapBoolean()) {
                    val element: ElementT = getNext()

                    action.accept(element)
                }
            }
        }
    }
}