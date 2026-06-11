package io.ashkay.learnandroid.launchmode

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import io.ashkay.learnandroid.databinding.ActivityTaskAffinityDemoBinding

class TaskAffinityDemoActivity : AppCompatActivity() {
    private lateinit var binding: ActivityTaskAffinityDemoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTaskAffinityDemoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        title = "Task Affinity Demo"
        updateInfo()
        setupButtons()
    }

    private fun updateInfo() {
        binding.tvInfo.text = """
            TASK AFFINITY
            
            This Activity Task ID: $taskId
            
            What is Task Affinity?
            Every activity has an affinity — the task it "belongs to".
            By default, all activities in an app share the same affinity
            (the app's package name).
            
            Real-world Scenario: 🛒 Shopping App
            
            • Browse Products → default affinity (io.ashkay.learnandroid)
            • Checkout Screen → custom affinity (io.ashkay.custom.task)
            • Payment Gateway → another affinity (io.ashkay.another.task)
            
            When FLAG_ACTIVITY_NEW_TASK is used, Android routes 
            each activity to its matching task based on affinity.
            
            Tip: Open all three, then check Recent Apps —
            you may see multiple task entries!
            
            Note: Affinity only matters when:
            1. Activity is launched with FLAG_ACTIVITY_NEW_TASK
            2. Activity uses allowTaskReparenting="true"
        """.trimIndent()
    }

    private fun setupButtons() {
        binding.btnOpenActivity1.setOnClickListener {
            startActivity(Intent(this, TaskAffinityActivity1::class.java))
        }

        binding.btnOpenActivity2.setOnClickListener {
            val intent = Intent(this, TaskAffinityActivity2::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
        }

        binding.btnOpenActivity3.setOnClickListener {
            val intent = Intent(this, TaskAffinityActivity3::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
        }

        binding.btnShowInfo.setOnClickListener {
            android.app.AlertDialog.Builder(this)
                .setTitle("Task Affinity Explained")
                .setMessage(
                    """
                    Task Affinity Rules:
                    
                    1. Default affinity = package name
                       (io.ashkay.learnandroid)
                    
                    2. Activity1 has DEFAULT affinity
                       → Goes into the SAME task as this activity
                    
                    3. Activity2 has affinity: io.ashkay.custom.task
                       Launched with FLAG_ACTIVITY_NEW_TASK
                       → May go into a SEPARATE task
                    
                    4. Activity3 has affinity: io.ashkay.another.task
                       Launched with FLAG_ACTIVITY_NEW_TASK
                       → Goes into yet ANOTHER separate task
                    
                    Watch the Task IDs in each activity!
                    """.trimIndent()
                )
                .setPositiveButton("OK", null)
                .show()
        }

        binding.btnFinish.setOnClickListener { finish() }
    }
}

