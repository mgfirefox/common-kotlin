package io.mgfirefox.exception.data.optional

import io.mgfirefox.exception.RuntimeException

class EmptyValueException : RuntimeException {
    constructor() : super("Empty value has been retrieved")

    constructor(emptyValueException: KEmptyValueException) : super(emptyValueException)

    fun unwrapEmptyValueException(): KEmptyValueException {
        return KEmptyValueException(message)
    }
}