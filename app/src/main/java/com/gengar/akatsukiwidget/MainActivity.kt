package com.gengar.akatsukiwidget

import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

/**
 * Simple launcher screen to preview the widget and pin it to the home screen.
 */
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btn_add_widget).setOnClickListener {
            pinWidgetToHomeScreen()
        }
    }

    private fun pinWidgetToHomeScreen() {
        val appWidgetManager = AppWidgetManager.getInstance(this)
        val provider = ComponentName(this, AkatsukiClockWidget::class.java)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O &&
            appWidgetManager.isRequestPinAppWidgetSupported
        ) {
            val success = appWidgetManager.requestPinAppWidget(provider, null, null)
            if (!success) {
                Toast.makeText(
                    this,
                    getString(R.string.manual_add_hint),
                    Toast.LENGTH_LONG
                ).show()
            }
        } else {
            Toast.makeText(
                this,
                getString(R.string.manual_add_hint),
                Toast.LENGTH_LONG
            ).show()
        }
    }
}
