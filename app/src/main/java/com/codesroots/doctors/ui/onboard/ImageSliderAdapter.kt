import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.widget.AppCompatButton
import androidx.recyclerview.widget.RecyclerView
import com.codesroots.doctors.R

class ImageSliderAdapter(
    private val onItemClick: (Int) -> Unit,
    private val imageList: List<Int>,
    private val dashList: List<Int>,
    private val titleList: List<String>,
    private val textList: List<String>,
    private val btnList: List<String>,
) :
    RecyclerView.Adapter<ImageSliderAdapter.ImageViewHolder>() {

    inner class ImageViewHolder(onItemClick: (Int) -> Unit,itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageView: ImageView = itemView.findViewById(R.id.OnBoardBg)
      //  val dashView: ImageView = itemView.findViewById(R.id.dash1)
        val titleView: TextView = itemView.findViewById(R.id.titleTextView)
     //   val textView: TextView = itemView.findViewById(R.id.descriptionTextView)
    //    val btnView: AppCompatButton = itemView.findViewById(R.id.next)
        init {
//            btnView.setOnClickListener {
//                onItemClick(adapterPosition)
//            }
        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ImageViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.slider_item, parent, false)
        return ImageViewHolder(onItemClick,view)
    }

    override fun onBindViewHolder(holder: ImageViewHolder, position: Int) {
        val imageResId = imageList[position]
    //    holder.dashView.setImageResource(dashList[position])
        holder.imageView.setImageResource(imageResId)
        holder.titleView.text = titleList[position]
//        holder.textView.text =textList[position]
  //      holder.btnView.text = btnList[position]

    }

    override fun getItemCount(): Int = imageList.size
}
