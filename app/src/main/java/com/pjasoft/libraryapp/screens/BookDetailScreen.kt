package com.pjasoft.libraryapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.pjasoft.libraryapp.models.books
import com.pjasoft.libraryapp.ui.theme.LibraryAppTheme

@Composable
fun BookDetailScreen(
    innerPadding: PaddingValues,
    bookId: Int
) {
    val book = books.firstOrNull { b -> b.id == bookId }
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .clip(
                    RoundedCornerShape(
                        bottomStart = 20.dp,
                        bottomEnd = 20.dp
                    )
                )
                .background(MaterialTheme.colorScheme.tertiary)
                .fillMaxWidth()
                .height(400.dp)
        ) {
            AsyncImage(
                model = book?.image,
                contentDescription = book?.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .padding(horizontal = 40.dp, vertical = 40.dp)
                    .clip(RoundedCornerShape(12.dp))
            )

            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = book?.title ?: "Sin título",
                    color = Color.White,
                    fontSize = 20.sp
                )
                Text(
                    text = book?.author ?: "",
                    color = Color.White
                )
            }
        }
    }
}

@Preview
@Composable
fun BookDetailScreenPreview() {
    LibraryAppTheme {
        BookDetailScreen(
            innerPadding = PaddingValues(0.dp),
            bookId = 1
        )
    }
}