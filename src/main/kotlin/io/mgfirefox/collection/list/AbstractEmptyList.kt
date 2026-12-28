package io.mgfirefox.collection.list

import io.mgfirefox.collection.AbstractEmptyCollection
import io.mgfirefox.collection.KCReadOnlyCollection
import io.mgfirefox.collection.iterator.KCReadOnlyCollectionIterator
import io.mgfirefox.collection.iterator.list.KCReadOnlyListIterator
import io.mgfirefox.collection.iterator.list.ReadOnlyListIterator
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.optional.Optional
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.iterator.EmptyElementException
import io.mgfirefox.exception.iterator.IteratorException
import io.mgfirefox.exception.valid.IndexNotValidException
import io.mgfirefox.marker.collection.KCRandomAccess
import io.mgfirefox.marker.collection.RandomAccess
import io.mgfirefox.`object`.accessor.index.indexes
import java.util.Spliterator

abstract class AbstractEmptyList<out ElementT> protected constructor() :
    AbstractEmptyCollection<ElementT, ReadOnlyListIterator<ElementT>>(), ReadOnlyList<ElementT>,
    RandomAccess {
    final override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is ReadOnlyList<*>) {
            return Boolean.FALSE
        }

        if (count != other.count) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    final override fun get(index: Integer32): ElementT {
        throw IndexNotValidException(index, indexes)
    }

    final override fun getIndexOf(element: @UnsafeVariance ElementT): Optional<Integer32> {
        return Optional.EMPTY
    }

    final override fun getLastIndexOf(element: @UnsafeVariance ElementT): Optional<Integer32> {
        return Optional.EMPTY
    }

    final override fun unwrapReadOnlyCollection(): KCReadOnlyCollection<ElementT> {
        return unwrapReadOnlyList()
    }

    final override fun toUtf16String(): Utf16String {
        return Utf16String.of("[]")
    }

    protected abstract inner class Iterator :
        AbstractEmptyCollection<ElementT, ReadOnlyListIterator<ElementT>>.Iterator(),
        ReadOnlyListIterator<ElementT> {
        final override val hasPrevious: Boolean
            get() = Boolean.FALSE

        final override fun getPrevious(): ElementT {
            throw EmptyElementException()
        }

        final override fun getNextIndex(): Integer32 {
            return Integer32.U0
        }

        final override fun getPreviousIndex(): Integer32 {
            return Integer32.M1
        }

        final override fun unwrapReadOnlyCollectionIterator(): KCReadOnlyCollectionIterator<ElementT> {
            return unwrapReadOnlyListIterator()
        }

        protected abstract inner class Wrapper :
            AbstractEmptyCollection<ElementT, ReadOnlyListIterator<ElementT>>.Iterator.Wrapper(),
            KCReadOnlyListIterator<ElementT> {
            final override fun hasPrevious(): KBoolean {
                return this@Iterator.hasPrevious.unwrapBoolean()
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
        }
    }

    @Suppress("EqualsOrHashCode")
    protected abstract inner class Wrapper :
        AbstractEmptyCollection<ElementT, ReadOnlyListIterator<ElementT>>.Wrapper(),
        KCReadOnlyList<ElementT>, KCRandomAccess {
        final override fun equals(other: Any?): KBoolean {
            if (this === other) {
                return true
            }

            if (other !is KCReadOnlyList<*>) {
                return false
            }

            if (this@AbstractEmptyList.count != Integer32.of(other.size)) {
                return false
            }

            return true
        }

        final override fun get(index: KInteger32): ElementT {
            try {
                return this@AbstractEmptyList[Integer32.of(index)]
            } catch (e: IndexNotValidException) {
                throw e.unwrapIndexNotValidException()
            }
        }

        final override fun spliterator(): Spliterator<@UnsafeVariance ElementT> {
            return super<KCReadOnlyList>.spliterator()
        }

        final override fun listIterator(): KCReadOnlyListIterator<ElementT> {
            return this@AbstractEmptyList.getIterator().unwrapReadOnlyListIterator()
        }

        final override fun listIterator(index: KInteger32): KCReadOnlyListIterator<ElementT> {
            try {
                return this@AbstractEmptyList.getIterator(Integer32.of(index))
                    .unwrapReadOnlyListIterator()
            } catch (e: IndexNotValidException) {
                throw e.unwrapIndexNotValidException()
            }
        }

        final override fun indexOf(element: @UnsafeVariance ElementT): KInteger32 {
            return -1
        }

        final override fun lastIndexOf(element: @UnsafeVariance ElementT): KInteger32 {
            return -1
        }

        final override fun subList(
            fromIndex: KInteger32, toIndex: KInteger32
        ): KCList<@UnsafeVariance ElementT> {
            TODO("Not yet implemented")
        }

        final override fun reversed(): KCReadOnlyList<ElementT> {
            return this
        }
    }
}