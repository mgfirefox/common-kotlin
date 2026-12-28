@file:JvmName("ProgressionUtility")

package io.mgfirefox.data.progression

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.optional.Optional
import io.mgfirefox.`object`.iterable.AbstractIterable
import io.mgfirefox.`object`.iterable.KCReadOnlyIterable
import io.mgfirefox.`object`.iterator.KCIterator
import io.mgfirefox.`object`.operand.arithmetic.Addend
import io.mgfirefox.`object`.sequence.KSSequence
import io.mgfirefox.`object`.sequence.progression.Progression
import io.mgfirefox.`object`.sequence.progression.arithmetic.ArithmeticProgression
import java.util.function.Consumer
import io.mgfirefox.data.progression.arithmetic.ArithmeticProgression as DataArithmeticProgression
import io.mgfirefox.`object`.iterator.Iterator as ObjectIterator

abstract class AbstractProgression<ElementT> protected constructor(
    final override val first: ElementT
) : AbstractIterable<ElementT, ObjectIterator<ElementT>>(), Progression<ElementT> {
    final override fun unwrapIterable(): KCReadOnlyIterable<ElementT> {
        return this
    }

    final override fun unwrapSequence(): KSSequence<ElementT> {
        return unwrapReadOnlyIterable().asSequence()
    }

    protected abstract inner class Iterator :
        AbstractIterable<ElementT, ObjectIterator<ElementT>>.Iterator() {
        protected var element: ElementT = first

        @Suppress("INAPPLICABLE_JVM_NAME")
        @get:JvmName("getIsEachFlagValid")
        final override val isEachFlagValid: Boolean
            get() = super.isEachFlagValid

        final override fun unwrapIterator(): KCIterator<ElementT> {
            return Wrapper()
        }

        final override fun resetState() {
            super.resetState()
        }

        override fun onNextRetrieved(): Optional<ElementT> {
            super.onNextRetrieved()

            val nextElement: ElementT = element

            return Optional.of(nextElement)
        }

        private inner class Wrapper :
            AbstractIterable<ElementT, ObjectIterator<ElementT>>.Iterator.Wrapper() {
            override fun forEachRemaining(action: Consumer<in ElementT>) {
                super.forEachRemaining(action)
            }
        }
    }
}

infix fun <ElementT> ElementT.diff(difference: ElementT): ArithmeticProgression<ElementT>
// @formatter:off
    where ElementT : Addend<ElementT, ElementT> { // @formatter:on
    return DataArithmeticProgression(this, difference)
}