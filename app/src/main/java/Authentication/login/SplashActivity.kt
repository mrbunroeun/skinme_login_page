package Authentication.login

import android.graphics.Paint
import android.os.Bundle
import android.os.Handler
import android.view.View
import android.widget.Button
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    private val SPLASH_DURATION = 2300L
    private val ANIM_DURATION = 300L

    private lateinit var splashLayout: View
    private lateinit var loginLayout: View
    private lateinit var signupLayout: View
    private lateinit var resetLayout: View
    private lateinit var successLayout: View

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val container = FrameLayout(this)
        container.layoutParams = FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.MATCH_PARENT,
            FrameLayout.LayoutParams.MATCH_PARENT
        )
        setContentView(container)

        // Inflate all layouts
        splashLayout = layoutInflater.inflate(R.layout.first_loading_page, container, false)
        container.addView(splashLayout)

        loginLayout = layoutInflater.inflate(R.layout.login_page, container, false)
        loginLayout.visibility = View.INVISIBLE
        container.addView(loginLayout)

        signupLayout = layoutInflater.inflate(R.layout.signup_page, container, false)
        signupLayout.visibility = View.INVISIBLE
        container.addView(signupLayout)

        resetLayout = layoutInflater.inflate(R.layout.reset_password_page, container, false)
        resetLayout.visibility = View.INVISIBLE
        container.addView(resetLayout)

        successLayout = layoutInflater.inflate(R.layout.success_login_signup_reset, container, false)
        successLayout.visibility = View.INVISIBLE
        container.addView(successLayout)

        // Underline "Forget Password?" in login page
        val forgetPassword = loginLayout.findViewById<TextView>(R.id.forget_password)
        forgetPassword.paintFlags = forgetPassword.paintFlags or Paint.UNDERLINE_TEXT_FLAG

        // Show login after splash
        Handler(mainLooper).postDelayed({
            splashLayout.animate()
                .alpha(0f)
                .setDuration(ANIM_DURATION)
                .withEndAction {
                    splashLayout.visibility = View.GONE
                    loginLayout.visibility = View.VISIBLE
                    setupNavigation()
                }.start()
        }, SPLASH_DURATION)
    }

    private fun setupNavigation() {
        // LOGIN -> SIGNUP
        val loginToSignup = loginLayout.findViewById<TextView>(R.id.forget_password2) // "Sign Up"
        loginToSignup.setOnClickListener {
            loginLayout.visibility = View.GONE
            signupLayout.visibility = View.VISIBLE
        }


        // SIGNUP -> LOGIN
        val signupToLogin = signupLayout.findViewById<TextView>(R.id.forget_password2) // "Log In"
        signupToLogin.setOnClickListener {
            signupLayout.visibility = View.GONE
            loginLayout.visibility = View.VISIBLE
        }

        // LOGIN -> RESET PASSWORD
        val forgetPassword = loginLayout.findViewById<TextView>(R.id.forget_password)
        forgetPassword.setOnClickListener {
            loginLayout.visibility = View.GONE
            resetLayout.visibility = View.VISIBLE
        }

        // RESET PASSWORD -> LOGIN
        val resetToLogin = resetLayout.findViewById<TextView>(R.id.login_link)
        resetToLogin.setOnClickListener {
            resetLayout.visibility = View.GONE
            loginLayout.visibility = View.VISIBLE
        }

        // BUTTONS -> SUCCESS PAGE
        val loginButton = loginLayout.findViewById<Button>(R.id.button)
        val signupButton = signupLayout.findViewById<Button>(R.id.button)
        val resetButton = resetLayout.findViewById<Button>(R.id.button) // make sure id matches reset layout

        val showSuccess: (View) -> Unit = {
            loginLayout.visibility = View.GONE
            signupLayout.visibility = View.GONE
            resetLayout.visibility = View.GONE
            successLayout.visibility = View.VISIBLE
        }
        // Google login icon
        val googleLogin = loginLayout.findViewById<ImageView>(R.id.imageView5)
        googleLogin.setOnClickListener { showSuccess(successLayout) }

        // Facebook login icon
        val facebookLogin = loginLayout.findViewById<ImageView>(R.id.imageView6)
        facebookLogin.setOnClickListener { showSuccess(successLayout) }

        loginButton.setOnClickListener(showSuccess)
        signupButton.setOnClickListener(showSuccess)
        resetButton.setOnClickListener(showSuccess)

        // SUCCESS PAGE -> BACK TO LOGIN
        val backButton = successLayout.findViewById<TextView>(R.id.textView9) // "Back"
        backButton.setOnClickListener {
            successLayout.visibility = View.GONE
            loginLayout.visibility = View.VISIBLE
        }
    }
}
