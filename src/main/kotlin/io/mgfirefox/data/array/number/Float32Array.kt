package io.mgfirefox.data.array.number

import io.mgfirefox.data.array.`object`.Array
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Float32
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.function.initializer.array.ArrayInitializer
import io.mgfirefox.function.initializer.array.unwrapArrayInitializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.container.Container

class Float32Array(private val float32Array: KFloat32Array) : NumberArray, IndexAccessor<Float32>,
    Container<Float32> {
    override val count: Integer32
        get() = Integer32.of(float32Array.size)

    constructor(count: Integer32, initializer: ArrayInitializer<Float32>) : this(
        KFloat32Array(count.unwrapInteger32()) { index ->
            initializer.unwrapArrayInitializer()(index).unwrapFloat32()
        })

    override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }
        if (other !is Float32Array) {
            return Boolean.FALSE
        }

        if (!float32Array.contentEquals(other.float32Array)) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    override fun equals(other: Any?): KBoolean {
        return isEqualTo(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        val hashCode = Integer32.of(float32Array.contentHashCode())

        return hashCode
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun get(index: Integer32): Float32 {
        validateIndex(index)

        return Float32.of(float32Array[index.unwrapInteger32()])
    }

    override fun set(index: Integer32, element: Float32) {
        validateIndex(index)

        float32Array[index.unwrapInteger32()] = element.unwrapFloat32()
    }

    override fun isContaining(element: Float32): Boolean {
        return Boolean.of(float32Array.any { it == element.unwrapFloat32() })
    }

    fun unwrapFloat32Array(): KFloat32Array {
        return float32Array
    }

    override fun toUtf16String(): Utf16String {
        val utf16String = Utf16String.of(float32Array.contentToString())

        return utf16String
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    private fun validateIndex(index: Integer32) {
        if (index.unwrapInteger32() in float32Array.indices) {
            return
        }

        throw IndexNotValidException(index, count)
    }

    companion object {
        @JvmStatic
        fun of(vararg elements: Float32): Float32Array {
            return Float32Array(
                Integer32.of(elements.size)) { index -> elements[index.unwrapInteger32()] }
        }

        @JvmStatic
        fun fromArray(array: Array<Float32>): Float32Array {
            return of(*array.unwrapArray())
        }
    }
}