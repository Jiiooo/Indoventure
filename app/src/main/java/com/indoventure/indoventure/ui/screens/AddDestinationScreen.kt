@file:OptIn(ExperimentalMaterial3Api::class)

package com.indoventure.indoventure.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.AddPhotoAlternate
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.indoventure.indoventure.R
import com.indoventure.indoventure.ui.components.FormField
import kotlinx.coroutines.launch

private const val PHOTO_COUNT = 3

@Composable
fun AddDestinationScreen(onCancel: () -> Unit) {
    var name by rememberSaveable { mutableStateOf("") }
    var detail by rememberSaveable { mutableStateOf("") }
    var address by rememberSaveable { mutableStateOf("") }
    var photos by rememberSaveable { mutableStateOf(emptyList<Uri>()) }
    var submitted by rememberSaveable { mutableStateOf(false) }
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    val picker = rememberLauncherForActivityResult(
        ActivityResultContracts.PickMultipleVisualMedia(PHOTO_COUNT),
    ) { picked -> photos = (photos + picked).distinct().take(PHOTO_COUNT) }

    @Composable
    fun errorFor(value: String) =
        if (submitted && value.isBlank()) stringResource(R.string.required_field) else null

    Scaffold(
        topBar = { TopAppBar(title = { Text(stringResource(R.string.add_title)) }) },
        snackbarHost = { SnackbarHost(snackbar) },
        contentWindowInsets = WindowInsets(0),
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            OutlinedButton(
                onClick = {
                    picker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                },
                enabled = photos.size < PHOTO_COUNT,
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier.fillMaxWidth().height(96.dp),
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Outlined.AddPhotoAlternate, null)
                    Text(stringResource(R.string.add_photos, photos.size))
                }
            }
            if (submitted && photos.size < PHOTO_COUNT) {
                Text(
                    stringResource(R.string.need_three_photos),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error,
                )
            }
            if (photos.isNotEmpty()) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    photos.forEachIndexed { index, uri ->
                        Box(Modifier.size(104.dp)) {
                            AsyncImage(
                                model = uri,
                                contentDescription = stringResource(R.string.selected_photo, index + 1),
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize().clip(MaterialTheme.shapes.medium),
                            )
                            FilledTonalIconButton(
                                onClick = { photos = photos - uri },
                                modifier = Modifier.align(Alignment.TopEnd).size(48.dp),
                            ) {
                                Icon(Icons.Filled.Close, stringResource(R.string.remove_photo, index + 1))
                            }
                        }
                    }
                }
            }
            FormField(name, { name = it }, stringResource(R.string.destination_name), error = errorFor(name))
            FormField(
                detail,
                { detail = it },
                stringResource(R.string.destination_detail),
                singleLine = false,
                error = errorFor(detail),
            )
            FormField(address, { address = it }, stringResource(R.string.destination_address), error = errorFor(address))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(
                    onClick = {
                        name = ""
                        detail = ""
                        address = ""
                        photos = emptyList()
                        submitted = false
                        onCancel()
                    },
                    modifier = Modifier.weight(1f).heightIn(min = 52.dp),
                ) { Text(stringResource(R.string.cancel)) }
                Button(
                    onClick = {
                        submitted = true
                        val valid = photos.size == PHOTO_COUNT &&
                            listOf(name, detail, address).none { it.isBlank() }
                        if (valid) {
                            scope.launch { snackbar.showSnackbar(context.getString(R.string.save_unavailable)) }
                        }
                    },
                    modifier = Modifier.weight(1f).heightIn(min = 52.dp),
                ) { Text(stringResource(R.string.save)) }
            }
        }
    }
}
