package com.example.hw1.domain

enum class SortType(val label: String) {
    ALPHABET("По алфавиту"),
    ID("По ID"),
    DATE_DESC("По дате (новые сверху)");

    companion object {
        fun fromString(value: String): SortType =
            values().firstOrNull { it.name == value } ?: ALPHABET
    }
}