package com.maksimenko

import android.graphics.Color
import android.os.Bundle
import android.text.InputType
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class RegistrationFragment : Fragment() {

    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_registration, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        auth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        val editTextEmail: EditText = view.findViewById(R.id.editTextInput)
        val editTextPassword: EditText = view.findViewById(R.id.editTextPassword)
        val editTextConfirmPassword: EditText = view.findViewById(R.id.editTextConfirmPassword)
        val buttonRegister: Button = view.findViewById(R.id.buttonRegister)
        val buttonToLogin: Button = view.findViewById(R.id.buttonToLogin)

        val buttonEmail = view.findViewById<Button>(R.id.buttonEmail)
        val buttonPhone = view.findViewById<Button>(R.id.buttonPhone)
        buttonEmail?.visibility = View.GONE
        buttonPhone?.visibility = View.GONE

        editTextEmail.hint = "Введите Email"
        editTextEmail.inputType = InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS

        buttonToLogin.setOnClickListener {
            findNavController().navigate(R.id.LoginFragment)
        }

        buttonRegister.setOnClickListener {
            val email = editTextEmail.text.toString().trim()
            val password = editTextPassword.text.toString()
            val confirmPassword = editTextConfirmPassword.text.toString()

            if (email.isEmpty()) {
                Toast.makeText(requireContext(), "Введите Email", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            if (password.isEmpty()) {
                Toast.makeText(requireContext(), "Введите пароль", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            if (confirmPassword.isEmpty()) {
                Toast.makeText(requireContext(), "Повторите пароль", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            if (password != confirmPassword) {
                Toast.makeText(requireContext(), "Пароли не совпадают", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            if (password.length < 8) {
                Toast.makeText(requireContext(), "Пароль должен содержать минимум 8 символов", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            registerUser(email, password)
        }
    }

    private fun registerUser(email: String, password: String) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener(requireActivity()) { task ->
                if (task.isSuccessful) {
                    val user = auth.currentUser
                    Toast.makeText(requireContext(), "Регистрация успешна!", Toast.LENGTH_LONG).show()

                    val userId = user?.uid ?: return@addOnCompleteListener
                    val userData = hashMapOf(
                        "email" to email,
                        "createdAt" to System.currentTimeMillis()
                    )
                    db.collection("users").document(userId).set(userData)
                        .addOnSuccessListener {
                            navigateToMain()
                        }
                        .addOnFailureListener { e ->
                            Toast.makeText(requireContext(), "Ошибка сохранения данных: ${e.message}", Toast.LENGTH_SHORT).show()
                            navigateToMain()
                        }
                } else {
                    Toast.makeText(requireContext(), "Ошибка: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                }
            }
    }

    private fun navigateToMain() {
        findNavController().navigate(R.id.FirstFragment)
    }
}