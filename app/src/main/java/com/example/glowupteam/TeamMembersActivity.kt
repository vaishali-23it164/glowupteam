package com.example.glowupteam
import android.content.Intent
import android.os.Bundle
import android.view.ContextMenu
import android.view.MenuItem
import android.view.View
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class TeamMembersActivity : AppCompatActivity() {

    lateinit var listView: ListView
    val members = arrayOf("Vaishali", "Thisha", "Sandhiya")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_team_members)

        listView = findViewById(R.id.listView)
        listView.adapter =
            ArrayAdapter(this, android.R.layout.simple_list_item_1, members)

        // CLICK listener
        listView.setOnItemClickListener { _, _, position, _ ->

            val intent = Intent(this, MemberDescriptionActivity::class.java)

            when (members[position]) {
                "Vaishali" -> {
                    intent.putExtra("name", "Vaishali")
                    intent.putExtra("desc", "UI Designer responsible for layouts and visuals.")
                    intent.putExtra("image", R.drawable.vaishali)
                }
                "Thisha" -> {
                    intent.putExtra("name", "Thisha")
                    intent.putExtra("desc", "Backend developer handling app logic.")
                    intent.putExtra("image", R.drawable.thisha)
                }
                "Sandhiya" -> {
                    intent.putExtra("name", "Sandhiya")
                    intent.putExtra("desc", "Content and testing specialist.")
                    intent.putExtra("image", R.drawable.sandhiya)
                }
            }

            startActivity(intent)
        }
    }
}
