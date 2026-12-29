package io.mgfirefox.collection

import io.mgfirefox.collection.iterator.KCReadOnlyCollectionIterator
import io.mgfirefox.collection.iterator.ReadOnlyCollectionIterator
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.`object`.countable.isEmpty
import io.mgfirefox.`object`.iterable.AbstractEmptyIterable
import io.mgfirefox.`object`.iterable.KCReadOnlyIterable
import io.mgfirefox.`object`.iterator.KCReadOnlyIterator
import io.mgfirefox.stream.generic.element.DefaultElementStream
import io.mgfirefox.stream.generic.element.JUSElementStream
import io.mgfirefox.stream.generic.element.unwrapJavaElementStream
import io.mgfirefox.utility.hash.HashCodeBuilder
import java.util.Spliterator
import java.util.stream.Stream

abstract class AbstractEmptyCollection<out ElementT, out IteratorT> protected constructor() :
    AbstractEmptyIterable<ElementT, IteratorT>(), ReadOnlyCollection<ElementT>
// @formatter:off
    where IteratorT : ReadOnlyCollectionIterator<ElementT> { // @formatter:on
    final override val count: Integer32
        get() = Integer32.U0

    override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is ReadOnlyCollection<*>) {
            return Boolean.FALSE
        }

        if (count != other.count) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    final override fun equals(other: Any?): KBoolean {
        return isEqualTo(other).unwrapBoolean()
    }

    final override fun getHashCode(): Integer32 {
        val hashCode = HashCodeBuilder.INITIAL_VALUE

        return hashCode
    }

    final override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    final override fun isContaining(element: @UnsafeVariance ElementT): Boolean {
        return Boolean.FALSE
    }

    final override fun contains(element: @UnsafeVariance ElementT): KBoolean {
        return isContaining(element).unwrapBoolean()
    }

    final override fun unwrapReadOnlyIterable(): KCReadOnlyIterable<ElementT> {
        return unwrapReadOnlyCollection()
    }

    final override fun toString(): String {
        return toUtf16String().unwrapUtf16String()
    }

    protected abstract inner class Iterator : AbstractEmptyIterable<ElementT, IteratorT>.Iterator(),
        ReadOnlyCollectionIterator<ElementT> {
        final override fun unwrapReadOnlyIterator(): KCReadOnlyIterator<ElementT> {
            return unwrapReadOnlyCollectionIterator()
        }

        protected abstract inner class Wrapper :
            AbstractEmptyIterable<ElementT, IteratorT>.Iterator.Wrapper(),
            KCReadOnlyCollectionIterator<ElementT>
    }

    @Suppress("EqualsOrHashCode")
    protected abstract inner class Wrapper : AbstractEmptyIterable<ElementT, IteratorT>.Wrapper(),
        KCReadOnlyCollection<ElementT> {
        final override val size: KInteger32
            get() = this@AbstractEmptyCollection.count.unwrapInteger32()

        final override fun isEmpty(): KBoolean {
            return this@AbstractEmptyCollection.isEmpty.unwrapBoolean()
        }

        final override fun hashCode(): KInteger32 {
            return this@AbstractEmptyCollection.getHashCode().unwrapInteger32()
        }

        final override fun contains(element: @UnsafeVariance ElementT): KBoolean {
            return this@AbstractEmptyCollection.isContaining(element).unwrapBoolean()
        }

        final override fun containsAll(
            elements: KCReadOnlyCollection<@UnsafeVariance ElementT>
        ): KBoolean {
            return false
        }

        final override fun iterator(): KCReadOnlyCollectionIterator<ElementT> {
            return this@AbstractEmptyCollection.getIterator().unwrapReadOnlyCollectionIterator()
        }

        override fun spliterator(): Spliterator<@UnsafeVariance ElementT> {
            return super<KCReadOnlyCollection>.spliterator()
        }

        final override fun stream(): JUSElementStream<@UnsafeVariance ElementT> {
            val stream = DefaultElementStream.fromIterable(this@AbstractEmptyCollection)
                .unwrapJavaElementStream()

            return stream
        }

        final override fun parallelStream(): Stream<@UnsafeVariance ElementT> {
            return super.parallelStream()
        }

        final override fun toString(): String {
            return toUtf16String().unwrapUtf16String()
        }
    }
}