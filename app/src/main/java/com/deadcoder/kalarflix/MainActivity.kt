package com.deadcoder.kalarflix

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.ColorDrawable
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.widget.*
import android.text.InputType
import android.content.Context

class MainActivity : Activity() {
    private lateinit var root: FrameLayout
    private var home = false
    private lateinit var user: EditText
    private lateinit var pass: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN)
        showLogin()
    }

    private fun dp(v: Float) = (v * resources.displayMetrics.density).toInt()
    private fun place(view: View, x: Float, y: Float, w: Float, h: Float) {
        val p = FrameLayout.LayoutParams(dp(w), dp(h))
        p.leftMargin = (resources.displayMetrics.widthPixels * x).toInt()
        p.topMargin = (resources.displayMetrics.heightPixels * y).toInt()
        root.addView(view, p)
    }
    private fun background(id: Int) {
        root = FrameLayout(this)
        root.setBackgroundColor(Color.BLACK)
        val image = ImageView(this)
        image.setImageResource(id)
        image.scaleType = ImageView.ScaleType.FIT_XY
        root.addView(image, FrameLayout.LayoutParams(-1,-1))
        setContentView(root)
    }
    private fun field(hint: String, type: Int): EditText {
        return EditText(this).apply {
            this.hint = hint
            setSingleLine(true)
            inputType = type
            textSize = 14f
            setTextColor(Color.WHITE)
            setHintTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(14f),0,dp(14f),0)
            background = android.graphics.drawable.GradientDrawable().apply {
                setColor(0xCC11151D.toInt()); cornerRadius=dp(10f).toFloat()
                setStroke(dp(1f),0x88D7A34B.toInt())
            }
        }
    }
    private fun showLogin() {
        home = false
        background(R.drawable.login_reference)
        user = field("Username", InputType.TYPE_CLASS_TEXT)
        pass = field("Password", InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD)
        // Transparent/near-transparent native input areas aligned over the exact screenshot fields.
        place(user, .10f, .574f, .80f, .052f)
        place(pass, .10f, .655f, .80f, .052f)
        val login = Button(this).apply {
            text = "LOGIN"; textSize=15f; setTextColor(Color.WHITE)
            background = android.graphics.drawable.GradientDrawable().apply {
                colors=intArrayOf(0xFFE20B24.toInt(),0xFFB80019.toInt())
                cornerRadius=dp(12f).toFloat()
            }
            setOnClickListener {
                if (user.text.isNullOrBlank() || pass.text.isNullOrBlank()) {
                    Toast.makeText(this@MainActivity,"Enter username and password",Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this@MainActivity,"Server connection will be added later",Toast.LENGTH_LONG).show()
                    showHome()
                }
            }
        }
        place(login,.10f,.738f,.80f,.060f)
        val request = TextView(this).apply {
            text="Don't have a key? Request one"; setTextColor(Color.WHITE); textSize=11f
            gravity=Gravity.CENTER
            setOnClickListener { Toast.makeText(this@MainActivity,"Telegram key request will be connected later",Toast.LENGTH_LONG).show() }
        }
        place(request,.20f,.802f,.60f,.035f)
    }
    private fun showHome() {
        home = true
        background(R.drawable.home_reference)
        // The supplied reference image is kept as the exact visual surface.
        // Native touch targets provide basic navigation without changing its appearance.
        val back = TextView(this).apply {
            setOnClickListener { showLogin() }
        }
        place(back,.00f,.00f,.16f,.09f)
        val search = EditText(this).apply {
            hint=""; setSingleLine(); textSize=12f; setTextColor(Color.WHITE)
            background=ColorDrawable(Color.TRANSPARENT)
        }
        place(search,.18f,.035f,.38f,.045f)
        val category = View(this)
        place(category,.02f,.13f,.96f,.09f)
        val feature = View(this)
        place(feature,.03f,.22f,.94f,.25f)
        val rows = View(this)
        place(rows,.02f,.49f,.96f,.40f)
        // Return-to-login hotspot for the account/profile control.
        val profile = TextView(this).apply { setOnClickListener { showLogin() } }
        place(profile,.84f,.00f,.14f,.09f)
    }
    override fun onBackPressed() {
        if (home) showLogin() else super.onBackPressed()
    }
}
