package com.hilalalabiyyu.pertemuan4

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
import com.hilalalabiyyu.pertemuan4.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var db: DatabaseWarga

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = DatabaseWarga(this)

        // Spinner Status Pernikahan
        val statusList = listOf("Belum Menikah", "Sudah Menikah")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, statusList)
        binding.spinnerStatus.adapter = adapter

        tampilkanData()

        binding.btnSimpan.setOnClickListener { simpanData() }
        binding.btnReset.setOnClickListener { hapusSemuaData() }
    }

    private fun simpanData() {
        val nama = binding.edtNama.text.toString()
        val nik = binding.edtNik.text.toString()
        val kabupaten = binding.edtKabupaten.text.toString()
        val kecamatan = binding.edtKecamatan.text.toString()
        val desa = binding.edtDesa.text.toString()
        val rt = binding.edtRt.text.toString()
        val rw = binding.edtRw.text.toString()
        val statusPernikahan = binding.spinnerStatus.selectedItem.toString()

        val jenisKelamin = when (binding.radioGroup.checkedRadioButtonId) {
            binding.rbLaki.id -> "Laki-Laki"
            binding.rbPerempuan.id -> "Perempuan"
            else -> ""
        }

        if (nama.isEmpty() || nik.isEmpty() || kabupaten.isEmpty() ||
            kecamatan.isEmpty() || desa.isEmpty() || rt.isEmpty() ||
            rw.isEmpty() || jenisKelamin.isEmpty()
        ) {
            Toast.makeText(this, "Harap isi semua data!", Toast.LENGTH_SHORT).show()
            return
        }

        val warga = DataWarga(
            nama = nama,
            nik = nik,
            kabupaten = kabupaten,
            kecamatan = kecamatan,
            desa = desa,
            rt = rt,
            rw = rw,
            jenisKelamin = jenisKelamin,
            statusPernikahan = statusPernikahan
        )

        if (db.tambahWarga(warga)) {
            Snackbar.make(binding.root, "Data berhasil disimpan!", Snackbar.LENGTH_SHORT).show()
            kosongkanInput()
            tampilkanData()
        } else {
            Toast.makeText(this, "Gagal menyimpan data!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun hapusSemuaData() {
        db.hapusSemuaWarga()
        tampilkanData()
        Snackbar.make(binding.root, "Semua data berhasil dihapus!", Snackbar.LENGTH_SHORT).show()
    }

    private fun tampilkanData() {
        val daftar = db.ambilSemuaWarga()
        if (daftar.isEmpty()) {
            binding.txtDaftar.text = "Belum ada data warga yang tersimpan."
        } else {
            val teks = StringBuilder()
            daftar.forEachIndexed { index, w ->
                teks.append("${index + 1}. ${w.nama} (${w.jenisKelamin}) - ${w.statusPernikahan}\n")
                teks.append("NIK: ${w.nik}\n")
                teks.append("Alamat: RT ${w.rt}/RW ${w.rw}, ${w.desa}, ${w.kecamatan}, ${w.kabupaten}\n\n")
            }
            binding.txtDaftar.text = teks.toString()
        }
    }

    private fun kosongkanInput() {
        binding.edtNama.text.clear()
        binding.edtNik.text.clear()
        binding.edtKabupaten.text.clear()
        binding.edtKecamatan.text.clear()
        binding.edtDesa.text.clear()
        binding.edtRt.text.clear()
        binding.edtRw.text.clear()
        binding.radioGroup.clearCheck()
        binding.spinnerStatus.setSelection(0)
    }
}
