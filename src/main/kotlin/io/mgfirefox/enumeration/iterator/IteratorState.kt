package io.mgfirefox.enumeration.iterator

enum class IteratorState(value: Int) {
    READY_FOR_ITERATION(100),

    WAITING_FOR_ELEMENT(200),
    ELEMENT_RETRIEVED(300),

    EMPTY_ELEMENT(400),
}