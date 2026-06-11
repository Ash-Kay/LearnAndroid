package io.ashkay.learnandroid.launchmode

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import io.ashkay.learnandroid.databinding.ActivitySingleTopLaunchModeBinding

class SingleTopLaunchModeActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySingleTopLaunchModeBinding

    companion object {
        private var instanceCount = 0
        private var totalCreatedCount = 0
        private var newIntentCount = 0
    }

    private val currentInstance: Int

    init {
        instanceCount++
        totalCreatedCount++
        currentInstance = totalCreatedCount
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySingleTopLaunchModeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        title = "SingleTop Mode (Instance #$currentInstance)"

        val message = intent.getStringExtra("message") ?: "Initial creation"
        updateInfo(message)
        setupButtons()
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        newIntentCount++

        val message = intent.getStringExtra("message") ?: "New intent received"
        updateInfo(message)

        binding.tvInfo.append("\n\n⚡ onNewIntent() called #$newIntentCount times")
    }

    private fun updateInfo(message: String) {
        binding.tvInfo.text = """
            SINGLE TOP LAUNCH MODE
            
            Instance: #$currentInstance
            Task ID: $taskId
            Message: $message
            
            Behavior:
            • Reuses existing instance if at top
            • Creates new if not at top
            • Calls onNewIntent() when reused
            
            Real-world Example:
            Search Screen - When user searches again while on search results, reuse the same instance instead of stacking multiple search screens.
            
            Notification Action - Clicking notification multiple times shouldn't create multiple instances if already on top.
            
            Stack: [Main → Other → SingleTop*]
            (* = reused if at top)
        """.trimIndent()
    }

    private fun setupButtons() {
        binding.btnLaunchSelf.setOnClickListener {
            val intent = Intent(this, SingleTopLaunchModeActivity::class.java)
            intent.putExtra("message", "Launched from self (should reuse)")
            startActivity(intent)
        }

        binding.btnLaunchStandard.setOnClickListener {
            startActivity(Intent(this, StandardLaunchModeActivity::class.java))
        }

        binding.btnLaunchSelfAfterStandard.setOnClickListener {
            startActivity(Intent(this, StandardLaunchModeActivity::class.java))
            val intent = Intent(this, SingleTopLaunchModeActivity::class.java)
            intent.putExtra("message", "Launched after standard (creates new)")

            android.app.AlertDialog.Builder(this)
                .setTitle("Note")
                .setMessage("This will first open Standard activity. From there, try launching SingleTop again - it will CREATE a new instance because SingleTop is no longer at the top.")
                .setPositiveButton("OK") { _, _ ->
                    startActivity(intent)
                }
                .show()
        }

        binding.btnShowInfo.setOnClickListener {
            val info = """
                Current Statistics:
                
                Active Instances: $instanceCount
                Total Created: $totalCreatedCount
                onNewIntent Calls: $newIntentCount
                This Instance: #$currentInstance
                Task ID: $taskId
                
                Press 'Launch Self' multiple times to see onNewIntent() in action!
            """.trimIndent()

            android.app.AlertDialog.Builder(this)
                .setTitle("SingleTop Statistics")
                .setMessage(info)
                .setPositiveButton("OK", null)
                .show()
        }

        binding.btnFinish.setOnClickListener {
            finish()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        instanceCount--
    }
}

