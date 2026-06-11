package io.ashkay.learnandroid.launchmode

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import io.ashkay.learnandroid.databinding.ActivityFlagsDemoBinding

class FlagsDemoActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFlagsDemoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFlagsDemoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        title = "Intent Flags Demo"
        updateInfo()
        setupButtons()
    }

    private fun updateInfo() {
        binding.tvInfo.text = """
            INTENT FLAGS — Runtime Task Control
            
            Task ID: $taskId
            
            Intent flags let you control task behavior at runtime
            without needing to set launchMode in the manifest.
            
            They override or supplement the activity's launchMode.
            
            Common use cases:
            • Logout → clear entire back stack, open Login
            • Notification tap → bring existing screen to front
            • Share flow → screen that leaves no history
            • Deep link → go to specific screen, clear to root
            
            Select a flag below to see an explanation and demo!
        """.trimIndent()
    }

    private fun setupButtons() {
        binding.btnFlagNewTask.setOnClickListener {
            showFlagDialog(
                "FLAG_ACTIVITY_NEW_TASK",
                """
                Starts the activity in a NEW task.
                
                If a task with matching affinity exists,
                it brings that task to front instead.
                
                Required when starting activities from:
                - Services
                - BroadcastReceivers  
                - Application context
                
                Without this flag, non-Activity contexts
                will crash on startActivity().
                """.trimIndent()
            ) {
                val intent = Intent(this, StandardLaunchModeActivity::class.java)
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                startActivity(intent)
            }
        }

        binding.btnFlagClearTop.setOnClickListener {
            showFlagDialog(
                "FLAG_ACTIVITY_CLEAR_TOP",
                """
                If the target activity exists in the current task,
                all activities ABOVE it are destroyed and it's
                brought to the top.
                
                Combined with FLAG_ACTIVITY_SINGLE_TOP, the
                existing instance receives onNewIntent() instead
                of being recreated.
                
                Real-world: Deep link to Home from a notification.
                Stack before: [Main → A → B → C]
                Launch Main with CLEAR_TOP:
                Stack after:  [Main]  (A, B, C destroyed)
                """.trimIndent()
            ) {
                val intent = Intent(this, LaunchModeMainActivity::class.java)
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
                startActivity(intent)
            }
        }

        binding.btnFlagClearTask.setOnClickListener {
            showFlagDialog(
                "FLAG_ACTIVITY_CLEAR_TASK + NEW_TASK",
                """
                Clears the ENTIRE task before starting the activity.
                Must be used with FLAG_ACTIVITY_NEW_TASK.
                
                The activity becomes the new root of an empty task.
                
                Real-world: After account deletion or fatal error,
                clear everything and start fresh.
                
                Stack before: [Main → A → B → C]
                After CLEAR_TASK + NEW_TASK on Target:
                Stack after:  [Target]  (completely clean)
                """.trimIndent()
            ) {
                val intent = Intent(this, LaunchModeMainActivity::class.java)
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
                startActivity(intent)
            }
        }

        binding.btnFlagSingleTop.setOnClickListener {
            showFlagDialog(
                "FLAG_ACTIVITY_SINGLE_TOP",
                """
                Runtime equivalent of launchMode="singleTop".
                
                If the target is already at the TOP of the stack,
                it won't be recreated — onNewIntent() is called instead.
                
                If it's NOT at the top, a new instance is created.
                
                Real-world: Tapping a push notification when the
                notification's activity is already visible.
                """.trimIndent()
            ) {
                val intent = Intent(this, FlagsDemoActivity::class.java)
                intent.addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP)
                intent.putExtra("message", "Reused via SINGLE_TOP flag")
                startActivity(intent)
            }
        }

        binding.btnFlagNoHistory.setOnClickListener {
            showFlagDialog(
                "FLAG_ACTIVITY_NO_HISTORY",
                """
                The activity leaves NO trace in the back stack.
                As soon as user navigates away (or presses back),
                the activity is finished and cannot be returned to.
                
                Real-world:
                • Share / OTP verification screens
                • Splash screens
                • Transient permission request dialogs
                
                User flow:
                [Feed] → [Share Dialog] → [Back] → [Feed]
                (Share dialog is GONE, not in back stack)
                """.trimIndent()
            ) {
                startActivity(Intent(this, NoHistoryTestActivity::class.java))
            }
        }

        binding.btnFlagReorderToFront.setOnClickListener {
            showFlagDialog(
                "FLAG_ACTIVITY_REORDER_TO_FRONT",
                """
                If the target activity already exists ANYWHERE
                in the task, it's moved to the TOP without
                creating a new instance.
                
                Unlike CLEAR_TOP, it does NOT destroy activities
                above it — just reorders.
                
                Real-world: A music player controls screen that
                should come to front without clearing the stack.
                
                Stack before: [Main → A → Player → B → C]
                Launch Player with REORDER_TO_FRONT:
                Stack after:  [Main → A → B → C → Player]
                """.trimIndent()
            ) {
                val intent = Intent(this, StandardLaunchModeActivity::class.java)
                intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT)
                startActivity(intent)
            }
        }

        binding.btnLogoutPattern.setOnClickListener {
            android.app.AlertDialog.Builder(this)
                .setTitle("🔐 Logout Pattern Demo")
                .setMessage(
                    """
                    This simulates the Logout pattern used in real apps.
                    
                    When user logs out:
                    1. Clear ALL activities from back stack
                    2. Open the Login/Welcome screen as new root
                    3. User cannot press back to return to app content
                    
                    Flags used:
                    FLAG_ACTIVITY_NEW_TASK | FLAG_ACTIVITY_CLEAR_TASK
                    
                    This will take you back to LaunchModeMain as the
                    new root (simulating a Login screen).
                    """.trimIndent()
                )
                .setPositiveButton("Simulate Logout") { _, _ ->
                    val intent = Intent(this, LaunchModeMainActivity::class.java)
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
                    startActivity(intent)
                }
                .setNegativeButton("Cancel", null)
                .show()
        }

        binding.btnFinish.setOnClickListener { finish() }
    }

    private fun showFlagDialog(flagName: String, explanation: String, onDemo: () -> Unit) {
        android.app.AlertDialog.Builder(this)
            .setTitle(flagName)
            .setMessage(explanation)
            .setPositiveButton("Run Demo") { _, _ -> onDemo() }
            .setNegativeButton("Close", null)
            .show()
    }
}


