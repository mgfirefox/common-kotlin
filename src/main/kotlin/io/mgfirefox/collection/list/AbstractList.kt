package io.mgfirefox.collection.list

import io.mgfirefox.collection.AbstractCollection
import io.mgfirefox.collection.KCCollection
import io.mgfirefox.collection.KCReadOnlyCollection
import io.mgfirefox.collection.ReadOnlyCollection
import io.mgfirefox.collection.iterator.KCCollectionIterator
import io.mgfirefox.collection.iterator.KCReadOnlyCollectionIterator
import io.mgfirefox.collection.iterator.ReadOnlyCollectionIterator
import io.mgfirefox.collection.iterator.list.KCListIterator
import io.mgfirefox.collection.iterator.list.KCReadOnlyListIterator
import io.mgfirefox.collection.iterator.list.KCWriteOnlyListIterator
import io.mgfirefox.collection.iterator.list.ListIterator
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.optional.Optional
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.enumeration.iterator.IteratorState
import io.mgfirefox.exception.iterator.EmptyElementException
import io.mgfirefox.exception.iterator.IteratorError
import io.mgfirefox.exception.iterator.IteratorException
import io.mgfirefox.exception.valid.IndexNotValidException
import io.mgfirefox.marker.collection.KCRandomAccess
import io.mgfirefox.marker.collection.RandomAccess
import io.mgfirefox.`object`.accessor.index.indexes
import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.comparator.Comparator
import io.mgfirefox.`object`.comparator.DefaultComparator
import io.mgfirefox.`object`.comparator.KComparator
import io.mgfirefox.stream.generic.element.DefaultElementStream
import io.mgfirefox.utility.validation.validateIndex
import java.util.Spliterator
import java.util.function.UnaryOperator

