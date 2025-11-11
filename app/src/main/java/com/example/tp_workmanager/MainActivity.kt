package com.example.tp_workmanager

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.work.*
import java.util.concurrent.TimeUnit

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnStartWork = findViewById<Button>(R.id.btnStartWork)
        val btnStartPeriodicWork = findViewById<Button>(R.id.btnStartPeriodicWork)


        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .setRequiresBatteryNotLow(true)
            .build()


        btnStartWork.setOnClickListener {
            val oneTimeWork = OneTimeWorkRequestBuilder<MyWorker>()
                .setConstraints(constraints)
                .build()

            WorkManager.getInstance(this).enqueue(oneTimeWork)
        }


        btnStartPeriodicWork.setOnClickListener {
            val periodicWork = PeriodicWorkRequestBuilder<MyWorker>(15, TimeUnit.MINUTES)
                .setConstraints(constraints)
                .build()

            WorkManager.getInstance(this).enqueue(periodicWork)
        }
    }
}
