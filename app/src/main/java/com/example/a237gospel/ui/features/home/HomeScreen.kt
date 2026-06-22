package com.example.a237gospel.ui.features.home
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.a237gospel.data.model.Artist
import com.example.a237gospel.data.model.Category
import com.example.a237gospel.data.model.Song
import com.example.a237gospel.ui.components.CategoriesSection
import com.example.a237gospel.ui.components.GospelAppBar
import com.example.a237gospel.ui.components.GreetingHeader
import com.example.a237gospel.ui.components.NewSongsSection
import com.example.a237gospel.ui.components.PopularArtistsSection
import com.example.a237gospel.ui.components.PopularSongsSection
import com.example.a237gospel.ui.components.SongCard

@Composable
fun HomeScreen() {
    val scrollState = rememberScrollState()

    val popularSongs = listOf(
        Song("1", "Victory Dance", "Indira Baboke", "", ""),
        Song("2", "Hosanna", "Frank Edwards", "", ""),
        Song("3", "Na You", "Minister GUC", "", "")
    )

    val popularArtists = listOf(
        Artist("1", "Ella Ba", ""),
        Artist("2", "Joe M", ""),
        Artist("3", "Savour R", ""),
        Artist("4", "David K", "")
    )

    val newSongs = listOf(
        Song("n1", "Mercy Said No", "Asu Ekiye", "", ""),
        Song("n2", "Open Doors", "Mercy Chinwo", "", "")
    )

    val categories = listOf(Category("c1", "Makossa Gospel", Color(0XFF2A1254)),
    Category("c2", "Praise & Joy", Color(0XFF4A2800)),
    Category("c3", "Soulful Worship", Color(0XFF241349)),
    Category("c4", "Beautiful Praise", Color(0XFF312444))
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
    ) {
        Column(modifier = Modifier.padding(horizontal = 24.dp)) {
            Spacer(modifier = Modifier.height(16.dp))

            GospelAppBar(userName = "Felix")

            Spacer(modifier = Modifier.height(32.dp))

            GreetingHeader(userName = "Felix")

            Spacer(modifier = Modifier.height(36.dp))

        }
        PopularSongsSection(
            songs = popularSongs,
            onSongClick = { song -> /* Handle track audio stream play trigger */ },
            onSeeAllClick = { /* Navigate to complete song catalog view */ },
            modifier = Modifier.padding(start = 24.dp) // Keeps header text perfectly flush
        )

        Spacer(modifier = Modifier.height(36.dp))

        PopularArtistsSection(
            artists = popularArtists,
            onArtistClick = { artist -> /* Navigate to artist details stream page */ },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(36.dp))

        NewSongsSection(songs = newSongs, onSongClick = {})
        Spacer(modifier = Modifier.height(40.dp))

        CategoriesSection(categories = categories, onCategoryClick = {})
        Spacer(modifier = Modifier.height(40.dp))
    }
}




