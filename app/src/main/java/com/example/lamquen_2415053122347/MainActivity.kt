package com.example.lamquen_2415053122347

import android.app.Activity
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.lamquen_2415053122347.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding_2347: ActivityMainBinding
    private var luotCuoi_2347: LuotNhan? = null
    private var soThuTu_2347 =  0
    private var phienNhan_2347 = PhienNhan()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding_2347 = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding_2347.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding_2347.txtSinhVien.text = "Phan Manh Tung - 2415053122347 - 4HLE-UB9B-238U\n"
        binding_2347.btnKiemTra.setOnClickListener {
            kiemTra_2347()
        }
        binding_2347.btnXoa.setOnClickListener {
            xoa_2347()
        }
        binding_2347.btnGhiNhan.setOnClickListener { ghiNhan_2347() }
        hienThiPhien_2347()
    }
    fun kiemTra_2347(){
        val ten = binding_2347.edtTen.text.toString().trim()
        val soLuong = binding_2347.edtSoLuong.text.toString().toIntOrNull()
        val tenHopLe = ten.length in 2..40
        val luongHopLe = soLuong != null && soLuong in 1..9
        binding_2347.edtTen.error = if (tenHopLe) "" else "Ten phai chua 2 den 40 ky tu"
        binding_2347.edtTen.error = if (luongHopLe) null else "SO luong [phai tu 1 den 9"
        if (!tenHopLe || !luongHopLe|| soLuong <=0)
        {
            xoaKetQua_2347()
            return
        }
        soThuTu_2347++
        luotCuoi_2347 = LuotNhan(maLuot_2347 = QuyTacPhieu_2347.taoMaPhieu_2347(soThuTu_2347), hoTen_2347 = ten, soLuong_2347 = soLuong)
        val luot = luotCuoi_2347?: return
        binding_2347.txtMaLuot.text = luot.maLuot_2347
        binding_2347.txtKetQua.text = "Xin chao ${luot.hoTen_2347}, so luong ${luot.soLuong_2347}"
    }
    fun xoa_2347(){
        binding_2347.edtTen.text.clear()
        binding_2347.edtSoLuong.text.clear()
        binding_2347.edtTen.error= null
        binding_2347.edtSoLuong.error = null
        xoaKetQua_2347()
    }
    fun xoaKetQua_2347(){
        luotCuoi_2347 = null
        binding_2347.txtKetQua.text = ""
        binding_2347.txtMaLuot.text = ""
    }
    fun kiemTra_2347(){
        xuLyLuot_2347(congDon = false)
    }
    fun ghiNhan_2347(){
        xuLyLuot_2347(congDon = true)
    }
    private  fun xuLyLuot_2347(congDon: Boolean){
        val ten = binding_2347.edtTen.text.toString().trim()
        val soLuong = binding_2347.edtSoLuong.text.toString().toIntOrNull()
        val tenHopLe = ten.length in 2..40
        binding_2347.edtTen.error = if (tenHopLe) "" else "Ten phai chua 2 den 40 ky tu"
        binding_2347.edtTen.error = when{
            soLuong == null || soLuong !in 1..9 -> "Nhap so nguyen tu 1 - 9"
            congDon && soLuong > 9 -phienNhan_2347.daNhan_2347 ->
        }
        if (!tenHopLe || !luongHopLe|| soLuong <=0)
        {
            xoaKetQua_2347()
            return
        }
    }
}