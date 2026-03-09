//Nama: Fadlullah Hasan
//NIM: F1D02310008

import java.util.Scanner

data class NilaiMahasiswa(
    val nim: String,
    val nama: String,
    val mataKuliah: String,
    val nilai: Int
)

fun getGrade(nilai: Int): String {
    return when (nilai) {
        in 85..100 -> "A"
        in 70..84 -> "B"
        in 60..69 -> "C"
        in 50..59 -> "D"
        in 0..49 -> "E"
        else -> "Nilai Tidak Valid"
    }
}

fun main(){

    val scanner = Scanner(System.`in`)

    val mahasiswa1 = NilaiMahasiswa("A0001", "Ahmad", "Kecerdasan Buatan", 90)
    val mahasiswa2 = NilaiMahasiswa("A0002", "Budi", "Aljabar Linear", 80)
    val mahasiswa3 = NilaiMahasiswa("A0003", "Caca", "Pemrogramman", 70)
    val mahasiswa4 = NilaiMahasiswa("A0004", "Dani", "Matematika Diskrit", 75)
    val mahasiswa5 = NilaiMahasiswa("A0005", "Eka", "Kalkulus", 60)
    val mahasiswa6 = NilaiMahasiswa("A0006", "Firza", "Sistem Operasi", 85)
    val mahasiswa7 = NilaiMahasiswa("A0007", "Gandi", "Jaringan", 95)
    val mahasiswa8 = NilaiMahasiswa("A0008", "Hendra", "Basis Data", 65)
    val mahasiswa9 = NilaiMahasiswa("A0009", "Indah", "Struktur Data", 50)
    val mahasiswa10 = NilaiMahasiswa("A0010", "Junet", "Statistika", 55)

    val mahasiswa = listOf(
        mahasiswa1,
        mahasiswa2,
        mahasiswa3,
        mahasiswa4,
        mahasiswa5,
        mahasiswa6,
        mahasiswa7,
        mahasiswa8,
        mahasiswa9,
        mahasiswa10
    )

    //Operasi 1
    //Tampilkan semua data mahasiswa
    println("===== DATA NILAI MAHASISWA =====")
    println(String.format("%-4s %-10s %-15s %-20s %-5s",
        "No","NIM","Nama","MataKuliah","Nilai"))
    var no = 1
    for ((nim, nama, mataKuliah, nilai) in mahasiswa){
        println(String.format("%-4d %-10s %-15s %-20s %-5d",
            no, nim, nama, mataKuliah, nilai))
        no++
    }

    println("\n===== STATISTIK =====")
    val totalMahasiswa = mahasiswa.size
    val rataRata = mahasiswa.map{it.nilai}.average()
    val tertinggi = mahasiswa.maxByOrNull{it.nilai}
    val terendah = mahasiswa.minByOrNull{it.nilai}

    println("Total Mahasiswa : $totalMahasiswa")
    //Operasi 4
    //Hitung rata-rata nilai keseluruhan
    println("Rata-rata Nilai : %.1f".format(rataRata))

    //Operasi 5
    //Cari mahasiswa dengan nilai tertinggi
    println("Nilai Tertinggi : ${tertinggi?.nilai} (${tertinggi?.nama})")

    //Operasi 6
    //Cari mahasiswa dengan nilai terendah
    println("Nilai Terendah  : ${terendah?.nilai} (${terendah?.nama})")

    //Operasi 2
    //Filter mahasiswa yang lulus (nilai >= 70)
    println("\n===== MAHASISWA LULUS =====")
    val lulus = mahasiswa.filter{it.nilai >= 70}
    var nomor = 1
    for (mhs in lulus){
        val grade = getGrade(mhs.nilai)
        println("$nomor. ${mhs.nama} - ${mhs.nilai} ($grade)")
        nomor++
    }

    //Operasi 3
    //Filter mahasiswa yang tidak lulus (nilai < 70)
    println("\n===== MAHASISWA TIDAK LULUS =====")
    val tidakLulus = mahasiswa.filterNot{it.nilai >= 70}
    var angka = 1
    for (mhs in tidakLulus){
        val grade = getGrade(mhs.nilai)
        println("$angka. ${mhs.nama} - ${mhs.nilai} ($grade)")
        angka++
    }

    //Operasi 7
    //Urutkan berdasarkan nilai (ascending dan descending)
    println("\n==== URUTAN NILAI (ASCENDING) ====")
    val asc = mahasiswa.sortedBy{it.nilai}
    var num = 1
    for (mhs in asc) {
        println("$num. ${mhs.nama} - ${mhs.nilai}")
        num++
    }

    println("\n==== URUTAN NILAI (DESCENDING) ====")
    val desc= mahasiswa.sortedByDescending{it.nilai}
    var nom = 1
    for (mhs in desc) {
        println("$nom. ${mhs.nama} - ${mhs.nilai}")
        nom++
    }

    //Operasi 8
    //Kelompokkan mahasiswa berdasarkan grade (A/B/C/D/E)
    println("\n==== KELOMPOK MAHASISWA BERDASARKAN GRADE ====")
    val groupGrade = mahasiswa.groupBy {getGrade(it.nilai)}
    for ((grade, daftarMahasiswa) in groupGrade) {
        println("GRADE $grade")
        for (mhs in daftarMahasiswa) {
            println("${mhs.nama} - ${mhs.nilai}")
        }
    }

    //Operasi 9
    //Hitung jumlah mahasiswa per grade
    println("\n===== JUMLAH PER GRADE =====")
    val jumlahGrade = mahasiswa
        .groupBy{getGrade(it.nilai)}
        .mapValues{it.value.size}
    for ((grade, jumlah) in jumlahGrade){
        println("Grade $grade: $jumlah mahasiswa")

    }

    //Operasi 10
    //Cari mahasiswa berdasarkan nama (contains)
    println("\n===== CARI MAHASISWA =====")
    print("Masukkan nama yang ingin dicari: ")
    val namaCari = scanner.nextLine()
    val hasilCari = mahasiswa.filter{
        it.nama.contains(namaCari, ignoreCase = true)
    }

    if (hasilCari.isEmpty()) {
        println("Tidak ada mahasiswa dengan nama yang mengandung \"$namaCari\" pada daftar")
    } else {
        println("\nHasil Pencarian:")
        println(String.format("%-10s %-15s %-20s %-5s",
            "NIM","Nama","MataKuliah","Nilai"))
        for ((nim, nama, mataKuliah, nilai) in hasilCari){
            println(String.format("%-10s %-15s %-20s %-5d",
                nim, nama, mataKuliah, nilai))
        }
    }

}