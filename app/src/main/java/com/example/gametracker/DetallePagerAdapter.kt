package com.example.gametracker

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

// adaptador p ara gestionar y mostrar los fragmentos en cada pestaña del viewpager
class DetallePagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {
    // van a ser 3
    override fun getItemCount(): Int {
        return 3
    }
    // se crea y se devuelve el fragmento correspondiente segin la posicion de la pestaña
    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> GeneralFragment()
            1 -> OfertasFragment()
            2 -> GestionFragment()
            else -> GeneralFragment()
        }
    }
}