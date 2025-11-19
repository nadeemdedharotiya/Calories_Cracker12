package com.example.caloriescracker.viewmodel



import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.caloriescracker.data.CaloriesDatabase
import com.example.caloriescracker.data.FoodEntry
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CaloriesViewModel(application: Application) : AndroidViewModel(application) {

    private val foodDao = CaloriesDatabase.getDatabase(application).foodDao()

    // All food entries as StateFlow for Compose
    val foodEntries: StateFlow<List<FoodEntry>> =
        foodDao.getAllFoodEntries()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Add a new eaten food
    fun addFood(name: String, calories: Int) {
        viewModelScope.launch {
            foodDao.insertFood(FoodEntry(name = name, calories = calories))
        }
    }

    // Clear table (for testing)
    fun clearAll() {
        viewModelScope.launch {
            foodDao.clearAll()
        }
    }
}
