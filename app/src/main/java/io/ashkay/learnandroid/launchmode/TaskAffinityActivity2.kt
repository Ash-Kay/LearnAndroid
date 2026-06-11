package io.ashkay.learnandroid.launchmode

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import io.ashkay.learnandroid.databinding.ActivityTaskAffinityActivity2Binding

class TaskAffinityActivity2 : AppCompatActivity() {
    private lateinit var binding: ActivityTaskAffinityActivity2Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTaskAffinityActivity2Binding.inflate(layoutInflater)
        setContentView(binding.root)

        title = "Checkout"
        updateInfo()
        setupButtons()
    }

    private fun updateInfo() {
        binding.tvInfo.text = """
            CHECKOUT SCREEN
            Task Affinity: io.ashkay.custom.task
            
            Task ID: $taskId
            
            This activity has a CUSTOM task affinity.
            When launched with FLAG_ACTIVITY_NEW_TASK, Android
            places it in a task matching its affinity.
            
            Since no task with affinity "io.ashkay.custom.task"
            existed, Android created a NEW task for it.
            
            Real-world:
            A checkout flow that is intentionally separated from
            the browsing flow. This way:
            - Pressing back from checkout doesn't go through products
            - The checkout can be resumed from Recent Apps independently
            - The session is isolated for security
            
            Compare Task ID with Browse Products — it's DIFFERENT!
            
            Affinity: io.ashkay.custom.task
        """.trimIndent()
    }

    private fun setupButtons() {
        binding.btnGoToPayment.setOnClickListener {
            val intent = Intent(this, TaskAffinityActivity3::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
        }

        binding.btnFinish.setOnClickListener { finish() }
    }
}

