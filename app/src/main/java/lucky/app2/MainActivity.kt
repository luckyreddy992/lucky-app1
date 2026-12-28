package lucky.app2

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import lucky.app2.customviews.StylizedButton
import lucky.app2.customviews.ValidatedEditText

class MainActivity : AppCompatActivity() {

    private var currentToast: Toast? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etEmail = findViewById<ValidatedEditText>(R.id.etEmail)
        val etPhone = findViewById<ValidatedEditText>(R.id.etPhone)
        val btnSubmit = findViewById<StylizedButton>(R.id.btnSubmit)

        // Customize via Kotlin code dynamically
        btnSubmit.setOnClickListener {
            val emailValid = etEmail.isValid()
            val phoneValid = etPhone.isValid()
            Log.d(TAG, "SUBMIT clicked: emailValid=$emailValid, phoneValid=$phoneValid")

            if (emailValid && phoneValid) {
                btnSubmit.setButtonColor(ContextCompat.getColor(this, R.color.teal_200))
                showToast(getString(R.string.validation_passed))

                val intent = Intent(this, ResultActivity::class.java).apply {
                    putExtra(ResultActivity.EXTRA_EMAIL, etEmail.text?.toString()?.trim().orEmpty())
                    putExtra(ResultActivity.EXTRA_PHONE, etPhone.text?.toString()?.trim().orEmpty())
                }
                Log.d(TAG, "Navigating to ResultActivity")
                startActivity(intent)
            } else {
                btnSubmit.setButtonColor(ContextCompat.getColor(this, R.color.purple_500))
                if (!emailValid) {
                    etEmail.error = getString(R.string.error_invalid_email)
                }
                if (!phoneValid) {
                    etPhone.error = getString(R.string.error_invalid_phone)
                }

                val message = when {
                    !emailValid && !phoneValid -> getString(R.string.error_invalid_both)
                    !emailValid -> getString(R.string.error_invalid_email)
                    else -> getString(R.string.error_invalid_phone)
                }
                Log.d(TAG, "Validation failed: $message")
                showToast(message)

                if (!emailValid) etEmail.requestFocus() else etPhone.requestFocus()
            }
        }
    }

    override fun onDestroy() {
        currentToast?.cancel()
        currentToast = null
        super.onDestroy()
    }

    private fun showToast(message: String) {
        currentToast?.cancel()
        currentToast = Toast.makeText(this, message, Toast.LENGTH_SHORT).also { it.show() }
    }

    companion object {
        private const val TAG = "SUBMIT_DEBUG"
    }
}