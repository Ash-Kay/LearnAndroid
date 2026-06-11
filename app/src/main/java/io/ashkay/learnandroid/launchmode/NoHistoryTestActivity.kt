package io.ashkay.learnandroid.launchmode

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import io.ashkay.learnandroid.databinding.ActivityNoHistoryTestBinding

class NoHistoryTestActivity : AppCompatActivity() {
    private lateinit var binding: ActivityNoHistoryTestBinding

    companion object {
        private var visitCount = 0
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNoHistoryTestBinding.inflate(layoutInflater)
        setContentView(binding.root)

        visitCount++
        title = "No History Screen"
        updateInfo()
        setupButtons()
    }

    private fun updateInfo() {
        binding.tvInfo.text = """
            NO_HISTORY FLAG DEMO
            (android:noHistory="true" equivalent)
            
            Task ID: $taskId
            Visit Count: $visitCount (tracks how often onCreate runs)
            
            Behavior:
            • This activity is NOT added to the back stack
            • Pressing back from any activity opened from here
              returns to the screen BEFORE this one
            • You cannot navigate back TO this screen
            
            Real-world Example:
            📤 Share Dialog / OTP Verification Screen
            
            Flow:
            [Social Feed] → tap Share → [THIS SCREEN] → [Share App]
                                ↑ pressing back from Share App
                                returns to [Social Feed], not here!
            
            Another example:
            [App] → [OTP Screen] → verify → [Home]
            If user presses back from Home, they go to previous
            screen before OTP, NOT the OTP screen itself.
            
            Note: This activity is declared with android:noHistory="true"
            in the manifest. Alternatively, use FLAG_ACTIVITY_NO_HISTORY.
        """.trimIndent()
    }

    private fun setupButtons() {
        binding.btnLaunchAnother.setOnClickListener {
            android.app.AlertDialog.Builder(this)
                .setTitle("Test No History")
                .setMessage(
                    "Opening Standard Activity now.\n\n" +
                    "When you press BACK from Standard Activity,\n" +
                    "you will return to the screen BEFORE this one\n" +
                    "(Flags Demo or wherever you came from).\n\n" +
                    "This screen will NOT appear in the back stack!"
                )
                .setPositiveButton("Open Standard") { _, _ ->
                    startActivity(Intent(this, StandardLaunchModeActivity::class.java))
                }
                .setNegativeButton("Cancel", null)
                .show()
        }

        binding.btnFinish.setOnClickListener { finish() }
    }
}

