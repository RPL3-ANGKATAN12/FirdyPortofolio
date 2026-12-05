package com.example.firdyportofolio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

private val Bg = Color(0xFF202B3A)
private val Panel = Color(0xFF2D3A4C)
private val Accent = Color(0xFFB5D0F5)
private val Ink = Color(0xFFF0F3F8)
private val Muted = Color(0xFFC0CCDB)
private val Gold = Color(0xFFE3C58D)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(
                primary = Accent, onPrimary = Bg, background = Bg, surface = Panel,
                onSurface = Ink, onBackground = Ink
            )) { Portfolio() }
        }
    }
}

@Composable
private fun Portfolio() {
    var tab by rememberSaveable { mutableStateOf(0) }
    var photo by rememberSaveable { mutableStateOf(0) }
    val open: (Int) -> Unit = { photo = it }
    val names = listOf("Home", "About", "Journey", "Works", "Awards")
    val marks = listOf("⌂", "◎", "◇", "▦", "★")
    Scaffold(containerColor = Bg, bottomBar = {
        NavigationBar(containerColor = Panel) {
            names.forEachIndexed { i, name ->
                NavigationBarItem(selected = tab == i, onClick = { tab = i },
                    icon = { Text(marks[i], fontSize = 23.sp) },
                    label = { Text(name, fontSize = 10.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        indicatorColor = Color(0xFF425775), selectedIconColor = Accent,
                        selectedTextColor = Accent, unselectedIconColor = Muted,
                        unselectedTextColor = Muted))
            }
        }
    }) { padding ->
        key(tab) {
            Column(Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 18.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically) {
                    Text("firdy.", color = Ink, fontWeight = FontWeight.ExtraBold, fontSize = 26.sp)
                    Text("PORTFOLIO / 2026", color = Accent, fontSize = 10.sp, letterSpacing = 1.4.sp)
                }
                when(tab) {
                    0 -> Home(open) { tab = 2 }
                    1 -> About(open)
                    2 -> Journey(open)
                    3 -> Works(open)
                    4 -> Awards(open)
                }
                Text("Firdy Akramul Fikrah  •  2026", color = Muted, fontSize = 11.sp)
            }
        }
    }
    if (photo != 0) {
        Dialog(onDismissRequest = { photo = 0 }, properties = DialogProperties(usePlatformDefaultWidth = false)) {
            Column(Modifier.fillMaxWidth().padding(12.dp).background(Panel, RoundedCornerShape(20.dp)).padding(12.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    TextButton(onClick = { photo = 0 }) { Text("Tutup ✕") }
                }
                Image(painterResource(photo), contentDescription = "Dokumentasi", modifier = Modifier.fillMaxWidth().heightIn(max = 600.dp), contentScale = ContentScale.Fit)
            }
        }
    }
}

@Composable
private fun Heading(kicker: String, title: String, description: String = "") {
    Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
        Text(kicker.uppercase(), color = Accent, fontSize = 11.sp, letterSpacing = 2.sp, fontWeight = FontWeight.Bold)
        Text(title, color = Ink, fontSize = 30.sp, lineHeight = 35.sp, fontWeight = FontWeight.Bold)
        if(description.isNotEmpty()) Body(description)
    }
}

@Composable
private fun Body(text: String) {
    Text(text, color = Muted, fontSize = 14.sp, lineHeight = 22.sp)
}

@Composable
private fun PanelCard(content: @Composable ColumnScope.() -> Unit) {
    Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(22.dp)).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp), content = content)
}

@Composable
private fun Pic(id: Int, label: String, open: (Int) -> Unit, ratio: Float = 1.65f, fit: Boolean = false) {
    Image(painterResource(id), contentDescription = label,
        modifier = Modifier.fillMaxWidth().aspectRatio(ratio).clip(RoundedCornerShape(14.dp))
            .background(Bg).clickable { open(id) }, contentScale = if(fit) ContentScale.Fit else ContentScale.Crop)
}

@Composable
private fun Section(text: String) {
    Text(text, color = Ink, fontSize = 21.sp, fontWeight = FontWeight.Bold)
}

