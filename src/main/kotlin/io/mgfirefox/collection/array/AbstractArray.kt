package io.mgfirefox.collection.array

import io.mgfirefox.collection.KCReadOnlyCollection
import io.mgfirefox.collection.iterator.KCCollectionIterator
import io.mgfirefox.collection.iterator.KCReadOnlyCollectionIterator
import io.mgfirefox.collection.iterator.array.ArrayIterator
import io.mgfirefox.collection.iterator.array.KCArrayIterator
import io.mgfirefox.collection.iterator.array.KCReadOnlyArrayIterator
import io.mgfirefox.collection.iterator.array.KCWriteOnlyArrayIterator
import io.mgfirefox.collection.iterator.list.KCListIterator
import io.mgfirefox.collection.list.KCList
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.optional.Optional
import io.mgfirefox.data.range.rorng
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.enumeration.iterator.IteratorState
import io.mgfirefox.exception.iterator.EmptyElementException
import io.mgfirefox.exception.iterator.IteratorError
import io.mgfirefox.exception.iterator.IteratorException
import io.mgfirefox.exception.valid.IndexNotValidException
import io.mgfirefox.function.predicate.JUFPredicate
import io.mgfirefox.marker.collection.KCRandomAccess
import io.mgfirefox.`object`.accessor.index.indexes
import io.mgfirefox.`object`.accessor.index.lastIndex
import io.mgfirefox.`object`.accessor.index.reversedIndexes
import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.comparator.Comparator
import io.mgfirefox.`object`.comparator.DefaultComparator
import io.mgfirefox.`object`.comparator.KComparator
import io.mgfirefox.`object`.countable.isEmpty
import io.mgfirefox.`object`.iterable.AbstractIterable
import io.mgfirefox.`object`.iterable.KCIterable
import io.mgfirefox.`object`.iterator.KCIterator
import io.mgfirefox.stream.generic.element.DefaultElementStream
import io.mgfirefox.stream.generic.element.JUSElementStream
import io.mgfirefox.stream.generic.element.unwrapJavaElementStream
import io.mgfirefox.utility.hash.HashCodeBuilder
import java.util.Spliterator
import java.util.function.Consumer
import java.util.function.UnaryOperator

