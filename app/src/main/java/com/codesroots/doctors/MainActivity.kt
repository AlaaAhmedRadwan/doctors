package com.codesroots.doctors

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import com.codesroots.doctors.databinding.ActivityMainBinding
import com.codesroots.doctors.databinding.ProgressBarBinding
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


    }

    fun changeLocale(locale: String) {
        Locale.setDefault(Locale(locale))
    }

    fun displayLoading(show: Boolean) {
        if (show) progressBarBinding.progress.visibility = View.VISIBLE
        else progressBarBinding.progress.visibility = View.GONE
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
        for (i in titles.indices) {
            binding.activityMainBottomNavigationView.menu.getItem(i).title = titles[i]
        }
    }

    fun displayMenu(show: Boolean) {
        if (show) {
            binding.activityMainBottomNavigationView.visibility = View.VISIBLE
        } else {
            binding.activityMainBottomNavigationView.visibility = View.GONE
        }
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        val navController = findNavController(R.id.nav_host_fragment_content_main)
        return when (item.itemId) {
            R.id.navigation_home -> {
                navController.navigate(R.id.HomeFragment)
                true
            }
            R.id.AppointmentFragment -> {
                navController.navigate(R.id.MedicationFragment)
                true
            }
            R.id.vitalsFragment -> {
                navController.navigate(R.id.MedicationFragment)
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
}
