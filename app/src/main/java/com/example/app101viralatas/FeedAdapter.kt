package com.example.app101viralatas

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class FeedAdapter(
    private val context: Context,
    private val imagens: List<Int>,
    private val links: List<String>
) : RecyclerView.Adapter<FeedAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgPost: ImageView = view.findViewById(R.id.imgPost)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_feed, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = imagens.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val imagem = imagens[position]
        val link = links[position]

        Glide.with(context).clear(holder.imgPost)

        Glide.with(context)
            .load(imagem)
            .centerCrop()
            .into(holder.imgPost)

        holder.imgPost.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(link))
            context.startActivity(intent)
        }
    }
}