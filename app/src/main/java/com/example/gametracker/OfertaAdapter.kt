package com.example.gametracker

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.gametracker.databinding.ItemOfertaBinding

// adaptador para listar las tiendas y descuentos disponibles en la pestana ofertas
class OfertaAdapter : RecyclerView.Adapter<OfertaAdapter.OfertaViewHolder>() {

    private val listaOfertas = mutableListOf<OfertaConNombreTienda>()

    // actualiza el listado de tiendas en el recyclerview
    fun actualizarLista(nuevaLista: List<OfertaConNombreTienda>) {
        listaOfertas.clear()
        listaOfertas.addAll(nuevaLista)
        notifyDataSetChanged()
    }

    class OfertaViewHolder(val binding: ItemOfertaBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OfertaViewHolder {
        val binding = ItemOfertaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return OfertaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: OfertaViewHolder, position: Int) {
        val oferta = listaOfertas[position]
        holder.binding.tvNombreTienda.text = oferta.nombreTienda
        holder.binding.tvDescuentoTienda.text = "-${oferta.descuentoPorcentaje}%"
        holder.binding.tvPrecioTienda.text = "${oferta.precioOferta} €"
    }

    override fun getItemCount(): Int = listaOfertas.size
}