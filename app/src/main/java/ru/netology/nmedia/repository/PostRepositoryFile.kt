package ru.netology.nmedia.repository

import android.content.Context
import androidx.core.content.edit
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import ru.netology.nmedia.dto.Post

class PostRepositoryFile (private val context: Context) : PostRepository {
    private var nextId = 1L
    private var postList = emptyList<Post>()
        set (value ){
            field = value
            sync()
        }
    private val data = MutableLiveData(postList)

    init {
        val file = context.filesDir.resolve(FILENAME)
        if (file.exists()) {
            // если файл есть - читаем
            context.openFileInput(FILENAME).bufferedReader().use { str ->
                postList = gson.fromJson(str, type)
                nextId = (postList.maxOfOrNull { it.id } ?: 0) + 1
                data.value = postList
            }
        }
    }

    private fun sync() {
        context.openFileOutput(FILENAME, Context.MODE_PRIVATE)
            .bufferedWriter()
            .use {
                it.write(gson.toJson(postList))
            }
    }

    override fun getAll(): LiveData<List<Post>> = data
    override fun likeById(id: Long) {
        postList = postList.map {
            if (it.id != id) it else it.copy(likedByMe = !it.likedByMe, likes = if(it.likedByMe) it.likes - 1 else it.likes + 1)
        }
        data.value = postList
    }
    override fun shareById(id: Long) {
        postList = postList.map {
            if (it.id != id) it else it.copy(shares = it.shares + 1, views = it.views + 1)
        }
        data.value = postList
    }
    override fun removeById(id: Long) {
        postList = postList.filter { it.id != id} // фильтруемся всем постам, у которых id не совпадает
        data.value = postList
    }

    override fun save(post: Post) {
        if (post.id == 0L) {
            postList = listOf(post.copy(id = nextId++, author = "Me", published = "Now")) + postList // Добавляем пост в начало нашего списка
        }
        else {
            postList = postList.map {
                if (it.id != post.id) it else it.copy(content = post.content)
            }
        }
        data.value = postList
    }

    companion object {
        private const val FILENAME = "posts.json"

        private val gson = Gson()
        private val type = TypeToken.getParameterized(List::class.java, Post::class.java).type
    }
}
