package io.mgfirefox.data.number

import io.mgfirefox.`object`.convertible.string.utf.Utf16StringConvertible
import io.mgfirefox.`object`.equatable.Equatable

interface Number : Equatable, Utf16StringConvertible {
    fun unwrapNumber(): KNumber

    fun toInteger8(): Integer8
    fun toInteger16(): Integer16
    fun toInteger32(): Integer32
    fun toInteger64(): Integer64

    fun toFloat32(): Float32
    fun toFloat64(): Float64
}