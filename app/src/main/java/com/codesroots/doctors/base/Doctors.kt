package com.codesroots.doctors.base

import android.app.Application

import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class Doctors : Application() {
    override fun onCreate() {
        super.onCreate()
    }
}