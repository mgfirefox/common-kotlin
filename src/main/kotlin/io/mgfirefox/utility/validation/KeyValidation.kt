@file:JvmName("KeyValidation")

package io.mgfirefox.utility.validation

import io.mgfirefox.collection.set.ReadOnlySet
import io.mgfirefox.exception.valid.argument.key.KeyNotValidException

fun <KeyT> validateKey(key: KeyT, keys: ReadOnlySet<KeyT>) {
    if (key !in keys) {
        throw KeyNotValidException(key, keys)
    }
}