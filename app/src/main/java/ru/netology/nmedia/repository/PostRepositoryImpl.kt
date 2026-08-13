package ru.netology.nmedia.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import ru.netology.nmedia.dto.Post

class PostRepositoryImpl : PostRepository {
    private var postList = listOf(
        Post(
            id = 1,
            author = "Нетология. Университет интернет-профессий будущего",
            content = "Привет, это новая Нетология! Когда-то Нетология  начиналась с интенсивов по онлайн-маркетингу. Затем появились курсы по дизайну, разработке, аналитике  и управлению. Мы растём сами и помогаем расти студентам: от новичков до уверенных профессионалов. Но самое важное остаётся с нами: мы верим, что в каждом уже есть сила, которая заставляет хотеть больше, целиться выше, бежать быстрее. Наша миссия — помочь встать на путь роста и начать цепочку перемен. http://netolo.by/fyb",
            video = "https://rutube.ru/video/5a8403f5f3cbbd0196c69bfd53c3a765/",
            published = "21 мая в 18:36",
            likes = 999_998,
            likedByMe = true,
            shares = 1298,
            views = 19_299_999
        ),
        Post(
            id = 2,
            author = "Нетология. Университет интернет-профессий будущего",
            content = "Привет, это новая Нетология! Когда-то Нетология  начиналась с интенсивов по онлайн-маркетингу. Затем появились курсы по дизайну, разработке, аналитике  и управлению. Мы растём сами и помогаем расти студентам: от новичков до уверенных профессионалов. Но самое важное остаётся с нами: мы верим, что в каждом уже есть сила, которая заставляет хотеть больше, целиться выше, бежать быстрее. Наша миссия — помочь встать на путь роста и начать цепочку перемен. http://netolo.by/fyb",
            published = "24 мая в 07:22",
            likes = 999,
            likedByMe = true,
            shares = 198,
            views = 2_999
        ),
        Post(
            id = 3,
            author = "Нетология. Университет интернет-профессий будущего",
            content = "Привет, это новая Нетология! Когда-то Нетология  начиналась с интенсивов по онлайн-маркетингу. Затем появились курсы по дизайну, разработке, аналитике  и управлению. Мы растём сами и помогаем расти студентам: от новичков до уверенных профессионалов. Но самое важное остаётся с нами: мы верим, что в каждом уже есть сила, которая заставляет хотеть больше, целиться выше, бежать быстрее. Наша миссия — помочь встать на путь роста и начать цепочку перемен. http://netolo.by/fyb",
            published = "11 июня в 12:42",
            likes = 77,
            likedByMe = true,
            shares = 8000,
            views = 21_314
        ),
        Post(
            id = 4,
            author = "Нетология. Университет интернет-профессий будущего",
            content = "Привет, это новая Нетология! Когда-то Нетология  начиналась с интенсивов по онлайн-маркетингу. Затем появились курсы по дизайну, разработке, аналитике  и управлению. Мы растём сами и помогаем расти студентам: от новичков до уверенных профессионалов. Но самое важное остаётся с нами: мы верим, что в каждом уже есть сила, которая заставляет хотеть больше, целиться выше, бежать быстрее. Наша миссия — помочь встать на путь роста и начать цепочку перемен. http://netolo.by/fyb",
            video = "https://rutube.ru/video/46dddf1531647a90fd428a11d9463cdb/",
            published = "11 июня в 12:42",
            likes = 88,
            likedByMe = true,
            shares = 8000,
            views = 21_314
        ),
        Post(
            id = 5,
            author = "Нетология. Университет интернет-профессий будущего",
            content = "Привет, это новая Нетология! Когда-то Нетология  начиналась с интенсивов по онлайн-маркетингу. Затем появились курсы по дизайну, разработке, аналитике  и управлению. Мы растём сами и помогаем расти студентам: от новичков до уверенных профессионалов. Но самое важное остаётся с нами: мы верим, что в каждом уже есть сила, которая заставляет хотеть больше, целиться выше, бежать быстрее. Наша миссия — помочь встать на путь роста и начать цепочку перемен. http://netolo.by/fyb",
            published = "11 июня в 12:42",
            likes = 99,
            likedByMe = true,
            shares = 8000,
            views = 21_314
        )
    )
    private val data = MutableLiveData(postList)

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
            val maxId = postList.maxOfOrNull { it.id }?.inc() ?: 1L
            postList = listOf(post.copy(id = maxId, author = "Me", published = "Now")) + postList // Добавляем пост в начало нашего списка
        }
        else {
            postList = postList.map {
                if (it.id != post.id) it else it.copy(content = post.content)
            }
        }
        data.value = postList
    }
}
