package com.pjasoft.libraryapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.pjasoft.libraryapp.models.books
import com.pjasoft.libraryapp.screens.components.Header
import com.pjasoft.libraryapp.screens.components.PopularBook
import com.pjasoft.libraryapp.ui.theme.LibraryAppTheme
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun BooksScreen(
    innerPadding: PaddingValues,
    navController: NavController
){
    val colors = MaterialTheme.colorScheme

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
    ) {
        // Header
        item {
            Header(innerPadding, colors)
        }

        // Libros Populares en LazyRow
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Text(
                    text = "Libros Populares",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(bottom = 10.dp)
                )
                LazyRow(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(books) { book ->
                        PopularBook(
                            book = book,
                            onClick = {
                                navController.navigate("books/${book.id}")
                            }
                        )
                    }
                }
            }
        }

        // Lista vertical de libros
        items(books) { book ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .clickable { navController.navigate("books/${book.id}") },
                shape = RoundedCornerShape(10.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = book.title,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = book.author,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun HomeScreenPreview(){
    LibraryAppTheme {
        BooksScreen(
            innerPadding = PaddingValues(10.dp),
            navController = rememberNavController()
        )
    }
}