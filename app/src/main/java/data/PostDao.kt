package com.liceo.mysocial.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface PostDao {

    // TODO 2: Query newest posts first
    @Query("SELECT * FROM posts ORDER BY created_at DESC")
    fun observeAll(): Flow<List<Post>>

    // TODO 3: Insert new post
    @Insert
    suspend fun insert(post: Post): Long

    // TODO 4: Update existing post
    @Update
    suspend fun update(post: Post)

    // TODO 5: Delete post
    @Delete
    suspend fun delete(post: Post)
}