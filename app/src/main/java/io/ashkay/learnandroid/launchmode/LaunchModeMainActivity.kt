package io.ashkay.learnandroid.launchmode

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import io.ashkay.learnandroid.databinding.ActivityLaunchModeMainBinding

class LaunchModeMainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLaunchModeMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLaunchModeMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        title = "Launch Modes Playground"

        setupButtons()
    }

    private fun setupButtons() {
        binding.btnStandardExample.setOnClickListener {
            startActivity(Intent(this, StandardLaunchModeActivity::class.java))
        }

        binding.btnSingleTopExample.setOnClickListener {
            startActivity(Intent(this, SingleTopLaunchModeActivity::class.java))
        }

        binding.btnSingleTaskExample.setOnClickListener {
            startActivity(Intent(this, SingleTaskLaunchModeActivity::class.java))
        }

        binding.btnSingleInstanceExample.setOnClickListener {
            startActivity(Intent(this, SingleInstanceLaunchModeActivity::class.java))
        }

        binding.btnSingleInstancePerTaskExample.setOnClickListener {
            startActivity(Intent(this, SingleInstancePerTaskActivity::class.java))
        }

        binding.btnTaskAffinityExample.setOnClickListener {
            startActivity(Intent(this, TaskAffinityDemoActivity::class.java))
        }

        binding.btnFlagsExample.setOnClickListener {
            startActivity(Intent(this, FlagsDemoActivity::class.java))
        }
    }
}

