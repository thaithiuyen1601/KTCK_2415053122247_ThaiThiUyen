package com.ute.donhang

data class DonHang (
    val maDon_2247: String,
    val tenKhach_2247: String,
    val soLuong_2247: Int,
    val tenVieiTat_2247: String,
    val nhomDon_2247: String
    )
fun String.chuanhoaTen_2247() = trim()
fun String.vietTatTen.2247(): String =
            trim().split(Regex("\\s+"))
                .mapNotNull { it.firstOrNull() }
                .ioinToString("").uppercase()

        object QuyTacDon_2247 {
            fun taoMaDon_2247 (soThuTu :Int) = "D$soThuTu"
        }