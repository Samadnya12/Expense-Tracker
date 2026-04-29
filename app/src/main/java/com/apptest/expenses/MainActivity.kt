//package com.apptest.expenses
//
//import android.app.AlertDialog
//import android.os.Bundle
//import android.widget.EditText
//import android.widget.LinearLayout
//import android.widget.Toast
//import androidx.activity.enableEdgeToEdge
//import androidx.activity.viewModels
//import androidx.appcompat.app.AppCompatActivity
//import androidx.core.view.ViewCompat
//import androidx.core.view.WindowInsetsCompat
//import androidx.lifecycle.asLiveData
//import androidx.recyclerview.widget.LinearLayoutManager
//import com.apptest.expenses.adapter.ExpenseAdapter
//import com.apptest.expenses.databinding.ActivityMainBinding
//import com.apptest.expenses.model.Expense
//import com.apptest.expenses.viewmodel.ExpenseViewModel
//import com.apptest.expenses.viewmodel.ExpenseViewModelFactory
//import com.apptest.expenses.data.ExpenseDatabase
//import androidx.activity.viewModels
//import androidx.lifecycle.lifecycleScope
//import kotlinx.coroutines.launch
//class MainActivity : AppCompatActivity() {
//
//    private lateinit var binding: ActivityMainBinding
//    private val database by lazy { ExpenseDatabase.getDatabase(this) }
//    private val viewModel: ExpenseViewModel by viewModels(){
//        ExpenseViewModelFactory(database.expenseDao())
//    }
//    private lateinit var expenseAdapter: ExpenseAdapter
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//
//        binding = ActivityMainBinding.inflate(layoutInflater)
//        setContentView(binding.root)
//
//        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
//
//        setupRecyclerView()
//        observeExpenses()
//        // Example for a specific button in your XML
//        binding.btnExit.setOnClickListener {
//            // Shows a confirmation before closing the app
//            AlertDialog.Builder(this)
//                .setTitle("Exit")
//                .setMessage("Do you want to close the app?")
//                .setPositiveButton("Yes") { _, _ -> finishAffinity() }
//                .setNegativeButton("No", null)
//                .show()
//        }
//
//        // 5. Button Logic: Show an Input Dialog
//        binding.btnAddExpense.setOnClickListener {
//            showAddExpenseDialog()
//        }
//    }
//    private fun deleteExpense(expense: Expense) {
//        AlertDialog.Builder(this)
//            .setTitle("Delete Expense")
//            .setMessage("Are you sure you want to delete ${expense.title}?")
//            .setPositiveButton("Delete") { _, _ ->
//                lifecycleScope.launch {
//                    viewModel.delete(expense)
//                }
//            }
//            .setNegativeButton("Cancel", null)
//            .show()
//    }
////    private fun setupRecyclerView() {
////        expenseAdapter = ExpenseAdapter()
////        binding.expenseRecyclerView.apply {
////            layoutManager = LinearLayoutManager(this@MainActivity)
////            adapter = expenseAdapter
////        }
////    }
//    private fun setupRecyclerView() {
//        val adapter = ExpenseAdapter(
//            onItemClick = { expense ->
//                showUpdateDialog(expense) // For updating
//            },
//            onItemLongClick = { expense ->
//                deleteExpense(expense) // This calls your function!
//            }
//        )
//        binding.recyclerView.adapter = adapter
//    }
//
//    private fun observeExpenses() {
//        viewModel.allExpenses.asLiveData().observe(this) { expenses ->
//            expenseAdapter.submitList(expenses)
//        }
//    }
//
//    private fun showAddExpenseDialog() {
//        val builder = AlertDialog.Builder(this)
//        builder.setTitle("Add New Expense")
//
//        // Create simple input fields programmatically for now
//        val layout = LinearLayout(this)
//        layout.orientation = LinearLayout.VERTICAL
//        layout.setPadding(50, 40, 50, 10)
//
//        val titleInput = EditText(this).apply { hint = "Expense Title" }
//        val amountInput = EditText(this).apply {
//            hint = "Amount"
//            inputType = android.text.InputType.TYPE_CLASS_NUMBER or android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL
//        }
//
//        layout.addView(titleInput)
//        layout.addView(amountInput)
//        builder.setView(layout)
//
//        builder.setPositiveButton("Save") { _, _ ->
//            val title = titleInput.text.toString()
//            val amountStr = amountInput.text.toString()
//
//            if (title.isNotEmpty() && amountStr.isNotEmpty()) {
//                val newExpense = Expense(
//                    title = title,
//                    amount = amountStr.toDouble(),
//                    category = "General",
//                    date = System.currentTimeMillis().toString()
//                )
//                viewModel.insert(newExpense)
//                Toast.makeText(this, "Saved!", Toast.LENGTH_SHORT).show()
//            }
//        }
//        builder.setNegativeButton("Cancel", null)
//        builder.show()
//    }
//}

