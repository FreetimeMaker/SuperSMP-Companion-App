package com.freetime.ssmpc.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.viewmodel.compose.viewModel
import com.freetime.ssmpc.R
import com.freetime.ssmpc.data.coords.CoordinateEntity
import com.freetime.ssmpc.ui.viewmodels.CoordinatesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CoordinatesScreen(viewModel: CoordinatesViewModel = viewModel()) {
    val coordinates by
        viewModel.allCoordinates.collectAsState(initial = emptyList())
    var showAddDialog by remember { mutableStateOf(false) }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddDialog = true },
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                elevation =
                    FloatingActionButtonDefaults.elevation(
                        defaultElevation = 0.dp,
                        pressedElevation = 0.dp,
                        focusedElevation = 0.dp,
                        hoveredElevation = 0.dp,
                    ),
            ) {
                Icon(
                    Icons.Default.Add,
                    contentDescription =
                        stringResource(R.string.add_coordinate),
                )
            }
        },
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).padding(16.dp)) {
            items(coordinates) { coord ->
                CoordinateItem(
                    coord,
                    onDelete = { viewModel.deleteCoordinate(coord) },
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }

    if (showAddDialog) {
        AddCoordinateDialog(
            onDismiss = { showAddDialog = false },
            onAdd = { name, x, y, z, dim, desc ->
                viewModel.addCoordinate(name, x, y, z, dim, desc)
                showAddDialog = false
            },
        )
    }
}

@Composable
fun CoordinateItem(coordinate: CoordinateEntity, onDelete: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Column {
                Text(
                    text = coordinate.name,
                    style = MaterialTheme.typography.titleMedium,
                )
                Text(
                    text =
                        stringResource(
                            R.string.coordinate_format,
                            coordinate.x.toString(),
                            coordinate.y.toString(),
                            coordinate.z.toString(),
                        ),
                    style = MaterialTheme.typography.bodyMedium,
                )
                Text(
                    text = coordinate.dimension,
                    style = MaterialTheme.typography.bodySmall,
                )
            }
            IconButton(onClick = onDelete) {
                Icon(
                    Icons.Default.Delete,
                    contentDescription =
                        stringResource(R.string.delete_coordinate),
                )
            }
        }
    }
}

@Composable
fun AddCoordinateDialog(
    onDismiss: () -> Unit,
    onAdd: (String, Double, Double, Double, String, String) -> Unit,
) {
    var name by remember { mutableStateOf("") }
    var x by remember { mutableStateOf("") }
    var y by remember { mutableStateOf("") }
    var z by remember { mutableStateOf("") }
    var dim by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }
    if (dim.isEmpty())
        dim = stringResource(R.string.coordinate_default_dimension)

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(
                    stringResource(R.string.add_coordinate),
                    style = MaterialTheme.typography.titleLarge,
                )
                TextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text(stringResource(R.string.coordinate_name)) },
                )
                TextField(
                    value = x,
                    onValueChange = { x = it },
                    label = { Text(stringResource(R.string.coordinate_x)) },
                )
                TextField(
                    value = y,
                    onValueChange = { y = it },
                    label = { Text(stringResource(R.string.coordinate_y)) },
                )
                TextField(
                    value = z,
                    onValueChange = { z = it },
                    label = { Text(stringResource(R.string.coordinate_z)) },
                )
                TextField(
                    value = dim,
                    onValueChange = { dim = it },
                    label = {
                        Text(stringResource(R.string.coordinate_dimension))
                    },
                )
                TextField(
                    value = desc,
                    onValueChange = { desc = it },
                    label = {
                        Text(stringResource(R.string.coordinate_description))
                    },
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    TextButton(onClick = onDismiss) {
                        Text(stringResource(R.string.cancel))
                    }
                    Button(
                        onClick = {
                            onAdd(
                                name,
                                x.toDoubleOrNull() ?: 0.0,
                                y.toDoubleOrNull() ?: 0.0,
                                z.toDoubleOrNull() ?: 0.0,
                                dim,
                                desc,
                            )
                        },
                    ) {
                        Text(stringResource(R.string.add))
                    }
                }
            }
        }
    }
}
