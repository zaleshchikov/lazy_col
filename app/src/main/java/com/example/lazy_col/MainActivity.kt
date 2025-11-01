package com.example.lazy_col

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.example.lazy_col.ui.theme.Lazy_colTheme

data class Picture(
    val id: Long,
    val author: String,
    val url: String
)

fun generateSamplePicture(): List<Picture> {
    return listOf(
        Picture(
            1,
            "1",
            "https://i.pinimg.com/736x/d4/38/c3/d438c31d0caf10b0dc17a5fcb503a38e.jpg"
        ),
        Picture(
            2,
            "2",
            "https://images.steamusercontent.com/ugc/52453354080448818/543783B601D5A853E3F50907B9722A314DFD92B6/?imw=512&amp;imh=320&amp;ima=fit&amp;impolicy=Letterbox&amp;imcolor=%23000000&amp;letterbox=true"
        ),
        Picture(
            3,
            "3",
            "https://i.pinimg.com/originals/5d/e2/42/5de24294bad21ec99931f4c362354f22.jpg"
        ),
        Picture(
            4,
            "4",
            "https://wallpapers.com/images/hd/green-grass-cute-cat-hd-de37pmurfb12yl3j.jpg"
        ),
        Picture(
            5,
            "5",
            "https://i.pinimg.com/originals/0a/32/53/0a32539a7e667da3e86b0e36b175337e.jpg"
        ),
        Picture(
            6,
            "6",
            "https://i.pinimg.com/originals/50/c3/36/50c336a06bc111b16f32739c2440ca22.jpg"
        ),
        Picture(
            7,
            "7",
            "https://img.goodfon.ru/wallpaper/big/a/d8/art-gory-nebo-ozero.webp"
        ),
        Picture(
            8,
            "8",
            "https://i.pinimg.com/originals/31/8f/3e/318f3ecec27f30cf562880ba3e193117.jpg"
        ),
    )
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lazy_colTheme {
                GalleryApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun GalleryApp() {
    var gallery by remember { mutableStateOf(generateSamplePicture()) }
    var searchText by remember { mutableStateOf("") }
    var isGridView by remember { mutableStateOf(false) }
    val keyboardController = LocalSoftwareKeyboardController.current

    val filteredGallery = gallery.filter { picture ->
        picture.author.contains(searchText, ignoreCase = true)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Галерея картинок") },
                actions = {
                    IconButton(onClick = { isGridView = !isGridView }) {
                        Icon(
                            imageVector = if (isGridView) Icons.Default.ArrowDropDown else Icons.Default.ArrowForward,
                            contentDescription = if (isGridView) "Список" else "Сетка"
                        )
                    }
                    IconButton(onClick = { gallery = emptyList() }) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Очистить всё"
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                val newId = (gallery.maxOfOrNull { it.id } ?: 0) + 1
                val newPicture = Picture(
                    id = newId,
                    author = "Автор $newId",
                    url = "https://i.pinimg.com/originals/5d/e2/42/5de24294bad21ec99931f4c362354f22.jpg"
                )

                val isDuplicate = gallery.any { it.url == newPicture.url || it.id == newPicture.id }
                if (!isDuplicate) {
                    gallery = gallery + newPicture
                }
            }) {
                Icon(Icons.Default.Add, contentDescription = "Добавить")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            OutlinedTextField(
                value = searchText,
                onValueChange = { searchText = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                placeholder = { Text("Поиск по автору") },
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = "Поиск")
                },
                trailingIcon = {
                    if (searchText.isNotEmpty()) {
                        IconButton(onClick = { searchText = "" }) {
                            Icon(Icons.Default.Clear, contentDescription = "Очистить")
                        }
                    }
                },
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(
                    onDone = {
                        keyboardController?.hide()
                    }
                )
            )

            Button(
                onClick = { gallery = emptyList() },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Text("Очистить всю галерею")
            }

            if (filteredGallery.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (searchText.isNotEmpty()) "Ничего не найдено" else "Галерея пуста",
                        textAlign = TextAlign.Center
                    )
                }
            } else {
                if (isGridView) {
                    LazyVerticalGrid(
                        columns = GridCells.Adaptive(150.dp),
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(8.dp)
                    ) {
                        items(filteredGallery) { picture ->
                            GridItem(
                                picture = picture,
                                onPressed = { pressedItem ->
                                    gallery = gallery.filter { it.id != pressedItem.id }
                                }
                            )
                        }
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(8.dp)
                    ) {
                        items(filteredGallery) { picture ->
                            ListItem(
                                picture = picture,
                                onPressed = { pressedItem ->
                                    gallery = gallery.filter { it.id != pressedItem.id }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun ListItem(
    picture: Picture,
    onPressed: (Picture) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { onPressed(picture) }
    ) {
        Column {
            GlideImage(
                model = picture.url,
                contentDescription = picture.author,
                modifier = Modifier
                    .fillMaxWidth()
                    .size(200.dp)
            )
            Text(
                text = "Автор: ${picture.author}",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                textAlign = TextAlign.Center
            )
        }
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun GridItem(
    picture: Picture,
    onPressed: (Picture) -> Unit
) {
    Card(
        modifier = Modifier
            .padding(4.dp)
            .clickable { onPressed(picture) }
    ) {
        Column {
            GlideImage(
                model = picture.url,
                contentDescription = picture.author,
                modifier = Modifier
                    .size(150.dp)
            )
            Text(
                text = picture.author,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                textAlign = TextAlign.Center
            )
        }
    }
}