package io.ashkay.learnandroid.flow.heartrate

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import io.ashkay.learnandroid.R
import io.ashkay.learnandroid.databinding.ActivityFlowHeartBeatBinding

class FlowHeartBeatActivity : AppCompatActivity() {

    lateinit var binding: ActivityFlowHeartBeatBinding

    val viewModel by viewModels<FlowHeartBeatViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFlowHeartBeatBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val heartRateAdapter = HeartBeatAdapter()
        binding.recyclerView.adapter = heartRateAdapter
        binding.recyclerView.layoutManager = GridLayoutManager(this, 2)

        heartRateAdapter.submitList(
            mutableListOf(
                HeartRate(
                    heartRate = 60,
                    timeStamp = System.currentTimeMillis(),
                    state = HeartRateState.OFFLINE,
                    sensorId = 1
                ),
                HeartRate(
                    heartRate = 60,
                    timeStamp = System.currentTimeMillis(),
                    state = HeartRateState.OFFLINE,
                    sensorId = 2
                ),
                HeartRate(
                    heartRate = 60,
                    timeStamp = System.currentTimeMillis(),
                    state = HeartRateState.OFFLINE,
                    sensorId = 3
                ),
                HeartRate(
                    heartRate = 60,
                    timeStamp = System.currentTimeMillis(),
                    state = HeartRateState.OFFLINE,
                    sensorId = 4
                ),
                HeartRate(
                    heartRate = 60,
                    timeStamp = System.currentTimeMillis(),
                    state = HeartRateState.OFFLINE,
                    sensorId = 5
                ),
            )
        )

    }
}