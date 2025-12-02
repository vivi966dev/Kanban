package com.vitoria.task.ui.auth

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.vitoria.task.R
import com.vitoria.task.databinding.FragmentRecoverAccountBinding


private val FragmentRecoverAccountBinding.root: View?

class RecoverAccountFragment : Fragment() { // Changed from RegisterFragment

    private var _binding: FragmentRecoverAccountBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentRecoverAccountBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

private fun FragmentRecoverAccountBinding.Companion.inflate(
    inflater: LayoutInflater,
    container: ViewGroup?,
    bool: Boolean
): FragmentRecoverAccountBinding? {
    TODO("Not yet implemented")
}

class FragmentRecoverAccountBinding {
    companion object

}
