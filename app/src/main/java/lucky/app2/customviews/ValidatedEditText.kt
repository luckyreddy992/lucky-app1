package lucky.app2.customviews

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.text.Editable
import android.text.TextWatcher
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatEditText
import lucky.app2.R

class ValidatedEditText @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = android.R.attr.editTextStyle
) : AppCompatEditText(context, attrs, defStyleAttr) {

    enum class ValidationType { EMAIL, PHONE, PASSWORD, NONE }

    private var validationType = ValidationType.NONE
    private var normalBorderColor = Color.parseColor("#CCCCCC")
    private var errorBorderColor = Color.parseColor("#B00020")
    private var cornerRadius = 16f

    init {
        attrs?.let {
            val typedArray = context.obtainStyledAttributes(it, R.styleable.ValidatedEditText)
            val hint = typedArray.getString(R.styleable.ValidatedEditText_hintText)
            val typeOrdinal = typedArray.getInt(R.styleable.ValidatedEditText_validationType, 3)
            validationType = ValidationType.values()[typeOrdinal]
            errorBorderColor = typedArray.getColor(R.styleable.ValidatedEditText_errorColor, errorBorderColor)
            normalBorderColor = typedArray.getColor(R.styleable.ValidatedEditText_normalBorderColor, normalBorderColor)
            cornerRadius = typedArray.getDimension(R.styleable.ValidatedEditText_cornerRadius, cornerRadius)
            typedArray.recycle()

            this.hint = hint ?: this.hint
        }

        updateBorder(normalBorderColor)
        setupValidationListener()
    }

    private fun setupValidationListener() {
        addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                if (validationType != ValidationType.NONE) {
                    validateInput(s.toString())
                }
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun validateInput(input: String, showErrorWhenEmpty: Boolean = false): Boolean {
        val trimmed = input.trim()
        val isValid = when (validationType) {
            ValidationType.EMAIL -> android.util.Patterns.EMAIL_ADDRESS.matcher(trimmed).matches()
            ValidationType.PHONE -> {
                val digitCount = trimmed.count { it.isDigit() }
                android.util.Patterns.PHONE.matcher(trimmed).matches() && digitCount >= 10
            }
            ValidationType.PASSWORD -> trimmed.length >= 6
            ValidationType.NONE -> true
        }

        val showNormal = isValid || (trimmed.isEmpty() && !showErrorWhenEmpty)
        updateBorder(if (showNormal) normalBorderColor else errorBorderColor)
        if (isValid) {
            error = null
        }
        return isValid
    }

    private fun updateBorder(color: Int) {
        val drawable = GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            setColor(Color.WHITE)
            setStroke(4, color)
            cornerRadius = this@ValidatedEditText.cornerRadius
        }
        background = drawable
    }

    fun isValid(): Boolean {
        return validateInput(text?.toString().orEmpty(), showErrorWhenEmpty = true)
    }

    fun setValidationType(type: ValidationType) {
        this.validationType = type
        validateInput(text.toString())
    }
}