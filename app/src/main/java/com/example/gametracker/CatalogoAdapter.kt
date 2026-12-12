package com.example.gametracker

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.gametracker.databinding.ItemCatalogoBinding
import com.example.gametracker.network.OfertaApi

class CatalogoAdapter(
    private val alPulsarJuego: (OfertaApi) -> Unit
) : RecyclerView.Adapter<CatalogoAdapter.CatalogoViewHolder>() {
    private val listaJuegos = mutableListOf<OfertaApi>()

    // actualiza la lista de juegos del adaptador
    fun actualizarLista(nuevaLista: List<OfertaApi>) {
        listaJuegos.clear()
        listaJuegos.addAll(nuevaLista)
        notifyDataSetChanged()
    }

    class CatalogoViewHolder(val binding: ItemCatalogoBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CatalogoViewHolder {
        // se infla el layout del item del catalogo
        val binding = ItemCatalogoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CatalogoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CatalogoViewHolder, position: Int) {
        // obtenemos el juego de la posicion actual
        val juego = listaJuegos[position]

        // asignamos los datos a las vistas del item
        holder.binding.tvTituloCatalogo.text = juego.title
        holder.binding.ivPortadaCatalogo.load(juego.thumb)

        // tachamos el precio original
        holder.binding.tvPrecioOriginal.paintFlags = holder.binding.tvPrecioOriginal.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
        holder.binding.tvPrecioOriginal.text = "${juego.normalPrice} €"
        holder.binding.tvPrecioRebajado.text = "${juego.salePrice} €"

        // abrimos el detalle al pulsar sobre la celda del juego
        holder.binding.root.setOnClickListener {
            alPulsarJuego(juego)
        }
    }

    override fun getItemCount(): Int = listaJuegos.size
}