package com.example.repostcleaner

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.provider.Settings
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(12, 12, 16)
        window.navigationBarColor = Color.rgb(12, 12, 16)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 48, 28, 28)
            setBackgroundColor(Color.rgb(12, 12, 16))
        }

        val title = TextView(this).apply {
            text = "REPOST CLEANER"
            textSize = 25f
            setTextColor(Color.WHITE)
        }

        root.addView(title)

        val description = TextView(this).apply {
            text = "Удаление репостов TikTok"
            textSize = 16f
            setTextColor(Color.LTGRAY)
            setPadding(0, 20, 0, 20)
        }

        root.addView(description)

        val enable = Button(this).apply {
            text = "Включить службу"
            setOnClickListener {
                startActivity(
                    Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
                )
            }
        }

        root.addView(enable)

        val openTikTok = Button(this).apply {
            text = "Открыть TikTok"
            setOnClickListener {
                val intent =
                    packageManager.getLaunchIntentForPackage(
                        "com.zhiliaoapp.musically"
                    )

                if (intent != null) startActivity(intent)
            }
        }

        root.addView(openTikTok)

        val info = TextView(this).apply {
            text = """
                Как пользоваться:

                1. Включи службу специальных возможностей.
                2. Открой TikTok.
                3. Перейди в профиль → репосты.
                4. Открой меню видео.
                5. Подтверди удаление репоста.

                Чёрный минимализм + фиолетовый стиль.
            """.trimIndent()

            textSize = 15f
            setTextColor(Color.LTGRAY)
            setPadding(0, 25, 0, 0)
        }

        root.addView(info)

        setContentView(root)
    }
}
