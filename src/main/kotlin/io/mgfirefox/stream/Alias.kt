package io.mgfirefox.stream

import io.mgfirefox.`object`.iterable.KCReadOnlyIterable
import java.util.stream.BaseStream

typealias KCStream<ElementT> = KCReadOnlyIterable<ElementT>

typealias JUSStream<ElementT, StreamT> = BaseStream<out ElementT, out StreamT>