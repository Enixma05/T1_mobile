//Nama: Fadlullah Hasan
//NIM: F1D02310008

import java.util.Scanner

fun main(){
    val scanner = Scanner(System.`in`)

    println("===== SISTEM PENILAIAN =====\n")
    print("Masukkan Nama Mahasiswa: ")
    val nama = scanner.nextLine()
    print("Masukkan Nilai UTS (0-100): ")
    val nilaiUts = scanner.nextInt().toDouble()
    print("Masukkan Nilai UAS (0-100): ")
    val nilaiUas = scanner.nextInt().toDouble()
    print("Masukkan Nilai Tugas (0-100): ")
    val nilaiTugas = scanner.nextInt().toDouble()

    val nilaiAkhir = (nilaiUts * 0.3) + (nilaiUas * 0.4) + (nilaiTugas * 0.3)

    val grade = when (nilaiAkhir){
        in 85.0..100.0 -> "A"
        in 70.0..84.0 -> "B"
        in 60.0..69.0 -> "C"
        in 50.0..59.0 -> "D"
        in 0.0..49.0 -> "E"
        else -> "Nilai Tidak Valid"
    }

    val keterangan = when (grade){
        "A" -> "Sangat Baik"
        "B" -> "Baik"
        "C" -> "Cukup"
        "D" -> "Kurang"
        "E" -> "Sangat Kurang"
        else -> "Nilai Tidak Valid"
    }

    val status = if (nilaiAkhir >= 60){
        "LULUS"
    } else {
        "TIDAK LULUS"
    }

    println("\n===== HASIL PENILAIAN =====")
    println(String.format("%-12s : %s", "Nama", nama))
    println(String.format("%-12s : %.0f (Bobot 30%%)", "Nilai UTS", nilaiUts))
    println(String.format("%-12s : %.0f (Bobot 40%%)", "Nilai UAS", nilaiUas))
    println(String.format("%-12s : %.0f (Bobot 30%%)", "Nilai Tugas", nilaiTugas))

    println("----------------------------")

    println(String.format("%-12s : %.1f", "Nilai Akhir", nilaiAkhir))
    println(String.format("%-12s : %s", "Grade", grade))
    println(String.format("%-12s : %s", "Keterangan", keterangan))
    println(String.format("%-12s : %s", "Status", status))

    println()

    if (status == "LULUS"){
        println("Selamat! Anda dinyatakan LULUS.")
    } else {
        println("Anda dinyatakan TIDAK LULUS.")
    }
}