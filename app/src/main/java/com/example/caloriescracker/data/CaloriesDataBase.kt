package com.example.caloriescracker.data



import android.content.Context
import androidx.room.*
import kotlinx.coroutines.flow.Flow

// 1) Entity: one eaten-food record
@Entity(tableName = "food_entries")
data class FoodEntry(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val calories: Int,
    val timestamp: Long = System.currentTimeMillis()
)

// 2) DAO: functions to access the table
@Dao
interface FoodDao {

    @Query("SELECT * FROM food_entries ORDER BY timestamp DESC")
    fun getAllFoodEntries(): Flow<List<FoodEntry>>

    @Insert
    suspend fun insertFood(food: FoodEntry)

    @Query("DELETE FROM food_entries")
    suspend fun clearAll()
}

// 3) Database class
@Database(entities = [FoodEntry::class], version = 1, exportSchema = false)
abstract class CaloriesDatabase : RoomDatabase() {

    abstract fun foodDao(): FoodDao

    companion object {
        @Volatile
        private var INSTANCE: CaloriesDatabase? = null

        fun getDatabase(context: Context): CaloriesDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    CaloriesDatabase::class.java,
                    "calories_cracker_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
