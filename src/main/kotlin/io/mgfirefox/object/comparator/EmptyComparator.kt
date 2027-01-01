package io.mgfirefox.`object`.comparator

class EmptyComparator private constructor() : AbstractEmptyComparator<Any?>() {
    companion object {
        @JvmField
        val INSTANCE = EmptyComparator()
    }
}