package lucky.app2

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val email = intent.getStringExtra(EXTRA_EMAIL).orEmpty()
        val phone = intent.getStringExtra(EXTRA_PHONE).orEmpty()

        findViewById<TextView>(R.id.tvSubmittedEmail).text = getString(R.string.result_email, email)
        findViewById<TextView>(R.id.tvSubmittedPhone).text = getString(R.string.result_phone, phone)
        findViewById<Button>(R.id.btnBack).setOnClickListener {
            finish()
        }
    }

    companion object {
        const val EXTRA_EMAIL = "lucky.app2.EXTRA_EMAIL"
        const val EXTRA_PHONE = "lucky.app2.EXTRA_PHONE"
    }
}
