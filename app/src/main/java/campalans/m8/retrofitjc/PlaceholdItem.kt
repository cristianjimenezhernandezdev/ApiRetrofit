package campalans.m8.retrofitjc

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import campalans.m8.retrofitjc.ui.theme.RetrofitJCTheme


fun LazyListScope.PlaceholdItem(post: Placehold) {
    // Cada crida a item, un element dins del LazyColumn
    item {

        Text(
            text = post.title,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .padding(top = 8.dp)
        )

        Text(
            text = post.body,
            fontSize = 14.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp)
        )

        Text(
            text = "ID: ${post.id ?: "N/A"}",
            fontSize = 12.sp,
            color = Color.Gray,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .padding(bottom = 8.dp)
        )

        HorizontalDivider()
    }
}


@Preview(showBackground = true)
@Composable
fun PlaceholdItemPreview() {
    RetrofitJCTheme {
        LazyColumn {
            PlaceholdItem(
                post = Placehold(
                    userId = 1,
                    id = 1,
                    title = "Titol",
                    body = "post en si."
                )
            )
        }
    }
}
