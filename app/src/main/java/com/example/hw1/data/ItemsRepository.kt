package com.example.hw1.data

class ItemsRepository {
    fun getItems(): List<Item> = listOf(
        Item(1,  "The Great Gatsby",        1_600_000_000_000),
        Item(2,  "1984",                    1_610_000_000_000),
        Item(3,  "To Kill a Mockingbird",   1_620_000_000_000),
        Item(4,  "The Catcher in the Rye",  1_630_000_000_000),
        Item(5,  "The Hobbit",              1_640_000_000_000),
        Item(6,  "Fahrenheit 451",          1_650_000_000_000),
        Item(7,  "Brave New World",         1_660_000_000_000),
        Item(8,  "The Lord of the Rings",   1_670_000_000_000),
        Item(9,  "Crime and Punishment",    1_680_000_000_000),
        Item(10, "War and Peace",           1_690_000_000_000),
        Item(11, "Anna Karenina",           1_700_000_000_000),
        Item(12, "Moby Dick",               1_710_000_000_000),
        Item(13, "The Odyssey",             1_720_000_000_000),
        Item(14, "Dune",                    1_730_000_000_000),
        Item(15, "Foundation",              1_740_000_000_000),
        Item(16, "Neuromancer",             1_750_000_000_000),
        Item(17, "Snow Crash",              1_760_000_000_000),
        Item(18, "The Name of the Wind",    1_770_000_000_000),
        Item(19, "The Wise Man's Fear",     1_780_000_000_000),
        Item(20, "The Slow Regard of Silent Things", 1_790_000_000_000)
    )
}