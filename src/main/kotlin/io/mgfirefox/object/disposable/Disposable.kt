package io.mgfirefox.`object`.disposable

import io.mgfirefox.data.bool.Boolean

interface Disposable : AutoCloseable {
    @Suppress("INAPPLICABLE_JVM_NAME")
    @get:JvmName("getIsDisposed")
    val isDisposed: Boolean

    fun dispose()

    override fun close() {
        dispose()
    }
}