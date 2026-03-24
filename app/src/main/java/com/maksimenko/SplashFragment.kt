package com.maksimenko

import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import androidx.fragment.app.Fragment
import androidx.navigation.NavOptions
import androidx.navigation.fragment.findNavController
import com.google.firebase.auth.FirebaseAuth
import com.maksimenko.R

class SplashFragment : Fragment() {

    private var progressBar: ProgressBar? = null
    private val handler = Handler(Looper.getMainLooper())

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_splash, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        progressBar = view.findViewById(R.id.progressBar)
        progressBar?.visibility = View.VISIBLE

        SharedPreference.init(requireContext())

        handler.postDelayed({
            if (isAdded) {
                checkUserAndNavigate()
            }
        }, 1777)
    }

    private fun checkUserAndNavigate() {
        val navController = findNavController()
        val currentUser = FirebaseAuth.getInstance().currentUser
        val isAutoLogin = SharedPreference.isAutoLoginEnabled()

        val destinationId = when {
            currentUser != null && isAutoLogin -> R.id.FirstFragment
            currentUser != null && !isAutoLogin -> R.id.LoginFragment
            else -> R.id.RegistrationFragment
        }

        // Создаём NavOptions для очистки стека
        val navOptions = NavOptions.Builder()
            .setPopUpTo(R.id.nav_graph, true)
            .build()

        // Выполняем переход
        navController.navigate(destinationId, null, navOptions)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        handler.removeCallbacksAndMessages(null)
        progressBar = null
    }
}