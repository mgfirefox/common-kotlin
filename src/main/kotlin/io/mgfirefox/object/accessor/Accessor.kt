package io.mgfirefox.`object`.accessor

interface Accessor<in KeyT, ValueT> : ReadOnlyAccessor<KeyT, ValueT>,
    WriteOnlyAccessor<KeyT, ValueT>