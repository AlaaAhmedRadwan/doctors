// AddMedicineReminderFragment.kt
import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Spinner
import android.widget.Toast
import com.codesroots.data.models.response.medications.Medicine
import com.codesroots.doctors.R
import com.codesroots.doctors.databinding.AddPatientFragmentBinding
import com.codesroots.doctors.databinding.FragmentAddMedicineReminderBinding
import com.codesroots.doctors.databinding.LoginFragmentBinding
import com.codesroots.doctors.databinding.MedicationsFragmentBinding
import com.codesroots.doctors.ui.medicationfragments.MedicineSpinnerAdapter
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class AddMedicineReminderFragment : BottomSheetDialogFragment() {

    private lateinit var spinnerMedicine: Spinner
    private lateinit var spinnerAmount: Spinner
    private lateinit var spinnerTime: Spinner
    private lateinit var spinnerRepeats: Spinner
    private var _binding: FragmentAddMedicineReminderBinding? = null
    private val binding get() = _binding!!
    private val PICK_IMAGE_REQUEST = 1

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentAddMedicineReminderBinding.inflate(inflater, container, false)

        spinnerMedicine = binding.spinnerMedicine
        spinnerAmount =  binding.spinnerAmount
        spinnerTime = binding.spinnerDays
        spinnerRepeats = binding.spinnerRepeats

        setupSpinners()
        binding.textViewImageUpload.setOnClickListener {
            openImagePicker()
        }

        binding.buttonAddRecord.setOnClickListener {
            Toast.makeText(requireContext(), "Record added successfully", Toast.LENGTH_SHORT).show()
        }

        return binding.root
    }
    private fun openImagePicker() {
        val intent = Intent()
        intent.type = "image/*"
        intent.action = Intent.ACTION_GET_CONTENT
        startActivityForResult(Intent.createChooser(intent, "Select Picture"), PICK_IMAGE_REQUEST)
    }

    private fun setupSpinners() {
        val medicines = listOf(
            Medicine("Medicine A"),
            Medicine("Medicine A"),
        )

        val repeats = listOf(
            Medicine("Medicine A"),
            Medicine("Medicine B")
        )

        val adapter = MedicineSpinnerAdapter(requireContext(), medicines)
        val adapterAmount = MedicineSpinnerAdapter(requireContext(), repeats)
        spinnerMedicine.adapter = adapter
        spinnerAmount.adapter = adapterAmount
        spinnerTime.adapter = adapter
        spinnerRepeats.adapter = adapter
    }


    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == PICK_IMAGE_REQUEST && resultCode == Activity.RESULT_OK && data != null && data.data != null) {
            val uri: Uri? = data.data
            try {
                val bitmap: Bitmap = MediaStore.Images.Media.getBitmap(requireActivity().contentResolver, uri)
                // Display the selected image in the ImageView
               binding. imageViewUploaded.setImageBitmap(bitmap)
                binding.imageViewUploaded.visibility = View.VISIBLE
                binding. textViewImageUpload.visibility = View.GONE
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
