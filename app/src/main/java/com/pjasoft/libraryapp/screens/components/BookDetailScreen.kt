package com.pjasoft.libraryapp.screens.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.pjasoft.libraryapp.models.Book
import com.pjasoft.libraryapp.models.books
import com.pjasoft.libraryapp.screens.BooksScreen
import com.pjasoft.libraryapp.ui.theme.LibraryAppTheme


@Composable
fun BookDetailScreen(
    book: Book,
    onClick : () -> Unit //lambda
){
    val colors = MaterialTheme.colorScheme
    Column(
        modifier = Modifier
            .background(colors.background)
            .clickable{
                onClick()
            }
    ) {
        Box(
            modifier = Modifier
                .clip(
                    RoundedCornerShape(
                        bottomStart = 20.dp,
                        bottomEnd = 20.dp
                    )
                )
                .background(MaterialTheme.colorScheme.tertiary)
                .fillMaxWidth()
                .height(300.dp)
        ){
            AsyncImage(
                model = "https://m.media-amazon.com/images/I/81AFocW+J-L._AC_UF1000,1000_QL80_.jpg",
                contentDescription = book.title,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = book.title,
                    color = Color.White,
                    fontSize = 20.sp
                )

                Text(
                    text = book.author,
                    color = Color.White
                )
            }
        }
    }
}

@Preview
@Composable
fun BookDetailScreen(){
    LibraryAppTheme {
        BookDetailScreen(
            book = books[0],
            onClick = {  }
        )
    }
}