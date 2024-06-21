import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import coil.compose.rememberAsyncImagePainter
import com.indoventure.indoventure.R
import com.indoventure.indoventure.ui.theme.IndoventureAppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddDestinationScreen(navController: NavHostController) {
    var namaWisata by remember { mutableStateOf(TextFieldValue("")) }
    var detailWisata by remember { mutableStateOf(TextFieldValue("")) }
    var alamatWisata by remember { mutableStateOf(TextFieldValue("")) }
    var selectedImageUris by remember { mutableStateOf<List<Uri>>(emptyList()) }
    var showSnackbar by remember { mutableStateOf(false) }
    var snackbarMessage by remember { mutableStateOf("") }

    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetMultipleContents()
    ) { uris: List<Uri> ->
        if (selectedImageUris.size + uris.size <= 3) {
            selectedImageUris = selectedImageUris + uris
        } else {
            selectedImageUris = (selectedImageUris + uris).take(3)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Tambah Destinasi") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigate("beranda") }) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBackIos, contentDescription = "Back")
                    }
                }
            )
        },
        content = { paddingValues ->
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(8.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .background(Color.Gray.copy(alpha = 0.2f), shape = RoundedCornerShape(15))
                        .border(1.dp, Color.Black, shape = RoundedCornerShape(15)),

                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        if (selectedImageUris.isNotEmpty()) {
                            LazyRow {
                                items(selectedImageUris.size) { index ->
                                    Box(
                                        modifier = Modifier
                                            .size(100.dp)
                                            .padding(4.dp)
                                    ) {
                                        Image(
                                            painter = rememberAsyncImagePainter(model = selectedImageUris[index]),
                                            contentDescription = "Selected Image",
                                            modifier = Modifier.fillMaxSize()
                                        )
                                        IconButton(
                                            onClick = {
                                                selectedImageUris = selectedImageUris.toMutableList().also { it.removeAt(index) }
                                            },
                                            modifier = Modifier
                                                .align(Alignment.TopEnd)
                                                .background(
                                                    MaterialTheme.colorScheme.surface.copy(
                                                        alpha = 0.8f
                                                    ), shape = RoundedCornerShape(50)
                                                )
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Delete,
                                                contentDescription = "Delete Image",
                                                tint = Color.Red
                                            )
                                        }
                                    }
                                }
                            }
                        } else {
                            Image(
                                painter = painterResource(id = R.drawable.icon_tambah),
                                contentDescription = "Placeholder Image",
                                modifier = Modifier.size(100.dp)
                            )
                            Text(text = "Tambahkan foto/gambar", fontSize = 14.sp)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(
                            onClick = {
                                if (selectedImageUris.size < 3) {
                                    imagePickerLauncher.launch("image/*")
                                } else {
                                    snackbarMessage = "Gambar yang dipilih harus 3"
                                    showSnackbar = true
                                }
                            }
                        ) {
                            Text(text = "pilih gambar")
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    shape = RoundedCornerShape(30),
                    value = namaWisata.text,
                    onValueChange = { namaWisata = TextFieldValue(it) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            MaterialTheme.colorScheme.surface.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(8.dp)
                        ),

                    label = { Text("Nama wisata") }
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = detailWisata.text,
                    shape = RoundedCornerShape(30),
                    onValueChange = { detailWisata = TextFieldValue(it) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.2f)),
                    label = { Text("Tambahkan detail/penjelasan wisata") }
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = alamatWisata.text,
                    shape = RoundedCornerShape(30),
                    onValueChange = { alamatWisata = TextFieldValue(it) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.2f)),
                    label = { Text("Masukkan alamat wisata") }
                )

                Spacer(modifier = Modifier.height(30.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Button(onClick = { /* TODO: Handle cancel action */ }) {
                        Text(text = "Batal")
                    }
                    Button(onClick = {
                        when {
                            selectedImageUris.size != 3 -> {
                                snackbarMessage = "Masukkan 3 jumlah gambar"
                                showSnackbar = true
                            }
                            namaWisata.text.isEmpty() -> {
                                snackbarMessage = "Nama wisata harus diisi"
                                showSnackbar = true
                            }
                            detailWisata.text.isEmpty() -> {
                                snackbarMessage = "Detail wisata harus diisi"
                                showSnackbar = true
                            }
                            alamatWisata.text.isEmpty() -> {
                                snackbarMessage = "Alamat wisata harus diisi"
                                showSnackbar = true
                            }
                            else -> {
                                // Lanjutkan dengan aksi simpan
                            }
                        }
                    }) {
                        Text(text = "simpan")
                    }
                }

                if (showSnackbar) {
                    Snackbar(
                        modifier = Modifier.padding(16.dp),
                        action = {
                            TextButton(onClick = { showSnackbar = false }) {
                                Text(text = "Tutup", color = MaterialTheme.colorScheme.surface)
                            }
                        }
                    ) {
                        Text(text = snackbarMessage, color = MaterialTheme.colorScheme.surface)
                    }
                }
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun AddDestinationScreenPreview() {
    IndoventureAppTheme {
        AddDestinationScreen(navController = rememberNavController())
    }
}
