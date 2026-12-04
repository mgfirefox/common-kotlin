package io.mgfirefox.`object`.equatable

import io.mgfirefox.data.bool.KBoolean

interface Equatable {
    override fun equals(other: Any?): KBoolean
    override fun hashCode(): Int
}