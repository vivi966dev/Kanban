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
import com.google.android.material.appbar.MaterialToolbar
import com.vitoria.task.R

class RegisterFragment : Fragment() {

    private val uiHandler = Handler(Looper.getMainLooper())

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        return inflater.inflate(R.layout.fragment_register, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val toolbar = view.findViewById<MaterialToolbar?>(R.id.toolbarRegister)
        val etEmail = view.findViewById<EditText?>(R.id.etRegisterEmail)
        val etSenha = view.findViewById<EditText?>(R.id.etRegisterSenha)
        val btnEnviar = view.findViewById<Button?>(R.id.btnRegisterEnviar)
        val progressBar = view.findViewById<ProgressBar?>(R.id.progressBarRegister)
        val tvTitle = view.findViewById<TextView?>(R.id.tvToolbarTitle)


        tvTitle?.text = "Registrar"
        toolbar?.setNavigationOnClickListener {

            findNavController().popBackStack()
        }

        btnEnviar?.setOnClickListener {
            val email = etEmail?.text?.toString()?.trim().orEmpty()
            val senha = etSenha?.text?.toString().orEmpty()

            if (email.isEmpty()) {
                etEmail?.error = "Informe o e-mail"
                return@setOnClickListener
            }
            if (senha.length < 6) {
                etSenha?.error = "Senha deve ter ao menos 6 caracteres"
                return@setOnClickListener
            }

            progressBar?.visibility = View.VISIBLE
            btnEnviar.isEnabled = false

            uiHandler.postDelayed({
                progressBar?.visibility = View.GONE
                btnEnviar.isEnabled = true


                findNavController().popBackStack()
            }, 1500)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        uiHandler.removeCallbacksAndMessages(null)
    }
}
