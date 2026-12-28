@file:JvmName("IntervalUtility")

package io.mgfirefox.data.interval

import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.ArgumentNotValidException
import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.interval.Interval
import io.mgfirefox.`object`.interval.closed.ClosedInterval
import io.mgfirefox.`object`.interval.open.LeftOpenInterval
import io.mgfirefox.`object`.interval.open.OpenInterval
import io.mgfirefox.`object`.interval.open.RightOpenInterval
import io.mgfirefox.utility.validation.validateLessThanOrEqualTo
import io.mgfirefox.data.interval.closed.ClosedInterval as DataClosedInterval
import io.mgfirefox.data.interval.open.LeftOpenInterval as DataLeftOpenInterval
import io.mgfirefox.data.interval.open.OpenInterval as DataOpenInterval
import io.mgfirefox.data.interval.open.RightOpenInterval as DataRightOpenInterval

abstract class AbstractInterval<ElementT> protected constructor(
    override val left: ElementT, override val right: ElementT
) : Interval<ElementT>
// @formatter:off
    where ElementT : Comparable<ElementT> { // @formatter:on
    init {
        left.validateLessThanOrEqualTo(Utf16String.of("left"), Utf16String.of("right"), right)
    }

    final override fun contains(element: ElementT): KBoolean {
        return super.contains(element)
    }

    final override fun toString(): String {
        return toUtf16String().unwrapUtf16String()
    }
}

@Suppress("SpellCheckingInspection")
infix fun <ElementT> ElementT.loint(right: ElementT): LeftOpenInterval<ElementT>
// @formatter:off
    where ElementT : Comparable<ElementT> { // @formatter:on
    try {
        return DataLeftOpenInterval(this, right)
    } catch (e: ArgumentNotValidException) {
        when (e.argumentName) {
            Utf16String.of("left") -> {
                throw ArgumentNotValidException(Utf16String.of("this"), this, e.reason)
            }
        }

        throw e
    }
}

@Suppress("SpellCheckingInspection")
infix fun <ElementT> ElementT.roint(right: ElementT): RightOpenInterval<ElementT>
// @formatter:off
    where ElementT : Comparable<ElementT> { // @formatter:on
    try {
        return DataRightOpenInterval(this, right)
    } catch (e: ArgumentNotValidException) {
        when (e.argumentName) {
            Utf16String.of("left") -> {
                throw ArgumentNotValidException(Utf16String.of("this"), this, e.reason)
            }
        }

        throw e
    }
}

@Suppress("SpellCheckingInspection")
infix fun <ElementT> ElementT.oint(right: ElementT): OpenInterval<ElementT>
// @formatter:off
    where ElementT : Comparable<ElementT> { // @formatter:on
    try {
        return DataOpenInterval(this, right)
    } catch (e: ArgumentNotValidException) {
        when (e.argumentName) {
            Utf16String.of("left") -> {
                throw ArgumentNotValidException(Utf16String.of("this"), this, e.reason)
            }
        }

        throw e
    }
}

@Suppress("SpellCheckingInspection")
infix fun <ElementT> ElementT.cint(right: ElementT): ClosedInterval<ElementT>
// @formatter:off
    where ElementT : Comparable<ElementT> { // @formatter:on
    try {
        return DataClosedInterval(this, right)
    } catch (e: ArgumentNotValidException) {
        when (e.argumentName) {
            Utf16String.of("left") -> {
                throw ArgumentNotValidException(Utf16String.of("this"), this, e.reason)
            }
        }

        throw e
    }
}