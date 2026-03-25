
import campalans.m8.retrofitjc.Constants
import campalans.m8.retrofitjc.Placehold
import retrofit2.Response
import retrofit2.http.*

interface DeviceService {


    // Retorna una Response que conté una LLISTA de posts
    @GET(Constants.POSTS_PATH)
    suspend fun getAllPosts(): Response<List<Placehold>>
    // @Path("id") agafa el valor del paràmetre i el posa on hi ha {id} a la URL
    // Retorna una Response amb UN SOL post
    @GET("${Constants.POSTS_PATH}/{id}")
    suspend fun getPostById(
        @Path("id") id: Int
    ): Response<Placehold>

    // @Body agafa l'objecte Placehold, el converteix a JSON i l'envia
    //   al cos de la petició HTTP
    // Retorna una Response amb el post creat (amb el nou ID assignat pel servidor)
    @POST(Constants.POSTS_PATH)
    suspend fun addPost(
        @Body post: Placehold
    ): Response<Placehold>

    // @Path("id") posa l'ID a la URL
    // Retorna Response<Unit> = resposta buida (només confirma que s'ha fet)
    // Unit en Kotlin és com "void" → no retorna cap dada, només "OK"
    @DELETE("${Constants.POSTS_PATH}/{id}")
    suspend fun deletePost(
        @Path("id") id: Int
    ): Response<Unit>
}