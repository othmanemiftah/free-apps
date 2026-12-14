package ma.freeapps.demo

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 120, 48, 48)
            setBackgroundColor(Color.WHITE)
        }

        val title = TextView(this).apply {
            text = "Free Apps"
            textSize = 28f
            setTextColor(Color.BLACK)
        }

        val sub = TextView(this).apply {
            text = "Cette app a ete compilee gratuitement sur GitHub Actions."
            textSize = 16f
            setTextColor(Color.DKGRAY)
            setPadding(0, 24, 0, 0)
        }

        layout.addView(title)
        layout.addView(sub)
        setContentView(layout)
    }
}
