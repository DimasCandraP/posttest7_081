package com.dimas.posttest7_081

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.dimas.posttest7_081.databinding.ItemBookBinding

class BookAdapter(
    private var list: List<Book>,
    private val onClick: (Book) -> Unit
): RecyclerView.Adapter<BookAdapter.ViewHolder> () {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val binding = ItemBookBinding.inflate(
            LayoutInflater.from( parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        holder.bind(list[position])
    }

    override fun getItemCount(): Int {
        return list.size
    }

    inner class ViewHolder(val binding: ItemBookBinding)
        : RecyclerView.ViewHolder(binding.root) {
        fun bind(book: Book) {
            binding.apply{
                txtViewTitle.text = book.title
                txtViewCardDate.text = book.releaseDate
                imgViewCover.load(book.cover) {
                    crossfade(true)
                }


                root.setOnClickListener{
                    onClick(book)
                }
            }

        }

    }
}