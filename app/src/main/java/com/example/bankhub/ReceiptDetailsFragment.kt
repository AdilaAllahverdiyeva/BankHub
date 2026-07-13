package com.example.bankhub

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.example.bankhub.databinding.FragmentReceiptDetailsBinding

class ReceiptDetailsFragment : Fragment(R.layout.fragment_receipt_details) {

    private var _binding: FragmentReceiptDetailsBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentReceiptDetailsBinding.bind(view)

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}