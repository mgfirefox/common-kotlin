package io.mgfirefox.stream

import io.mgfirefox.`object`.sequence.KSSequence
import java.util.stream.BaseStream

typealias KSStream<ElementT> = KSSequence<ElementT>

typealias JUSStream<ElementT, StreamT> = BaseStream<out ElementT, out StreamT>