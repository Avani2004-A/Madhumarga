package com.example.madhumarga

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Entity(tableName = "hives")
data class Hive(
    val hiveId: String,
    val location: String,
    @PrimaryKey(autoGenerate = true) val id: Int = 0
)

@Dao
interface HiveDao {
    @Query("SELECT * FROM hives")
    suspend fun getAllHives(): List<Hive>

    @Insert
    suspend fun insertHive(hive: Hive)
}
