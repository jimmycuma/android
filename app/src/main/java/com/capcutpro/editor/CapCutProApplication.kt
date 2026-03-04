package com.capcutpro.editor

import android.app.Application
import android.util.Log
import androidx.hilt.work.HiltWorkerFactory
import androidx.work.Configuration
import com.arthenica.ffmpegkit.FFmpegKitConfig
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class CapCutProApplication : Application(), Configuration.Provider {

    @Inject
    lateinit var workerFactory: HiltWorkerFactory

    override fun onCreate() {
        super.onCreate()
        initializeFFmpeg()
    }

    private fun initializeFFmpeg() {
        // FFmpegKit initialization
        FFmpegKitConfig.enableLogCallback { log ->
            Log.d("FFmpegKit", log.message)
        }
        FFmpegKitConfig.enableStatisticsCallback { stats ->
            Log.d("FFmpegKit", "Progress: ${stats.time}")
        }
    }

    override val workManagerConfiguration: Configuration
        get() = Configuration.Builder()
            .setWorkerFactory(workerFactory)
            .setMinimumLoggingLevel(Log.INFO)
            .build()
}
