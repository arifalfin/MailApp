package com.example.mymailapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.StaggeredGridLayoutManager

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // 1. Temukan RecyclerView dari layout XML
        val recyclerview = findViewById<RecyclerView>(R.id.rv_mails)

        // 2. Tentukan LayoutManager (Bentuk daftar memanjang vertikal)
        recyclerview.layoutManager = LinearLayoutManager(this)
//        recyclerview.layoutManager = GridLayoutManager(this, 2)
//        recyclerview.layoutManager = StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)

        // 3. Siapkan Data ArrayList
        val data = ArrayList<MailItems>()
        data.add(MailItems("Dekanat", "Rapat Kurikulum", "Harap hadir tepat waktu di ruang sidang utama untuk membahas silabus baru.", "08:00 AM"))
        data.add(MailItems("Mahasiswa S1", "Bimbingan Skripsi", "Selamat pagi Pak Achmad, mohon koreksi draft bab 3 saya.", "10:30 AM"))
        data.add(MailItems("Google System", "Security Alert", "Seseorang mencoba mengakses akun Anda dari perangkat yang tidak dikenal.", "11:00 AM"))
        data.add(MailItems("LPPM", "Pengumuman Hibah", "Selamat, proposal Anda tentang sistem cerdas diterima.", "14:15 PM"))
        data.add(MailItems("Admin IT", "Maintenance Jaringan", "Malam ini akan ada pemeliharaan server, harap simpan pekerjaan Anda.", "16:00 PM"))

        data.add(MailItems("HRD", "Pembaruan Asuransi", "Mohon lengkapi formulir asuransi kesehatan terbaru sebelum akhir bulan.", "08:15 AM"))
        data.add(MailItems("Perpustakaan", "Buku Jatuh Tempo", "Buku 'Machine Learning Basics' yang Anda pinjam akan jatuh tempo besok.", "08:30 AM"))
        data.add(MailItems("BEM Universitas", "Undangan Dies Natalis", "Kami mengundang Bapak/Ibu untuk hadir dalam acara puncak Dies Natalis.", "08:45 AM"))
        data.add(MailItems("Koperasi Kampus", "Promo Akhir Tahun", "Dapatkan diskon 20% untuk semua merchandise resmi universitas.", "09:00 AM"))
        data.add(MailItems("Tokopedia", "Pesanan Dikirim", "Pesanan laptop ASUS ROG Anda sedang dalam perjalanan ke alamat tujuan.", "09:12 AM"))
        data.add(MailItems("Netflix", "Film Baru Ditambahkan", "Film fiksi ilmiah yang Anda tunggu-tunggu kini sudah tersedia.", "09:30 AM"))
        data.add(MailItems("Keuangan", "Slip Gaji Bulan Ini", "Slip gaji untuk bulan berjalan sudah dapat diunduh melalui portal HR.", "09:45 AM"))
        data.add(MailItems("Bapak Budi", "Revisi Proposal", "Tolong perbaiki bagian metodologi penelitian sesuai catatan saya.", "10:00 AM"))
        data.add(MailItems("Panitia Seminar", "Sertifikat Kehadiran", "Terima kasih telah mengikuti seminar nasional. Terlampir sertifikat Anda.", "10:15 AM"))
        data.add(MailItems("Shopee", "Flash Sale Berakhir", "Jangan lewatkan kesempatan terakhir untuk checkout keranjang Anda!", "10:20 AM"))
        data.add(MailItems("Github", "Pull Request Approved", "Pull request Anda untuk perbaikan bug UI telah disetujui dan di-merge.", "10:45 AM"))
        data.add(MailItems("LinkedIn", "Pencarian Kerja", "Ada 5 lowongan baru yang sesuai dengan profil keahlian Anda.", "11:05 AM"))
        data.add(MailItems("Zoom", "Jadwal Rapat Diperbarui", "Rapat koordinasi mingguan diundur menjadi pukul 14:00 WIB.", "11:15 AM"))
        data.add(MailItems("Gojek", "Receipt Perjalanan", "Terima kasih telah menggunakan GoRide. Berikut adalah tanda terima Anda.", "11:30 AM"))
        data.add(MailItems("Dosen Wali", "Jadwal Perwalian", "Silakan temui saya di ruang dosen untuk proses perwalian semester depan.", "11:45 AM"))
        data.add(MailItems("Traveloka", "E-Tiket Pesawat", "Pemesanan tiket pesawat Jakarta-Bali Anda telah berhasil dikonfirmasi.", "12:00 PM"))
        data.add(MailItems("Spotify", "Playlist Baru", "Kami membuat playlist khusus untuk menemani waktu istirahat siang Anda.", "12:15 PM"))
        data.add(MailItems("Apple", "Pembaruan iOS", "Pembaruan sistem keamanan terbaru kini tersedia untuk perangkat Anda.", "12:30 PM"))
        data.add(MailItems("Admin Lab", "Jadwal Praktikum", "Jadwal praktikum Jaringan Komputer minggu ini digeser ke hari Jumat.", "12:45 PM"))
        data.add(MailItems("Klinik Sehat", "Pengingat Jadwal Dokter", "Mengingatkan jadwal kontrol gigi Anda besok sore pukul 16:00.", "01:00 PM"))
        data.add(MailItems("StackOverflow", "Jawaban Baru", "Seseorang telah menjawab pertanyaan Anda mengenai error NullPointer.", "01:15 PM"))
        data.add(MailItems("Coursera", "Tugas Menunggu", "Anda memiliki satu tugas kuis yang belum diselesaikan pada modul 3.", "01:30 PM"))
        data.add(MailItems("AWS", "Tagihan Bulanan", "Faktur penggunaan server bulan ini telah diterbitkan. Mohon cek dashboard.", "01:45 PM"))
        data.add(MailItems("Mahasiswa S2", "Data Penelitian", "Pak, berikut saya lampirkan dataset terbaru hasil kuesioner minggu lalu.", "02:00 PM"))
        data.add(MailItems("Ketua Jurusan", "Rapat Evaluasi", "Mohon kehadiran seluruh dosen untuk evaluasi pembelajaran tengah semester.", "02:15 PM"))
        data.add(MailItems("Gramedia", "Pesanan Siap Diambil", "Buku pesanan Anda sudah tersedia dan siap diambil di kasir cabang Sudirman.", "02:30 PM"))
        data.add(MailItems("Figma", "Komentar Baru", "Rina menambahkan komentar pada desain antarmuka aplikasi mobile.", "02:45 PM"))
        data.add(MailItems("BPJS Kesehatan", "Status Kepesertaan", "Iuran BPJS Anda bulan ini telah berhasil didebet dari rekening.", "03:00 PM"))
        data.add(MailItems("PLN", "Info Pemadaman", "Akan ada pemadaman listrik sementara di area Anda besok pagi.", "03:15 PM"))
        data.add(MailItems("Telkomsel", "Paket Data", "Kuota internet Anda tersisa 500MB. Segera lakukan perpanjangan paket.", "03:30 PM"))
        data.add(MailItems("Asisten Praktikum", "Nilai Tugas 1", "Nilai tugas pertama sudah diinput ke sistem e-learning. Silakan dicek.", "03:45 PM"))
        data.add(MailItems("Grab", "Promo Makanan", "Diskon 50% untuk pesanan GrabFood pertama Anda hari ini!", "04:00 PM"))
        data.add(MailItems("Tiket.com", "Voucher Hotel", "Gunakan kode voucher ini untuk menginap hemat di akhir pekan.", "04:15 PM"))
        data.add(MailItems("Ditjen Pajak", "E-Filing SPT", "Batas waktu pelaporan SPT Tahunan tinggal 7 hari lagi. Lapor sekarang.", "04:30 PM"))
        data.add(MailItems("Medium", "Daily Digest", "Artikel rekomendasi hari ini: Cara meningkatkan produktivitas kerja.", "04:45 PM"))
        data.add(MailItems("Slack", "Pesan Langsung", "Andi mengirimkan pesan kepada Anda di channel proyek-alpha.", "05:00 PM"))
        data.add(MailItems("Trello", "Kartu Dipindahkan", "Tugas 'Desain Logo' telah dipindahkan ke kolom 'Selesai'.", "05:15 PM"))
        data.add(MailItems("Bank BCA", "Mutasi Rekening", "Ada dana masuk sebesar Rp 5.000.000 dari PT Maju Mundur.", "05:30 PM"))
        data.add(MailItems("YouTube", "Video Baru Rilis", "Kreator favorit Anda baru saja mengunggah video tutorial terbaru.", "05:45 PM"))
        data.add(MailItems("Sekretariat Rektor", "Edaran Libur Nasional", "Menindaklanjuti SKB 3 Menteri, hari Jumat ditetapkan sebagai cuti bersama.", "06:00 PM"))
        data.add(MailItems("Kantin Kampus", "Menu Spesial", "Menu ayam geprek level 10 sudah kembali tersedia di kantin fakultas.", "06:15 PM"))
        data.add(MailItems("Agoda", "Review Penginapan", "Bagaimana pengalaman menginap Anda di Hotel Grand Malioboro?", "06:30 PM"))
        data.add(MailItems("Prakerja", "Pengumuman Gelombang", "Selamat! Anda lolos seleksi program Kartu Prakerja gelombang terbaru.", "06:45 PM"))
        data.add(MailItems("Canva", "Desain Dibagikan", "Budi mengundang Anda untuk mengedit presentasi 'Pitch Deck 2024'.", "07:00 PM"))
        data.add(MailItems("Notion", "Pembaruan Workspace", "Kami menambahkan fitur kalender baru untuk mempermudah tracking tugas.", "07:15 PM"))
        data.add(MailItems("Dana", "Cashback Masuk", "Selamat! Anda mendapatkan cashback Rp 20.000 dari transaksi terakhir.", "07:30 PM"))
        data.add(MailItems("OVO", "Upgrade Premier", "Proses upgrade akun OVO Premier Anda sedang dalam tahap verifikasi.", "07:45 PM"))
        data.add(MailItems("PeduliLindungi", "Sertifikat Vaksin", "Sertifikat vaksinasi booster Anda kini sudah dapat diunduh.", "08:00 PM"))
        data.add(MailItems("Steam", "Game Diskon", "Game dalam wishlist Anda saat ini sedang diskon 75% di Summer Sale.", "08:15 PM"))
        data.add(MailItems("Epic Games", "Game Gratis", "Klaim game gratis minggu ini sebelum masa berlakunya habis.", "08:30 PM"))
        data.add(MailItems("Dinas Pendidikan", "Beasiswa S2", "Pendaftaran beasiswa unggulan telah dibuka. Baca persyaratannya di sini.", "08:45 PM"))
        data.add(MailItems("KAI Access", "Kode Booking", "Pemesanan tiket kereta Argo Bromo Anggrek Anda telah berhasil.", "09:00 PM"))
        data.add(MailItems("Twitter", "Login Baru", "Terdeteksi login baru pada akun Anda dari perangkat Windows di Jakarta.", "09:15 PM"))
        data.add(MailItems("Instagram", "Teman Baru Bergabung", "Kontak Anda, Siska, baru saja membuat akun Instagram.", "09:30 PM"))
        data.add(MailItems("Facebook", "Kenangan Hari Ini", "Lihat apa yang Anda bagikan pada tanggal ini 5 tahun yang lalu.", "09:45 PM"))
        data.add(MailItems("Bursa Efek", "Ringkasan Pasar", "IHSG ditutup menguat 1.5% pada perdagangan hari ini.", "10:00 PM"))
        data.add(MailItems("Mandiri", "Pemberitahuan Livin", "Gunakan Livin untuk kemudahan transaksi harian Anda. Ada promo menarik!", "10:15 PM"))
        data.add(MailItems("Telkom IndiHome", "Tagihan Internet", "Tagihan layanan internet Anda untuk bulan ini sudah terbit.", "10:30 PM"))
        data.add(MailItems("Duolingo", "Jangan Putus Streak", "Waktunya berlatih bahasa Inggris 5 menit hari ini agar streak tidak hilang!", "10:45 PM"))
        data.add(MailItems("Bukalapak", "Pencairan Dana", "Dana dari penjualan barang Anda telah masuk ke BukaDompet.", "11:00 PM"))
        data.add(MailItems("WhatsApp", "Backup Selesai", "Pencadangan pesan mingguan Anda ke Google Drive telah berhasil.", "11:15 PM"))
        data.add(MailItems("Telegram", "Kode OTP", "Kode rahasia Anda adalah 84729. Jangan berikan kepada siapapun.", "11:30 PM"))
        data.add(MailItems("Discord", "Server Baru", "Teman Anda mengundang Anda untuk bergabung ke server 'Mabar Tiap Malam'.", "11:45 PM"))
        data.add(MailItems("Genshin Impact", "Event Baru Dimulai", "Event login harian dengan hadiah Primogems sudah dimulai hari ini.", "12:00 AM"))
        data.add(MailItems("Microsoft", "Akun Terkunci", "Kami mendeteksi aktivitas mencurigakan. Akun Anda dikunci sementara.", "12:15 AM"))
        data.add(MailItems("Garuda Indonesia", "Perubahan Gate", "Penerbangan GA-204 ke Surabaya dialihkan ke Gate 5.", "05:00 AM"))
        data.add(MailItems("Puskesmas", "Hasil Lab", "Hasil tes darah Anda sudah keluar. Silakan ambil di ruang administrasi.", "06:30 AM"))
        data.add(MailItems("Kompas", "Berita Utama", "Berita terkini: Perkembangan ekonomi digital di Asia Tenggara tahun ini.", "07:00 AM"))
        data.add(MailItems("Detik", "Breaking News", "Terjadi kemacetan panjang di jalan tol arah Jakarta pagi ini.", "07:15 AM"))
        data.add(MailItems("Ruangguru", "Materi Baru", "Video pembelajaran matematika bab trigonometri sudah bisa diakses.", "07:30 AM"))
        data.add(MailItems("Zenius", "Tryout Akbar", "Persiapkan dirimu! Tryout UTBK nasional akan diadakan akhir pekan ini.", "07:45 AM"))
        data.add(MailItems("Halodoc", "Resep Dokter", "Resep digital Anda sudah siap. Ingin obat dikirim ke rumah?", "08:10 AM"))
        data.add(MailItems("Alodokter", "Artikel Kesehatan", "Cara menjaga imun tubuh saat musim pancaroba dengan vitamin C.", "08:25 AM"))
        data.add(MailItems("MyPertamina", "Poin Reward", "Tukarkan poin Anda dengan merchandise menarik di SPBU terdekat.", "08:40 AM"))
        data.add(MailItems("JNE", "Status Resi", "Paket Anda sedang dibawa oleh kurir menuju alamat tujuan.", "08:55 AM"))
        data.add(MailItems("J&T Express", "Paket Diterima", "Paket dengan resi JP82937 telah diterima oleh yang bersangkutan.", "09:10 AM"))
        data.add(MailItems("Sicepat", "Pick Up Sukses", "Kurir kami telah berhasil menjemput paket dari lokasi Anda.", "09:25 AM"))
        data.add(MailItems("GoPay", "Promo Payday", "Cashback hingga Rp 50.000 untuk pembayaran tagihan di akhir bulan.", "09:40 AM"))
        data.add(MailItems("Flip", "Transfer Berhasil", "Transfer beda bank senilai Rp 1.000.000 ke BNI telah berhasil diproses.", "09:55 AM"))
        data.add(MailItems("Ajaib", "Notifikasi Saham", "Saham GOTO yang Anda pantau turun 3% hari ini. Waktunya beli?", "10:10 AM"))
        data.add(MailItems("Bibit", "Nabung Rutin", "Jangan lupa jadwal nabung reksa dana Anda untuk minggu ini.", "10:25 AM"))
        data.add(MailItems("Bareksa", "Kupon SBN", "Pembayaran kupon SBR011 bulan ini telah ditransfer ke rekening Anda.", "10:40 AM"))
        data.add(MailItems("BliBli", "Ulasan Produk", "Bantu kami dengan memberikan ulasan untuk produk smartphone yang Anda beli.", "10:55 AM"))
        data.add(MailItems("Lazada", "Bonus Dadakan", "Bonus dadakan Anda akan hangus besok. Segera gunakan untuk belanja!", "11:10 AM"))
        data.add(MailItems("Zalora", "Koleksi Terbaru", "Intip koleksi fashion musim panas terbaru dari brand ternama.", "11:25 AM"))
        data.add(MailItems("Sociolla", "Beauty Tips", "5 langkah skincare malam yang wajib kamu lakukan agar kulit glowing.", "11:40 AM"))
        data.add(MailItems("Vidio", "Live Streaming", "Pertandingan final Liga Champions akan dimulai dalam 30 menit.", "11:55 AM"))
        data.add(MailItems("WeTV", "Episode Baru VIP", "Episode 12 dari drama favorit Anda sudah bisa ditonton khusus member VIP.", "12:10 PM"))
        data.add(MailItems("M-Tix", "Tiket Bioskop", "Booking tiket untuk film Avatar 2 besok malam berhasil dilakukan.", "12:25 PM"))
        data.add(MailItems("TIX ID", "Promo Buy 1 Get 1", "Gunakan kartu kredit Anda untuk mendapatkan promo beli 1 gratis 1.", "12:40 PM"))
        data.add(MailItems("Gojek", "Driver Ditemukan", "Bapak Anton sedang menuju ke titik penjemputan Anda dengan motor Vario.", "12:55 PM"))
        data.add(MailItems("Grab", "Laporan Perjalanan", "Ada barang yang tertinggal? Hubungi driver Anda melalui aplikasi.", "01:10 PM"))
        data.add(MailItems("Maxim", "Tarif Hemat", "Pergi kemana saja kini lebih hemat dengan layanan Maxim Bike.", "01:25 PM"))
        data.add(MailItems("InDrive", "Tawarkan Harga", "Fitur tawarkan harga kini tersedia di kota Anda. Coba sekarang!", "01:40 PM"))
        data.add(MailItems("Bluebird", "Pesan Taksi", "Armada taksi siap mengantar Anda ke bandara besok pagi.", "01:55 PM"))
        data.add(MailItems("Kredivo", "Limit Dinaikkan", "Selamat! Limit kredit Anda dinaikkan menjadi Rp 15.000.000.", "02:10 PM"))
        data.add(MailItems("Akulaku", "Tagihan Mendekat", "Jatuh tempo pembayaran cicilan Anda tinggal 3 hari lagi.", "02:25 PM"))
        data.add(MailItems("Home Credit", "Promo Bunga 0%", "Cicilan barang elektronik dengan bunga 0% khusus bulan ini.", "02:40 PM"))
        data.add(MailItems("Polda Metro", "E-Tilang", "Kendaraan Anda terekam melanggar batas kecepatan di tol dalam kota.", "02:55 PM"))
        data.add(MailItems("Samsat", "Pajak Kendaraan", "Pajak motor Anda akan habis bulan depan. Segera perpanjang via online.", "03:10 PM"))

        // 4. Buat objek Adapter dan masukkan data ke dalamnya
        val adapter = MailAdapter(data)

        // 5. Pasangkan Adapter ke RecyclerView
        recyclerview.adapter = adapter

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}