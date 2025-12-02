package ui.auth

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.vitoria.task.R



class LoginFragment : Fragment() {

    private val uiHandler = Handler(Looper.getMainLooper())

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_login, container, false)

    }




    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val etEmail = view.findViewById<EditText?>(R.id.etEmail)
        val etSenha = view.findViewById<EditText?>(R.id.etSenha)
        val btnLogin = view.findViewById<Button?>(R.id.btnLogin)
        val btnRegister = view.findViewById<TextView?>(R.id.btnRegister)
        val progressBar = view.findViewById<ProgressBar?>(R.id.progressBarLogin)

        btnLogin?.setOnClickListener {
            val email = etEmail?.text?.toString()?.trim().orEmpty()
            val senha = etSenha?.text?.toString().orEmpty()

            if (email.isEmpty()) {
                etEmail?.error = "Informe o e-mail"
                return@setOnClickListener
            }
            if (senha.isEmpty()) {
                etSenha?.error = "Informe a senha"
                return@setOnClickListener
            }

            progressBar?.visibility = View.VISIBLE
            btnLogin.isEnabled = false

            uiHandler.postDelayed({
                progressBar?.visibility = View.GONE
                btnLogin.isEnabled = true



            }, 1200)
        }

        btnRegister?.setOnClickListener {

        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        uiHandler.removeCallbacksAndMessages(null)
    }



}
