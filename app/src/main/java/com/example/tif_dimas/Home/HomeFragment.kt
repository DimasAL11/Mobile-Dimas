package com.example.tif_dimas.Home

import android.content.Context.MODE_PRIVATE
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tif_dimas.Home.Pertemuan5.FifthActivity
import com.example.tif_dimas.AuthActivity
import com.example.tif_dimas.Data.api.CatFactApiClient
import com.example.tif_dimas.Data.api.PhotoApiClient
import com.example.tif_dimas.Home.Pertemuan10.TenthActivity
import com.example.tif_dimas.Home.Pertemuan11.EleventhActivity
import com.example.tif_dimas.Home.Pertemuan14.FourteenthActivity
import com.example.tif_dimas.Home.Pertemuan7.SeventhActivity
import com.example.tif_dimas.Home.pertemuan4.FourthActivity
import com.example.tif_dimas.Home.photo.PhotoAdapter
import com.example.tif_dimas.databinding.FragmentHomeBinding
import kotlinx.coroutines.launch

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        (requireActivity() as AppCompatActivity).setSupportActionBar(binding.toolbar)
        (requireActivity() as AppCompatActivity).supportActionBar?.apply {
            title = "Home"
        }
        val sharedPref = requireContext().getSharedPreferences("user_pref", MODE_PRIVATE)

        binding.btn.setOnClickListener {
            val intent = Intent(requireContext(), FourthActivity::class.java)
            intent.putExtra("name", "Politeknik Caltex Riau")
            intent.putExtra("from", "Rumbai")
            intent.putExtra("age", 25)
            startActivity(intent)
        }

        binding.btntofifth.setOnClickListener {
            startActivity(Intent(requireContext(), FifthActivity::class.java))
        }
//        binding.btnLogout.setOnClickListener {
//            AlertDialog.Builder(requireContext())
//                .setTitle("Logout")
//                .setMessage("Apakah kamu yakin ingin keluar?")
//                .setPositiveButton("Ya") { dialog, _ ->
//                    val editor = sharedPref.edit()
//                    editor.clear()
//                    editor.apply()
//
//                    dialog.dismiss()
//
//                    val intent = Intent(requireContext(), AuthActivity::class.java)
//                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
//                    startActivity(intent)
//                }
//                .setNegativeButton("Batal") { dialog, _ ->
//                    dialog.dismiss()
//                }
//                .show()
//        }
        binding.btntoseventh.setOnClickListener {
            startActivity(Intent(requireContext(), SeventhActivity::class.java))
        }

        binding.btntotenth.setOnClickListener {
            startActivity(Intent(requireContext(), TenthActivity::class.java))
        }
        binding.btntoeleventh.setOnClickListener {
            startActivity(Intent(requireContext(), EleventhActivity::class.java))
        }
        binding.btnRefresh.setOnClickListener {
            loadCatFact()
        }
        binding.btntofourteen.setOnClickListener {
            startActivity(Intent(requireContext(), FourteenthActivity::class.java))
        }
        loadPhoto()
        loadCatFact()
    }
    private fun loadCatFact() {
        lifecycleScope.launch {
            try {
                val response = CatFactApiClient.apiService.getCatFact()
                binding.tvCatFact.text = "\"${response.fact}\""
            } catch (e: Exception) {
                binding.tvCatFact.text = "Gagal mengambil fakta kucing."
            }
        }
    }
    private fun loadPhoto() {
        lifecycleScope.launch {
            try {
                val photos = PhotoApiClient.apiService.getPhotos()
                val adapter = PhotoAdapter(photos)
                binding.rvGallery.adapter = adapter

                /** List Tampil Vertical*/
//                binding.rvGallery.layoutManager = LinearLayoutManager(requireContext())

                /** List Tampil Horizontal */
//                binding.rvGallery.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)

                /** List Tampil Grid */
                binding.rvGallery.layoutManager = GridLayoutManager(requireContext(), 2)

            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Gagal memuat gambar", Toast.LENGTH_SHORT).show()
            }
        }
    }
}