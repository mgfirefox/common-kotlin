package io.mgfirefox.exception.valid.argument.index

import io.mgfirefox.exception.valid.argument.ArgumentNotValidException

class IndexNotValidException(
    val index: Int, val minValidIndex: Int, val maxValidIndexExclusive: Int
) : ArgumentNotValidException("Index", index,
    "Valid index range is [$minValidIndex, $maxValidIndexExclusive)") {

    constructor(index: Int, maxValidIndexExclusive: Int) : this(index, 0, maxValidIndexExclusive)

    fun unwrapIndexNotValidException(): KIndexNotValidException {
        return KIndexNotValidException(message)
    }
}