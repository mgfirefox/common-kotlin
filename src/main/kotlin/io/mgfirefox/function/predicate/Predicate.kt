@file:JvmName("PredicateUtility")

package io.mgfirefox.function.predicate

import io.mgfirefox.data.bool.Boolean

typealias Predicate<ElementT> = (ElementT) -> Boolean

fun <ElementT> Predicate<ElementT>.unwrapPredicate(): KPredicate<ElementT> {
    return { element -> this(element).unwrapBoolean() }
}