package campalans.m8.retrofitjc


// Retrofit + Gson el converteixen automàticament en un objecte Placehold.
// Això es diu "deserialització" (de JSON → objecte Kotlin).

data class Placehold(
    val userId: Int,
    val id: Int? = null,

    val title: String,
    val body: String
)