package com.apptest.expenses

import android.app.AlertDialog
import android.os.Bundle
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.asLiveData
import androidx.recyclerview.widget.LinearLayoutManager
import com.apptest.expenses.adapter.ExpenseAdapter
import com.apptest.expenses.databinding.ActivityMainBinding
import com.apptest.expenses.model.Expense
import com.apptest.expenses.viewmodel.ExpenseViewModel
import com.apptest.expenses.viewmodel.ExpenseViewModelFactory
import com.apptest.expenses.data.ExpenseDatabase
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import com.apptest.expenses.repository.ExpenseRepository

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val database by lazy { ExpenseDatabase.getDatabase(this) }
    private val repository by lazy { ExpenseRepository(database.expenseDao()) }

    private val viewModel: ExpenseViewModel by viewModels {
        ExpenseViewModelFactory(database.expenseDao())
    }

    // Use the class-level adapter variable consistently
    private lateinit var expenseAdapter: ExpenseAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupRecyclerView()
        observeExpenses()

        binding.btnExit.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Exit")
                .setMessage("Do you want to close the app?")
                .setPositiveButton("Yes") { _, _ -> finishAffinity() }
                .setNegativeButton("No", null)
                .show()
        }

        binding.btnAddExpense.setOnClickListener {
            showAddExpenseDialog()
        }
    }

    private fun setupRecyclerView() {
        // Initialize the class-level variable 'expenseAdapter'
        expenseAdapter = ExpenseAdapter(
            onItemClick = { expense ->
                showUpdateDialog(expense)
            },
            onItemLongClick = { expense ->
                deleteExpense(expense)
            }
        )

        binding.expenseRecyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = expenseAdapter
        }
    }

    private fun observeExpenses() {
        viewModel.allExpenses.asLiveData().observe(this) { expenses ->
            expenseAdapter.submitList(expenses)
        }
    }

    private fun deleteExpense(expense: Expense) {
        AlertDialog.Builder(this)
            .setTitle("Delete Expense")
            .setMessage("Are you sure you want to delete ${expense.title}?")
            .setPositiveButton("Delete") { _, _ ->
                viewModel.delete(expense) // Typically ViewModel should handle the scope
                Toast.makeText(this, "Deleted", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showUpdateDialog(expense: Expense) {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Update Expense")

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(50, 40, 50, 10)
        }

        val titleInput = EditText(this).apply {
            setText(expense.title)
            hint = "Expense Title"
        }
        val amountInput = EditText(this).apply {
            setText(expense.amount.toString())
            hint = "Amount"
            inputType = android.text.InputType.TYPE_CLASS_NUMBER or android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL
        }

        layout.addView(titleInput)
        layout.addView(amountInput)
        builder.setView(layout)

        builder.setPositiveButton("Update") { _, _ ->
            val updatedTitle = titleInput.text.toString()
            val updatedAmount = amountInput.text.toString()

            if (updatedTitle.isNotEmpty() && updatedAmount.isNotEmpty()) {
                val updatedExpense = expense.copy(
                    title = updatedTitle,
                    amount = updatedAmount.toDouble()
                )
                viewModel.update(updatedExpense)
                Toast.makeText(this, "Updated!", Toast.LENGTH_SHORT).show()
            }
        }
        builder.setNegativeButton("Cancel", null)
        builder.show()
    }

    private fun showAddExpenseDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Add New Expense")

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(50, 40, 50, 10)
        }

        val titleInput = EditText(this).apply { hint = "Expense Title" }
        val amountInput = EditText(this).apply {
            hint = "Amount"
            inputType = android.text.InputType.TYPE_CLASS_NUMBER or android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL
        }

        layout.addView(titleInput)
        layout.addView(amountInput)
        builder.setView(layout)

        builder.setPositiveButton("Save") { _, _ ->
            val title = titleInput.text.toString()
            val amountStr = amountInput.text.toString()

            if (title.isNotEmpty() && amountStr.isNotEmpty()) {
                val newExpense = Expense(
                    title = title,
                    amount = amountStr.toDouble(),
                    category = "General",
                    date = System.currentTimeMillis().toString()
                )
                viewModel.insert(newExpense)
                Toast.makeText(this, "Saved!", Toast.LENGTH_SHORT).show()
            }
        }
        builder.setNegativeButton("Cancel", null)
        builder.show()
    }
}