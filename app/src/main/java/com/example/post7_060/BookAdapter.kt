package com.example.post7_060

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
class BookAdapter(
    private val books: List<Book>,
    private val onItemClick: (Book) -> Unit
) : RecyclerView.Adapter<BookAdapter.BookViewHolder>() {
    class BookViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val cardBook: CardView = itemView.findViewById(R.id.cardBook)
        val tvBookTitle: TextView = itemView.findViewById(R.id.tvBookTitle)
        val tvBookSubtitle: TextView = itemView.findViewById(R.id.tvBookSubtitle)
        val tvPublishedDate: TextView = itemView.findViewById(R.id.tvPublishedDate)
        val tvPages: TextView = itemView.findViewById(R.id.tvPages)
        val ivArrow: ImageView = itemView.findViewById(R.id.ivArrow)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_book, parent, false)
        return BookViewHolder(view)
    }
    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        val book = books[position]
        holder.tvBookTitle.text = "Harry Potter and the"
        holder.tvBookSubtitle.text = book.title.substringAfter("and the ")
        holder.tvPublishedDate.text = book.getFormattedDate()
        holder.tvPages.text = "${book.pages} pages"
        holder.cardBook.setOnClickListener {
            onItemClick(book)
        }
        holder.ivArrow.setOnClickListener {
            onItemClick(book)
        }
    }
    override fun getItemCount(): Int = books.size
    fun getBookAtPosition(position: Int): Book? {
        return if (position in 0 until books.size) {
            books[position]
        } else {
            null
        }
    }
}
