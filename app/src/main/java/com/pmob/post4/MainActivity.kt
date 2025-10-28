package com.pmob.post4

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etNama: EditText
    private lateinit var etNIK: EditText
    private lateinit var etKabupaten: EditText
    private lateinit var etKecamatan: EditText
    private lateinit var etDesa: EditText
    private lateinit var etRT: EditText
    private lateinit var etRW: EditText
    private lateinit var rbLaki: RadioButton
    private lateinit var rbPerempuan: RadioButton
    private lateinit var spStatus: Spinner
    private lateinit var btnSimpan: Button
    private lateinit var btnReset: Button
    private lateinit var tvDaftar: TextView

    private val dataList = ArrayList<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Hubungkan view dengan ID di layout
        etNama = findViewById(R.id.etNama)
        etNIK = findViewById(R.id.etNIK)
        etKabupaten = findViewById(R.id.etKabupaten)
        etKecamatan = findViewById(R.id.etKecamatan)
        etDesa = findViewById(R.id.etDesa)
        etRT = findViewById(R.id.etRT)
        etRW = findViewById(R.id.etRW)
        rbLaki = findViewById(R.id.rbLaki)
        rbPerempuan = findViewById(R.id.rbPerempuan)
        spStatus = findViewById(R.id.spStatus)
        btnSimpan = findViewById(R.id.btnSimpan)
        btnReset = findViewById(R.id.btnReset)
        tvDaftar = findViewById(R.id.tvDaftar)

        val statusOptions = arrayOf("Belum Menikah", "Menikah", "Cerai")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, statusOptions)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spStatus.adapter = adapter

        btnSimpan.setOnClickListener { simpanData() }
        btnReset.setOnClickListener { resetData() }
    }

    private fun simpanData() {
        val nama = etNama.text.toString()
        val nik = etNIK.text.toString()
        val kab = etKabupaten.text.toString()
        val kec = etKecamatan.text.toString()
        val desa = etDesa.text.toString()
        val rt = etRT.text.toString()
        val rw = etRW.text.toString()
        val gender = when {
            rbLaki.isChecked -> "Laki-Laki"
            rbPerempuan.isChecked -> "Perempuan"
            else -> ""
        }
        val status = spStatus.selectedItem.toString()

        if (nama.isEmpty() || nik.isEmpty() || kab.isEmpty() || kec.isEmpty() ||
            desa.isEmpty() || rt.isEmpty() || rw.isEmpty() || gender.isEmpty()
        ) {
            Toast.makeText(this, "Semua data harus diisi!", Toast.LENGTH_SHORT).show()
            return
        }

        val data = "${dataList.size + 1}. $nama ($gender) - $status\n" +
                "NIK: $nik\n" +
                "Alamat: RT $rt/RW $rw, $desa, $kec, $kab"

        dataList.add(data)
        tampilkanData()
        Toast.makeText(this, "Data berhasil disimpan!", Toast.LENGTH_SHORT).show()
        kosongkanInput()
    }

    private fun resetData() {
        dataList.clear()
        tampilkanData()
        Toast.makeText(this, "Semua data berhasil dihapus!", Toast.LENGTH_SHORT).show()
    }

    private fun tampilkanData() {
        if (dataList.isEmpty()) {
            tvDaftar.text = "Daftar Warga Negara:\nBelum ada data warga yang tersimpan."
        } else {
            val sb = StringBuilder("Daftar Warga Negara:\n")
            for (d in dataList) {
                sb.append("\n$d\n")
            }
            tvDaftar.text = sb.toString()
        }
    }

    private fun kosongkanInput() {
        etNama.text.clear()
        etNIK.text.clear()
        etKabupaten.text.clear()
        etKecamatan.text.clear()
        etDesa.text.clear()
        etRT.text.clear()
        etRW.text.clear()
        rbLaki.isChecked = false
        rbPerempuan.isChecked = false
        spStatus.setSelection(0)
    }
}
