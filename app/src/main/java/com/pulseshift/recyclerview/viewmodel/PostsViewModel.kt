package com.pulseshift.recyclerview.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pulseshift.recyclerview.model.Post
import com.pulseshift.recyclerview.repository.PostsRepository
import kotlinx.coroutines.launch

class PostsViewModel: ViewModel() {
    val postsLiveData = MutableLiveData<List<Post>>()
    val errorLiveData = MutableLiveData<String>()
    val postsRepository = PostsRepository()
    val postLiveData = MutableLiveData<Post>()

    fun fetchPosts(){
        viewModelScope.launch {
            val response = postsRepository.fetchPosts()
            if(response.isSuccessful){
                postsLiveData.postValue(response.body())
                }
            else{
                errorLiveData.postValue(response.errorBody()?.string())

            }
        }
    }

    fun fetchPostById(postId: Int){
        viewModelScope.launch {
            val response = postsRepository.fetchPostById(postId)
            if(response.isSuccessful){
                postLiveData.postValue(response.body())
            }
            else{
                errorLiveData.postValue(response.errorBody()?.string())
            }

        }
    }

}