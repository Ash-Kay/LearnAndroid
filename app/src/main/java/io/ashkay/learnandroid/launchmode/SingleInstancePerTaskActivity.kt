package io.ashkay.learnandroid.launchmode

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import io.ashkay.learnandroid.databinding.ActivitySingleInstancePerTaskBinding

class SingleInstancePerTaskActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySingleInstancePerTaskBinding

    companion object {
        private var newIntentCount = 0
        private var creationCount = 0
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySingleInstancePerTaskBinding.inflate(layoutInflater)
        setContentView(binding.root)

        creationCount++
        title = "SingleInstancePerTask Mode"

        val docName = intent.getStringExtra("document") ?: "Document_${taskId}"
        updateInfo(docName)
        setupButtons()
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        newIntentCount++
        val docName = intent.getStringExtra("document") ?: "Document_${taskId}"
        updateInfo(docName)
        binding.tvInfo.append("\n\n⚡ onNewIntent() #$newIntentCount — same instance reused within this task")
    }

    private fun updateInfo(docName: String) {
        binding.tvInfo.text = """
            SINGLE INSTANCE PER TASK LAUNCH MODE
            (API Level 31+)
            
            Task ID: $taskId
            Creation Count: $creationCount
            onNewIntent Calls: $newIntentCount
            Document: $docName
            
            Behavior:
            • One instance per TASK (not per system)
            • Multiple instances can exist in different tasks
            • Within same task: reuses instance + onNewIntent()
            • New task = new instance allowed
            
            Real-world Example:
            📄 Document / Text Editor (like Google Docs)
            
            - Open "Report.docx" in Task A → instance created
            - Open "Notes.txt" in Task B → NEW instance in Task B
            - Re-open "Report.docx" in Task A → onNewIntent(), no new instance
            
            This is like SingleTask but scoped per task, 
            not per system!
            
            Stack (Task A): [Main → ThisActivity(doc1)]
            Stack (Task B): [Launcher → ThisActivity(doc2)]
        """.trimIndent()
    }

    private fun setupButtons() {
        binding.btnOpenNewTask.setOnClickListener {
            val intent = Intent(this, SingleInstancePerTaskActivity::class.java)
            intent.putExtra("document", "NewDocument_${System.currentTimeMillis() % 1000}")
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_MULTIPLE_TASK)
            android.app.AlertDialog.Builder(this)
                .setTitle("Open in New Task")
                .setMessage(
                    "This will open SingleInstancePerTask in a NEW task.\n\n" +
                    "Both tasks will have their OWN instance of this activity.\n\n" +
                    "Compare Task IDs — they will be different!"
                )
                .setPositiveButton("Open") { _, _ -> startActivity(intent) }
                .setNegativeButton("Cancel", null)
                .show()
        }

        binding.btnLaunchSelf.setOnClickListener {
            val intent = Intent(this, SingleInstancePerTaskActivity::class.java)
            intent.putExtra("document", "Document_${taskId}")
            startActivity(intent)
        }

        binding.btnLaunchStandard.setOnClickListener {
            startActivity(Intent(this, StandardLaunchModeActivity::class.java))
        }

        binding.btnShowInfo.setOnClickListener {
            val info = """
                Task Info:
                
                Current Task ID: $taskId
                Instances Created: $creationCount
                onNewIntent Calls: $newIntentCount
                
                Difference from SingleTask:
                • SingleTask = 1 instance per SYSTEM
                • SingleInstancePerTask = 1 instance per TASK
                
                Difference from SingleInstance:
                • SingleInstance = isolated task, no other activities
                • SingleInstancePerTask = can have other activities in same task
            """.trimIndent()

            android.app.AlertDialog.Builder(this)
                .setTitle("Task Info")
                .setMessage(info)
                .setPositiveButton("OK", null)
                .show()
        }

        binding.btnFinish.setOnClickListener { finish() }
    }
}

