package io.mgfirefox.function.predicate

import io.mgfirefox.data.bool.KBoolean
import java.util.function.Predicate

typealias KPredicate<ElementT> = (ElementT) -> KBoolean

typealias JUFPredicate<ElementT> = Predicate<in ElementT>