package io.mgfirefox.`object`.container

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean

interface Container<out ElementT> {
    fun isContaining(element: @UnsafeVariance ElementT): Boolean

    operator fun contains(element: @UnsafeVariance ElementT): KBoolean {
        return isContaining(element).unwrapBoolean()
    }
}