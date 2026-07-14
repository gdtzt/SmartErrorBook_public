package com.smart.errorbook.ui.crop

import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.smart.errorbook.databinding.ActivityCropBinding
import com.smart.errorbook.ui.preview.PreviewActivity
import com.smart.errorbook.utils.ImageUtils

class CropActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCropBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCropBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val imagePath = intent.getStringExtra("image_path") ?: ""

        val bitmap = BitmapFactory.decodeFile(imagePath)
        binding.imageView.setImageBitmap(bitmap)

        binding.btnConfirm.setOnClickListener {
            val croppedBitmap = Bitmap.createBitmap(
                bitmap,
                0,
                0,
                bitmap.width,
                bitmap.height
            )

            val savedPath = ImageUtils.saveImage(this, croppedBitmap)
            val intent = Intent(this, PreviewActivity::class.java)
            intent.putExtra("image_path", savedPath)
            startActivity(intent)
            finish()
        }

        binding.btnCancel.setOnClickListener {
            finish()
        }
    }
}