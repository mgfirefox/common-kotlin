package io.mgfirefox.`object`.disposable

import io.mgfirefox.data.bool.Boolean

interface Disposable : AutoCloseable {
    val isDisposed: Boolean

    fun dispose()

    override fun close() {
        dispose()
    }
}