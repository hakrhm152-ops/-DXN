package com.ali.dxnkeyboard

import android.graphics.Color
import android.inputmethodservice.InputMethodService
import android.util.TypedValue
import android.view.View
import android.widget.Button
import android.widget.LinearLayout

class AliDxnKeyboardService : InputMethodService() {

    private var isArabic = true
    private lateinit var row1: LinearLayout
    private lateinit var row2: LinearLayout
    private lateinit var row3: LinearLayout
    private lateinit var rowEmojis: LinearLayout

    private val arRows = listOf(
        listOf("ض", "ص", "ث", "ق", "ف", "غ", "ع", "ه", "خ", "ح", "ج"),
        listOf("ش", "س", "ي", "ب", "ل", "ا", "ت", "ن", "م", "ك"),
        listOf("ظ", "ط", "ذ", "د", "ز", "ر", "و", "ة", "ى", "⌫")
    )

    private val enRows = listOf(
        listOf("Q", "W", "E", "R", "T", "Y", "U", "I", "O", "P"),
        listOf("A", "S", "D", "F", "G", "H", "J", "K", "L"),
        listOf("Z", "X", "C", "V", "B", "N", "M", "⌫")
    )

    private val quickEmojis = listOf("💛", "🖤", "✨", "🌟", "🔥", "👑", "🌹", "💫", "🤝", "🌿")

    override fun onCreateInputView(): View {
        val root = layoutInflater.inflate(R.layout.keyboard_view, null)

        rowEmojis = root.findViewById(R.id.row_emojis)
        row1 = root.findViewById(R.id.row_1)
        row2 = root.findViewById(R.id.row_2)
        row3 = root.findViewById(R.id.row_3)

        populateRow(rowEmojis, quickEmojis)
        renderKeys()

        val spaceBtn = root.findViewById<Button>(R.id.btn_space)
        spaceBtn.setOnClickListener {
            currentInputConnection?.commitText(" ", 1)
        }

        root.findViewById<Button>(R.id.btn_lang).setOnClickListener {
            isArabic = !isArabic
            spaceBtn.text = if (isArabic) "✦ المطور علي • DXN ✦" else "✦ DEV ALI • DXN ✦"
            renderKeys()
        }

        root.findViewById<Button>(R.id.btn_comma).setOnClickListener {
            currentInputConnection?.commitText(if (isArabic) "،" else ",", 1)
        }

        root.findViewById<Button>(R.id.btn_dot).setOnClickListener {
            currentInputConnection?.commitText(".", 1)
        }

        root.findViewById<Button>(R.id.btn_enter).setOnClickListener {
            currentInputConnection?.commitText("\n", 1)
        }

        root.findViewById<Button>(R.id.btn_phrase_dxn).setOnClickListener {
            currentInputConnection?.commitText("✨ مرحباً بك في عالم الصحة والثراء مع DXN ✨", 1)
        }

        root.findViewById<Button>(R.id.btn_shortcut).setOnClickListener {
            currentInputConnection?.commitText("★彡[ المطور علي • DXN ]彡★", 1)
        }

        root.findViewById<Button>(R.id.btn_symbols).setOnClickListener {
            currentInputConnection?.commitText("❖ ✦ ★ ♛ 💛 🖤", 1)
        }

        root.findViewById<Button>(R.id.btn_emoji_bar).setOnClickListener {
            currentInputConnection?.commitText("💛🖤✨", 1)
        }

        return root
    }

    private fun renderKeys() {
        val current = if (isArabic) arRows else enRows
        populateRow(row1, current[0])
        populateRow(row2, current[1])
        populateRow(row3, current[2])
    }

    private fun populateRow(container: LinearLayout, keys: List<String>) {
        container.removeAllViews()
        for (label in keys) {
            val btn = Button(this).apply {
                text = label
                isAllCaps = false
                setPadding(0, 0, 0, 0)
                setTextSize(TypedValue.COMPLEX_UNIT_SP, 16f)
                if (label == "⌫") {
                    setBackgroundResource(R.drawable.bg_space)
                    setTextColor(Color.parseColor("#08080A"))
                } else {
                    setBackgroundResource(R.drawable.bg_key)
                    setTextColor(Color.parseColor("#FFF59D"))
                }
                layoutParams = LinearLayout.LayoutParams(
                    0,
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    if (label == "⌫") 1.4f else 1f
                ).apply {
                    setMargins(3, 1, 3, 1)
                }
                setOnClickListener {
                    if (label == "⌫") {
                        currentInputConnection?.deleteSurroundingText(1, 0)
                    } else {
                        currentInputConnection?.commitText(label, 1)
                    }
                }
            }
            container.addView(btn)
        }
    }
}

