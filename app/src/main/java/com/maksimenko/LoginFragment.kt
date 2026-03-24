package com.maksimenko

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.google.firebase.auth.FirebaseAuth

class LoginFragment : Fragment() {

    private lateinit var auth: FirebaseAuth

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_login, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        auth = FirebaseAuth.getInstance()

        val editTextEmailPhone: EditText = view.findViewById(R.id.editTextTextEmailAddress)
        val editTextPassword: EditText = view.findViewById(R.id.editTextTextPassword)
        val checkBoxAutoLogin: CheckBox = view.findViewById(R.id.checkBox)
        val buttonLogin: Button = view.findViewById(R.id.buttonLogin)
        val buttonToRegistration: Button = view.findViewById(R.id.buttonToRegistration)

        editTextEmailPhone.hint = "Email"

        buttonToRegistration.setOnClickListener {
            findNavController().navigate(R.id.RegistrationFragment)
        }

        buttonLogin.setOnClickListener {
            val email = editTextEmailPhone.text.toString().trim()
            val password = editTextPassword.text.toString()
            val autoLogin = checkBoxAutoLogin.isChecked

            if (email.isEmpty()) {
                Toast.makeText(requireContext(), "Введите Email", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            if (password.isEmpty()) {
                Toast.makeText(requireContext(), "Введите пароль", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(requireActivity()) { task ->
                    if (task.isSuccessful) {
                        Toast.makeText(requireContext(), "Вход выполнен успешно!", Toast.LENGTH_LONG).show()

                        SharedPreference.setAutoLogin(autoLogin)

                        navigateToMain()
                    } else {
                        Toast.makeText(requireContext(), "Ошибка входа: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                    }
                }
        }
    }

    private fun navigateToMain() {
        findNavController().navigate(R.id.FirstFragment)
    }
}