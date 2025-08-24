package com.pulseshift.recyclerview.api

import com.pulseshift.recyclerview.model.Comment
import com.pulseshift.recyclerview.model.Post
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiInterface {
    @GET("/posts")
    suspend fun getPosts(): Response<List<Post>>
    @GET("/posts/{postId}")
    suspend fun getPostById(@Path("postId") postId: Int): Response<Post>

    @GET("/users/{userId}")
    fun getUserById(@Path("userId") userId: Int): Call<Post>
    @GET("/posts/{postId}/comments")
    fun getComments(@Path("postId") postId: Int): Call<List<Comment>>




}