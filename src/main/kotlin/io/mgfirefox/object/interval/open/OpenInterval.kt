package io.mgfirefox.`object`.interval.open

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.`object`.comparable.Comparable

interface OpenInterval<ElementT> : LeftOpenInterval<ElementT>, RightOpenInterval<ElementT>
// @formatter:off
    where ElementT : Comparable<ElementT> { // @formatter:on
    @Suppress("INAPPLICABLE_JVM_NAME")
    @get:JvmName("getIsLeftOpen")
    override val isLeftOpen: Boolean
        get() = super<LeftOpenInterval>.isLeftOpen
    @Suppress("INAPPLICABLE_JVM_NAME")
    @get:JvmName("getIsRightOpen")
    override val isRightOpen: Boolean
        get() = super<RightOpenInterval>.isRightOpen

    override fun isContaining(element: ElementT): Boolean {
        if (element <= left) {
            return Boolean.FALSE
        }
        if (element >= right) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    override fun toUtf16String(): Utf16String {
        return Utf16String.of("($left; $right)")
    }
}