abstract class AbstractArray<ElementT> protected constructor() :
    AbstractIterable<ElementT, ArrayIterator<ElementT>>(), Array<ElementT> {
    abstract override val count: Integer32

    final override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is ReadOnlyArray<*>) {
            return Boolean.FALSE
        }

        if (!equalsArray(other) == Boolean.TRUE) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    private fun equalsArray(other: ReadOnlyArray<*>): Boolean {
        if (count != other.count) {
            return Boolean.FALSE
        }

        for (index: Integer32 in indexes) {
            val element: ElementT = this[index]
            val otherElement: Any? = other[index]

            if (element != otherElement) {
                return Boolean.FALSE
            }
        }

        return Boolean.TRUE
    }

    final override fun equals(other: Any?): KBoolean {
        return isEqualTo(other).unwrapBoolean()
    }

    final override fun getHashCode(): Integer32 {
        val builder = HashCodeBuilder()

        buildHashCode(builder)

        val hashCode = builder.build()

        return hashCode
    }

    private fun buildHashCode(builder: HashCodeBuilder) {
        for (index: Integer32 in indexes) {
            val element: ElementT = this[index]

            builder.add(element)
        }
    }

    final override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    abstract override fun get(index: Integer32): ElementT

    abstract override fun set(index: Integer32, element: ElementT)

    final override fun isContaining(element: ElementT): Boolean {
        for (otherIndex: Integer32 in indexes) {
            val otherElement: ElementT = this[otherIndex]

            if (element == otherElement) {
                return Boolean.TRUE
            }
        }

        return Boolean.FALSE
    }

    final override fun contains(element: ElementT): KBoolean {
        return isContaining(element).unwrapBoolean()
    }

    final override fun getIndexOf(element: ElementT): Optional<Integer32> {
        for (otherIndex: Integer32 in indexes) {
            val otherElement: ElementT = this[otherIndex]

            if (element == otherElement) {
                return Optional.of(otherIndex)
            }
        }

        return Optional.EMPTY
    }

    final override fun getLastIndexOf(element: ElementT): Optional<Integer32> {
        for (otherIndex: Integer32 in reversedIndexes) {
            val otherElement: ElementT = this[otherIndex]

            if (element == otherElement) {
                return Optional.of(otherIndex)
            }
        }

        return Optional.EMPTY
    }

    final override fun unwrapIterable(): KCIterable<ElementT> {
        return unwrapArray()
    }

    final override fun unwrapReadOnlyCollection(): KCReadOnlyCollection<ElementT> {
        return unwrapReadOnlyArray()
    }

    final override fun unwrapReadOnlyArray(): KCReadOnlyArray<ElementT> {
        return unwrapArray()
    }

    final override fun unwrapWriteOnlyArray(): KCWriteOnlyArray<ElementT> {
        return unwrapArray()
    }

    final override fun toUtf16String(): Utf16String {
        TODO("Not yet implemented")
    }

    final override fun toString(): String {
        return toUtf16String().unwrapUtf16String()
    }

    protected abstract inner class Iterator(index: Integer32) :
        AbstractIterable<ElementT, ArrayIterator<ElementT>>.Iterator(), ArrayIterator<ElementT> {
        private var previous: Optional<ElementT> = Optional.EMPTY

        private var stateForPrevious: IteratorState = IteratorState.READY_FOR_ITERATION

        protected var index = index
            private set

        init {
            if (index != Integer32.U0) {
                current = Optional.of(this@AbstractArray[index])
            }
        }

        protected var nextIndex: Optional<Integer32> = Optional.EMPTY

        @Suppress("INAPPLICABLE_JVM_NAME")
        @get:JvmName("getIsEachFlagValid")
        final override val isEachFlagValid: Boolean
            get() = super.isEachFlagValid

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

        final override fun unwrapIterator(): KCIterator<ElementT> {
            return unwrapArrayIterator()
        }

        final override fun unwrapReadOnlyCollectionIterator(): KCReadOnlyCollectionIterator<ElementT> {
            return unwrapReadOnlyArrayIterator()
        }

        final override fun unwrapReadOnlyArrayIterator(): KCReadOnlyArrayIterator<ElementT> {
            return unwrapArrayIterator()
        }

        final override fun unwrapWriteOnlyArrayIterator(): KCWriteOnlyArrayIterator<ElementT> {
            return unwrapArrayIterator()
        }

        final override fun resetState() {
            super.resetState()

            stateForPrevious = IteratorState.READY_FOR_ITERATION

            previous = Optional.EMPTY

            if (nextIndex.hasValue == Boolean.TRUE) {
                index = nextIndex.value

                nextIndex = Optional.EMPTY
            }
        }

        fun onCurrentChanged(element: ElementT) {
            this@AbstractArray[index] = element
        }

        final override fun onNextRetrieved(): Optional<ElementT> {
            super.onNextRetrieved()

            nextIndex = Optional.of(index + Integer32.P1)

            val nextIndex: Integer32 = getNextIndex()
            if (nextIndex >= this@AbstractArray.count) {
                return Optional.EMPTY
            }

            val nextElement: ElementT = this@AbstractArray[nextIndex]

            return Optional.of(nextElement)
        }

        fun onPreviousRetrieved(): Optional<ElementT> {
            val previousIndex: Integer32 = getPreviousIndex()
            if (previousIndex < Integer32.U0) {
                return Optional.EMPTY
            }

            val previousElement: ElementT = this@AbstractArray[previousIndex]

            return Optional.of(previousElement)
        }

        protected abstract inner class Wrapper :
            AbstractIterable<ElementT, ArrayIterator<ElementT>>.Iterator.Wrapper(),
            KCArrayIterator<ElementT> {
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
                throw UnsupportedOperationException()
            }

            final override fun remove() {
                throw UnsupportedOperationException()
            }

            final override fun forEachRemaining(action: Consumer<in ElementT>) {
                if (this@AbstractArray.isEmpty == Boolean.TRUE) {
                    return
                }

                val lastIndex: Integer32 = this@AbstractArray.lastIndex
                if (lastIndex == index) {
                    return
                }

                for (index: Integer32 in this@Iterator.getNextIndex() rorng lastIndex) {
                    val element: ElementT = this@AbstractArray[index]

                    action.accept(element)
                }

                val lastElement: ElementT = this@AbstractArray[lastIndex]

                action.accept(lastElement)

                nextIndex = Optional.of(lastIndex)

                current = Optional.of(lastElement)
            }
        }
    }

    protected abstract inner class Wrapper :
        AbstractIterable<ElementT, ArrayIterator<ElementT>>.Wrapper(), KCArray<ElementT>,
        KCRandomAccess {
        final override val size: KInteger32
            get() = this@AbstractArray.count.unwrapInteger32()

        final override fun isEmpty(): KBoolean {
            return this@AbstractArray.isEmpty.unwrapBoolean()
        }

        final override fun equals(other: Any?): KBoolean {
            if (this === other) {
                return true
            }

            if (other !is KCReadOnlyArray<*>) {
                return false
            }

            when (other) {
                is KCRandomAccess -> {
                    if (!equalsArray(other) == Boolean.TRUE) {
                        return false
                    }
                }
                else -> {
                    if (!equalsCollection(other) == Boolean.TRUE) {
                        return false
                    }
                }
            }

            return true
        }

        protected fun <ArrayT> equalsArray(other: ArrayT): Boolean
// @formatter:off
            where ArrayT : KCReadOnlyArray<*>, ArrayT : KCRandomAccess { // @formatter:on
            if (this@AbstractArray.count != Integer32.of(other.size)) {
                return Boolean.FALSE
            }

            for (index: Integer32 in this@AbstractArray.indexes) {
                val element: ElementT = this@AbstractArray[index]
                val otherElement: Any? = other[index.unwrapInteger32()]

                if (element != otherElement) {
                    return Boolean.FALSE
                }
            }

            return Boolean.TRUE
        }

        protected fun equalsCollection(collection: KCReadOnlyCollection<*>): Boolean {
            if (this@AbstractArray.count != Integer32.of(collection.size)) {
                return Boolean.FALSE
            }

            val collectionIterator: KCReadOnlyCollectionIterator<*> = collection.iterator()
            for (index: Integer32 in this@AbstractArray.indexes) {
                val element: ElementT = this@AbstractArray[index]
                val collectionElement: Any? = collectionIterator.next()

                if (element != collectionElement) {
                    return Boolean.FALSE
                }
            }

            return Boolean.TRUE
        }

        final override fun hashCode(): KInteger32 {
            return this@AbstractArray.getHashCode().unwrapInteger32()
        }

        final override fun get(index: KInteger32): ElementT {
            try {
                return this@AbstractArray[Integer32.of(index)]
            } catch (e: IndexNotValidException) {
                throw e.unwrapIndexNotValidException()
            }
        }

        final override fun set(index: KInteger32, element: ElementT): ElementT {
            try {
                val wrappedIndex = Integer32.of(index)

                val oldElement = this@AbstractArray[wrappedIndex]

                this@AbstractArray[wrappedIndex] = element

                return oldElement
            } catch (e: IndexNotValidException) {
                throw e.unwrapIndexNotValidException()
            }
        }

        final override fun contains(element: ElementT): KBoolean {
            return this@AbstractArray.isContaining(element).unwrapBoolean()
        }

        final override fun containsAll(elements: KCReadOnlyCollection<ElementT>): KBoolean {
            for (element: ElementT in elements) {
                if (element !in this@AbstractArray) {
                    return false
                }
            }

            return true
        }

        final override fun iterator(): KCCollectionIterator<ElementT> {
            return this@AbstractArray.getIterator()
                .unwrapReadOnlyCollectionIterator() as KCCollectionIterator<ElementT>
        }

        final override fun spliterator(): Spliterator<ElementT> {
            return super<KCArray>.spliterator()
        }

        final override fun stream(): JUSElementStream<ElementT> {
            val stream =
                DefaultElementStream.fromIterable(this@AbstractArray).unwrapJavaElementStream()

            return stream
        }

        final override fun parallelStream(): JUSElementStream<ElementT> {
            return super.parallelStream()
        }

        final override fun listIterator(): KCListIterator<ElementT> {
            return this@AbstractArray.getIterator().unwrapArrayIterator()
        }

        final override fun listIterator(index: KInteger32): KCListIterator<ElementT> {
            try {
                return this@AbstractArray.getIterator(Integer32.of(index)).unwrapArrayIterator()
            } catch (e: IndexNotValidException) {
                throw e.unwrapIndexNotValidException()
            }
        }

        final override fun indexOf(element: ElementT): KInteger32 {
            val index: Optional<Integer32> = this@AbstractArray.getIndexOf(element)
            if (!index.hasValue == Boolean.TRUE) {
                return -1
            }

            return index.value.unwrapInteger32()
        }

        final override fun lastIndexOf(element: ElementT): KInteger32 {
            val index: Optional<Integer32> = this@AbstractArray.getLastIndexOf(element)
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
            throw UnsupportedOperationException()
        }

        final override fun addFirst(e: ElementT) {
            throw UnsupportedOperationException()
        }

        final override fun addLast(e: ElementT) {
            throw UnsupportedOperationException()
        }

        final override fun addAll(elements: KCReadOnlyCollection<ElementT>): KBoolean {
            throw UnsupportedOperationException()
        }

        final override fun addAll(
            index: KInteger32, elements: KCReadOnlyCollection<ElementT>
        ): KBoolean {
            throw UnsupportedOperationException()
        }

        final override fun add(index: KInteger32, element: ElementT) {
            throw UnsupportedOperationException()
        }

        final override fun remove(element: ElementT): KBoolean {
            throw UnsupportedOperationException()
        }

        final override fun removeAll(elements: KCReadOnlyCollection<ElementT>): KBoolean {
            throw UnsupportedOperationException()
        }

        final override fun removeIf(filter: JUFPredicate<ElementT>): KBoolean {
            throw UnsupportedOperationException()
        }

        final override fun retainAll(elements: KCReadOnlyCollection<ElementT>): KBoolean {
            throw UnsupportedOperationException()
        }

        final override fun removeFirst(): ElementT {
            throw UnsupportedOperationException()
        }

        final override fun removeLast(): ElementT {
            throw UnsupportedOperationException()
        }

        final override fun removeAt(index: KInteger32): ElementT {
            throw UnsupportedOperationException()
        }

        final override fun replaceAll(operator: UnaryOperator<ElementT>) {
            throw UnsupportedOperationException()
        }

        final override fun clear() {
            throw UnsupportedOperationException()
        }

        final override fun sort(c: KComparator<in ElementT>?) {
            if (this@AbstractArray.count <= Integer32.P1) {
                return
            }

            val sortedElements = if (c == null) {
                @Suppress("UNCHECKED_CAST") val comparableMapper =
                    { element: ElementT -> element as Comparable<Comparable<*>> }
                @Suppress("UNCHECKED_CAST") val elementMapper =
                    { element: Comparable<Comparable<*>> -> element as ElementT }

                DefaultElementStream.fromIterable(this@AbstractArray)
                    .mapToComparable(comparableMapper).map(elementMapper).toArray()
            } else {
                val comparator: Comparator<ElementT> = DefaultComparator(c)

                DefaultElementStream.fromIterable(this@AbstractArray).sortWith(comparator).toArray()
            }

            for (index: Integer32 in this@AbstractArray.indexes) {
                val element: ElementT = sortedElements[index]

                this@AbstractArray[index] = element
            }
        }

        final override fun forEach(action: Consumer<in ElementT>) {
            for (index: Integer32 in indexes) {
                val element: ElementT = this@AbstractArray[index]

                action.accept(element)
            }
        }

        final override fun toString(): String {
            return this@AbstractArray.toUtf16String().unwrapUtf16String()
        }
    }
}