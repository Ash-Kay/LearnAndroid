package io.ashkay.learnandroid.launchmode

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import io.ashkay.learnandroid.databinding.ActivityStandardLaunchModeBinding

class StandardLaunchModeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityStandardLaunchModeBinding

    companion object {
        private var instanceCount = 0
    }

    private val currentInstance: Int

    init {
        instanceCount++
        currentInstance = instanceCount
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStandardLaunchModeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        title = "Standard Mode (Instance #$currentInstance)"

        updateInfo()
        setupButtons()
    }

    private fun updateInfo() {
        binding.tvInfo.text = """
            STANDARD LAUNCH MODE
            
            Instance: #$currentInstance
            Task ID: $taskId
            
            Behavior:
            • Default launch mode
            • Creates new instance every time
            • Multiple instances can exist
            • Each instance in same or different tasks
            
            Real-world Example:
            Email Composition Screen - User can compose multiple emails simultaneously, each in its own instance.
            
            Stack: [Main → Standard #1 → Standard #2 → ...]
        """.trimIndent()
    }

    private fun setupButtons() {
        binding.btnCreateAnother.setOnClickListener {
            startActivity(Intent(this, StandardLaunchModeActivity::class.java))
        }

        binding.btnGoToSingleTop.setOnClickListener {
            startActivity(Intent(this, SingleTopLaunchModeActivity::class.java))
        }

        binding.btnShowBackStack.setOnClickListener {
            val info = """
                Current Back Stack:
                Total Instances: $instanceCount
                This Instance: #$currentInstance
                Task ID: $taskId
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

    override fun onDestroy() {
        super.onDestroy()
        instanceCount--
    }
}

