package com.apptest.expenses.viewmodel

import androidx.lifecycle.ViewModel
import com.apptest.expenses.data.ExpenseDao
import com.apptest.expenses.model.Expense
import java.time.temporal.TemporalAmount
import androidx.lifecycle.viewModelScope
import androidx.room.util.splitToIntList
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import com.apptest.expenses.repository.ExpenseRepository
class ExpenseViewModel (private val repository: ExpenseRepository) : ViewModel() {

//    val allExpenses: Flow<List<Expense>> = dao.getAllExpenses()

//    fun addExpense(title:String, amount: Double, category: String){
//        viewModelScope.launch {
//            val newExpense = Expense(
//                title = title,
//                amount = amount ,
//                category = category,
//                date = System.currentTimeMillis()
//            )
//            dao.insertExpense(newExpense)
//        }
//    }
//
//    fun updateExpense(expense: Expense){
//        viewModelScope.launch {
//            dao.updateExpense(expense)
//        }
//    }
//
//    fun deleteExpense (expense: Expense){
//        viewModelScope.launch {
//            dao.deleteExpense(expense)
//        }
//    }
val allExpenses = repository.allExpenses

    fun insert(expense: Expense) = viewModelScope.launch {
        repository.insert(expense)
    }

    fun update(expense: Expense) = viewModelScope.launch {
        repository.update(expense)
    }

    fun delete(expense: Expense) = viewModelScope.launch {
        repository.delete(expense)
    }
}