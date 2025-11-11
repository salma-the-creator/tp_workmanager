package com.example.tp_workmanager

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.widget.Toast
import androidx.work.Worker
import androidx.work.WorkerParameters

class MyWorker(appContext: Context, workerParams: WorkerParameters)
    : Worker(appContext, workerParams) {

    override fun doWork(): Result {
        Log.d("MyWorker", "🟢 Tâche en cours de traitement...")

        try {
            for (i in 1..3) {
                Log.d("MyWorker", "⏳ Étape $i exécutée...")
                Thread.sleep(1000)
            }


            Handler(Looper.getMainLooper()).post {
                Toast.makeText(applicationContext, "✅ Tâche terminée avec succès", Toast.LENGTH_LONG).show()
            }

            return Result.success()
        } catch (e: Exception) {
            Log.e("MyWorker", "❌ Erreur : ${e.message}")

            Handler(Looper.getMainLooper()).post {
                Toast.makeText(applicationContext, "❌ Erreur pendant la tâche", Toast.LENGTH_LONG).show()
            }

            return Result.failure()
        }
    }
}
