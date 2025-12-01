package com.example.post7_060

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.post7_060.toolbar

//private val Unit.btnReadMore: Int
//private val Unit.rvOtherBooks: Int
//private val Unit.rvOtherBooks: Int
//private val Unit.tvDescription: Int
//private val Unit.tvDescription: Int
//private val Unit.tvDate: Int
//private val Unit.tvDate: Int
//private val Unit.tvDetailTitle: Int
//private val Unit.tvDetailTitle: Int
//private val Unit.tvHogwartsExpress: Int

private val Unit.toolbar: Int
    get() {
        TODO()
    }

class DetailActivity : AppCompatActivity() {
    private lateinit var tvBookTitle: TextView
    private lateinit var tvAuthor: TextView
    private lateinit var tvHogwartsExpress: TextView
    private lateinit var tvDetailTitle: TextView
    private lateinit var tvPublishedDate: TextView
    private lateinit var tvDate: TextView
    private lateinit var tvPages: TextView
    private lateinit var tvDescription: TextView
    private lateinit var rvOtherBooks: RecyclerView
    private lateinit var btnReadMore: Button
    private lateinit var btnAddToLibrary: Button
    private lateinit var currentBook: Book
    private lateinit var otherBooksAdapter: BookAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        setupToolbar()
        initViews()
        getBookDataFromIntent()
        setupOtherBooksRecyclerView()
        setupClickListeners()
    }
    private fun setupToolbar() {
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.apply {
            setDisplayHomeAsUpEnabled(true)
            setDisplayShowHomeEnabled(true)
            title = "Book Details"
        }
    }
    private fun initViews() {
        tvBookTitle = findViewById(R.id.tvBookTitle)
        tvAuthor = findViewById(R.id.tvAuthor)
        tvHogwartsExpress = findViewById(R.id.tvHogwartsExpress)
        tvDetailTitle = findViewById(R.id.tvDetailTitle)
        tvPublishedDate = findViewById(R.id.tvPublishedDate)
        tvDate = findViewById(R.id.tvDate)
        tvPages = findViewById(R.id.tvPages)
        tvDescription = findViewById(R.id.tvDescription)
        rvOtherBooks = findViewById(R.id.rvOtherBooks)
        btnReadMore = findViewById(R.id.btnReadMore)
        btnAddToLibrary = findViewById(R.id.btnAddToLibrary)
    }
    private fun getBookDataFromIntent() {
        val bookId = intent.getIntExtra("BOOK_ID", 1)
        currentBook = getBookById(bookId)
        displayBookData(currentBook)
    }
    private fun getBookById(id: Int): Book {
        return when (id) {
            1 -> Book(
                id = 1,
                title = "and the Philosopher's Stone",
                author = "J.K.ROWLING",
                publishedDate = "Jun 26, 1997",
                pages = 223,
                rating = 4.8f,
                description = "On his birthday, Harry Potter discovers that he is the son of two well-known wizards, from whom he has inherited magical powers. He must attend a famous school of magic and sorcery, where he establishes a friendship with two young men who will become his companions on his adventure. During his first year at Hogwarts, he discovers that a malevolent and powerful wizard named Voldemort is in search of a philosopher's stone that prolongs the life of its owner.",
                coverResId = R.drawable.harry_potter_cover,
                genre = "Fantasy"
            )
            2 -> Book(
                id = 2,
                title = "and the Chamber of Secrets",
                author = "J.K. Rowling",
                publishedDate = "Jul 2, 1998",
                pages = 251,
                rating = 4.7f,
                description = "Harry's second year at Hogwarts begins with a warning from a house-elf named Dobby.",
                coverResId = R.drawable.harry_potter_cover,
                genre = "Fantasy"
            )
            3 -> Book(
                id = 3,
                title = "and the Prisoner of Azkaban",
                author = "J.K. Rowling",
                publishedDate = "Jul 8, 1999",
                pages = 317,
                rating = 4.9f,
                description = "Harry's third year at Hogwarts involves an escaped prisoner and mysterious creatures.",
                coverResId = R.drawable.harry_potter_cover,
                genre = "Fantasy"
            )
            4 -> Book(
                id = 4,
                title = "and the Goblet of Fire",
                author = "J.K. Rowling",
                publishedDate = "Jul 8, 2000",
                pages = 636,
                rating = 4.6f,
                description = "Harry is unexpectedly entered into the Triwizard Tournament.",
                coverResId = R.drawable.harry_potter_cover,
                genre = "Fantasy"
            )
            else -> Book(
                id = id,
                title = "and the Sorcerer's Stone",
                author = "J.K. Rowling",
                publishedDate = "Jun 26, 1997",
                pages = 223,
                rating = 4.8f,
                description = "Harry Potter discovers he is a wizard and attends Hogwarts.",
                coverResId = R.drawable.harry_potter_cover,
                genre = "Fantasy"
            )
        }
    }
    private fun displayBookData(book: Book) {
        tvBookTitle.text = book.title
        tvAuthor.text = book.author
        tvHogwartsExpress.text = "HOGWARTS\nEXPRESS"
        tvDetailTitle.text = "Harry Potter ${book.title}"
        tvPublishedDate.text = "Harry Potter ${book.title}"
        tvDate.text = book.publishedDate
        tvPages.text = "Pages: ${book.pages}"
        tvDescription.text = book.description
    }
    private fun setupOtherBooksRecyclerView() {
        val otherBooks = listOf(
            Book(
                id = 2,
                title = "and the Chamber of Secrets",
                author = "J.K. Rowling",
                publishedDate = "Jul 2, 1998",
                pages = 251,
                rating = 4.7f,
                description = "Harry's second year at Hogwarts",
                coverResId = R.drawable.harry_potter_cover,
                genre = "Fantasy"),
            Book(
                id = 3,
                title = "and the Prisoner of Azkaban",
                author = "J.K. Rowling",
                publishedDate = "Jul 8, 1999",
                pages = 317,
                rating = 4.9f,
                description = "Harry's third year at Hogwarts",
                coverResId = R.drawable.harry_potter_cover,
                genre = "Fantasy"),
            Book(
                id = 4,
                title = "and the Goblet of Fire",
                author = "J.K. Rowling",
                publishedDate = "Jul 8, 2000",
                pages = 636,
                rating = 4.6f,
                description = "The Triwizard Tournament",
                coverResId = R.drawable.harry_potter_cover,
                genre = "Fantasy")
        )

        otherBooksAdapter = BookAdapter(otherBooks) { book ->
            navigateToBookDetail(book.id)
        }

        rvOtherBooks.layoutManager = LinearLayoutManager(this)
        rvOtherBooks.adapter = otherBooksAdapter
    }

    private fun setupClickListeners() {
        btnReadMore.setOnClickListener {
            handleReadMore()
        }

        btnAddToLibrary.setOnClickListener {
            handleAddToLibrary()
        }
    }

    private fun handleReadMore() {
        Toast.makeText(
            this,
            "Opening full content of ${currentBook.title}",
            Toast.LENGTH_SHORT
        ).show()

        // TODO: Implement read more functionality
    }
    private fun handleAddToLibrary() {
        Toast.makeText(
            this,
            "Added to library: Harry Potter ${currentBook.title}",
            Toast.LENGTH_SHORT
        ).show()

        // TODO: Implement library logic
    }
    private fun navigateToBookDetail(bookId: Int) {
        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra("BOOK_ID", bookId)
        startActivity(intent)
    }
    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}