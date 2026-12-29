package io.mgfirefox.stream.generic.element

import io.mgfirefox.stream.KCStream
import io.mgfirefox.stream.generic.AbstractGenericStream

abstract class AbstractElementStream<ElementT> protected constructor(
    elementStream: KCStream<ElementT>
) : AbstractGenericStream<ElementT, ElementStream<ElementT>>(elementStream), ElementStream<ElementT>