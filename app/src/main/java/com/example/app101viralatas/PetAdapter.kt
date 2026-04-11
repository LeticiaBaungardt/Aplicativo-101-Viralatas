package com.example.app101viralatas

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PetAdapter(
    private var pets: List<Pet>,
    private val onClick: (Pet) -> Unit
) : RecyclerView.Adapter<PetAdapter.PetViewHolder>() {

    // Representa UM card
    inner class PetViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.imgPet)
        val name: TextView = view.findViewById(R.id.tvName)
    }

    // Cria o layout do card
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PetViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pet, parent, false)
        return PetViewHolder(view)
    }

    // Preenche os dados no card
    override fun onBindViewHolder(holder: PetViewHolder, position: Int) {
        val pet = pets[position]

        holder.name.text = pet.name
        holder.img.setImageResource(pet.image)

        holder.itemView.setOnClickListener {
            onClick(pet)
        }
    }

    // Quantidade de itens
    override fun getItemCount(): Int = pets.size

    // Atualiza lista (USADO NOS FILTROS)
    fun updateList(newList: List<Pet>) {
        pets = newList
        notifyDataSetChanged()
    }
}