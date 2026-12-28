package io.mgfirefox.`object`.iterable

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.exception.iterator.EmptyElementException
import io.mgfirefox.exception.iterator.IteratorException
import io.mgfirefox.`object`.iterator.KCReadOnlyIterator
import io.mgfirefox.`object`.iterator.ReadOnlyIterator
import java.util.Spliterator
import java.util.function.Consumer

abstract class AbstractEmptyIterable<out ElementT, out IteratorT> protected constructor() :
    ReadOnlyIterable<ElementT>
// @formatter:off
    where IteratorT : ReadOnlyIterator<ElementT> { // @formatter:on
    abstract override fun getIterator(): IteratorT

    final override fun iterator(): KCReadOnlyIterator<ElementT> {
        return getIterator().unwrapReadOnlyIterator()
    }

    final override fun forEach(action: Consumer<in ElementT>?) {
    }

    final override fun spliterator(): Spliterator<@UnsafeVariance ElementT> {
        return super.spliterator()
    }

    protected abstract inner class Iterator : ReadOnlyIterator<ElementT> {
        final override val hasNext: Boolean
            get() = Boolean.FALSE

        final override fun getNext(): ElementT {
            throw EmptyElementException()
        }

        protected abstract inner class Wrapper : KCReadOnlyIterator<ElementT> {
            final override fun hasNext(): KBoolean {
                return this@Iterator.hasNext.unwrapBoolean()
            }

            final override fun next(): ElementT {
                try {
                    return this@Iterator.getNext()
                } catch (e: IteratorException) {
                    throw e.unwrapRuntimeException()
                }
            }

            final override fun forEachRemaining(action: Consumer<in ElementT>) {
            }
        }
    }

    protected abstract inner class Wrapper : KCReadOnlyIterable<ElementT> {
        override fun iterator(): KCReadOnlyIterator<ElementT> {
            return this@AbstractEmptyIterable.getIterator().unwrapReadOnlyIterator()
        }

        @Suppress("RedundantOverride")
        override fun spliterator(): Spliterator<@UnsafeVariance ElementT> {
            return super.spliterator()
        }

        final override fun forEach(action: Consumer<in ElementT>) {
        }
    }
}