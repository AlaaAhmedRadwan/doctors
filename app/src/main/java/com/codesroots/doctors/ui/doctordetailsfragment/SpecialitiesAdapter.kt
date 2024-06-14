import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.data.models.response.doctordetails.Data
import com.codesroots.doctors.databinding.ItemDoctorCategoryBinding



class SpecialitiesAdapter(
    private val onItemClick: (Data) -> Unit
) : ListAdapter<Data, SpecialitiesAdapter.SpecialityViewHolder>(Companion) {

    companion object : DiffUtil.ItemCallback<Data>() {
        override fun areItemsTheSame(oldItem: Data, newItem: Data): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Data, newItem: Data): Boolean {
            return oldItem == newItem
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SpecialityViewHolder {
        val binding = ItemDoctorCategoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SpecialityViewHolder(binding) {
            onItemClick(currentList[it])
        }
    }

    override fun onBindViewHolder(holder: SpecialityViewHolder, position: Int) {
        val item = currentList[position]
        item?.let {
            holder.bind(it)
        }
    }

    inner class SpecialityViewHolder(
        private val itemBinding: ItemDoctorCategoryBinding,
        onItemClick: (Int) -> Unit
    ) : RecyclerView.ViewHolder(itemBinding.root) {

        init {
            itemBinding.root.setOnClickListener {
                onItemClick(adapterPosition)
            }
        }

        fun bind(speciality: Data) {
            itemBinding.categoryTextView.text = speciality.biography
        }
    }
}
