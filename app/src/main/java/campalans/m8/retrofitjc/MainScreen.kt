package campalans.m8.retrofitjc

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Aquest composable pinta el que es veu:
//   - Títol de l'app
//   - Botó per carregar tots els posts       (PUNT 1)
//   - Camp + botó per buscar per ID          (PUNT 2)
//   - Camps + botó per crear un post nou     (PUNT 3)
//   - Camp + botó per eliminar un post       (PUNT 4)
//   - Missatge d'estat (resultats / errors)
//   - Post seleccionat (si s'ha buscat un per ID)
//   - Llista de tots els posts amb PlaceholdItem
//
// TOT està dins d'un sol LazyColumn:
//   - LazyColumn = llista eficient que només pinta el que es veu per pantalla




@Composable
fun MainView(
    modifier: Modifier = Modifier,
    posts: List<Placehold>,             // Llista de tots els posts carregats
    selectedPost: Placehold?,           // El post buscat per ID (null si no n'hi ha)
    statusMessage: String,              // Missatge d'estat ("Carregant...", "Error...", etc.)
    searchId: String,                   // Valor del camp de text "ID" per buscar
    onSearchIdChange: (String) -> Unit, // Callback: quan l'usuari escriu al camp ID
    newTitle: String,                   // Valor del camp "Títol" per crear
    onNewTitleChange: (String) -> Unit, // Callback: quan l'usuari escriu al camp Títol
    newBody: String,                    // Valor del camp "Cos" per crear
    onNewBodyChange: (String) -> Unit,  // Callback: quan l'usuari escriu al camp Cos
    deleteId: String,                   // Valor del camp "ID a eliminar"
    onDeleteIdChange: (String) -> Unit, // Callback: quan l'usuari escriu al camp eliminar
    onLoadAll: () -> Unit,              // Callback: quan toca el botó "Carregar tots"
    onLoadById: () -> Unit,             // Callback: quan toca el botó "Buscar"
    onCreatePost: () -> Unit,           // Callback: quan toca el botó "Crear post"
    onDeletePost: () -> Unit            // Callback: quan toca el botó "Eliminar"
) {

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // ── TÍTOL DE L'APP ──
        item {
            Text(
                text = "JSONPlaceholder Posts",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(12.dp))
        }

        item {
            Button(
                onClick = onLoadAll,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Carregar tots els posts")
            }
            Spacer(modifier = Modifier.height(12.dp))
        }


        item {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {

                OutlinedTextField(
                    value = searchId,
                    onValueChange = onSearchIdChange,
                    label = { Text("ID") },
                    modifier = Modifier.weight(1f),
                    singleLine = true
                )
                Spacer(modifier = Modifier.width(8.dp))

                Button(onClick = onLoadById) {
                    Text("Buscar")
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }

        item {
            Text("Crear post", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(4.dp))
            // Camp per al títol del nou post
            OutlinedTextField(
                value = newTitle,
                onValueChange = onNewTitleChange,
                label = { Text("Títol") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(4.dp))

            OutlinedTextField(
                value = newBody,
                onValueChange = onNewBodyChange,
                label = { Text("Cos") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = false,
                maxLines = 3
            )
            Spacer(modifier = Modifier.height(4.dp))

            Button(
                onClick = onCreatePost,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Crear post")
            }
            Spacer(modifier = Modifier.height(12.dp))
        }

        item {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {

                OutlinedTextField(
                    value = deleteId,
                    onValueChange = onDeleteIdChange,
                    label = { Text("ID a eliminar") },
                    modifier = Modifier.weight(1f),
                    singleLine = true
                )
                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = onDeletePost,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text("Eliminar")
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
        }


        if (statusMessage.isNotEmpty()) {
            item {
                Text(
                    text = statusMessage,
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }


        if (selectedPost != null) {
            item {
                Text("Post seleccionat:", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }

            PlaceholdItem(post = selectedPost)
            item {
                HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
            }
        }


        // Recorrem tots els posts i per cadascun cridem PlaceholdItem

        posts.forEach { post ->
            this@LazyColumn.PlaceholdItem(post = post)
        }
    }
}