@Composable
private fun Label(text: String) {
    Text(text, color = Accent, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
}

@Composable
private fun Home(open: (Int) -> Unit, journey: () -> Unit) {
    PanelCard {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Image(painterResource(R.drawable.profile), "Foto profil Firdy",
                Modifier.size(width = 112.dp, height = 148.dp).clip(RoundedCornerShape(16.dp)).clickable { open(R.drawable.profile) },
                contentScale = ContentScale.Crop)
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Label("HALO, SAYA")
                Text("Firdy Akramul\nFikrah", fontSize = 26.sp, lineHeight = 30.sp, fontWeight = FontWeight.Bold, color = Ink)
                Text("Creative & Digital Enthusiast", color = Accent, fontSize = 13.sp)
            }
        }
        Body("Siswa Rekayasa Perangkat Lunak yang mengeksplorasi teknologi, media kreatif, pemasaran digital, dan musik.")
        Button(onClick = journey, modifier = Modifier.fillMaxWidth()) { Text("Jelajahi perjalanan saya  →") }
    }
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        listOf("4" to "Proyek sekolah", "5" to "Prestasi tim").forEach { (n,t) ->
            Column(Modifier.weight(1f).background(Panel, RoundedCornerShape(18.dp)).padding(16.dp)) {
                Text(n, color = Accent, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                Body(t)
            }
        }
    }
    Section("Bidang yang saya tekuni")
    listOf("01" to "Software Development", "02" to "Creative Media", "03" to "Digital Marketing", "04" to "Marching Percussion").forEach { (n,t) ->
        PanelCard { Label(n); Section(t) }
    }
}

@Composable
private fun About(open: (Int) -> Unit) {
    Heading("01 / About", "Tentang saya")
    PanelCard {
        Body("Saya Firdy Akramul Fikrah, siswa kelas XII SMKN 7 Batam jurusan Rekayasa Perangkat Lunak. Saya senang mempelajari hal baru, terutama teknologi, industri kreatif, dan pemasaran digital.")
        Body("Pengalaman PKL mengajarkan saya cara bekerja dalam tim, memimpin tim media, serta berkomunikasi dengan calon mitra. Di luar sekolah, saya aktif bermain musik sebagai pemain snare drum.")
    }
    Section("Pendidikan")
    PanelCard {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Image(painterResource(R.drawable.school_logo), "Logo SMKN 7 Batam", Modifier.size(64.dp), contentScale = ContentScale.Fit)
            Column { Section("SMKN 7 Batam"); Label("Rekayasa Perangkat Lunak • Kelas XII") }
        }
        Pic(R.drawable.school_photo, "Lingkungan sekolah", open)
        Body("HTML, CSS, JavaScript, PHP, dan dasar framework Laravel.")
    }
    Section("Keahlian & tools")
    listOf(
        "Software Development" to "HTML · CSS · JavaScript · PHP · Laravel (dasar)",
        "Graphic Design" to "Canva · Figma · Feed · Story · Carousel · Banner",
        "Content Production" to "CapCut · Pengambilan video · Editing · Script · Copywriting · Artikel",
        "Digital Marketing" to "Meta Ads · TikTok Ads · Monitoring data unduhan aplikasi",
        "Leadership & Communication" to "Koordinasi tim · Komunikasi mitra · Proposal · MoU"
    ).forEach { (t, d) -> PanelCard { Label(t); Body(d) } }
    Section("Minat dan tujuan")
    PanelCard {
        Label("Hobi"); Body("Bermain alat musik, khususnya snare drum.")
        Label("Career Goals"); Body("Saya ingin terus mengembangkan kemampuan dalam teknologi, industri kreatif, dan pemasaran digital serta menghasilkan karya yang bermanfaat.")
    }
}

