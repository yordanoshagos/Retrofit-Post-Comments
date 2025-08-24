package com.pulseshift.recyclerview.ui

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.pulseshift.recyclerview.R
import com.pulseshift.recyclerview.databinding.ActivityViewPostBinding
import com.pulseshift.recyclerview.viewmodel.PostsViewModel

class ViewPostActivity : AppCompatActivity() {
    var postId = 0
    val postViewModel: PostsViewModel by viewModels()
    lateinit var binding: ActivityViewPostBinding
    lateinit var commentsAdapter: CommentsRvAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityViewPostBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(R.layout.activity_view_post)
        setContentView(binding.root)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        if (intent.extras != null) {
            postId = intent.extras!!.getInt("POST_ID")
        }


        val rvComments = findViewById<RecyclerView>(R.id.rvComments)
        commentsAdapter = CommentsRvAdapter(listOf())
        rvComments.adapter = commentsAdapter
        rvComments.layoutManager = LinearLayoutManager(this)
    }

    override fun onResume() {
        super.onResume()
        postViewModel.fetchPostById(postId)
        postViewModel.postLiveData.observe(this, { post ->
            binding.tvPostTitle.text = post.title
            binding.tvPostBody.text = post.body

        })
    }
}


