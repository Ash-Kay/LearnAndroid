package io.ashkay.learnandroid.launchmode

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import io.ashkay.learnandroid.databinding.ActivityTaskAffinityActivity1Binding

class TaskAffinityActivity1 : AppCompatActivity() {
    private lateinit var binding: ActivityTaskAffinityActivity1Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTaskAffinityActivity1Binding.inflate(layoutInflater)
        setContentView(binding.root)

        title = "Browse Products"
        updateInfo()
        setupButtons()
    }

    private fun updateInfo() {
        binding.tvInfo.text = """
            BROWSE PRODUCTS SCREEN
            Task Affinity: DEFAULT (io.ashkay.learnandroid)
            
            Task ID: $taskId
            
            This activity has the DEFAULT task affinity, meaning
            it belongs to the same task as the rest of the app.
            
            No matter how it's launched, it will land in the
            app's main task (unless explicitly overridden).
            
            Real-world:
            A product listing screen that is part of the normal
            app navigation flow — same back stack as home.
            
            Compare this Task ID with:
            • Checkout (Activity2) → should be DIFFERENT
            • Payment (Activity3) → should be DIFFERENT
            
            Back stack: [Main → TaskAffinityDemo → THIS]
        """.trimIndent()
    }

    private fun setupButtons() {
        binding.btnGoToCheckout.setOnClickListener {
            val intent = Intent(this, TaskAffinityActivity2::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
        }

        binding.btnFinish.setOnClickListener { finish() }
    }
}

