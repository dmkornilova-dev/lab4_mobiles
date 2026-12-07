package com.example.lab4.dataBase

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.lab4.data.Faculty
import com.example.lab4.data.Group
import com.example.lab4.data.Student

@Database(
    entities = [Faculty::class,
    Group::class,
    Student::class],

    version = 1,
    exportSchema = false
)

@TypeConverters(ListTypeConverters::class)


abstract class ListDatabase: RoomDatabase() {
    abstract fun listDAO(): ListDAO

    companion object {
        @Volatile
        private var INSTANCE: ListDatabase? = null

        fun getDatabase(context: Context): ListDatabase {
            return INSTANCE ?: synchronized(this) {
                buildDatabase(context).also { INSTANCE = it }
            }
        }

//
//        val MIGRATION_2_3 = object : Migration(2, 3) {
//            override fun migrate(database: SupportSQLiteDatabase)
//        }
//
        private fun buildDatabase(context: Context) = Room.databaseBuilder(
            context,
            ListDatabase::class.java,
            "List_database"
        )
            .fallbackToDestructiveMigration(false)
//            .addMigrations(MIGRATION_2_3)
            .build()

    }
}