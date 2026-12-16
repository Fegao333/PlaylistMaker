package com.example.playlistmaker


import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.switchmaterial.SwitchMaterial
class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        setContentView(R.layout.activity_settings)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val shareButton = findViewById<Button>(R.id.share_button)
        val backSettingsButton = findViewById<ImageButton>(R.id.backSetting)
        val agreementButton = findViewById<Button>(R.id.agreement_button)
        val supportButton = findViewById<Button>(R.id.support_button)
        val themeSwitcher = findViewById<SwitchMaterial>(R.id.themeSwitcher)
        val prefs = getSharedPreferences("theme_prefs", MODE_PRIVATE)
        val savedTheme = prefs.getBoolean("dark_theme", false)
        themeSwitcher.isChecked = savedTheme
        themeSwitcher.setOnCheckedChangeListener { switcher, checked ->
            (applicationContext as App).switchTheme(    checked)
        val sharedPrefs = getSharedPreferences("theme_prefs", MODE_PRIVATE)
        sharedPrefs.edit().putBoolean("dark_theme",checked).apply()}
        agreementButton.setOnClickListener {
            val url = getString(R.string.practicum_offer)
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        }

        supportButton.setOnClickListener {
            val emailIntent = Intent(Intent.ACTION_SEND).apply {
                type = "message/rfc822"
                putExtra(Intent.EXTRA_EMAIL, arrayOf(getString(R.string.my_mail)))
                putExtra(Intent.EXTRA_SUBJECT, getString(R.string.support_mail_main))
                putExtra(Intent.EXTRA_TEXT, getString(R.string.support_mail_body))
            }
            startActivity(Intent.createChooser(emailIntent, getString(R.string.send_mail)))
        }
        backSettingsButton.setOnClickListener {
            finish()
        }
        shareButton.setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, getString(R.string.share_app_text))
            }
            startActivity(shareIntent)
        }
    }
}
