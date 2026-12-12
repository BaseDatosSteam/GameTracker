package com.example.gametracker

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.gametracker.databinding.ItemWishlistBinding
import com.example.gametracker.model.JuegoFavorito

// adaptador para mostrar los juegos guardados en la wishlist local
class WishlistAdapter(
    private val alPulsarJuego: (JuegoFavorito) -> Unit
) : RecyclerView.Adapter<WishlistAdapter.WishlistViewHolder>() {

    private val listaFavoritos = mutableListOf<JuegoFavorito>()

    // actualiza los elementos mostrados en el recyclerview
    fun actualizarLista(nuevaLista: List<JuegoFavorito>) {
        listaFavoritos.clear()
        listaFavoritos.addAll(nuevaLista)
        notifyDataSetChanged()
    }

    // devuelve el elemento en una posicion concreta para el borrado por deslizamiento
    fun obtenerJuegoEnPosicion(posicion: Int): JuegoFavorito {
        return listaFavoritos[posicion]
    }

    class WishlistViewHolder(val binding: ItemWishlistBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WishlistViewHolder {
        val binding = ItemWishlistBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return WishlistViewHolder(binding)
    }

    override fun onBindViewHolder(holder: WishlistViewHolder, position: Int) {
        val juego = listaFavoritos[position]
        holder.binding.tvTituloWishlist.text = juego.titulo
        holder.binding.ivPortadaWishlist.load(juego.imagenUrl)

        holder.binding.root.setOnClickListener {
            alPulsarJuego(juego)
        }
    }

    override fun getItemCount(): Int = listaFavoritos.size
}