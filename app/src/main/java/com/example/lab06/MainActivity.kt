package com.example.lab06

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    
    private lateinit var todoInput: EditText
    private lateinit var addButton: Button
    private lateinit var addTodoButton: Button
    private lateinit var viewTodosButton: Button
    
    companion object {
        var todos = mutableListOf<Todo>()
        private var nextId = 1
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        
        initViews()
        setupClickListeners()
    }
    
    private fun initViews() {
        todoInput = findViewById(R.id.todoInput)
        addButton = findViewById(R.id.addButton)
        addTodoButton = findViewById(R.id.addTodoButton)
        viewTodosButton = findViewById(R.id.viewTodosButton)
    }
    
    private fun setupClickListeners() {
        addButton.setOnClickListener {
            addTodo()
        }
        
        addTodoButton.setOnClickListener {
            // Already on Add Todo screen, do nothing
        }
        
        viewTodosButton.setOnClickListener {
            val intent = Intent(this, ViewTodosActivity::class.java)
            startActivity(intent)
        }
    }
    
    private fun addTodo() {
        val todoText = todoInput.text.toString().trim()
        
        if (todoText.isEmpty()) {
            Toast.makeText(this, "Please enter a todo item", Toast.LENGTH_SHORT).show()
            return
        }
        
        val newTodo = Todo(id = nextId++, text = todoText)
        todos.add(newTodo)
        
        todoInput.text.clear()
        Toast.makeText(this, "Todo added successfully!", Toast.LENGTH_SHORT).show()
    }
}