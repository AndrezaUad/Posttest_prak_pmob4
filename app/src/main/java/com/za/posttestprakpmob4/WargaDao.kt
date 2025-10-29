package com.za.posttestprakpmob4

import androidx.room.*

@Dao
interface WargaDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun insert(warga: Warga)

    @Query("DELETE FROM warga")
    fun deleteAll()

    @Query("SELECT * FROM warga ORDER BY id ASC")
    fun getAllWargaList(): List<Warga>
}
