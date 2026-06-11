package io.ashkay.learnandroid.launchmode

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import io.ashkay.learnandroid.databinding.ActivitySingleInstanceLaunchModeBinding

class SingleInstanceLaunchModeActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySingleInstanceLaunchModeBinding

    companion object {
        private var newIntentCount = 0
        private var creationCount = 0
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySingleInstanceLaunchModeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        creationCount++
        title = "SingleInstance Mode"

        val message = intent.getStringExtra("message") ?: "Call connected — Instance #$creationCount"
        updateInfo(message)
        setupButtons()
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        newIntentCount++
        val message = intent.getStringExtra("message") ?: "Incoming call — reusing isolated instance"
        updateInfo(message)
        binding.tvInfo.append("\n\n⚡ onNewIntent() #$newIntentCount — same isolated instance reused")
    }

    private fun updateInfo(message: String) {
        binding.tvInfo.text = """
            SINGLE INSTANCE LAUNCH MODE
            
            Task ID: $taskId
            Creation Count: $creationCount
            onNewIntent Calls: $newIntentCount
            Message: $message
            
            Behavior:
            • Only ONE instance in the entire system
            • Lives in a completely ISOLATED task alone
            • No other activities can enter its task
            • Always calls onNewIntent() when re-launched
            
            Real-world Example:
            📞 Phone Dialer / Video Call Screen
            
            The call screen must be completely isolated so that:
            - It can be accessed from any app (notification)
            - Going back from the dialer returns to the previous app
            - No other activity pollutes the call task
            
            Stack (App Task): [Main → Standard]
            Stack (Dialer Task): [SingleInstance] ← isolated!
            
            Press Recent Apps to see TWO separate tasks!
        """.trimIndent()
    }

    private fun setupButtons() {
        binding.btnLaunchStandard.setOnClickListener {
            android.app.AlertDialog.Builder(this)
                .setTitle("Opening Standard Activity")
                .setMessage(
                    "Standard will open in the APP task (not this isolated task).\n\n" +
                    "Press Recent Apps after — you'll see TWO separate tasks:\n" +
                    "1. App task with Standard activity\n" +
                    "2. This isolated SingleInstance task"
                )
                .setPositiveButton("Open") { _, _ ->
                    startActivity(Intent(this, StandardLaunchModeActivity::class.java))
                }
                .setNegativeButton("Cancel", null)
                .show()
        }

        binding.btnLaunchSelf.setOnClickListener {
            val intent = Intent(this, SingleInstanceLaunchModeActivity::class.java)
            intent.putExtra("message", "Re-dialed — same instance reused (onNewIntent)")
            startActivity(intent)
        }

        binding.btnShowTaskInfo.setOnClickListener {
            val info = """
                Isolation Report:
                
                This Task ID: $taskId
                Creation Count: $creationCount
                onNewIntent Calls: $newIntentCount
                
                Key point: This task contains ONLY this activity.
                No other activity can be pushed into this task.
                
                When you start Standard from here, it goes to
                the CALLING app's task, not this one.
                
                Compare Task IDs in each screen to verify!
            """.trimIndent()

            android.app.AlertDialog.Builder(this)
                .setTitle("Isolation Info")
                .setMessage(info)
                .setPositiveButton("OK", null)
                .show()
        }

        binding.btnFinish.setOnClickListener { finish() }
    }
}

