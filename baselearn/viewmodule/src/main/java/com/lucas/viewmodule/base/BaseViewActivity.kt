package com.lucas.viewmodule.base

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.lucas.viewmodule.R

class BaseViewActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.layout_activity_base_view)

    }
}