@file:JvmName("PredicateUtility")

package io.mgfirefox.function.predicate

import io.mgfirefox.data.bool.Boolean

typealias Predicate<ElementT> = (ElementT) -> Boolean

fun <ElementT> KPredicate<ElementT>.wrapPredicate(): Predicate<ElementT> {
    return { element -> Boolean.of(this(element)) }
}

fun <ElementT> JUFPredicate<ElementT>.wrapPredicate(): Predicate<ElementT> {
    return { element -> Boolean.of(test(element)) }
}

fun <ElementT> Predicate<ElementT>.unwrapPredicate(): KPredicate<ElementT> {
    return { element -> this(element).unwrapBoolean() }
}

fun <ElementT> Predicate<ElementT>.unwrapJavaPredicate(): JUFPredicate<ElementT> {
    return { element -> this(element).unwrapBoolean() }
}