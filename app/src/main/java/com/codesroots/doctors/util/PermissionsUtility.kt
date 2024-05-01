package com.codesroots.doctors.util

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.PowerManager
import android.provider.Settings
import androidx.fragment.app.Fragment
import com.codesroots.doctor.util.Constants
import com.codesroots.doctors.R
import com.google.android.gms.common.ConnectionResult
import com.google.android.gms.common.GoogleApiAvailability
import pub.devrel.easypermissions.EasyPermissions
import javax.inject.Inject


class PermissionsUtility @Inject constructor (val context: Context) {
    fun hasLocationPermissions() =
        EasyPermissions.hasPermissions(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION
        )

    fun requestLocationPermissions(host: Fragment){
        if(hasLocationPermissions())
            return

        EasyPermissions.requestPermissions(
            host,
            "Allow IMakeApp to access this device's location",
            Constants.REQUEST_CODE_LOCATION_PERMISSION,
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION
        )
    }

    fun isGooglePlayServicesAvailable(): Pair<Boolean, Int> {
        val available = GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context)
        if (available == ConnectionResult.SUCCESS) {
            return true to available
        } else if (GoogleApiAvailability.getInstance().isUserResolvableError(available)) {
            //an error occurred but we can fix it
            return false to available
        }
        return false to available
    }

    @SuppressLint("BatteryLife")
    fun requestBatteryPermission(){
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M){
            val intent = Intent()
            val packageName: String = context.packageName
            val pm: PowerManager? = context.getSystemService(android.content.Context.POWER_SERVICE) as PowerManager?
            if (pm != null && !pm.isIgnoringBatteryOptimizations(packageName)){
                intent.action = Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS
                intent.data = Uri.parse("package:$packageName")
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                context.startActivity(intent)
            }
        }
    }

    private fun hasStoragePermissions() =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            EasyPermissions.hasPermissions(
                context,
                Manifest.permission.CAMERA,
                Manifest.permission.READ_EXTERNAL_STORAGE
            )
        } else {
            EasyPermissions.hasPermissions(
                context,
                Manifest.permission.CAMERA,
                Manifest.permission.READ_EXTERNAL_STORAGE
            )
        }

    fun requestStoragePermissions(host: Fragment) {
        if(hasStoragePermissions())
            return

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            EasyPermissions.requestPermissions(
                host,
                "Our App Requires a permission to access your storage.",
                Constants.REQUEST_CODE_READ_STORAGE_PERMISSION,
                Manifest.permission.CAMERA,
                Manifest.permission.READ_EXTERNAL_STORAGE
            )
        } else {
            EasyPermissions.requestPermissions(
                host,
                "Our App Requires a permission to access your storage.",
                Constants.REQUEST_CODE_READ_STORAGE_PERMISSION,
                Manifest.permission.CAMERA,
                Manifest.permission.READ_EXTERNAL_STORAGE
            )
        }
    }
    fun hasCallPermissions() =
        EasyPermissions.hasPermissions(
            context,
            Manifest.permission.CALL_PHONE
        )

    fun requestCallPermissions(host: Fragment){
        EasyPermissions.requestPermissions(
            host,
            context.getString(R.string.next),
            Constants.REQUEST_CODE_CALL_PERMISSION,
            Manifest.permission.CALL_PHONE,
            Manifest.permission.ACCESS_COARSE_LOCATION
        )
    }
}