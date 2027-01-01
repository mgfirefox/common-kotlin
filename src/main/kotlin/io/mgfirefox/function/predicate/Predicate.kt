@file:JvmName("PredicateUtility")

package io.mgfirefox.function.predicate

import io.mgfirefox.data.bool.Boolean

typealias Predicate<ElementT> = (ElementT) -> Boolean

fun <ElementT, PredicateT> wrapPredicate(predicate: PredicateT): Predicate<ElementT>
// @formatter:off
    where PredicateT : KPredicate<ElementT> { // @formatter:on
    return { element -> Boolean.of(predicate(element)) }
}

fun <ElementT, PredicateT> wrapPredicate(predicate: PredicateT): Predicate<ElementT>
// @formatter:off
    where PredicateT : JUFPredicate<ElementT> { // @formatter:on
    return wrapPredicate(predicate.toPredicate())
}

fun <ElementT, PredicateT> PredicateT.unwrapPredicate(): KPredicate<ElementT>
// @formatter:off
    where PredicateT : Predicate<ElementT> { // @formatter:on
    return { element -> this(element).unwrapBoolean() }
}

fun <ElementT, PredicateT> PredicateT.unwrapJavaPredicate(): JUFPredicate<ElementT>
// @formatter:off
    where PredicateT : Predicate<ElementT> { // @formatter:on
    return unwrapPredicate().toJavaPredicate()
}

private fun <ElementT, PredicateT> PredicateT.toPredicate(): KPredicate<ElementT>
// @formatter:off
        where PredicateT : JUFPredicate<ElementT> { // @formatter:on
    return { element -> test(element) }
}

private fun <ElementT, PredicateT> PredicateT.toJavaPredicate(): JUFPredicate<ElementT>
// @formatter:off
        where PredicateT : KPredicate<ElementT> { // @formatter:on
    return { element -> this(element) }
}