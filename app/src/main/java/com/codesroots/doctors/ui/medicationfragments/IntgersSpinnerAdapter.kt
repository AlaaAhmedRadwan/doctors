package com.codesroots.doctors.ui.medicationfragments

// MedicineSpinnerAdapter.kt
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import com.codesroots.data.models.response.medications.Medicine
import com.codesroots.doctors.R

class IntegerSpinnerAdapter(context: Context, medicines: List<Int>) :
    ArrayAdapter<Int>(context, 0, medicines) {

    private val inflater: LayoutInflater = LayoutInflater.from(context)

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        return createViewFromResource(position, convertView, parent, R.layout.item_spinner_medicine)
    }

    override fun getDropDownView(position: Int, convertView: View?, parent: ViewGroup): View {
        return createViewFromResource(position, convertView, parent, R.layout.item_spinner_medicine)
    }

    private fun createViewFromResource(position: Int, convertView: View?, parent: ViewGroup, resource: Int): View {
        val view: View = convertView ?: inflater.inflate(resource, parent, false)



        return view
    }
}
