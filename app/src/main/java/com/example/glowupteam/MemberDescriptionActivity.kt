package com.example.glowupteam
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
class MemberDescriptionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_member_description)

        val name = intent.getStringExtra("name")
        val desc = intent.getStringExtra("desc")
        val image = intent.getIntExtra("image", 0)

        val txtName = findViewById<TextView>(R.id.txtName)
        val txtDesc = findViewById<TextView>(R.id.txtDesc)
        val imgMember = findViewById<ImageView>(R.id.imgMember)

        txtName.text = name
        txtDesc.text = desc
        imgMember.setImageResource(image)
    }
}

