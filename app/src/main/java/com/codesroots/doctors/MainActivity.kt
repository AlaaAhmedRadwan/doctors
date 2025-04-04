package com.codesroots.doctors


import android.annotation.SuppressLint
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.view.WindowManager
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.navigation.findNavController
import androidx.navigation.fragment.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import com.codesroots.doctors.databinding.ActivityMainBinding
import com.codesroots.doctors.databinding.ProgressBarBinding
import com.codesroots.doctors.ui.medicationfragments.MedicationFragmentDirections
import com.codesroots.doctors.ui.medicinedetailsfragment.MedicineDetailsFragmentDirections
import com.google.android.material.bottomnavigation.BottomNavigationItemView
import com.google.android.material.bottomnavigation.BottomNavigationMenuView
import com.google.android.material.bottomnavigation.BottomNavigationView
import dagger.hilt.android.AndroidEntryPoint
import java.util.Locale


@AndroidEntryPoint
class MainActivity : AppCompatActivity(), BottomNavigationView.OnNavigationItemSelectedListener {
    private lateinit var progressBarBinding: ProgressBarBinding
    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        progressBarBinding = ProgressBarBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navController = findNavController(R.id.nav_host_fragment_content_main)
        binding.activityMainBottomNavigationView.setOnNavigationItemSelectedListener(this)







        // Extract intent data
        val title = intent.getStringExtra("title")?:""
        val body = intent.getStringExtra("body")?:""
        val medicineID = intent.getStringExtra("medicineid")
        val doseTime = intent.getStringExtra("dosetime")
        val doseTimeID = intent.getStringExtra("dosetimeId")


        // Handle fragment navigation based on intent
        if (intent.getStringExtra("open_fragment") == "reminder_fragment") {
            val bundle = Bundle().apply {
                putString("title", title)
                putString("body", body)
                putString("medicineid", medicineID)
                putString("dosetime", doseTime)
                putString("dosetimeId", doseTimeID)
            }
            navController.navigate(R.id.reminderFragment, bundle)
        } else if (savedInstanceState == null) {
            navController.setGraph(R.navigation.nav_graph)
        }

        // Log intent data
        Log.d("MainActivity", "Title: $title, Body: $body, MedicineID: $medicineID, DoseTime: $doseTime")

        // Show popup if title and body are valid
        if (!medicineID.isNullOrEmpty()) {
            Handler(Looper.getMainLooper()).postDelayed({
                showReminderPopup(title, body, medicineID ?: "", doseTime ?: "", doseTimeID ?: "")
            }, 500)
        } else {
            Log.d("MainActivity", "Notification data is missing or invalid")
        }
    }

    fun changeLocale(locale: String) {
        Locale.setDefault(Locale(locale))
    }

    fun displayLoading(show: Boolean) {
        progressBarBinding.progress.visibility = if (show) View.VISIBLE else View.GONE
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onSupportNavigateUp(): Boolean {
        val navController = findNavController(R.id.nav_host_fragment_content_main)
        return navController.navigateUp(appBarConfiguration) || super.onSupportNavigateUp()
    }

    fun setupNavigationTitles(titles: List<String>) {
        titles.forEachIndexed { index, title ->
            binding.activityMainBottomNavigationView.menu.getItem(index).title = title
        }
    }

    fun displayMenu(show: Boolean) {
        binding.activityMainBottomNavigationView.visibility = if (show) View.VISIBLE else View.GONE
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        val navController = findNavController(R.id.nav_host_fragment_content_main)
        return when (item.itemId) {
            R.id.navigation_home -> {
                navController.navigate(R.id.HomeFragment)
                true
            }
            R.id.contact_us -> {
                navController.navigate(R.id.ContactUsFragment)
                true
            }
            R.id.care_givers -> {
                navController.navigate(R.id.AppointmentsFragment)
                true
            }
            R.id.medicationsFragment -> {
                navController.navigate(R.id.MedicationFragment)
                true
            }
            R.id.moreFragment -> {
                navController.navigate(R.id.ProfileFragment)
                true
            }
            else -> false
        }
    }
    @SuppressLint("RestrictedApi")
    fun BottomNavigationView.removeShiftMode(){
        val menuView = this.getChildAt(0) as BottomNavigationMenuView
        try {
            val shiftingMode = menuView.javaClass.getDeclaredField("mShiftingMode")
            shiftingMode.isAccessible = true
            shiftingMode.setBoolean(menuView, false)
            shiftingMode.isAccessible = false
            for (i in 0 until menuView.childCount) {
                val item = menuView.getChildAt(i) as BottomNavigationItemView
                item.setShifting(false)
                // set once again checked value, so view will be updated
                item.setChecked(item.itemData!!.isChecked)
            }
        } catch (e: NoSuchFieldException) {
            e.printStackTrace()
        } catch (e: IllegalAccessException) {
        }
    }
    private fun showReminderPopup(title: String, body: String, medicineID: String, doseTime: String, doseTimeID: String) {
        Log.d("MainActivity", "Notification received: $title - $body")

        val navController = findNavController(R.id.nav_host_fragment_content_main)
        val bundle = Bundle().apply {
            putString("title", title)
            putString("body", body)
            putString("medicineid", medicineID)
            putString("dosetime", doseTime)
            putString("dosetimeId", doseTimeID)
        }

        navController.navigate(R.id.reminderFragment, bundle)
    }
}
