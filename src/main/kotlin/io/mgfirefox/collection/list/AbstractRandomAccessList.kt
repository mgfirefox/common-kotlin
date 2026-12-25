package io.mgfirefox.collection.list

import io.mgfirefox.collection.KCReadOnlyCollection
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.optional.Optional
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.function.predicate.JUFPredicate
import io.mgfirefox.function.predicate.Predicate
import io.mgfirefox.function.predicate.wrapPredicate
import io.mgfirefox.marker.collection.KCRandomAccess
import io.mgfirefox.marker.collection.RandomAccess
import io.mgfirefox.stream.element.DefaultElementStream
import io.mgfirefox.utility.hash.HashCodeBuilder
import java.util.function.Consumer
import java.util.function.UnaryOperator

abstract class AbstractRandomAccessList<ElementT> : AbstractList<ElementT>(), RandomAccess {
    abstract override val count: Integer32

    final override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is ReadOnlyList<*>) {
            return Boolean.FALSE
        }

        when (other) {
            is RandomAccess -> {
                if (!isRandomAccessListEqualToRandomAccessList(this, other) == Boolean.TRUE) {
                    return Boolean.FALSE
                }
            }
            else -> {
                if (!isRandomAccessListEqualToCollection(this, other) == Boolean.TRUE) {
                    return Boolean.FALSE
                }
            }
        }

        return Boolean.TRUE
    }

    final override fun buildHashCode(builder: HashCodeBuilder) {
        for (index in 0 until count.unwrapInteger32()) {
            val index32 = Integer32.of(index)
            val element: ElementT = this[index32]

            builder.add(element)
        }
    }

    abstract override fun get(index: Integer32): ElementT

    abstract override fun set(index: Integer32, element: ElementT)

    final override fun isContaining(element: ElementT): Boolean {
        for (otherIndex in 0 until count.unwrapInteger32()) {
            val otherIndex32 = Integer32.of(otherIndex)
            val otherElement: ElementT = this[otherIndex32]

            if (element == otherElement) {
                return Boolean.TRUE
            }
        }

        return Boolean.FALSE
    }

    final override fun getIndexOf(element: ElementT): Optional<Integer32> {
        for (otherIndex in 0 until count.unwrapInteger32()) {
            val otherIndex32 = Integer32.of(otherIndex)
            val otherElement: ElementT = this[otherIndex32]

            if (element == otherElement) {
                return Optional.of(otherIndex32)
            }
        }

        return Optional.EMPTY
    }

    final override fun getLastIndexOf(element: ElementT): Optional<Integer32> {
        for (otherIndex in (0 until count.unwrapInteger32()).reversed()) {
            val otherIndex32 = Integer32.of(otherIndex)
            val otherElement: ElementT = this[otherIndex32]

            if (element == otherElement) {
                return Optional.of(otherIndex32)
            }
        }

        return Optional.EMPTY
    }

    abstract override fun insertAt(index: Integer32, element: ElementT)

    final override fun remove(element: ElementT): Boolean {
        for (otherIndex in 0 until count.unwrapInteger32()) {
            val otherIndex32 = Integer32.of(otherIndex)
            val otherElement: ElementT = this[otherIndex32]

            if (element == otherElement) {
                removeAt(otherIndex32)

                return Boolean.TRUE
            }
        }

        return Boolean.FALSE
    }

    abstract override fun removeAt(index: Integer32): ElementT

    final override fun clear() {
        for (index in (0 until count.unwrapInteger32()).reversed()) {
            val index32 = Integer32.of(index)

            removeAt(index32)
        }
    }

    final override fun toUtf16String(): Utf16String {
        TODO("Not yet implemented")
    }

    protected abstract inner class Iterator : AbstractList<ElementT>.Iterator {
        constructor() : super()

        constructor(index: Integer32) : super(index)

        final override fun onCurrentChanged(element: ElementT) {
            super.onCurrentChanged(element)

            this@AbstractRandomAccessList[index] = element
        }

        final override fun onNextRetrieved(): Optional<ElementT> {
            super.onNextRetrieved()

            val nextIndex: Integer32 = getNextIndex()
            if (nextIndex >= this@AbstractRandomAccessList.count) {
                return Optional.EMPTY
            }

            val nextElement: ElementT = this@AbstractRandomAccessList[nextIndex]

            return Optional.of(nextElement)
        }

        final override fun onPreviousRetrieved(): Optional<ElementT> {
            super.onPreviousRetrieved()

            val previousIndex: Integer32 = getPreviousIndex()
            if (previousIndex < Integer32.U0) {
                return Optional.EMPTY
            }

            val previousElement: ElementT = this@AbstractRandomAccessList[previousIndex]

            return Optional.of(previousElement)
        }

        final override fun onElementInserted(element: ElementT) {
            super.onElementInserted(element)

            this@AbstractRandomAccessList.insertAt(index, element)
        }

        final override fun onCurrentRemoved() {
            super.onCurrentRemoved()

            this@AbstractRandomAccessList.removeAt(index)
        }

        protected abstract inner class Wrapper : AbstractList<ElementT>.Iterator.Wrapper() {
            final override fun forEachRemaining(action: Consumer<in ElementT>) {
                if (this@AbstractRandomAccessList.count <= Integer32.U0) {
                    return
                }

                for (index in this@Iterator.getNextIndex()
                    .unwrapInteger32() until (this@AbstractRandomAccessList.count - Integer32.P1).unwrapInteger32()) {
                    val index32 = Integer32.of(index)
                    val element: ElementT = this@AbstractRandomAccessList[index32]

                    action.accept(element)
                }

                val lastIndex: Integer32 = this@AbstractRandomAccessList.count - Integer32.P1
                if (lastIndex == index) {
                    return
                }

                val lastElement: ElementT = this@AbstractRandomAccessList[lastIndex]

                action.accept(lastElement)

                nextIndex = Optional.of(lastIndex)

                current = Optional.of(lastElement)
            }
        }
    }

    @Suppress("EqualsOrHashCode")
    protected abstract inner class Wrapper : AbstractList<ElementT>.Wrapper(), KCRandomAccess {
        final override fun equals(other: Any?): KBoolean {
            if (this === other) {
                return true
            }

            if (other !is KCReadOnlyList<*>) {
                return false
            }

            when (other) {
                is KCRandomAccess -> {
                    if (!isRandomAccessListEqualToRandomAccessList(this, other) == Boolean.TRUE) {
                        return false
                    }
                }
                else -> {
                    if (!isRandomAccessListEqualToCollection(this, other) == Boolean.TRUE) {
                        return false
                    }
                }
            }

            return true
        }

        final override fun removeIf(filter: JUFPredicate<ElementT>): KBoolean {
            val predicate: Predicate<ElementT> = filter.wrapPredicate()

            var isAnyElementRemoved = Boolean.FALSE

            for (index in 0 until this@AbstractRandomAccessList.count.unwrapInteger32()) {
                val index32 = Integer32.of(index)
                val element: ElementT = this@AbstractRandomAccessList[index32]

                if (!predicate(element) == Boolean.TRUE) {
                    continue
                }

                this@AbstractRandomAccessList.remove(element)

                isAnyElementRemoved = Boolean.TRUE
            }

            return isAnyElementRemoved.unwrapBoolean()
        }

        final override fun retainAll(elements: KCReadOnlyCollection<ElementT>): KBoolean {
            var isAnyElementRemoved = Boolean.FALSE

            for (index in 0 until this@AbstractRandomAccessList.count.unwrapInteger32()) {
                val index32 = Integer32.of(index)
                val element: ElementT = this@AbstractRandomAccessList[index32]

                if (element in elements) {
                    continue
                }

                this@AbstractRandomAccessList.remove(element)

                isAnyElementRemoved = Boolean.TRUE
            }

            return isAnyElementRemoved.unwrapBoolean()
        }

        final override fun replaceAll(operator: UnaryOperator<ElementT>) {
            for (index in 0 until this@AbstractRandomAccessList.count.unwrapInteger32()) {
                val index32 = Integer32.of(index)
                val element: ElementT = this@AbstractRandomAccessList[index32]

                val newElement: ElementT = operator.apply(element)

                this@AbstractRandomAccessList[index32] = newElement
            }
        }

        final override fun sort(c: Comparator<in ElementT>?) {
            val sortedElements =
                DefaultElementStream.fromIterable(this@AbstractRandomAccessList).toArray()
            if (c == null) {
                sortedElements.unwrapArray().sort()
            } else {
                sortedElements.unwrapArray()
                    .sortWith { element, other -> c.compare(element, other) }
            }

            for (index in 0 until this@AbstractRandomAccessList.count.unwrapInteger32()) {
                val index32 = Integer32.of(index)
                val element: ElementT = sortedElements[index32]

                this@AbstractRandomAccessList[index32] = element
            }
        }

        final override fun forEach(action: Consumer<in ElementT>) {
            for (index in 0 until this@AbstractRandomAccessList.count.unwrapInteger32()) {
                val index32 = Integer32.of(index)
                val element: ElementT = this@AbstractRandomAccessList[index32]

                action.accept(element)
            }
        }
    }
}