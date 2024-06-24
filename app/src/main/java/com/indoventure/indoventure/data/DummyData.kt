package com.indoventure.indoventure.data

import com.indoventure.indoventure.R
import com.indoventure.indoventure.data.model.Alam
import com.indoventure.indoventure.data.model.Budaya
import com.indoventure.indoventure.data.model.Destinasi
import com.indoventure.indoventure.data.model.Gym
import com.indoventure.indoventure.data.model.Mall
import com.indoventure.indoventure.data.model.Religi

object DummyData {
    val ListDestinasi = listOf(
        Destinasi(
            id = 1,
            name = "Candi Borobudur",
            detail = "Pada 1991, Candi Borobudur ditetapkan sebagai warisan budaya dunia (World Cultural Heritage) oleh UNESCO. Demikian candi ini menjadi salah satu peninggalan yang sangat penting yang patut untuk dijaga.\n",
            kategori = "Budaya",
            lokasi = "Jogja",
            photos = listOf(R.drawable.a3, R.drawable.a4, R.drawable.a5)
        ),
        Destinasi(
            id = 2,
            name = "Sabang",
            detail = "Perairan di sekitar pulau ini disebut menjadi rumah untuk 14 biota laun yang dilindungi. Perairan ini juga menjadi habitat beragam ikan tropis dan terumbu karang yang aneka warna. Pengunjung bisa menikmati ekosistem laut yang terawat di pulau ini dengan menyelam atau snorkeling. Dengan membayar Rp 40.000, penggunjung bisa menyewa peralatan snorkeling selama satu hari penuh.\n",
            kategori = "Pantai",
            lokasi = "Aceh",
            photos = listOf(R.drawable.a2, R.drawable.a4, R.drawable.a5)
        ),
        Destinasi(
            id = 3,
            name = "Gatau2",
            detail = "Sipapasi sippasi paga sipasi sipapapasi sipasi sipasi sipasi sisi",
            kategori = "Budaya",
            lokasi = "Gatau",
            photos = listOf(R.drawable.a1, R.drawable.a4, R.drawable.a5)
        ),
        Destinasi(
            id = 4,
            name = "Danau Toba",
            detail = "Menurut ilmu pengetahuan, Danau Toba terbentuk karena ledakan besar (great explosion) gunung berapi yang sangat hebat. Peristiwa ini terjadi sekitar 73.000 – 75.000 tahun lalu.",
            kategori = "Alam",
            lokasi = "Sumatera Utara",
            photos = listOf(R.drawable.a4,R.drawable.a1, R.drawable.a5)
        ),
        Destinasi(
            id = 5,
            name = "Mesjid 99 Kubah",
            detail = "Masjid ini disebut kubah 99 karena memang arsitekturnya berbentuk 99 kubah. Angka 99 diambil dari asmaul husna atau nama-nama Allah. Berdiri megah dan cantik, Masjid 99 Kubah Makassar dikatakan akan jadi objek wisata religi baru. Ia turut masuk deretan 10 masjid unik di Indonesia dan terbesar se-Sulawesi.",
            kategori = "Wisata Religi",
            lokasi = "Sulawesi Selatan",
            photos = listOf(R.drawable.a5,R.drawable.a4,R.drawable.a1)
        ),
        Destinasi(
            id = 6,
            name = "Rumah Papua",
            detail = "Suku Dani membangun Honai terinspirasi dari burung yang membuat sarang sebagai tempat tinggal yang nyaman dan terlindung dari panas dan hujan. Bentuk Honai memang terlihat khas dengan dinding bundar dan atap melengkung seperti setengah bola\n",
            kategori = "Budaya",
            lokasi = "Papua",
            photos = listOf( R.drawable.a6,R.drawable.a4,R.drawable.a1)
        ),
        Destinasi(
            id = 7,
            name = "Raja Ampat",
            detail = "Kepulauan Raja Ampat terletak di Papua Barat, Indonesia-lah tempatnya. Kepulauan yang berada di ujung barat laut pulau Papua ini memang sudah dikenal luas sebagai ‘tambang emas’ bagi para penggila petualangan. Sedangkan, bagi para penyelam dalam dan luar Indonesia, Raja Ampat dianggap sebagai surga yang tidak dapat diungkapkan kata-kata. Satu-satunya cara untuk membuktikan berbagai pendapat ini adalah dengan datang langsung menikmati ‘sang mutiara’ di ujung Papua ini.",
            kategori = "Pantai",
            lokasi = "Papua",
            photos = listOf( R.drawable.a7,R.drawable.a4,R.drawable.a1)
        ),
        Destinasi(
            id = 8,
            name = "Bromo",
            detail = "Objek wisata Gunung Bromo kebanyakan berasal dari fenomena dan atraksi alami. Gejala alam istimewa di gunung ini salah satunya adalah kawah di tengah kawah (crater in the crater). Di samping itu, area sekitar gunung juga dihiasi dengan hamparan laut pasir.",
            kategori = "Cagar Alam",
            lokasi = "Gatau",
            photos = listOf(R.drawable.a8,R.drawable.a4,R.drawable.a1)
        ),
    )
    val ListBudaya = listOf(
        Budaya(
            id = 1,
            name = "Candi Prambanan",
            detail = "Candi Prambanan adalah kompleks candi Hindu yang megah dan sangat terkenal di Yogyakarta, Indonesia. Candi ini terletak sekitar 17 kilometer timur laut dari pusat kota Yogyakarta, dekat dengan kota Klaten dan Sleman. Candi ini dihiasi dengan relief yang sangat indah yang menggambarkan adegan-kejadian dari epik Hindu seperti Ramayana dan Mahabharata" ,
            kategori = "Situs Budaya",
            lokasi = "Kec. Prambanan",
            photos = listOf(R.drawable.prambanan1,R.drawable.prambanan2,R.drawable.prambanan3)
        ),
        Budaya(
            id = 2,
            name = "Candi Sambisari",
            detail = "Candi Sambisari adalah sebuah candi Hindu yang tersembunyi di dalam tanah dan menjadi salah satu peninggalan bersejarah yang menarik di Yogyakarta. Untuk mencapai candi ini, pengunjung harus melewati tangga yang menuju ke bawah ke dalam lubang yang merupakan ruang utama candi. Pengalaman ini memberikan nuansa mistis dan petualangan tersendiri bagi pengunjung.",
            kategori = "Situs Budaya",
            lokasi = "Kec. Kalasan",
            photos = listOf(R.drawable.sambisari1,R.drawable.sambisari1)
        ),
        Budaya(
            id = 3,
            name = "Museum Affandi",
            detail = "Museum Affandi merupakan sebuah museum seni yang terletak di kota Yogyakarta, Indonesia. Museum ini didedikasikan untuk salah satu seniman terkemuka Indonesia, Affandi (1907-1990), yang dikenal karena gaya lukisannya yang ekspresif dan unik. Museum Affandi menampilkan berbagai karya seni dari Affandi dan juga beberapa seniman lainnya. Koleksi meliputi lukisan-lukisan ekspresif Affandi, sketsa, patung, dan barang-barang pribadi milik seniman tersebut.",
            kategori = "Situs Budaya",
            lokasi = "Kec. Depok",
            photos = listOf(R.drawable.affandi1,R.drawable.affandi2,R.drawable.affandi3)
        )

    )
    val ListAlam = listOf(
        Alam(
            id = 1,
            name = "Gembira Loka Zoo",
            detail = "Zoo, bahasa Jawa: ꦏꦼꦧꦺꦴꦤ꧀\u200Bꦫꦗ\u200Bꦒꦼꦩ꧀ꦧꦶꦫ\u200Bꦭꦺꦴꦏ, translit. Kêbon Raja Gêmbira Loka) adalah kebun binatang yang berada di Kota Yogyakarta. Berisi berbagai macam spesies dari belahan dunia, seperti orang utan, gajah asia, simpanse, harimau, dan lain sebagainya. Kebun Binatang Gembira Loka menjadi daya tarik tersendiri bagi para wisatawan Yogyakarta. Gembira Loka Zoo sempat rusak parah akibat gempa bumi Yogyakarta tahun 2006. Tetapi, setelah direnovasi Kebun Binatang Gembira Loka tetap dicari para wisatawan",
            kategori = "Cagar Alam",
            lokasi = "Kota Gede",
            photos = listOf(R.drawable.a8,R.drawable.a4,R.drawable.a1)
        ),
        Alam(
            id = 2,
            name = "Tebing Breksi",
            detail = "Tebing Breksi Pada mulanya adalah abu. Berkubik-kubik abu dilontarkan Gunung Api Nglanggeran dalam erupsinya berpuluh-puluh juta tahun yang lalu. Waktu dan cuaca lalu bekerja, mengendapkan abu menjadi lumpur yang lalu mengeras menjadi batuan. Begitulah kira-kira terjadinya batuan kapur besar dari beragam material di Desa Sambirejo, Prambanan.",
            kategori = "Kec. Prambanan",
            lokasi = "Gatau",
            photos = listOf(R.drawable.a8,R.drawable.a4,R.drawable.a1)
        ),
        Alam(
            id = 3,
            name = "Goa Jomblang",
            detail = "Gua Jomblang merupakan gua vertikal yang bertipe collapse doline yang juga menjadi objek wisata di Gunungkidul. Gua ini terbentuk akibat proses geologi amblasnya tanah beserta vegetasi yang ada di atasnya ke dasar bumi yang terjadi ribuan tahun lalu. Runtuhan ini membentuk sinkhole atau sumuran yang dalam bahasa Jawa dikenal dengan istilah luweng. Itulah yang membuat unik karena di dalam gua terdapat luas mulut gua sekitar 50 meter ini sering disebut dengan nama Luweng Jomblang. Gua Jomblang terletak di Kabupaten Gunungkidul, DI Yogyakarta.",
            kategori = "Cagar Alam",
            lokasi = "Kec. Semanu",
            photos = listOf(R.drawable.a8,R.drawable.a4,R.drawable.a1)
        )
    )
    val ListReligi = listOf(
        Religi(
            id = 1,
            name = "Makam sunan kalijaga",
            detail = "Makam Sunan Kalijaga merupakan makam salah satu tokoh religi Kab.Demak. Tokoh besar yang merupakan salah satu anggota Wali Songo, yakni Kanjeng Sunan Kalijaga. Kanjeng Sunan Kalijaga merupakan, salah satu tokoh walisongo yang berjasa menyebarkan agama islam di pulau jawa.",
            kategori = "Wisata Religi",
            lokasi = "Kec. Demak",
            photos = listOf(R.drawable.a8,R.drawable.a4,R.drawable.a1)
        ),
        Religi(
            id = 2,
            name = "Masjid Gedhe Mataram Kotagede",
            detail = "Masjid Gedhe Mataram mulai dibangun pada tahun 1578 dan selesai pada tahun 1587. Masjid ini dibangun pada era Panembahan Senopati dengan banyak melibatkan masyarakat yang pada saat itu masih menganut agama Hindu dan Budha. Sejarah berdirinya masjid ini berawal dari perpindahan Ki Ageng Pemanahan dan anaknya Danang Sutawijaya ke Alas Mentaok Kotagede. Tanah pemberian Kasultanan Pajang lalu dijadikan masjid oleh Ki Ageng Pemanahan atas saran gurunya yaitu Sunan Kalijaga Di sisi lain, terdapat sumber yang mengatakan bahwa masjid ini dibangun pada masa pemerintahan Sri Sultan Hamengku Buwono I.",
            kategori = "Wisata Religi",
            lokasi = "Kec. Banguntapan",
            photos = listOf(R.drawable.a8,R.drawable.a4,R.drawable.a1)
        ),
        Religi(
            id = 3,
            name = "Goa Maria Tritis",
            detail = "Gua Maria Tritis merupakan salah satu tempat ziarah favorit umat Katolik. Pada awalnya, gua itu digunakan untuk tempat ritual kejawen masyarakat setempat.\n" +
                    "\n" +
                    "Seiring waktu dengan berkembangnya sekolah-sekolah Katolik di sekitar sana, pengurus paroki setempat mulai bergerak mengurus perizinan dari pemegang otoritas daerah untuk menjadikan gua itu sebagai salah satu tempat peribadatan umat Katolik setempat.\n",
            kategori = "Wisata Religi",
            lokasi = "Kec. Paliyan",
            photos = listOf(R.drawable.a8,R.drawable.a4,R.drawable.a1)
        ),
    )
    val ListMall = listOf(
        Mall(
            id = 1,
            name = "Pasar Beringharjo",
            detail = "Merupakan pasar tradisional terbesar di Jogjakarta yang terletak di pusat kota. Pasar ini menawarkan berbagai macam barang mulai dari batik, kain, kerajinan tangan, makanan, hingga barang kebutuhan sehari-hari.",
            kategori = "Pusat Perbelanjaan",
            lokasi = "Gatau",
            photos = listOf(R.drawable.a8,R.drawable.a4,R.drawable.a1)
        ),
        Mall(
            id = 2,
            name = "Pasar Ngasem",
            detail = "Terletak di sekitar Keraton Yogyakarta, pasar ini terkenal dengan penjualan barang antik, kerajinan tangan, dan berbagai macam souvenir khas Jogjakarta.\n",
            kategori = "Pusat Perbelanjaan",
            lokasi = "Gatau",
            photos = listOf(R.drawable.a8,R.drawable.a4,R.drawable.a1)
        ),
        Mall(
            id = 3,
            name = "Pasar Klithikan Pakuncen",
            detail = "Pasar tradisional kecil di daerah Pakuncen yang menjual berbagai macam barang kebutuhan sehari-hari serta kerajinan tangan lokal.\n",
            kategori = "Pusat Perbelanjaan",
            lokasi = "Gatau",
            photos = listOf(R.drawable.a8,R.drawable.a4,R.drawable.a1)
        ),
    )
    val ListGym = listOf(
        Gym(
            id = 1,
            name = "GOR Among Rogo",
            detail = "Gedung Olahraga (GOR) Amongrogo adalah fasilitas olahraga indoor yang sering digunakan untuk berbagai pertandingan olahraga seperti bulu tangkis, bola voli, basket, dan acara komunitas.\n",
            kategori = "Olahraga",
            lokasi = "Kec. Umbulharjo",
            photos = listOf(R.drawable.a8,R.drawable.a4,R.drawable.a1)
        ),
        Gym(
            id = 2,
            name = "Lapangan Golf Merapi",
            detail = "Merapi Golf Course adalah salah satu lapangan golf terkenal di Yogyakarta, menawarkan pemandangan yang indah dengan latar belakang Gunung Merapi. Lapangan ini sering dikunjungi oleh para penggemar golf dari dalam dan luar Yogyakarta.\n",
            kategori = "Olahraga",
            lokasi = "Kec. Cangkringan",
            photos = listOf(R.drawable.a8,R.drawable.a4,R.drawable.a1)
        ),
        Gym(
            id = 3,
            name = "Stadion Mandala Krida",
            detail = "Stadion ini adalah salah satu stadion utama di Yogyakarta yang sering digunakan untuk pertandingan sepak bola, atletik, dan berbagai acara besar lainnya. Mandala Krida telah mengalami beberapa renovasi untuk meningkatkan fasilitasnya dan sering menjadi tuan rumah bagi berbagai kegiatan olahraga tingkat nasional.\n",
            kategori = "Olahraga",
            lokasi = "Kec. Umbulharjo",
            photos = listOf(R.drawable.a8,R.drawable.a4,R.drawable.a1)
        ),
    )
    val ListKuliner = listOf(
        Budaya(
            id = 8,
            name = "Bromo",
            detail = "Objek wisata Gunung Bromo kebanyakan berasal dari fenomena dan atraksi alami. Gejala alam istimewa di gunung ini salah satunya adalah kawah di tengah kawah (crater in the crater). Di samping itu, area sekitar gunung juga dihiasi dengan hamparan laut pasir.",
            kategori = "Cagar Alam",
            lokasi = "Gatau",
            photos = listOf(R.drawable.a8,R.drawable.a4,R.drawable.a1)
        )
    )
    val ListHiburan = listOf(
        Budaya(
            id = 8,
            name = "Bromo",
            detail = "Objek wisata Gunung Bromo kebanyakan berasal dari fenomena dan atraksi alami. Gejala alam istimewa di gunung ini salah satunya adalah kawah di tengah kawah (crater in the crater). Di samping itu, area sekitar gunung juga dihiasi dengan hamparan laut pasir.",
            kategori = "Cagar Alam",
            lokasi = "Gatau",
            photos = listOf(R.drawable.a8,R.drawable.a4,R.drawable.a1)
        )
    )
    val ListPenginapan = listOf(
        Budaya(
            id = 8,
            name = "Bromo",
            detail = "Objek wisata Gunung Bromo kebanyakan berasal dari fenomena dan atraksi alami. Gejala alam istimewa di gunung ini salah satunya adalah kawah di tengah kawah (crater in the crater). Di samping itu, area sekitar gunung juga dihiasi dengan hamparan laut pasir.",
            kategori = "Cagar Alam",
            lokasi = "Gatau",
            photos = listOf(R.drawable.a8,R.drawable.a4,R.drawable.a1)
        )
    )
    val ListPantai = listOf(
        Budaya(
            id = 8,
            name = "Bromo",
            detail = "Objek wisata Gunung Bromo kebanyakan berasal dari fenomena dan atraksi alami. Gejala alam istimewa di gunung ini salah satunya adalah kawah di tengah kawah (crater in the crater). Di samping itu, area sekitar gunung juga dihiasi dengan hamparan laut pasir.",
            kategori = "Cagar Alam",
            lokasi = "Gatau",
            photos = listOf(R.drawable.a8,R.drawable.a4,R.drawable.a1)
        )
    )
}