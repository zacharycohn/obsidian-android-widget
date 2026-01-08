package com.example.obsidianquickappend

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.os.Bundle
import android.view.WindowManager
import android.widget.EditText
import android.widget.Toast
import com.google.android.material.button.MaterialButton

class QuickAppendCaptureActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_capture)

        // Try to pop the keyboard immediately.
        window.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE)

        val appWidgetId = intent?.getIntExtra(EXTRA_APPWIDGET_ID, -1) ?: -1
        val vault = if (appWidgetId >= 0) WidgetPrefs.loadVault(this, appWidgetId) else null
        val file = if (appWidgetId >= 0) WidgetPrefs.loadFile(this, appWidgetId) else null

        if (vault.isNullOrBlank() || file.isNullOrBlank()) {
            Toast.makeText(this, R.string.error_missing_config, Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        val input = findViewById<EditText>(R.id.capture_input)
        val cancel = findViewById<MaterialButton>(R.id.capture_cancel)
        val append = findViewById<MaterialButton>(R.id.capture_append)

        cancel.setOnClickListener { finish() }
        append.setOnClickListener {
            val raw = input.text?.toString().orEmpty()
            val trimmed = raw.trimEnd()
            if (trimmed.isBlank()) {
                Toast.makeText(this, R.string.error_empty_text, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Default: always append a newline.
            val content = if (trimmed.endsWith("\n")) trimmed else "$trimmed\n"

            val uri = ObsidianUri.buildAppendToFileUri(
                vaultName = vault,
                filePath = file,
                content = content,
            )

            try {
                startActivity(Intent(Intent.ACTION_VIEW, uri))
                Toast.makeText(this, R.string.sent_to_obsidian, Toast.LENGTH_SHORT).show()
                finish()
            } catch (e: ActivityNotFoundException) {
                Toast.makeText(this, R.string.error_obsidian_not_found, Toast.LENGTH_LONG).show()
            }
        }
    }

    companion object {
        const val EXTRA_APPWIDGET_ID = "com.example.obsidianquickappend.extra.APPWIDGET_ID"
    }
}

