package lucky.app2.customviews

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatButton
import lucky.app2.R

class StylizedButton @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = android.R.attr.buttonStyle
) : AppCompatButton(context, attrs, defStyleAttr) {

    private var cornerRadius: Float = 12f
    private var buttonColor: Int = Color.parseColor("#6200EE")

    init {
        attrs?.let {
            val typedArray = context.obtainStyledAttributes(it, R.styleable.StylizedButton)
            buttonColor = typedArray.getColor(R.styleable.StylizedButton_btnColor, buttonColor)
            val textColor = typedArray.getColor(R.styleable.StylizedButton_btnTextColor, Color.WHITE)
            cornerRadius = typedArray.getDimension(R.styleable.StylizedButton_btnCornerRadius, 24f)
            val text = typedArray.getString(R.styleable.StylizedButton_btnText)
            typedArray.recycle()

            this.text = text ?: this.text
            this.setTextColor(textColor)
            applyStyle()
        }
    }

    private fun applyStyle() {
        val drawable = GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            setColor(buttonColor)
            cornerRadius = this@StylizedButton.cornerRadius
        }
        background = drawable
    }

    // Public method to customize via Kotlin code
    fun setButtonColor(color: Int) {
        this.buttonColor = color
        applyStyle()
    }

    fun setCornerRadius(radius: Float) {
        this.cornerRadius = radius
        applyStyle()
    }
}