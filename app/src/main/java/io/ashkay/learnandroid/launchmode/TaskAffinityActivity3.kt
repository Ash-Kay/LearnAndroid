package io.ashkay.learnandroid.launchmode

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import io.ashkay.learnandroid.databinding.ActivityTaskAffinityActivity3Binding

class TaskAffinityActivity3 : AppCompatActivity() {
    private lateinit var binding: ActivityTaskAffinityActivity3Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTaskAffinityActivity3Binding.inflate(layoutInflater)
        setContentView(binding.root)

        title = "Payment Gateway"
        updateInfo()
        setupButtons()
    }

    private fun updateInfo() {
        binding.tvInfo.text = """
            PAYMENT GATEWAY SCREEN
            Task Affinity: io.ashkay.another.task
            
            Task ID: $taskId
            
            This activity has yet ANOTHER custom affinity.
            It lives in a third separate task!
            
            Real-world:
            A payment screen (e.g., redirecting to a bank/UPI)
            should be in a completely separate task so that:
            - Payment flow is isolated from shopping flow
            - Sensitive payment state is not mixed with browsing
            - Users can return to their cart without payment data leaking
            
            Three separate tasks in play:
            Task 1 (default): Main → Demo → Browse
            Task 2 (custom):  Checkout
            Task 3 (another): Payment Gateway ← YOU ARE HERE
            
            Affinity: io.ashkay.another.task
            
            Open Recent Apps to see all three tasks!
        """.trimIndent()
    }

    private fun setupButtons() {
        binding.btnConfirmPayment.setOnClickListener {
            Toast.makeText(this, "✅ Payment Confirmed! (demo)", Toast.LENGTH_SHORT).show()
            finish()
        }

        binding.btnFinish.setOnClickListener { finish() }
    }
}

