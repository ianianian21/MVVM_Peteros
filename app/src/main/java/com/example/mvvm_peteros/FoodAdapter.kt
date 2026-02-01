package com.example.mvvm_peteros

                import android.annotation.SuppressLint
                import android.view.LayoutInflater
                import android.view.View
                import android.view.ViewGroup
                import android.widget.ImageView
                import android.widget.TextView
                import androidx.recyclerview.widget.RecyclerView

                class FoodAdapter(
                    private val items: List<FoodItem>
                ) : RecyclerView.Adapter<FoodAdapter.ViewHolder>() {

                    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
                        val tvFoodName: TextView = itemView.findViewById(R.id.tvFoodName)
                        val tvPrice: TextView = itemView.findViewById(R.id.tvPrice)
                        val foodImage: ImageView = itemView.findViewById(R.id.foodImage)
                    }

                    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
                        val view = LayoutInflater.from(parent.context)
                            .inflate(R.layout.item_food, parent, false)
                        return ViewHolder(view)
                    }

                    @SuppressLint("SetTextI18n")
                    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
                        val item = items[position]
                        holder.tvFoodName.text = item.name
                        holder.tvPrice.text = item.formattedPrice()

                        // Use resource id from the model; clear or set a placeholder if null
                        item.imageRes?.let {
                            holder.foodImage.setImageResource(it)
                        } ?: run {
                            holder.foodImage.setImageDrawable(null)
                            // or: holder.foodImage.setImageResource(R.drawable.placeholder)
                        }
                    }

                    override fun getItemCount(): Int = items.size
                }