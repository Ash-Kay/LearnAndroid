package io.ashkay.learnandroid.viewmodel

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import io.ashkay.learnandroid.R
import io.ashkay.learnandroid.databinding.ActivityAshViewModelTestBinding

open class AshViewModelActivity : AppCompatActivity() {
    val TAG = "CustomViewModel:"

    lateinit var myStore: AshViewModelStore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        @Suppress("DEPRECATION")
        myStore = lastCustomNonConfigurationInstance as? AshViewModelStore ?: AshViewModelStore()
    }

    @Deprecated("Use a {@link androidx.lifecycle.ViewModel} to store non config state.")
    override fun onRetainCustomNonConfigurationInstance(): Any? {
        return myStore
    }
}

class AshViewModelTestActivity : AshViewModelActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val binding = ActivityAshViewModelTestBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val ashVmProvider = AshViewModelProvider(myStore) { AshViewModelImpl() }
        val vm1 = ashVmProvider.get<AshViewModelImpl>(AshViewModelImpl::class.simpleName!!)

        println(TAG + vm1.toString())

        binding.tv.text = vm1.counter.toString()

        binding.btn.setOnClickListener {
            vm1.counter++
            binding.tv.text = vm1.counter.toString()
        }
    }
}