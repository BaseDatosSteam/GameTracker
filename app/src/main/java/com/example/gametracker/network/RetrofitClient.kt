package com.example.gametracker.network

import android.util.Log
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// cliente singleton de retrofit para la conexion con la api
object RetrofitClient {
    private const val BASE_URL = "https://www.cheapshark.com/api/1.0/"


    // cliente http con cabecera descriptiva requerida por cheapshark, ayuda de ia no conecta
    // no conectaba intente solucionarlo pero acabe recurriendo a gemini
    private val clienteHttp = OkHttpClient.Builder()
        .addInterceptor { chain ->
            val peticion = chain.request().newBuilder()
                .removeHeader("User-Agent")
                .addHeader(
                    "User-Agent",
                    "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36"
                )
                .build()
            Log.d("CatalogoVM", "cabecera enviada: ${peticion.header("User-Agent")}")
            chain.proceed(peticion)
        }
        .build()

    // crea la instancia de la api solo cuando se usa por primera vez (lazy como en java)
    val api: ApiJuegos by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(clienteHttp)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiJuegos::class.java)
    }
}
