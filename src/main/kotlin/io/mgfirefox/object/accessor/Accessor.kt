package io.mgfirefox.`object`.accessor

interface Accessor<in KeyT, ElementT> : ReadOnlyAccessor<KeyT, ElementT>,
    WriteOnlyAccessor<KeyT, ElementT>