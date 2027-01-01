package io.mgfirefox.collection.list

import io.mgfirefox.collection.KCReadOnlyCollection
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.optional.Optional
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.function.predicate.JUFPredicate
import io.mgfirefox.marker.collection.KCRandomAccess
import io.mgfirefox.marker.collection.RandomAccess
import io.mgfirefox.`object`.comparator.KComparator
import io.mgfirefox.utility.hash.HashCodeBuilder
import java.util.function.Consumer
import java.util.function.UnaryOperator

abstract class AbstractSequentialList<ElementT> protected constructor() : AbstractList<ElementT>() {
    override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is ReadOnlyList<*>) {
            return Boolean.FALSE
        }

        when (other) {
            is RandomAccess -> {
                if (!isRandomAccessListEqualToCollection(other, this) == Boolean.TRUE) {
                    return Boolean.FALSE
                }
            }
            else -> {
                if (!equalsCollection(other) == Boolean.TRUE) {
                    return Boolean.FALSE
                }
            }
        }

        return Boolean.TRUE
    }

    final override fun buildHashCode(builder: HashCodeBuilder) {
        super.buildHashCode(builder)
    }

    final override fun isContaining(element: ElementT): Boolean {
        return super.isContaining(element)
    }

    final override fun get(index: Integer32): ElementT {
        return super.get(index)
    }

    final override fun set(index: Integer32, element: ElementT) {
        super.set(index, element)
    }

    final override fun getIndexOf(element: ElementT): Optional<Integer32> {
        return super.getIndexOf(element)
    }

    final override fun getLastIndexOf(element: ElementT): Optional<Integer32> {
        return super.getLastIndexOf(element)
    }

    final override fun insertAt(index: Integer32, element: ElementT) {
        super.insertAt(index, element)
    }

    final override fun remove(element: ElementT): Boolean {
        return super.remove(element)
    }

    final override fun removeAt(index: Integer32): ElementT {
        return super.removeAt(index)
    }

    final override fun clear() {
        super.clear()
    }

    final override fun toUtf16String(): Utf16String {
        return super.toUtf16String()
    }

    protected abstract inner class Iterator : AbstractList<ElementT>.Iterator {
        constructor() : super()

        constructor(index: Integer32) : super(index)

        protected abstract inner class Wrapper : AbstractList<ElementT>.Iterator.Wrapper() {
            final override fun forEachRemaining(action: Consumer<in ElementT>) {
                super.forEachRemaining(action)
            }
        }
    }

    @Suppress("EqualsOrHashCode")
    protected abstract inner class Wrapper : AbstractList<ElementT>.Wrapper() {
        final override fun equals(other: Any?): KBoolean {
            if (this === other) {
                return true
            }

            if (other !is KCReadOnlyList<*>) {
                return false
            }

            when (other) {
                is KCRandomAccess -> {
                    if (!isRandomAccessListEqualToCollection(other, this) == Boolean.TRUE) {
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

        final override fun removeIf(filter: JUFPredicate<ElementT>): KBoolean {
            return super.removeIf(filter)
        }

        final override fun retainAll(elements: KCReadOnlyCollection<ElementT>): KBoolean {
            return super.retainAll(elements)
        }

        final override fun replaceAll(operator: UnaryOperator<ElementT>) {
            super.replaceAll(operator)
        }

        final override fun sort(c: KComparator<in ElementT>?) {
            super.sort(c)
        }

        final override fun forEach(action: Consumer<in ElementT>) {
            super.forEach(action)
        }
    }
}