@Composable
private fun Journey(open: (Int) -> Unit) {
    Heading("02 / Journey", "Perjalanan saya", "Pengalaman PKL dan organisasi.")
    PanelCard {
        Label("PT Piposmart Digital Indonesia • PKL")
        Section("Ayo Cuci")
        Label("Media Team Leader")
        Pic(R.drawable.ayo_design, "Hasil desain Ayo Cuci", open, fit = true)
        Body("Mengoordinasikan tim media aplikasi kasir laundry. Membuat desain Story, Feed, Carousel, banner artikel, mengambil dan mengedit video, menyusun script, copywriting, dan artikel edukasi laundry.")
        Body("Mempelajari Meta Ads dan TikTok Ads serta memantau data unduhan baru aplikasi pada dashboard. Berkomunikasi dengan calon brand ambassador dan mempelajari pembuatan proposal pengajuan dana serta MoU kerja sama.")
    }
    PanelCard {
        Label("PT Piposmart Digital Indonesia • PKL saat ini")
        Section("Master Pro")
        Label("Creative Media Intern")
        Pic(R.drawable.master_design, "Desain properti Master Pro", open, fit = true)
        Body("Belajar desain menggunakan Figma untuk kebutuhan media bisnis properti.")
        Pic(R.drawable.master_meeting, "Dokumentasi belajar produk developer", open)
        Body("Mengikuti pertemuan dengan developer properti untuk mempelajari produk yang ditawarkan.")
    }
    PanelCard {
        Label("Akhir 2022 – sekarang")
        Section("Bahana Barelang Drum Corps")
        Label("Marching Percussion • Snare Drummer")
        Pic(R.drawable.bimac_one, "Dokumentasi marching band", open)
        Body("Aktif dalam kegiatan pemerintahan, upacara hari peringatan, MTQ, perayaan 17 Agustus, Hari Jadi Batam, dan kompetisi marching band. Melatih kedisiplinan, konsentrasi, serta kerja sama tim.")
    }
}

private data class Work(val title: String, val group: String, val image: Int, val description: String)

@Composable
private fun Works(open: (Int) -> Unit) {
    Heading("03 / Works", "Hasil karya", "Dokumentasi asli proyek sekolah dan media PKL.")
    var category by rememberSaveable { mutableStateOf("Semua") }
    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        listOf("Semua", "Website", "Media").forEach { c ->
            FilterChip(selected = category == c, onClick = { category = c }, label = { Text(c) })
        }
    }
    val items = listOf(
        Work("Sistem Pengaduan Sarana Sekolah", "Website", R.drawable.school_complaint, "Proyek Laravel untuk menyampaikan pengaduan fasilitas sekolah."),
        Work("Galeri Foto", "Website", R.drawable.school_gallery, "Proyek galeri foto dengan konsep eksplorasi visual seperti Pinterest."),
        Work("Sistem Manajemen Konten", "Website", R.drawable.school_content, "Proyek Laravel untuk mengelola konten, kategori, platform dan pengguna."),
        Work("Manajemen Karyawan / CRUD", "Website", R.drawable.school_employee, "Dokumentasi proyek sekolah yang diberi nama Manajemen Karyawan. Latihan pengelolaan data."),
        Work("Desain Ayo Cuci", "Media", R.drawable.ayo_design, "Kumpulan desain konten media sosial aplikasi kasir laundry menggunakan Canva."),
        Work("Desain Master Pro", "Media", R.drawable.master_design, "Dokumentasi desain media properti menggunakan Figma.")
    )
    items.filter { category == "Semua" || it.group == category }.forEach { w ->
        PanelCard {
            Pic(w.image, w.title, open, fit = true)
            Label(if(w.group == "Website") "WEB DEVELOPMENT" else "CREATIVE MEDIA")
            Section(w.title)
            Body(w.description)
            TextButton(onClick = { open(w.image) }) { Text("Lihat dokumentasi  ↗") }
        }
    }
}

@Composable
private fun Awards(open: (Int) -> Unit) {
    Heading("04 / Awards", "Prestasi", "Pencapaian bersama Bahana Barelang Drum Corps.")
    Award("2026", "Juara Umum • HB Cup", "Piala Raja Hamengkubuwono Cup", listOf(R.drawable.hb_one, R.drawable.hb_two), open)
    Award("2026", "Juara Umum • BIMAC 2", "Kompetisi internasional", listOf(R.drawable.bimac_two), open)
    Award("2025", "Juara 3 • Drum Battle", "BOMBC 3", listOf(R.drawable.bombc), open)
    Award("2024", "Juara 2 • BIMAC 1", "Marching Field Show dan Street Parade • Tingkat internasional", listOf(R.drawable.bimac_one), open)
}

@Composable
private fun Award(year: String, title: String, subtitle: String, photos: List<Int>, open: (Int) -> Unit) {
    PanelCard {
        Text("★  $year", color = Gold, fontSize = 14.sp, fontWeight = FontWeight.Bold)
        Section(title)
        Body(subtitle)
        photos.forEach { Pic(it, title, open) }
    }
}
