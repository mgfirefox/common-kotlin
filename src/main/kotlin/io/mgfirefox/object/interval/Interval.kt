@file:JvmName("IntervalUtility")

package io.mgfirefox.`object`.interval

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.container.Container
import io.mgfirefox.`object`.convertible.string.utf.Utf16StringConvertible

interface Interval<ElementT> : Container<ElementT>, Utf16StringConvertible
// @formatter:off
    where ElementT : Comparable<ElementT> { // @formatter:on
    val left: ElementT
    val isLeftOpen: Boolean

    val right: ElementT
    val isRightOpen: Boolean
}

val <ElementT, IntervalT> IntervalT.isOpen: Boolean
// @formatter:off
    where ElementT : Comparable<ElementT>,
          IntervalT : Interval<ElementT> // @formatter:on
    get() {
        if (!isLeftOpen == Boolean.TRUE) {
            return Boolean.FALSE
        }
        if (!isRightOpen == Boolean.TRUE) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

val <ElementT, IntervalT> IntervalT.isClosed: Boolean
// @formatter:off
        where ElementT : Comparable<ElementT>,
              IntervalT : Interval<ElementT> // @formatter:on
    get() {
        if (isLeftOpen == Boolean.TRUE) {
            return Boolean.FALSE
        }
        if (isRightOpen == Boolean.TRUE) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

val <ElementT, IntervalT> IntervalT.isHalfOpen: Boolean
// @formatter:off
        where ElementT : Comparable<ElementT>,
              IntervalT : Interval<ElementT> // @formatter:on
    get() {
        if (isOpen == Boolean.TRUE) {
            return Boolean.FALSE
        }
        if (isClosed == Boolean.TRUE) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

val <ElementT, IntervalT> IntervalT.isEmpty: Boolean
// @formatter:off
    where ElementT : Comparable<ElementT>,
          IntervalT : Interval<ElementT> // @formatter:on
    get() {
        if (isClosed == Boolean.TRUE) {
            return Boolean.FALSE
        }
        if (left neql right == Boolean.TRUE) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

val <ElementT, IntervalT> IntervalT.isDegenerate: Boolean
// @formatter:off
    where ElementT : Comparable<ElementT>,
          IntervalT : Interval<ElementT> // @formatter:on
    get() {
        if (!isClosed == Boolean.TRUE) {
            return Boolean.FALSE
        }
        if (left neql right == Boolean.TRUE) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }