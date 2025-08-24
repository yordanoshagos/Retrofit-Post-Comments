package com.pulseshift.recyclerview.repository

import com.pulseshift.recyclerview.api.ApiClient
import com.pulseshift.recyclerview.api.ApiInterface
import com.pulseshift.recyclerview.model.Post
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Response

class PostsRepository {
    val retrofit = ApiClient.buildApiClient(ApiInterface::class.java)

    suspend fun fetchPosts(): Response<List<Post>>{
        return withContext(Dispatchers.IO){
            retrofit.getPosts()
        }
    }

    suspend fun fetchPostById(postId: Int): Response<Post>{
        return withContext(Dispatchers.IO){
            retrofit.getPostById(postId)
        }
    }

}