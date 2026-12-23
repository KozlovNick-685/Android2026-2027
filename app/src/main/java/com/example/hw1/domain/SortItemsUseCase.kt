package com.example.hw1.domain

import com.example.hw1.data.Item

class SortItemsUseCase {
    operator fun invoke(items: List<Item>, type: SortType): List<Item> =
        when (type) {
            SortType.ALPHABET -> items.sortedBy { it.title.lowercase() }
            SortType.ID -> items.sortedBy { it.id }
            SortType.DATE_DESC -> items.sortedByDescending { it.date }
        }
}