package com.example.lakbaytopilipinas

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment

class DestinationDialogFragment(
    private val destination: String,
    private val description: String
) : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val view = LayoutInflater.from(requireContext())
            .inflate(R.layout.dialog_destination, null)

        val tvDestination = view.findViewById<TextView>(R.id.tvDestination)
        val tvDescription = view.findViewById<TextView>(R.id.tvDescription)

        tvDestination.text = "📍 $destination"
        tvDescription.text = description

        return AlertDialog.Builder(requireContext())
            .setView(view)
            .setPositiveButton("Nice!") { dialog, _ -> dialog.dismiss() }
            .create()
    }
}