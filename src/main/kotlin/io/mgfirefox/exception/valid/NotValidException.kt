package io.mgfirefox.exception.valid

import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.RuntimeException

abstract class NotValidException protected constructor(
    name: Utf16String, value: Any?, val reason: Utf16String
) : RuntimeException(Utf16String.of("$name ($value) is not valid. Reason: ${
    if (reason.unwrapUtf16String().trim().isEmpty()) "Unspecified" else reason
}"))