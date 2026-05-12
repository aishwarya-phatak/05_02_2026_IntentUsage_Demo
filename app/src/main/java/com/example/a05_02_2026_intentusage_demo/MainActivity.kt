package com.example.a05_02_2026_intentusage_demo

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.a05_02_2026_intentusage_demo.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    lateinit var activityMainBinding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        activityMainBinding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(activityMainBinding.root)

        activityMainBinding.btnCall.setOnClickListener {
            val intent = Intent("android.intent.action.DIAL")
            intent.setData(
                Uri.parse(
                    activityMainBinding.edtUri.text.toString()
                )
            )
        }

        activityMainBinding.openWebsite.setOnClickListener {
            val intent = Intent("android.intent.action.VIEW")
            intent.action = "in.bitcode.intent.action.VIEW"

            intent.setData(
                Uri.parse(
                    activityMainBinding.edtUri.text.toString()
                )
            )
        }

        activityMainBinding.btnShare.setOnClickListener {
            val intent = Intent("in.bitcode.intent.action.SHARE")
            intent.setData(
                Uri.parse(activityMainBinding.edtUri.text.toString())
            )
        }

        activityMainBinding.btnViewImage.setOnClickListener {
            val intent = Intent("android.intent.action.VIEW")
            intent.setDataAndType(
                Uri.parse(
                    activityMainBinding.edtUri.text.toString()
                ),
                "image/*"
            )
        }

        activityMainBinding.btnPlayVideo.setOnClickListener {
            val intent = Intent("android.intent.action.VIEW")
            intent.setDataAndType(
                Uri.parse(
                    activityMainBinding.edtUri.text.toString()
                ), "video/mp4"
            )
        }

        activityMainBinding.openPDF.setOnClickListener {
            val intent = Intent("android.intent.action.OPEN_DOCUMENT")
            intent.setData(Uri.parse(activityMainBinding.edtUri.text.toString()))
        }

        activityMainBinding.playAudio.setOnClickListener {
            val intent = Intent("android.intent.action.VIEW")
            intent.setDataAndType(
                Uri.parse(activityMainBinding.edtUri.text.toString()),
                "audio/mp3"
            )
        }
    }
}