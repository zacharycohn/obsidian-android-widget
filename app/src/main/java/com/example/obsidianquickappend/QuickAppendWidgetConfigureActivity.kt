package com.example.obsidianquickappend

import android.app.Activity
import android.appwidget.AppWidgetManager
import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import com.google.android.material.button.MaterialButton

class QuickAppendWidgetConfigureActivity : Activity() {
    private var appWidgetId: Int = AppWidgetManager.INVALID_APPWIDGET_ID

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // If the user backs out, the widget host should cancel placement.
        setResult(RESULT_CANCELED)
        setContentView(R.layout.activity_widget_configure)

        appWidgetId = intent?.extras?.getInt(
            AppWidgetManager.EXTRA_APPWIDGET_ID,
            AppWidgetManager.INVALID_APPWIDGET_ID,
        ) ?: AppWidgetManager.INVALID_APPWIDGET_ID

        if (appWidgetId == AppWidgetManager.INVALID_APPWIDGET_ID) {
            finish()
            return
        }

        val vaultInput = findViewById<EditText>(R.id.config_vault)
        val fileInput = findViewById<EditText>(R.id.config_file)
        val saveButton = findViewById<MaterialButton>(R.id.config_save)

        // Prefill if already configured.
        WidgetPrefs.loadVault(this, appWidgetId)?.let(vaultInput::setText)
        WidgetPrefs.loadFile(this, appWidgetId)?.let(fileInput::setText)

        saveButton.setOnClickListener {
            val vault = vaultInput.text?.toString()?.trim().orEmpty()
            val file = fileInput.text?.toString()?.trim().orEmpty()

            if (vault.isBlank() || file.isBlank()) {
                Toast.makeText(this, R.string.error_missing_config, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            WidgetPrefs.saveVault(this, appWidgetId, vault)
            WidgetPrefs.saveFile(this, appWidgetId, file)

            val manager = AppWidgetManager.getInstance(this)
            QuickAppendWidgetProvider.updateAppWidget(this, manager, appWidgetId)

            val result = Intent().apply {
                putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, appWidgetId)
            }
            setResult(RESULT_OK, result)
            finish()
        }
    }
}

