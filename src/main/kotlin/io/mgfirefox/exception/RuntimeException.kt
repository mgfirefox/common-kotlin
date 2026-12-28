package io.mgfirefox.exception

import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import java.io.PrintStream
import java.io.PrintWriter

abstract class RuntimeException protected constructor(
    final override val utf16Message: Utf16String, final override val innerCause: Throwable?
) : KRuntimeException(), Throwable {
    final override val message: KUtf16String
        get() = utf16Message.unwrapUtf16String()
    final override val cause: KThrowable?
        get() = innerCause?.unwrapThrowable()

    protected constructor(utf16Message: Utf16String) : this(utf16Message, null)

    protected constructor(runtimeException: KRuntimeException) : this(
        Utf16String.of(runtimeException.message ?: ""),
        runtimeException.cause?.let { Throwable.of(it) })

    final override fun getLocalizedMessage(): String? {
        return super.getLocalizedMessage()
    }

    final override fun initCause(cause: kotlin.Throwable?): kotlin.Throwable? {
        return super.initCause(cause)
    }

    final override fun printStackTrace() {
        super.printStackTrace()
    }

    final override fun printStackTrace(s: PrintStream?) {
        super.printStackTrace(s)
    }

    final override fun printStackTrace(s: PrintWriter?) {
        super.printStackTrace(s)
    }

    final override fun fillInStackTrace(): kotlin.Throwable? {
        return super.fillInStackTrace()
    }

    final override fun getStackTrace(): Array<out StackTraceElement?>? {
        return super.getStackTrace()
    }

    final override fun setStackTrace(stackTrace: Array<out StackTraceElement?>?) {
        super.setStackTrace(stackTrace)
    }

    final override fun unwrapThrowable(): KThrowable {
        return unwrapRuntimeException()
    }

    abstract fun unwrapRuntimeException(): KRuntimeException
}