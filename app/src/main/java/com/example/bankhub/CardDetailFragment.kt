package com.example.bankhub

import android.os.Bundle
import android.text.SpannableStringBuilder
import android.text.Spanned
import android.text.style.RelativeSizeSpan
import android.text.style.SubscriptSpan
import android.text.style.SuperscriptSpan
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.bankhub.databinding.FragmentCardDetailBinding

class CardDetailFragment : Fragment(R.layout.fragment_card_detail) {

    private var _binding: FragmentCardDetailBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: ReceiptAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentCardDetailBinding.bind(view)

        setupToolbar()
        setupRecycler()

        setSpannableBalance(binding.tvBalanceAmount, "12.20")
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }

        binding.toolbar.setOnMenuItemClickListener {
            when (it.itemId) {
                R.id.action_exit -> {
                    requireActivity().onBackPressedDispatcher.onBackPressed()
                    true
                }
                else -> false
            }
        }
    }

    private fun setupRecycler() {

        val data = getDummyData()

        adapter = ReceiptAdapter(data) { item ->

            findNavController().navigate(
                R.id.receiptDetailsFragment
            )
        }

        binding.rvChecks.layoutManager = LinearLayoutManager(requireContext())
        binding.rvChecks.adapter = adapter
    }

    private fun getDummyData(): List<ReceiptModel> {
        return listOf(
            ReceiptModel(R.drawable.ic_store, "BAZARSTORE",  "5 May 2021", "40₼", CheckStatus.RETURNED),
            ReceiptModel(R.drawable.ic_store_zara, "ZARA",  "7 May 2021", "240₼", CheckStatus.PENDING),
            ReceiptModel(R.drawable.ic_store, "BAZARSTORE",  "9 May 2021", "23₼", CheckStatus.RETURNED),
            ReceiptModel(R.drawable.ic_store_zara, "ZARA",  "11 May 2021", "34₼", CheckStatus.CANCELLED),
            ReceiptModel(R.drawable.ic_store, "BAZARSTORE",  "15 May 2021", "19₼", CheckStatus.RETURNED),
            ReceiptModel(R.drawable.ic_store_zara, "ZARA",  "17 May 2021", "56₼", CheckStatus.PENDING),
            ReceiptModel(R.drawable.ic_store, "BAZARSTORE",  "19 May 2021", "78₼", CheckStatus.CANCELLED),
            ReceiptModel(R.drawable.ic_store_zara, "ZARA", "25 May 2021", "96₼", CheckStatus.PENDING)
        )
    }

    private fun setSpannableBalance(textView: TextView, amount: String) {

        val full = "₼$amount"
        val spannable = SpannableStringBuilder(full)

        spannable.setSpan(
            RelativeSizeSpan(0.6f),
            0,
            1,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        )

        spannable.setSpan(
            SuperscriptSpan(),
            0,
            1,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        )

        val dotIndex = full.indexOf(".")

        if (dotIndex != -1) {
            spannable.setSpan(
                RelativeSizeSpan(0.6f),
                dotIndex,
                full.length,
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
            )

            spannable.setSpan(
                SubscriptSpan(),
                dotIndex,
                full.length,
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
            )
        }

        textView.text = spannable
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}