package io.ashkay.learnandroid.launchmode

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import io.ashkay.learnandroid.databinding.ActivitySingleTaskLaunchModeBinding

class SingleTaskLaunchModeActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySingleTaskLaunchModeBinding

    companion object {
        private var newIntentCount = 0
        private var creationCount = 0
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySingleTaskLaunchModeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        creationCount++
        title = "SingleTask Mode"

        val message = intent.getStringExtra("message") ?: "Initial creation #$creationCount"
        updateInfo(message)
        setupButtons()
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        newIntentCount++

        val message = intent.getStringExtra("message") ?: "New intent received"
        updateInfo(message)

        binding.tvInfo.append("\n\n⚡ onNewIntent() called #$newIntentCount times\n📚 All activities above this were cleared!")
    }

    private fun updateInfo(message: String) {
        binding.tvInfo.text = """
            SINGLE TASK LAUNCH MODE
            
            Task ID: $taskId
            Creation Count: $creationCount
            Message: $message
            
            Behavior:
            • Only ONE instance in entire system
            • Always root of its own task
            • Clears all activities above when called
            • Calls onNewIntent() if exists
            
            Real-world Example:
            Home Screen - App's main activity that should be singleton and clear other activities when returned to.
            
            Browser App - Main browser activity that should be single instance in its task.
            
            Stack Before: [Main → A → B → SingleTask → C → D]
            Stack After: [Main → A → B → SingleTask*]
            (* = cleared C and D)
        """.trimIndent()
    }

    private fun setupButtons() {
        binding.btnLaunchStandard.setOnClickListener {
            startActivity(Intent(this, StandardLaunchModeActivity::class.java))
        }

        binding.btnLaunchSelf.setOnClickListener {
            val intent = Intent(this, SingleTaskLaunchModeActivity::class.java)
            intent.putExtra("message", "Self launch - existing instance reused")
            startActivity(intent)
        }

        binding.btnLaunchSingleTop.setOnClickListener {
            startActivity(Intent(this, SingleTopLaunchModeActivity::class.java))
        }

        binding.btnTestClearTop.setOnClickListener {
            android.app.AlertDialog.Builder(this)
                .setTitle("Test Clear Top Behavior")
                .setMessage("""
                    Steps to test:
                    1. Launch Standard Activity
                    2. From there, launch SingleTop
                    3. From there, launch SingleTask again
                    
                    Result: SingleTop and Standard will be cleared, and this instance will receive onNewIntent()
                """.trimIndent())
                .setPositiveButton("Start Test") { _, _ ->
                    startActivity(Intent(this, StandardLaunchModeActivity::class.java))
                }
                .setNegativeButton("Cancel", null)
                .show()
        }

        binding.btnShowBackStack.setOnClickListener {
            val info = """
                SingleTask Statistics:
                
                Created Times: $creationCount
                onNewIntent Calls: $newIntentCount
                Task ID: $taskId
                
                This activity is ALWAYS the root of its task. When launched while other activities are above it, those activities get cleared!
            """.trimIndent()

            android.app.AlertDialog.Builder(this)
                .setTitle("Back Stack Info")
                .setMessage(info)
                .setPositiveButton("OK", null)
                .show()
        }

        binding.btnFinish.setOnClickListener {
            finish()
        }
    }
}

