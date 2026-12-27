@file:JvmName("RangeUtility")

package io.mgfirefox.data.range

import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.optional.Optional
import io.mgfirefox.data.progression.arithmetic.AbstractArithmeticProgression
import io.mgfirefox.data.range.closed.ClosedRange
import io.mgfirefox.data.range.open.LeftOpenRange
import io.mgfirefox.data.range.open.OpenRange
import io.mgfirefox.data.range.open.RightOpenRange
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.ArgumentNotValidException
import io.mgfirefox.exception.valid.ArgumentPropertyNotValidException
import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.interval.Interval
import io.mgfirefox.`object`.operand.arithmetic.Addend
import io.mgfirefox.`object`.operand.arithmetic.Minuend
import io.mgfirefox.`object`.sequence.progression.arithmetic.ArithmeticProgression
import io.mgfirefox.`object`.sequence.progression.arithmetic.FiniteArithmeticProgression
import io.mgfirefox.utility.validation.validateRange
import io.mgfirefox.`object`.iterator.Iterator as ObjectIterator

abstract class AbstractRange<ElementT>(
    first: ElementT, final override val last: ElementT, difference: ElementT
) : AbstractArithmeticProgression<ElementT>(first, difference),
    FiniteArithmeticProgression<ElementT>, Interval<ElementT>
// @formatter:off
    where ElementT : Comparable<ElementT>, ElementT : Addend<ElementT, ElementT> { // @formatter:on
    final override val left: ElementT
    final override val right: ElementT

    init {
        validateRange(this.first, last, this.difference)

        if (this.first <= last) {
            left = this.first
            right = last
        } else {
            left = last
            right = this.first
        }
    }

    final override fun contains(element: ElementT): KBoolean {
        return super.contains(element)
    }

    override fun getIterator(): ObjectIterator<ElementT> {
        return Iterator()
    }

    final override fun toString(): String {
        return toUtf16String().unwrapUtf16String()
    }

    private inner class Iterator : AbstractArithmeticProgression<ElementT>.Iterator() {
        init {
            if (element !in this@AbstractRange) {
                element += this@AbstractRange.difference
            }
        }

        override fun onNextRetrieved(): Optional<ElementT> {
            val nextElement: Optional<ElementT> = super.onNextRetrieved()
            if (nextElement.value !in this@AbstractRange) {
                return Optional.EMPTY
            }

            return nextElement
        }
    }
}

@Suppress("SpellCheckingInspection")
infix fun <ElementT, ProgressionT> ProgressionT.lorng(last: ElementT): LeftOpenRange<ElementT>
// @formatter:off
    where ElementT : Comparable<ElementT>, ElementT : Addend<ElementT, ElementT>,
          ProgressionT : ArithmeticProgression<ElementT> { // @formatter:on
    try {
        return LeftOpenRange(first, last, difference)
    } catch (e: ArgumentNotValidException) {
        when (e.argumentName) {
            Utf16String.of("difference") -> {
                throw ArgumentPropertyNotValidException(Utf16String.of("this"), e.argumentName,
                    difference, e.reason)
            }
            Utf16String.of("last") -> {
                throw ArgumentNotValidException(e.argumentName, last, e.reason)
            }
        }

        throw e
    }
}

@Suppress("SpellCheckingInspection")
infix fun <ElementT, ProgressionT> ProgressionT.rorng(last: ElementT): RightOpenRange<ElementT>
// @formatter:off
    where ElementT : Comparable<ElementT>, ElementT : Addend<ElementT, ElementT>,
          ProgressionT : ArithmeticProgression<ElementT> { // @formatter:on
    try {
        return RightOpenRange(first, last, difference)
    } catch (e: ArgumentNotValidException) {
        when (e.argumentName) {
            Utf16String.of("difference") -> {
                throw ArgumentPropertyNotValidException(Utf16String.of("this"), e.argumentName,
                    difference, e.reason)
            }
            Utf16String.of("last") -> {
                throw ArgumentNotValidException(e.argumentName, last, e.reason)
            }
        }

        throw e
    }
}

@Suppress("SpellCheckingInspection")
infix fun <ElementT, ProgressionT> ProgressionT.orng(last: ElementT): OpenRange<ElementT>
// @formatter:off
    where ElementT : Comparable<ElementT>, ElementT : Addend<ElementT, ElementT>,
          ProgressionT : ArithmeticProgression<ElementT> { // @formatter:on
    try {
        return OpenRange(first, last, difference)
    } catch (e: ArgumentNotValidException) {
        when (e.argumentName) {
            Utf16String.of("difference") -> {
                throw ArgumentPropertyNotValidException(Utf16String.of("this"), e.argumentName,
                    difference, e.reason)
            }
            Utf16String.of("last") -> {
                throw ArgumentNotValidException(e.argumentName, last, e.reason)
            }
        }

        throw e
    }
}

@Suppress("SpellCheckingInspection")
infix fun <ElementT, ProgressionT> ProgressionT.crng(last: ElementT): ClosedRange<ElementT>
// @formatter:off
    where ElementT : Comparable<ElementT>, ElementT : Addend<ElementT, ElementT>,
          ProgressionT : ArithmeticProgression<ElementT> { // @formatter:on
    try {
        return ClosedRange(first, last, difference)
    } catch (e: ArgumentNotValidException) {
        when (e.argumentName) {
            Utf16String.of("difference") -> {
                throw ArgumentPropertyNotValidException(Utf16String.of("this"), e.argumentName,
                    difference, e.reason)
            }
            Utf16String.of("last") -> {
                throw ArgumentNotValidException(e.argumentName, last, e.reason)
            }
        }

        throw e
    }
}

