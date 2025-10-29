package com.za.posttestprakpmob4

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.za.posttestprakpmob4.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var dbWarga: DatabaseWarga
    private lateinit var wargaDao: WargaDao
    private lateinit var appExecutors: AppExecutor

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        appExecutors = AppExecutor()
        dbWarga = DatabaseWarga.getDatabase(applicationContext)
        wargaDao = dbWarga.wargaDao()

        binding.apply {

            val statusList = listOf("Belum Menikah", "Menikah", "Cerai")
            val adapterStatus = ArrayAdapter(
                this@MainActivity,
                android.R.layout.simple_spinner_item,
                statusList
            )
            adapterStatus.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinnerStatus.adapter = adapterStatus

            btnSimpan.setOnClickListener {
                val gender = if (rbLaki.isChecked) "Laki-Laki" else "Perempuan"

                val wargaBaru = Warga(
                    nama = etNama.text.toString(),
                    nik = etNIK.text.toString(),
                    kabupaten = etKabupaten.text.toString(),
                    kecamatan = etKecamatan.text.toString(),
                    desa = etDesa.text.toString(),
                    rt = etRT.text.toString(),
                    rw = etRW.text.toString(),
                    jenisKelamin = gender,
                    statusPernikahan = spinnerStatus.selectedItem.toString()
                )

                appExecutors.diskIO.execute {
                    wargaDao.insert(wargaBaru)

                    runOnUiThread {
                        tampilkanData()
                    }
                }
            }

            btnReset.setOnClickListener {
                appExecutors.diskIO.execute {
                    wargaDao.deleteAll()

                    runOnUiThread {
                        tvData.text = "Belum ada data warga yang tersimpan."
                    }
                }
            }

            tampilkanData()
        }
    }

    private fun tampilkanData() {
        val list = wargaDao.getAllWargaList()
        if (list.isEmpty()) {
            binding.tvData.text = "Belum ada data warga yang tersimpan."
        } else {
            val sb = StringBuilder()
            list.forEachIndexed { index, it ->
                sb.append("${index + 1}. ${it.nama} (${it.jenisKelamin}) - ${it.statusPernikahan}\n")
                sb.append("NIK: ${it.nik}\n")
                sb.append("Alamat: RT ${it.rt}/RW ${it.rw}, ${it.desa}, ${it.kecamatan}, ${it.kabupaten}\n\n")
            }
            binding.tvData.text = sb.toString().trim()
        }
    }

}
