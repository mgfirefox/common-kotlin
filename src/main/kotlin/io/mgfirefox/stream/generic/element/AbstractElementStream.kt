package io.mgfirefox.stream.generic.element

import io.mgfirefox.stream.KSStream
import io.mgfirefox.stream.generic.AbstractGenericStream

abstract class AbstractElementStream<ElementT> protected constructor(
    elementStream: KSStream<ElementT>
) : AbstractGenericStream<ElementT, ElementStream<ElementT>>(elementStream), ElementStream<ElementT>