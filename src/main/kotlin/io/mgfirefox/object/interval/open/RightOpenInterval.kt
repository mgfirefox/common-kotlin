package io.mgfirefox.`object`.interval.open

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.`object`.comparable.Comparable

interface RightOpenInterval<ElementT> : HalfOpenInterval<ElementT>
// @formatter:off
    where ElementT : Comparable<ElementT> { // @formatter:on
    @Suppress("INAPPLICABLE_JVM_NAME")
    @get:JvmName("getIsLeftOpen")
    override val isLeftOpen: Boolean
        get() = Boolean.FALSE
    @Suppress("INAPPLICABLE_JVM_NAME")
    @get:JvmName("getIsRightOpen")
    override val isRightOpen: Boolean
        get() = Boolean.TRUE

    override fun isContaining(element: ElementT): Boolean {
        if (element < left) {
            return Boolean.FALSE
        }
        if (element >= right) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    fun unwrapRightOpenInterval(): KRRightOpenInterval<ElementT> {
        return left..<right
    }

    override fun toUtf16String(): Utf16String {
        return Utf16String.of("[$left; $right)")
    }
}