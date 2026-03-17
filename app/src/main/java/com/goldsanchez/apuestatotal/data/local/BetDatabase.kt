package com.goldsanchez.apuestatotal.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [BetEntity::class], version = 1, exportSchema = false)
abstract class BetDatabase : RoomDatabase() {
    abstract val betDao: BetDao
}
