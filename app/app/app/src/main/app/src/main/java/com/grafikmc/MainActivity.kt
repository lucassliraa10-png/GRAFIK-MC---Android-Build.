
package com.grafikmc

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(24, 24, 24, 24)
        layout.setBackgroundColor(Color.rgb(12, 12, 18))

        val title = TextView(this)
        title.text = "GRAFIK MC"
        title.textSize = 32f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER

        val subtitle = TextView(this)
        subtitle.text = "TEXTURE ENGINE 3.0"
        subtitle.textSize = 16f
        subtitle.setTextColor(Color.rgb(0, 220, 180))
        subtitle.gravity = Gravity.CENTER

        val description = TextView(this)
        description.text = "Melhore sua experiência no Minecraft!"
        description.textSize = 15f
        description.setTextColor(Color.LTGRAY)
        description.gravity = Gravity.CENTER

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(description)

        setContentView(layout)
    }
}
