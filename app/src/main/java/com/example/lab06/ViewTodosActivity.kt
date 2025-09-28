package com.example.lab06

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ViewTodosActivity : AppCompatActivity() {
    
    private lateinit var todoRecyclerView: RecyclerView
    private lateinit var todoAdapter: TodoAdapter
    private lateinit var addTodoButton: Button
    private lateinit var viewTodosButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_view_todos)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        
        initViews()
        setupRecyclerView()
        setupClickListeners()
    }
    
    private fun initViews() {
        todoRecyclerView = findViewById(R.id.todoRecyclerView)
        addTodoButton = findViewById(R.id.addTodoButton)
        viewTodosButton = findViewById(R.id.viewTodosButton)
    }
    
    private fun setupRecyclerView() {
        todoAdapter = TodoAdapter(
            todos = MainActivity.todos.toMutableList(),
            onDeleteClick = { todo -> deleteTodo(todo) },
            onUpdateClick = { todo -> updateTodo(todo) }
        )
        
        todoRecyclerView.layoutManager = LinearLayoutManager(this)
        todoRecyclerView.adapter = todoAdapter
    }
    
    private fun setupClickListeners() {
        addTodoButton.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
        
        viewTodosButton.setOnClickListener {
            // Already on View Todos screen, do nothing
        }
    }
    
    private fun deleteTodo(todo: Todo) {
        AlertDialog.Builder(this)
            .setTitle("Delete Todo")
            .setMessage("Are you sure you want to delete this todo?")
            .setPositiveButton("Yes") { _, _ ->
                MainActivity.todos.remove(todo)
                todoAdapter.updateTodos(MainActivity.todos)
                Toast.makeText(this, "Todo deleted successfully!", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("No", null)
            .show()
    }
    
    private fun updateTodo(todo: Todo) {
        val editText = EditText(this)
        editText.setText(todo.text)
        
        AlertDialog.Builder(this)
            .setTitle("Update Todo")
            .setView(editText)
            .setPositiveButton("Update") { _, _ ->
                val newText = editText.text.toString().trim()
                if (newText.isNotEmpty()) {
                    val index = MainActivity.todos.indexOf(todo)
                    if (index != -1) {
                        MainActivity.todos[index] = todo.copy(text = newText)
                        todoAdapter.updateTodos(MainActivity.todos)
                        Toast.makeText(this, "Todo updated successfully!", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this, "Please enter a valid todo text", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
    
    override fun onResume() {
        super.onResume()
        // Refresh the list when returning to this activity
        todoAdapter.updateTodos(MainActivity.todos)
    }
}
