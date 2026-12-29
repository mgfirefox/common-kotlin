package io.mgfirefox.collection

import io.mgfirefox.collection.iterator.CollectionIterator
import io.mgfirefox.collection.iterator.KCCollectionIterator
import io.mgfirefox.collection.iterator.KCReadOnlyCollectionIterator
import io.mgfirefox.collection.iterator.KCWriteOnlyCollectionIterator
import io.mgfirefox.collection.iterator.ReadOnlyCollectionIterator
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.exception.iterator.IteratorException
import io.mgfirefox.function.predicate.JUFPredicate
import io.mgfirefox.function.predicate.Predicate
import io.mgfirefox.function.predicate.wrapPredicate
import io.mgfirefox.`object`.countable.isEmpty
import io.mgfirefox.`object`.iterable.AbstractIterable
import io.mgfirefox.`object`.iterable.KCIterable
import io.mgfirefox.`object`.iterator.KCIterator
import io.mgfirefox.stream.generic.element.DefaultElementStream
import io.mgfirefox.stream.generic.element.JUSElementStream
import io.mgfirefox.stream.generic.element.unwrapJavaElementStream
import io.mgfirefox.utility.hash.HashCodeBuilder
import java.util.Spliterator
import java.util.stream.Stream

abstract class AbstractCollection<ElementT, out IteratorT> protected constructor() :
    AbstractIterable<ElementT, IteratorT>(), Collection<ElementT>
