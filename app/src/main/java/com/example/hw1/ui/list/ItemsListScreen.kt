package com.example.hw1.ui.list

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Sort
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.hw1.data.Item
import com.example.hw1.domain.SortType
import com.example.hw1.ui.sort.SortBottomSheet

@Composable
fun ItemsListScreen(
    items: List<Item>,
    sortType: SortType,
    onSortSelected: (SortType) -> Unit
) {
    var showSortSheet by remember { mutableStateOf(false) }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { showSortSheet = true }) {
                Icon(Icons.Default.Sort, contentDescription = "Sort")
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp)
            ) {
                items(items, key = { it.id }) { item ->
                    ItemRow(item = item)
                }
            }
        }
    }

    if (showSortSheet) {
        SortBottomSheet(
            currentSort = sortType,
            onSelect = { selected ->
                onSortSelected(selected)
                showSortSheet = false
            },
            onDismiss = { showSortSheet = false }
        )
    }
}