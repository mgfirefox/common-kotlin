package io.mgfirefox.`object`.accessor.key

import io.mgfirefox.`object`.accessor.Accessor

interface KeyAccessor<in KeyT, ValueT> : Accessor<KeyT, ValueT>, ReadOnlyKeyAccessor<KeyT, ValueT>,
    WriteOnlyKeyAccessor<KeyT, ValueT>