// @formatter:off
    where IteratorT : CollectionIterator<ElementT> { // @formatter:on
    override val count: Integer32
        get() {
            var count = Integer32.U0

            val iterator: IteratorT = getIterator()
            while (iterator.hasNext == Boolean.TRUE) {
                iterator.moveToNext()

                count++
            }

            return count
        }

    override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is ReadOnlyCollection<*>) {
            return Boolean.FALSE
        }

        if (!equalsCollection(other) == Boolean.TRUE) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    protected fun equalsCollection(other: ReadOnlyCollection<*>): Boolean {
        if (count != other.count) {
            return Boolean.FALSE
        }

        val iterator: IteratorT = getIterator()
        val otherIterator: ReadOnlyCollectionIterator<*> = other.getIterator()
        while (iterator.hasNext == Boolean.TRUE) {
            val element: ElementT = iterator.getNext()
            val otherElement: Any? = otherIterator.getNext()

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

    protected open fun buildHashCode(builder: HashCodeBuilder) {
        val iterator: IteratorT = getIterator()
        while (iterator.hasNext == Boolean.TRUE) {
            val element: ElementT = iterator.getNext()

            builder.add(element)
        }
    }

    final override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun isContaining(element: ElementT): Boolean {
        val iterator: IteratorT = getIterator()
        while (iterator.hasNext == Boolean.TRUE) {
            val otherElement: ElementT = iterator.getNext()

            if (element == otherElement) {
                return Boolean.TRUE
            }
        }

        return Boolean.FALSE
    }

    final override fun contains(element: ElementT): KBoolean {
        return isContaining(element).unwrapBoolean()
    }

    override fun remove(element: ElementT): Boolean {
        val iterator: IteratorT = getIterator()
        while (iterator.hasNext == Boolean.TRUE) {
            val otherElement: ElementT = iterator.getNext()

            if (element == otherElement) {
                iterator.remove()

                return Boolean.TRUE
            }
        }

        return Boolean.FALSE
    }

    override fun clear() {
        val iterator: IteratorT = getIterator()
        while (iterator.hasNext == Boolean.TRUE) {
            iterator.moveToNext()

            iterator.remove()
        }
    }

    final override fun unwrapIterable(): KCIterable<ElementT> {
        return unwrapCollection()
    }

    final override fun unwrapReadOnlyCollection(): KCReadOnlyCollection<ElementT> {
        return unwrapCollection()
    }

    final override fun unwrapWriteOnlyCollection(): KCWriteOnlyCollection<ElementT> {
        return unwrapCollection()
    }

    final override fun toString(): String {
        return toUtf16String().unwrapUtf16String()
    }

    protected abstract inner class Iterator : AbstractIterable<ElementT, IteratorT>.Iterator(),
        CollectionIterator<ElementT> {
        private var isCurrentRemoved: Boolean = Boolean.FALSE

        @Suppress("INAPPLICABLE_JVM_NAME")
        @get:JvmName("getIsEachFlagValid")
        override val isEachFlagValid: Boolean
            get() = Boolean.of(
                super.isEachFlagValid == Boolean.TRUE && !isCurrentRemoved == Boolean.TRUE)

        final override fun remove() {
            validateState()

            onCurrentRemoved()

            isCurrentRemoved = Boolean.TRUE
        }

        final override fun unwrapIterator(): KCIterator<ElementT> {
            return unwrapCollectionIterator()
        }

        final override fun unwrapReadOnlyCollectionIterator(): KCReadOnlyCollectionIterator<ElementT> {
            return unwrapCollectionIterator()
        }

        final override fun unwrapWriteOnlyCollectionIterator(): KCWriteOnlyCollectionIterator<ElementT> {
            return unwrapCollectionIterator()
        }

        override fun resetState() {
            super.resetState()

            isCurrentRemoved = Boolean.FALSE
        }

        protected open fun onCurrentRemoved() {
        }

        protected abstract inner class Wrapper :
            AbstractIterable<ElementT, IteratorT>.Iterator.Wrapper(),
            KCCollectionIterator<ElementT> {
            final override fun remove() {
                try {
                    this@Iterator.remove()
                } catch (e: IteratorException) {
                    throw e.unwrapRuntimeException()
                }
            }
        }
    }

    @Suppress("EqualsOrHashCode")
    protected abstract inner class Wrapper : AbstractIterable<ElementT, IteratorT>.Wrapper(),
        KCCollection<ElementT> {
        final override val size: KInteger32
            get() = this@AbstractCollection.count.unwrapInteger32()

        final override fun isEmpty(): KBoolean {
            return this@AbstractCollection.isEmpty.unwrapBoolean()
        }

        protected fun equalsCollection(other: KCReadOnlyCollection<*>): Boolean {
            if (this@AbstractCollection.count != Integer32.of(other.size)) {
                return Boolean.FALSE
            }

            val iterator: IteratorT = this@AbstractCollection.getIterator()
            val otherIterator: KCReadOnlyCollectionIterator<*> = other.iterator()
            while (iterator.hasNext == Boolean.TRUE) {
                val element: ElementT = iterator.getNext()
                val otherElement: Any? = otherIterator.next()

                if (element != otherElement) {
                    return Boolean.FALSE
                }
            }

            return Boolean.TRUE
        }

        final override fun hashCode(): KInteger32 {
            return this@AbstractCollection.getHashCode().unwrapInteger32()
        }

        final override fun contains(element: ElementT): KBoolean {
            return this@AbstractCollection.isContaining(element).unwrapBoolean()
        }

        final override fun containsAll(elements: KCReadOnlyCollection<ElementT>): KBoolean {
            for (element: ElementT in elements) {
                if (element !in this@AbstractCollection) {
                    return false
                }
            }

            return true
        }

        final override fun iterator(): KCCollectionIterator<ElementT> {
            return this@AbstractCollection.getIterator().unwrapCollectionIterator()
        }

        override fun spliterator(): Spliterator<ElementT> {
            return super<KCCollection>.spliterator()
        }

        final override fun stream(): JUSElementStream<ElementT> {
            val stream =
                DefaultElementStream.fromIterable(this@AbstractCollection).unwrapJavaElementStream()

            return stream
        }

        final override fun parallelStream(): Stream<ElementT> {
            return super.parallelStream()
        }

        override fun add(element: ElementT): KBoolean {
            val isElementAdded = element !in this@AbstractCollection

            this@AbstractCollection.add(element)

            return isElementAdded
        }

        override fun addAll(elements: KCReadOnlyCollection<ElementT>): KBoolean {
            var isAnyElementAdded = Boolean.FALSE

            for (element: ElementT in elements) {
                if (element !in this@AbstractCollection) {
                    isAnyElementAdded = Boolean.TRUE
                }

                this@AbstractCollection.add(element)
            }

            return isAnyElementAdded.unwrapBoolean()
        }

        final override fun remove(element: ElementT): KBoolean {
            return this@AbstractCollection.remove(element).unwrapBoolean()
        }

        final override fun removeAll(elements: KCReadOnlyCollection<ElementT>): KBoolean {
            var isAnyElementRemoved = Boolean.FALSE

            for (element: ElementT in elements) {
                val isElementRemoved = this@AbstractCollection.remove(element)

                if (isAnyElementRemoved == Boolean.TRUE) {
                    continue
                }

                isAnyElementRemoved = isElementRemoved
            }

            return isAnyElementRemoved.unwrapBoolean()
        }

        override fun removeIf(filter: JUFPredicate<ElementT>): KBoolean {
            val predicate: Predicate<ElementT> = filter.wrapPredicate()

            var isAnyElementRemoved = Boolean.FALSE

            val iterator: IteratorT = this@AbstractCollection.getIterator()
            while (iterator.hasNext == Boolean.TRUE) {
                val element: ElementT = iterator.getNext()

                if (!predicate(element) == Boolean.TRUE) {
                    continue
                }

                this@AbstractCollection.remove(element)

                isAnyElementRemoved = Boolean.TRUE
            }

            return isAnyElementRemoved.unwrapBoolean()
        }

        override fun retainAll(elements: KCReadOnlyCollection<ElementT>): KBoolean {
            var isAnyElementRemoved = Boolean.FALSE

            val iterator: IteratorT = this@AbstractCollection.getIterator()
            while (iterator.hasNext == Boolean.TRUE) {
                val element: ElementT = iterator.getNext()

                if (element in elements) {
                    continue
                }

                this@AbstractCollection.remove(element)

                isAnyElementRemoved = Boolean.TRUE
            }

            return isAnyElementRemoved.unwrapBoolean()
        }

        final override fun clear() {
            this@AbstractCollection.clear()
        }

        final override fun toString(): String {
            return this@AbstractCollection.toUtf16String().unwrapUtf16String()
        }
    }
}