package io.mgfirefox.collection.list

import io.mgfirefox.collection.KCReadOnlyCollection
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.optional.Optional
import io.mgfirefox.data.range.rorng
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.function.predicate.JUFPredicate
import io.mgfirefox.function.predicate.Predicate
import io.mgfirefox.function.predicate.wrapPredicate
import io.mgfirefox.marker.collection.KCRandomAccess
import io.mgfirefox.marker.collection.RandomAccess
import io.mgfirefox.`object`.accessor.index.indexes
import io.mgfirefox.`object`.accessor.index.lastIndex
import io.mgfirefox.`object`.accessor.index.reversedIndexes
import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.comparator.Comparator
import io.mgfirefox.`object`.comparator.DefaultComparator
import io.mgfirefox.`object`.comparator.KComparator
import io.mgfirefox.`object`.countable.isEmpty
import io.mgfirefox.stream.generic.element.DefaultElementStream
import io.mgfirefox.utility.hash.HashCodeBuilder
import java.util.function.Consumer
import java.util.function.UnaryOperator

abstract class AbstractRandomAccessList<ElementT> protected constructor() :
    AbstractList<ElementT>(), RandomAccess {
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
        for (index: Integer32 in indexes) {
            val element: ElementT = this[index]

            builder.add(element)
        }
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

    abstract override fun insertAt(index: Integer32, element: ElementT)

    final override fun remove(element: ElementT): Boolean {
        for (otherIndex: Integer32 in indexes) {
            val otherElement: ElementT = this[otherIndex]

            if (element == otherElement) {
                removeAt(otherIndex)

                return Boolean.TRUE
            }
        }

        return Boolean.FALSE
    }

    abstract override fun removeAt(index: Integer32): ElementT

    final override fun clear() {
        for (index: Integer32 in reversedIndexes) {
            removeAt(index)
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
                if (this@AbstractRandomAccessList.isEmpty == Boolean.TRUE) {
                    return
                }

                val lastIndex: Integer32 = this@AbstractRandomAccessList.lastIndex
                if (lastIndex == index) {
                    return
                }

                for (index: Integer32 in this@Iterator.getNextIndex() rorng lastIndex) {
                    val element: ElementT = this@AbstractRandomAccessList[index]

                    action.accept(element)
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
            val predicate: Predicate<ElementT> = wrapPredicate(filter)

            var isAnyElementRemoved = Boolean.FALSE

            for (index: Integer32 in this@AbstractRandomAccessList.indexes) {
                val element: ElementT = this@AbstractRandomAccessList[index]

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

            for (index: Integer32 in this@AbstractRandomAccessList.indexes) {
                val element: ElementT = this@AbstractRandomAccessList[index]

                if (element in elements) {
                    continue
                }

                this@AbstractRandomAccessList.remove(element)

                isAnyElementRemoved = Boolean.TRUE
            }

            return isAnyElementRemoved.unwrapBoolean()
        }

        final override fun replaceAll(operator: UnaryOperator<ElementT>) {
            for (index: Integer32 in this@AbstractRandomAccessList.indexes) {
                val element: ElementT = this@AbstractRandomAccessList[index]

                val newElement: ElementT = operator.apply(element)

                this@AbstractRandomAccessList[index] = newElement
            }
        }

        final override fun sort(c: KComparator<in ElementT>?) {
            if (this@AbstractRandomAccessList.count <= Integer32.P1) {
                return
            }

            val sortedElements = if (c == null) {
                @Suppress("UNCHECKED_CAST") val comparableMapper =
                    { element: ElementT -> element as Comparable<Comparable<*>> }
                @Suppress("UNCHECKED_CAST") val elementMapper =
                    { element: Comparable<Comparable<*>> -> element as ElementT }

                DefaultElementStream.fromIterable(this@AbstractRandomAccessList)
                    .mapToComparable(comparableMapper).map(elementMapper).toArray()
            } else {
                val comparator: Comparator<ElementT> = DefaultComparator(c)

                DefaultElementStream.fromIterable(this@AbstractRandomAccessList)
                    .sortWith(comparator).toArray()
            }

            for (index: Integer32 in this@AbstractRandomAccessList.indexes) {
                val element: ElementT = sortedElements[index]

                this@AbstractRandomAccessList[index] = element
            }
        }

        final override fun forEach(action: Consumer<in ElementT>) {
            for (index: Integer32 in this@AbstractRandomAccessList.indexes) {
                val element: ElementT = this@AbstractRandomAccessList[index]

                action.accept(element)
            }
        }
    }
}