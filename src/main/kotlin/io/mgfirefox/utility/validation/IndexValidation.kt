@file:JvmName("IndexValidation")

package io.mgfirefox.utility.validation

import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.range.closed.ClosedRange
import io.mgfirefox.data.range.crng
import io.mgfirefox.exception.valid.IndexNotValidException
import io.mgfirefox.`object`.interval.open.RightOpenInterval

fun validateIndex(index: Integer32, indexes: RightOpenInterval<Integer32>) {
    if (index !in indexes) {
        throw IndexNotValidException(index, indexes)
    }
}

fun validateIndexForInsert(index: Integer32, indexes: RightOpenInterval<Integer32>) {
    val indexesForInsert: ClosedRange<Integer32> = indexes.left crng indexes.right

    if (index !in indexesForInsert) {
        throw IndexNotValidException(index, indexesForInsert)
    }
}