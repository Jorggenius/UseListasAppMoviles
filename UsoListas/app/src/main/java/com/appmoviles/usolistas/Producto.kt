package com.example.usolistas

import androidx.annotation.DrawableRes
import com.appmoviles.usolistas.R
enum class TipoProducto(
    val texto: String,
    @DrawableRes val imagenRes: Int
) {
    TECNOLOGIA("Tecnología", R.drawable.tecnologia),
    ROPA("Ropa", R.drawable.ropa),
    ALIMENTOS("Alimentos", R.drawable.alimentos),
    HOGAR("Hogar", R.drawable.hogar)
}

data class Producto(
    val nombre: String,
    val precio: Double,
    val tipo: TipoProducto
)