package com.example.glowupteam
import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.option_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.about -> {
                startActivity(Intent(this, AboutUsActivity::class.java))
                true
            }
            R.id.team -> {
                startActivity(Intent(this, TeamDetailsActivity::class.java))
                true
            }
            R.id.members -> {
                startActivity(Intent(this, TeamMembersActivity::class.java))
                true
            }
            R.id.project -> {
                startActivity(Intent(this, ProjectDescriptionActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
