package com.example.projectbp2.ui.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AlertDialog
import androidx.cardview.widget.CardView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.projectbp2.R

class ProfileFragment : Fragment(R.layout.fragment_profile) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val cardAbout = view.findViewById<CardView>(R.id.cardAbout)
        val cardRateApp = view.findViewById<CardView>(R.id.cardRateApp)
        val cardLogout = view.findViewById<CardView>(R.id.cardLogout)

        cardAbout.setOnClickListener {
            findNavController().navigate(R.id.aboutFragment)
        }

        cardRateApp.setOnClickListener {
            showRateAppDialog()
        }

        cardLogout.setOnClickListener {
            showLogoutDialog()
        }
    }

    private fun showRateAppDialog() {
        val dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_rate_app, null)
        val dialog = AlertDialog.Builder(requireContext())
            .setView(dialogView)
            .create()

        dialogView.findViewById<Button>(R.id.btnSubmitRating).setOnClickListener {
            // Handle rating submission logic here
            dialog.dismiss()
        }

        dialog.show()
    }

    private fun showLogoutDialog() {
        val dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_logout, null)
        val dialog = AlertDialog.Builder(requireContext())
            .setView(dialogView)
            .create()

        dialogView.findViewById<Button>(R.id.btnCancel).setOnClickListener {
            dialog.dismiss()
        }

        dialogView.findViewById<Button>(R.id.btnConfirm).setOnClickListener {
            // Menutup aplikasi
            dialog.dismiss()
            requireActivity().finish()
        }

        dialog.show()
    }
}
