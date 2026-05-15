package com.yatrimitra.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.yatrimitra.YatriMitraApp
import com.yatrimitra.databinding.FragmentHistoryBinding
import com.yatrimitra.ui.adapter.ArrivalAdapter
import com.yatrimitra.ui.viewmodel.MelaViewModel
import com.yatrimitra.ui.viewmodel.MelaViewModelFactory
import kotlinx.coroutines.launch

class HistoryFragment : Fragment() {

    private var _binding: FragmentHistoryBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MelaViewModel by activityViewModels {
        MelaViewModelFactory((requireActivity().application as YatriMitraApp).database)
    }

    private val adapter = ArrivalAdapter()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHistoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.rvArrivals.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@HistoryFragment.adapter
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.recentArrivals.collect { arrivals ->
                        adapter.submitList(arrivals)
                    }
                }
                launch {
                    viewModel.totalArrivals.collect { count ->
                        binding.tvTotalArrivals.text = "Total arrivals logged: $count"
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
