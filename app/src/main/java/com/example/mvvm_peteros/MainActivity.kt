package com.example.mvvm_peteros

            import android.os.Bundle
            import androidx.appcompat.app.AppCompatActivity
            import androidx.recyclerview.widget.LinearLayoutManager
            import androidx.recyclerview.widget.RecyclerView

            class MainActivity : AppCompatActivity() {

                override fun onCreate(savedInstanceState: Bundle?) {
                    super.onCreate(savedInstanceState)
                    setContentView(R.layout.activity_main)

                    val recyclerView: RecyclerView = findViewById(R.id.recyclerView)
                    recyclerView.layoutManager = LinearLayoutManager(this)
                    recyclerView.setHasFixedSize(true)

                    val items = listOf(
                        // Replace the drawable resource IDs below with the exact names you have in res/drawable
                        FoodItem("Saging with Banana Flavor", 100.00, R.drawable.saging_with_banana_flavor),
                        FoodItem("Tinola na Mogu Mogu", 999.99, R.drawable.tinola_na_mogu_mogu),
                        FoodItem("Bulinaw na Fries", 67.67, R.drawable.bulinaw_na_fries),
                        FoodItem("Hipon Graham", 1738.00, R.drawable.hipon_graham),
                        FoodItem("Sabaw na Espaghetti", 369.25, R.drawable.sabaw_na_espaghetti),
                        FoodItem("Dinuguan Shake", 777.77, R.drawable.dinuguan_shake)
                    )

                    recyclerView.adapter = FoodAdapter(items)
                }
            }