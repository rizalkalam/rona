package com.example.rona

import android.app.Application
import com.example.rona.di.PenyediaRepository

class RonaApp : Application() {
    override fun onCreate() {
        super.onCreate()
        PenyediaRepository.pasang(this)
    }
}
