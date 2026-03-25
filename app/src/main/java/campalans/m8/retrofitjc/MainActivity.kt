package campalans.m8.retrofitjc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import campalans.m8.retrofitjc.ui.theme.RetrofitJCTheme
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory



class MainActivity : ComponentActivity() {


    // "lazy" = no es crea fins que algú el necessita per primera vegada

    private val retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(Constants.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())  // Convertidor JSON a Kotlin
            .build()
    }


    private val service by lazy {
        retrofit.create(DeviceService::class.java)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {

            RetrofitJCTheme {


                var posts by remember { mutableStateOf(listOf<Placehold>()) }


                var selectedPost by remember { mutableStateOf<Placehold?>(null) }


                var statusMessage by remember { mutableStateOf("") }


                var searchId by remember { mutableStateOf("") }


                var newTitle by remember { mutableStateOf("") }


                var newBody by remember { mutableStateOf("") }


                var deleteId by remember { mutableStateOf("") }



                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    // Cridem MainView passant-li TOTES les dades i els callbacks

                    MainView(
                        modifier = Modifier.padding(innerPadding),
                        posts = posts,
                        selectedPost = selectedPost,
                        statusMessage = statusMessage,
                        searchId = searchId,
                        onSearchIdChange = { searchId = it },
                        newTitle = newTitle,
                        onNewTitleChange = { newTitle = it },
                        newBody = newBody,
                        onNewBodyChange = { newBody = it },
                        deleteId = deleteId,
                        onDeleteIdChange = { deleteId = it },


                        onLoadAll = {
                            lifecycleScope.launch {
                                try {
                                    statusMessage = "Carregant tots els posts..."
                                    selectedPost = null     // Netegem el post seleccionat
                                    val response = service.getAllPosts()
                                    if (response.isSuccessful) {
                                        // response.body() treu les dades de dins el Response

                                        posts = response.body() ?: emptyList()
                                        statusMessage = "${posts.size} posts carregats (Si no veus un creat o veus un eliminat, és normal és fake)"
                                    } else {
                                        // response.code() retorna el codi HTTP
                                        statusMessage = "Error: ${response.code()}"
                                    }
                                } catch (e: Exception) {
                                    // Si falla la connexió
                                    statusMessage = "Error: ${e.message}"
                                }
                            }
                        },

                        onLoadById = {
                            val id = searchId.toIntOrNull()
                            if (id != null) {
                                lifecycleScope.launch {
                                    try {
                                        statusMessage = "Buscant post #$id..."
                                        val response = service.getPostById(id)
                                        if (response.isSuccessful) {
                                            selectedPost = response.body()
                                            statusMessage = "Post #$id trobat (Si l'havies eliminat, és normal era fake)"
                                        } else {
                                            statusMessage = "Error: ${response.code()}"
                                            selectedPost = null
                                        }
                                    } catch (e: Exception) {
                                        statusMessage = "Error: ${e.message} (si és un que havies creat nou, no et surtirà, es fake)"
                                        selectedPost = null
                                    }
                                }
                            } else {
                                statusMessage = "Introdueix un ID vàlid"
                            }
                        },


                        onCreatePost = {
                            if (newTitle.isNotBlank() && newBody.isNotBlank()) {
                                lifecycleScope.launch {
                                    try {
                                        statusMessage = "Creant post..."
                                        // Creem l'objecte
                                        val post = Placehold(
                                            userId = 1,
                                            title = newTitle,
                                            body = newBody
                                        )

                                        val response = service.addPost(post)
                                        if (response.isSuccessful) {
                                            val created = response.body()
                                            statusMessage = "Post creat amb ID: ${created?.id} (Ojo! Es Fake)"
                                        } else {
                                            statusMessage = "Error: ${response.code()}"
                                        }
                                        // Netejem els camps després de crear
                                        newTitle = ""
                                        newBody = ""
                                    } catch (e: Exception) {
                                        statusMessage = "Error: ${e.message}"
                                    }
                                }
                            } else {
                                statusMessage = "Omple el títol i el cos"
                            }
                        },

                        // =============================================
                        // 🗑️ PUNT 4: ELIMINAR UN POST
                        // =============================================
                        // 1. Convertim el text a número
                        // 2. Fem DELETE a l'API amb l'ID
                        // 3. Si va bé → mostrem confirmació
                        // NOTA: JSONPlaceholder és fake! El post NO s'elimina realment.
                        onDeletePost = {
                            val id = deleteId.toIntOrNull()
                            if (id != null) {
                                lifecycleScope.launch {
                                    try {
                                        statusMessage = "Eliminant post #$id..."
                                        val response = service.deletePost(id)
                                        if (response.isSuccessful) {
                                            statusMessage = "Post #$id eliminat correctament (Ojo! Es Fake)"
                                        } else {
                                            statusMessage = "Error: ${response.code()}"
                                        }
                                        deleteId = ""   // Netejem el camp
                                    } catch (e: Exception) {
                                        statusMessage = "Error: ${e.message}"
                                    }
                                }
                            } else {
                                statusMessage = "Introdueix un ID vàlid per eliminar"
                            }
                        }
                    )
                }
            }
        }
    }
}