abstract class AbstractList<ElementT> protected constructor() :
    AbstractCollection<ElementT, ListIterator<ElementT>>(), List<ElementT> {
    override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is ReadOnlyList<*>) {
            return Boolean.FALSE
        }

        if (!equalsCollection(other) == Boolean.TRUE) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    override fun get(index: Integer32): ElementT {
        validateIndex(index, indexes)

        val iterator: ListIterator<ElementT> = getIterator()
        while (iterator.hasNext == Boolean.TRUE) {
            val otherIndex: Integer32 = iterator.getNextIndex()
            val otherElement: ElementT = iterator.getNext()

            if (index == otherIndex) {
                return otherElement
            }
        }

        throw IndexNotValidException(index, indexes)
    }

    override fun set(index: Integer32, element: ElementT) {
        validateIndex(index, indexes)

        val iterator: ListIterator<ElementT> = getIterator()
        while (iterator.hasNext == Boolean.TRUE) {
            val otherIndex: Integer32 = iterator.getPreviousIndex()
            iterator.moveToNext()

            if (index == otherIndex) {
                iterator.set(element)

                return
            }
        }

        throw IndexNotValidException(index, indexes)
    }

    override fun getIndexOf(element: ElementT): Optional<Integer32> {
        val iterator: ListIterator<ElementT> = getIterator()
        while (iterator.hasNext == Boolean.TRUE) {
            val otherElement: ElementT = iterator.getNext()

            if (element == otherElement) {
                val otherIndex: Integer32 = iterator.getPreviousIndex()

                return Optional.of(otherIndex)
            }
        }

        return Optional.EMPTY
    }

    override fun getLastIndexOf(element: ElementT): Optional<Integer32> {
        val iterator: ListIterator<ElementT> = getIterator(count)
        while (iterator.hasNext == Boolean.TRUE) {
            val otherElement: ElementT = iterator.getPrevious()

            if (element == otherElement) {
                val otherIndex: Integer32 = iterator.getNextIndex()

                return Optional.of(otherIndex)
            }
        }

        return Optional.EMPTY
    }

    final override fun add(element: ElementT) {
        insertAt(count, element)
    }

    override fun insertAt(index: Integer32, element: ElementT) {
        validateIndex(index, indexes)

        val iterator: ListIterator<ElementT> = getIterator()
        while (iterator.hasNext == Boolean.TRUE) {
            val otherIndex: Integer32 = iterator.getNextIndex()
            iterator.moveToNext()

            if (index == otherIndex) {
                iterator.insert(element)

                return
            }
        }

        throw IndexNotValidException(index, indexes)
    }

    override fun removeAt(index: Integer32): ElementT {
        validateIndex(index, indexes)

        val iterator: ListIterator<ElementT> = getIterator()
        while (iterator.hasNext == Boolean.TRUE) {
            val otherIndex: Integer32 = iterator.getNextIndex()
            val otherElement: ElementT = iterator.getNext()

            if (index == otherIndex) {
                iterator.remove()

                return otherElement
            }
        }

        throw IndexNotValidException(index, indexes)
    }

    final override fun unwrapCollection(): KCCollection<ElementT> {
        return unwrapList()
    }

    final override fun unwrapReadOnlyList(): KCReadOnlyList<ElementT> {
        return unwrapList()
    }

    final override fun unwrapWriteOnlyList(): KCWriteOnlyList<ElementT> {
        return unwrapList()
    }

    override fun toUtf16String(): Utf16String {
        TODO("Not yet implemented")
    }

    companion object {
        @JvmStatic
        protected fun <ListT> isRandomAccessListEqualToRandomAccessList(
            list: ListT, other: ListT
        ): Boolean
// @formatter:off
            where ListT : ReadOnlyList<*>, ListT : RandomAccess { // @formatter:on
            if (list.count != other.count) {
                return Boolean.FALSE
            }

            for (index: Integer32 in list.indexes) {
                val listElement: Any? = list[index]
                val otherElement: Any? = other[index]

                if (listElement != otherElement) {
                    return Boolean.FALSE
                }
            }

            return Boolean.TRUE
        }

        @JvmStatic
        protected fun <ListT> isRandomAccessListEqualToRandomAccessList(
            list: ListT, other: ListT
        ): Boolean
// @formatter:off
            where ListT : KCReadOnlyList<*>, ListT : KCRandomAccess { // @formatter:on
            if (list.size != other.size) {
                return Boolean.FALSE
            }

            for (index: KInteger32 in list.indices) {
                val listElement: Any? = list[index]
                val otherElement: Any? = other[index]

                if (listElement != otherElement) {
                    return Boolean.FALSE
                }
            }

            return Boolean.TRUE
        }

        @JvmStatic
        protected fun <ListT> isRandomAccessListEqualToCollection(
            list: ListT, collection: ReadOnlyCollection<*>
        ): Boolean
// @formatter:off
            where ListT : ReadOnlyList<*>, ListT : RandomAccess { // @formatter:on
            if (list.count != collection.count) {
                return Boolean.FALSE
            }

            val collectionIterator: ReadOnlyCollectionIterator<*> = collection.getIterator()
            for (index: Integer32 in list.indexes) {
                val listElement: Any? = list[index]
                val collectionElement: Any? = collectionIterator.getNext()

                if (listElement != collectionElement) {
                    return Boolean.FALSE
                }
            }

            return Boolean.TRUE
        }

        @JvmStatic
        protected fun <ListT> isRandomAccessListEqualToCollection(
            list: ListT, collection: KCReadOnlyCollection<*>
        ): Boolean
// @formatter:off
            where ListT : KCReadOnlyList<*>, ListT : KCRandomAccess { // @formatter:on
            if (list.size != collection.size) {
                return Boolean.FALSE
            }

            val collectionIterator: KCReadOnlyCollectionIterator<*> = collection.iterator()
            for (index: KInteger32 in list.indices) {
                val listElement: Any? = list[index]
                val collectionElement: Any? = collectionIterator.next()

                if (listElement != collectionElement) {
                    return Boolean.FALSE
                }
            }

            return Boolean.TRUE
        }
    }

    protected abstract inner class Iterator(index: Integer32) :
        AbstractCollection<ElementT, ListIterator<ElementT>>.Iterator(), ListIterator<ElementT> {
        private var previous: Optional<ElementT> = Optional.EMPTY

        private var stateForPrevious: IteratorState = IteratorState.READY_FOR_ITERATION

        private var isElementInserted: Boolean = Boolean.FALSE

        protected var index = index
            private set

        init {
            if (index != Integer32.U0) {
                current = Optional.of(this@AbstractList[index])
            }
        }

        protected var nextIndex: Optional<Integer32> = Optional.EMPTY

        @Suppress("INAPPLICABLE_JVM_NAME")
        @get:JvmName("getIsEachFlagValid")
        final override val isEachFlagValid: Boolean
            get() = Boolean.of(
                super.isEachFlagValid == Boolean.TRUE && !isElementInserted == Boolean.TRUE)

        final override val hasPrevious: Boolean
            get() {
                return when (stateForPrevious) {
                    IteratorState.READY_FOR_ITERATION -> tryGetPrevious()

                    IteratorState.WAITING_FOR_ELEMENT -> throw IteratorError(Utf16String.of(
                        "hasPrevious property or getPrevious method cannot be called while trying to get previous element"))

                    IteratorState.ELEMENT_RETRIEVED -> Boolean.TRUE

                    IteratorState.EMPTY_ELEMENT -> Boolean.FALSE
                }
            }

        constructor() : this(Integer32.U0)

        final override fun set(element: ElementT) {
            validateState()

            onCurrentChanged(element)
        }

        final override fun getPrevious(): ElementT {
            if (!hasNext == Boolean.TRUE) {
                throw EmptyElementException()
            }

            index = getPreviousIndex()

            nextIndex = Optional.EMPTY

            current = previous

            return current.value
        }

        private fun tryGetPrevious(): Boolean {
            stateForPrevious = IteratorState.WAITING_FOR_ELEMENT

            previous = onPreviousRetrieved()
            if (!previous.hasValue == Boolean.TRUE) {
                stateForPrevious = IteratorState.EMPTY_ELEMENT

                return Boolean.FALSE
            }

            stateForPrevious = IteratorState.ELEMENT_RETRIEVED

            return Boolean.TRUE
        }

        final override fun getNextIndex(): Integer32 {
            return index
        }

        final override fun getPreviousIndex(): Integer32 {
            return index - Integer32.P1
        }

        final override fun moveToPrevious() {
            getPrevious()
        }

        final override fun insert(element: ElementT) {
            onElementInserted(element)

            isElementInserted = Boolean.TRUE
        }

        final override fun unwrapCollectionIterator(): KCCollectionIterator<ElementT> {
            return unwrapListIterator()
        }

        final override fun unwrapReadOnlyListIterator(): KCReadOnlyListIterator<ElementT> {
            return unwrapListIterator()
        }

        final override fun unwrapWriteOnlyListIterator(): KCWriteOnlyListIterator<ElementT> {
            return unwrapListIterator()
        }

        final override fun resetState() {
            super.resetState()

            stateForPrevious = IteratorState.READY_FOR_ITERATION

            previous = Optional.EMPTY

            isElementInserted = Boolean.FALSE

            if (nextIndex.hasValue == Boolean.TRUE) {
                index = nextIndex.value

                nextIndex = Optional.EMPTY
            }
        }

        override fun onNextRetrieved(): Optional<ElementT> {
            super.onNextRetrieved()

            nextIndex = Optional.of(index + Integer32.P1)

            return Optional.EMPTY
        }

        protected open fun onPreviousRetrieved(): Optional<ElementT> {
            return Optional.EMPTY
        }

        protected open fun onCurrentChanged(element: ElementT) {
        }

        protected open fun onElementInserted(element: ElementT) {
        }

        protected abstract inner class Wrapper :
            AbstractCollection<ElementT, ListIterator<ElementT>>.Iterator.Wrapper(),
            KCListIterator<ElementT> {
            final override fun hasPrevious(): KBoolean {
                return this@Iterator.hasPrevious.unwrapBoolean()
            }

            final override fun set(element: ElementT) {
                try {
                    this@Iterator.set(element)
                } catch (e: IteratorException) {
                    throw e.unwrapRuntimeException()
                }
            }

            final override fun previous(): ElementT {
                try {
                    return this@Iterator.getPrevious()
                } catch (e: IteratorException) {
                    throw e.unwrapRuntimeException()
                }
            }

            final override fun nextIndex(): KInteger32 {
                return this@Iterator.getNextIndex().unwrapInteger32()
            }

            final override fun previousIndex(): KInteger32 {
                return this@Iterator.getPreviousIndex().unwrapInteger32()
            }

            final override fun add(element: ElementT) {
                this@Iterator.insert(element)
            }
        }
    }

    @Suppress("EqualsOrHashCode")
    protected abstract inner class Wrapper :
        AbstractCollection<ElementT, ListIterator<ElementT>>.Wrapper(), KCList<ElementT> {
        override fun equals(other: Any?): KBoolean {
            if (this === other) {
                return true
            }

            if (other !is KCReadOnlyList<*>) {
                return false
            }

            if (!equalsCollection(other) == Boolean.TRUE) {
                return false
            }

            return true
        }

        final override fun get(index: KInteger32): ElementT {
            try {
                return this@AbstractList[Integer32.of(index)]
            } catch (e: IndexNotValidException) {
                throw e.unwrapIndexNotValidException()
            }
        }

        final override fun set(index: KInteger32, element: ElementT): ElementT {
            try {
                val wrappedIndex = Integer32.of(index)

                val oldElement = this@AbstractList[wrappedIndex]

                this@AbstractList[wrappedIndex] = element

                return oldElement
            } catch (e: IndexNotValidException) {
                throw e.unwrapIndexNotValidException()
            }
        }

        final override fun spliterator(): Spliterator<ElementT> {
            return super<KCList>.spliterator()
        }

        final override fun listIterator(): KCListIterator<ElementT> {
            return this@AbstractList.getIterator().unwrapListIterator()
        }

        final override fun listIterator(index: KInteger32): KCListIterator<ElementT> {
            try {
                return this@AbstractList.getIterator(Integer32.of(index)).unwrapListIterator()
            } catch (e: IndexNotValidException) {
                throw e.unwrapIndexNotValidException()
            }
        }

        final override fun indexOf(element: ElementT): KInteger32 {
            val index: Optional<Integer32> = this@AbstractList.getIndexOf(element)
            if (!index.hasValue == Boolean.TRUE) {
                return -1
            }

            return index.value.unwrapInteger32()
        }

        final override fun lastIndexOf(element: ElementT): KInteger32 {
            val index: Optional<Integer32> = this@AbstractList.getLastIndexOf(element)
            if (!index.hasValue == Boolean.TRUE) {
                return -1
            }

            return index.value.unwrapInteger32()
        }

        final override fun subList(fromIndex: KInteger32, toIndex: KInteger32): KCList<ElementT> {
            TODO("Not yet implemented")
        }

        final override fun reversed(): KCList<ElementT> {
            TODO("Not yet implemented")
        }

        final override fun add(element: ElementT): KBoolean {
            this@AbstractList.add(element)

            return true
        }

        final override fun addFirst(e: ElementT) {
            this@AbstractList.insertAt(Integer32.U0, e)
        }

        final override fun addLast(e: ElementT) {
            this@AbstractList.add(e)
        }

        final override fun addAll(elements: KCReadOnlyCollection<ElementT>): KBoolean {
            if (elements.isEmpty()) {
                return false
            }

            for (element: ElementT in elements) {
                this@AbstractList.add(element)
            }

            return true
        }

        final override fun addAll(
            index: KInteger32, elements: KCReadOnlyCollection<ElementT>
        ): KBoolean {
            var wrappedIndex = Integer32.of(index)
            try {
                validateIndex(wrappedIndex, this@AbstractList.indexes)
            } catch (e: IndexNotValidException) {
                throw e.unwrapIndexNotValidException()
            }

            if (elements.isEmpty()) {
                return false
            }

            for (element: ElementT in elements) {
                this@AbstractList.insertAt(wrappedIndex, element)

                wrappedIndex++
            }

            return true
        }

        final override fun add(index: KInteger32, element: ElementT) {
            try {
                this@AbstractList.insertAt(Integer32.of(index), element)
            } catch (e: IndexNotValidException) {
                throw e.unwrapIndexNotValidException()
            }
        }

        final override fun removeFirst(): ElementT {
            try {
                return this@AbstractList.removeAt(Integer32.U0)
            } catch (_: IndexNotValidException) {
                throw NoSuchElementException()
            }
        }

        final override fun removeLast(): ElementT {
            try {
                return this@AbstractList.removeAt((count - Integer32.P1))
            } catch (_: IndexNotValidException) {
                throw NoSuchElementException()
            }
        }

        final override fun removeAt(index: KInteger32): ElementT {
            try {
                return this@AbstractList.removeAt(Integer32.of(index))
            } catch (e: IndexNotValidException) {
                throw e.unwrapIndexNotValidException()
            }
        }

        override fun replaceAll(operator: UnaryOperator<ElementT>) {
            val iterator: ListIterator<ElementT> = this@AbstractList.getIterator()
            while (iterator.hasNext == Boolean.TRUE) {
                val index = iterator.getNextIndex()
                val element: ElementT = iterator.getNext()

                val newElement: ElementT = operator.apply(element)

                this@AbstractList[index] = newElement
            }
        }

        override fun sort(c: KComparator<in ElementT>?) {
            if (this@AbstractList.count <= Integer32.P1) {
                return
            }

            val sortedElements = if (c == null) {
                @Suppress("UNCHECKED_CAST") val comparableMapper =
                    { element: ElementT -> element as Comparable<Comparable<*>> }
                @Suppress("UNCHECKED_CAST") val elementMapper =
                    { element: Comparable<Comparable<*>> -> element as ElementT }

                DefaultElementStream.fromIterable(this@AbstractList)
                    .mapToComparable(comparableMapper).map(elementMapper).toArray()
            } else {
                val comparator: Comparator<ElementT> = DefaultComparator(c)

                DefaultElementStream.fromIterable(this@AbstractList).sortWith(comparator).toArray()
            }

            val iterator: ListIterator<ElementT> = this@AbstractList.getIterator()
            while (iterator.hasNext == Boolean.TRUE) {
                val index: Integer32 = iterator.getNextIndex()
                iterator.moveToNext()

                val sortedElement: ElementT = sortedElements[index]

                iterator.set(sortedElement)
            }
        }
    }
}