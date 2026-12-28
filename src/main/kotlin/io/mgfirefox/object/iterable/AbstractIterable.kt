package io.mgfirefox.`object`.iterable

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.optional.Optional
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.enumeration.iterator.IteratorState
import io.mgfirefox.exception.iterator.EmptyElementException
import io.mgfirefox.exception.iterator.IteratorError
import io.mgfirefox.exception.iterator.IteratorException
import io.mgfirefox.exception.iterator.StateNotValidException
import io.mgfirefox.`object`.iterator.KCIterator
import io.mgfirefox.`object`.iterator.KCReadOnlyIterator
import io.mgfirefox.`object`.iterator.KCWriteOnlyIterator
import java.util.Spliterator
import java.util.function.Consumer
import io.mgfirefox.`object`.iterator.Iterator as ObjectIterator

abstract class AbstractIterable<ElementT, out IteratorT> protected constructor() :
    Iterable<ElementT>
// @formatter:off
    where IteratorT : ObjectIterator<ElementT> { // @formatter:on
    abstract override fun getIterator(): IteratorT

    final override fun iterator(): KCReadOnlyIterator<ElementT> {
        return getIterator().unwrapIterator()
    }

    final override fun spliterator(): Spliterator<ElementT> {
        return super.spliterator()
    }

    final override fun unwrapReadOnlyIterable(): KCReadOnlyIterable<ElementT> {
        return unwrapIterable()
    }

    final override fun forEach(action: Consumer<in ElementT>) {
        super.forEach(action)
    }

    final override fun unwrapWriteOnlyIterable(): KCWriteOnlyIterable<ElementT> {
        return unwrapIterable()
    }

    protected abstract inner class Iterator : ObjectIterator<ElementT> {
        private var next: Optional<ElementT> = Optional.EMPTY

        private var state: IteratorState = IteratorState.READY_FOR_ITERATION

        protected var current: Optional<ElementT> = Optional.EMPTY
            set(value) {
                resetState()

                field = value
            }

        @Suppress("INAPPLICABLE_JVM_NAME")
        @get:JvmName("getIsEachFlagValid")
        protected open val isEachFlagValid: Boolean
            get() = Boolean.TRUE

        final override val hasNext: Boolean
            get() {
                return when (state) {
                    IteratorState.READY_FOR_ITERATION -> tryGetNext()

                    IteratorState.WAITING_FOR_ELEMENT -> throw IteratorError(Utf16String.of(
                        "hasNext property or getNext method cannot be called while trying to get next element"))

                    IteratorState.ELEMENT_RETRIEVED -> Boolean.TRUE

                    IteratorState.EMPTY_ELEMENT -> Boolean.FALSE
                }
            }

        final override fun getNext(): ElementT {
            if (!hasNext == Boolean.TRUE) {
                throw EmptyElementException()
            }

            current = next

            return current.value
        }

        private fun tryGetNext(): Boolean {
            state = IteratorState.WAITING_FOR_ELEMENT

            next = onNextRetrieved()
            if (!next.hasValue == Boolean.TRUE) {
                state = IteratorState.EMPTY_ELEMENT

                return Boolean.FALSE
            }

            state = IteratorState.ELEMENT_RETRIEVED

            return Boolean.TRUE
        }

        final override fun moveToNext() {
            getNext()
        }

        final override fun unwrapReadOnlyIterator(): KCReadOnlyIterator<ElementT> {
            return unwrapIterator()
        }

        final override fun unwrapWriteOnlyIterator(): KCWriteOnlyIterator<ElementT> {
            return unwrapIterator()
        }

        protected fun validateState() {
            if (!isEachFlagValid == Boolean.TRUE) {
                throw StateNotValidException()
            }

            if (!current.hasValue == Boolean.TRUE) {
                if (state == IteratorState.EMPTY_ELEMENT) {
                    throw EmptyElementException()
                }

                throw StateNotValidException()
            }
        }

        protected open fun resetState() {
            state = IteratorState.READY_FOR_ITERATION

            next = Optional.EMPTY
        }

        protected open fun onNextRetrieved(): Optional<ElementT> {
            return Optional.EMPTY
        }

        protected abstract inner class Wrapper : KCIterator<ElementT> {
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

            override fun forEachRemaining(action: Consumer<in ElementT>) {
                while (hasNext == Boolean.TRUE) {
                    val element: ElementT = this@Iterator.getNext()

                    action.accept(element)
                }
            }
        }
    }

    protected abstract inner class Wrapper : KCIterable<ElementT> {
        override fun iterator(): KCIterator<ElementT> {
            return this@AbstractIterable.getIterator().unwrapIterator()
        }

        @Suppress("RedundantOverride")
        override fun spliterator(): Spliterator<ElementT> {
            return super.spliterator()
        }

        override fun forEach(action: Consumer<in ElementT>) {
            val iterator: IteratorT = this@AbstractIterable.getIterator()
            while (iterator.hasNext == Boolean.TRUE) {
                val element: ElementT = iterator.getNext()

                action.accept(element)
            }
        }
    }
}