@Suppress("SpellCheckingInspection")
infix fun <ElementT> ElementT.lorng(last: ElementT): LeftOpenRange<ElementT>
// @formatter:off
        where ElementT : Comparable<ElementT>, ElementT : Addend<ElementT, ElementT>,
              ElementT : Minuend<ElementT, ElementT> { // @formatter:on
    val difference: ElementT = getOneDifference(this, last)

    return LeftOpenRange(this, last, difference)
}

@Suppress("SpellCheckingInspection")
infix fun <ElementT> ElementT.rorng(last: ElementT): RightOpenRange<ElementT>
// @formatter:off
        where ElementT : Comparable<ElementT>, ElementT : Addend<ElementT, ElementT>,
              ElementT : Minuend<ElementT, ElementT> { // @formatter:on
    val difference: ElementT = getOneDifference(this, last)

    return RightOpenRange(this, last, difference)
}

@Suppress("SpellCheckingInspection")
infix fun <ElementT> ElementT.orng(last: ElementT): OpenRange<ElementT>
// @formatter:off
        where ElementT : Comparable<ElementT>, ElementT : Addend<ElementT, ElementT>,
              ElementT : Minuend<ElementT, ElementT> { // @formatter:on
    val difference: ElementT = getOneDifference(this, last)

    return OpenRange(this, last, difference)
}

@Suppress("SpellCheckingInspection")
infix fun <ElementT> ElementT.crng(last: ElementT): ClosedRange<ElementT>
// @formatter:off
        where ElementT : Comparable<ElementT>, ElementT : Addend<ElementT, ElementT>,
              ElementT : Minuend<ElementT, ElementT> { // @formatter:on
    val difference: ElementT = getOneDifference(this, last)

    return ClosedRange(this, last, difference)
}

infix fun <ElementT> LeftOpenRange<ElementT>.diff(difference: ElementT): LeftOpenRange<ElementT>
// @formatter:off
        where ElementT : Comparable<ElementT>, ElementT : Addend<ElementT, ElementT> { // @formatter:on
    try {
        return LeftOpenRange(first, last, difference)
    } catch (e: ArgumentNotValidException) {
        when (e.argumentName) {
            Utf16String.of("difference") -> {
                throw ArgumentNotValidException(e.argumentName, difference, e.reason)
            }
            Utf16String.of("last") -> {
                throw ArgumentPropertyNotValidException(Utf16String.of("this"), e.argumentName,
                    last, e.reason)
            }
        }

        throw e
    }
}

infix fun <ElementT> RightOpenRange<ElementT>.diff(difference: ElementT): RightOpenRange<ElementT>
// @formatter:off
        where ElementT : Comparable<ElementT>, ElementT : Addend<ElementT, ElementT> { // @formatter:on
    try {
        return RightOpenRange(first, last, difference)
    } catch (e: ArgumentNotValidException) {
        when (e.argumentName) {
            Utf16String.of("difference") -> {
                throw ArgumentNotValidException(e.argumentName, difference, e.reason)
            }
            Utf16String.of("last") -> {
                throw ArgumentPropertyNotValidException(Utf16String.of("this"), e.argumentName,
                    last, e.reason)
            }
        }

        throw e
    }
}

infix fun <ElementT> OpenRange<ElementT>.diff(difference: ElementT): OpenRange<ElementT>
// @formatter:off
        where ElementT : Comparable<ElementT>, ElementT : Addend<ElementT, ElementT> { // @formatter:on
    try {
        return OpenRange(first, last, difference)
    } catch (e: ArgumentNotValidException) {
        when (e.argumentName) {
            Utf16String.of("difference") -> {
                throw ArgumentNotValidException(e.argumentName, difference, e.reason)
            }
            Utf16String.of("last") -> {
                throw ArgumentPropertyNotValidException(Utf16String.of("this"), e.argumentName,
                    last, e.reason)
            }
        }

        throw e
    }
}

infix fun <ElementT> ClosedRange<ElementT>.diff(difference: ElementT): ClosedRange<ElementT>
// @formatter:off
        where ElementT : Comparable<ElementT>, ElementT : Addend<ElementT, ElementT> { // @formatter:on
    try {
        return ClosedRange(first, last, difference)
    } catch (e: ArgumentNotValidException) {
        when (e.argumentName) {
            Utf16String.of("difference") -> {
                throw ArgumentNotValidException(e.argumentName, difference, e.reason)
            }
            Utf16String.of("last") -> {
                throw ArgumentPropertyNotValidException(Utf16String.of("this"), e.argumentName,
                    last, e.reason)
            }
        }

        throw e
    }
}

private fun <ElementT> getOneDifference(first: ElementT, last: ElementT): ElementT
// @formatter:off
        where ElementT : Comparable<ElementT>, ElementT : Addend<ElementT, ElementT>,
              ElementT : Minuend<ElementT, ElementT> { // @formatter:on
    if (first > last) {
        var second: ElementT = first
        second--

        val m1Difference = second - first

        return m1Difference
    }

    var second: ElementT = first
    second++

    val p1Difference = second - first

    return p1Difference
}