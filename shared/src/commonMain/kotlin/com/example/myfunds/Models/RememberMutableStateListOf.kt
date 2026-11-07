package com.example.myfunds.Models

import androidx.compose.runtime.Composable
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.toMutableStateList

@Composable
fun <T : Any> rememberMutableStateListOf(vararg elements: T): SnapshotStateList<T> =
    rememberSaveable(
        saver =
            listSaver(
                save = { stateList -> stateList.toList() },
                restore = { it.toMutableStateList() },
            ),
    ) {
        elements.toList().toMutableStateList()
    }
