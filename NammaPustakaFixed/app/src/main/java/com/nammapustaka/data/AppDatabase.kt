package com.nammapustaka.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverter
import androidx.room.TypeConverters
import com.nammapustaka.data.dao.BookDao
import com.nammapustaka.data.dao.ReviewDao
import com.nammapustaka.data.dao.StudentDao
import com.nammapustaka.data.dao.TransactionDao
import com.nammapustaka.data.entity.*

class Converters {
    @TypeConverter
    fun fromBookCategory(value: BookCategory): String = value.name

    @TypeConverter
    fun toBookCategory(value: String): BookCategory = BookCategory.valueOf(value)
}

@Database(
    entities = [Book::class, Student::class, Transaction::class, Review::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {

    abstract fun bookDao(): BookDao
    abstract fun studentDao(): StudentDao
    abstract fun transactionDao(): TransactionDao
    abstract fun reviewDao(): ReviewDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "namma_pustaka_db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
