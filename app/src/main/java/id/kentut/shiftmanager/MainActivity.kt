package id.kentut.shiftmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.lifecycleScope
import id.kentut.shiftmanager.data.AppDatabase
import id.kentut.shiftmanager.data.CompanyEntity
import id.kentut.shiftmanager.ui.KentutTheme
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : ComponentActivity() {
    private val db by lazy { AppDatabase.getInstance(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KentutTheme {
                var selected by remember { mutableStateOf("Beranda") }
                var employeeCount by remember { mutableIntStateOf(0) }
                var shiftCount by remember { mutableIntStateOf(0) }
                var companyName by remember { mutableStateOf("Perusahaan Saya") }

                LaunchedEffect(Unit) {
                    launch { db.employeeDao().observeActiveCount().collectLatest { employeeCount = it } }
                    launch {
                        db.shiftTemplateDao().observeAll().collectLatest { shiftCount = it.size }
                    }
                    launch {
                        db.companyDao().observeProfile().collectLatest {
                            companyName = it?.companyName ?: "Perusahaan Saya"
                        }
                    }
                }

                Scaffold(
                    containerColor = MaterialTheme.colorScheme.background,
                    bottomBar = {
                        NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                            listOf("Beranda", "Jadwal", "Karyawan", "Laporan", "Pengaturan").forEach { item ->
                                NavigationBarItem(
                                    selected = selected == item,
                                    onClick = { selected = item },
                                    icon = { Text(when (item) {
                                        "Beranda" -> "⌂"
                                        "Jadwal" -> "▦"
                                        "Karyawan" -> "♙"
                                        "Laporan" -> "▤"
                                        else -> "⚙"
                                    }) },
                                    label = { Text(item) }
                                )
                            }
                        }
                    }
                ) { padding ->
                    when (selected) {
                        "Beranda" -> Dashboard(
                            modifier = Modifier.padding(padding),
                            companyName = companyName,
                            employeeCount = employeeCount,
                            shiftCount = shiftCount
                        )
                        "Pengaturan" -> CompanySettings(
                            modifier = Modifier.padding(padding),
                            currentName = companyName,
                            onSave = { name ->
                                lifecycleScope.launch {
                                    db.companyDao().save(CompanyEntity(companyName = name.trim()))
                                }
                            }
                        )
                        else -> ComingSoon(
                            modifier = Modifier.padding(padding),
                            title = selected
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun Dashboard(
    modifier: Modifier = Modifier,
    companyName: String,
    employeeCount: Int,
    shiftCount: Int
) {
    val today = remember {
        SimpleDateFormat("EEEE, dd MMMM yyyy", Locale("id", "ID")).format(Date())
    }
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text("KENTUT", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Text(companyName, color = MaterialTheme.colorScheme.primary)
            Text(today, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(22.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Selamat datang", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                    Text("Pusat kendali pengaturan sif dan karyawan perusahaan.")
                    Text("Phase 1 • Fondasi aplikasi", color = MaterialTheme.colorScheme.primary)
                }
            }
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatCard("Karyawan aktif", employeeCount.toString(), Modifier.weight(1f))
                StatCard("Template sif", shiftCount.toString(), Modifier.weight(1f))
            }
        }
        item { StatCard("Jadwal hari ini", "0", Modifier.fillMaxWidth(), "Data jadwal akan aktif pada Phase 2.") }
        item { StatCard("Laporan", "Siap dikembangkan", Modifier.fillMaxWidth(), "Ekspor PDF, Excel, dan Word masuk Phase 4.") }
        item {
            Text(
                "Catatan: angka 0 berarti belum ada data yang dimasukkan, bukan error.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun StatCard(title: String, value: String, modifier: Modifier = Modifier, detail: String? = null) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text(title, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(value, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            if (detail != null) Text(detail, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun CompanySettings(
    modifier: Modifier = Modifier,
    currentName: String,
    onSave: (String) -> Unit
) {
    var name by remember(currentName) { mutableStateOf(currentName) }
    var message by remember { mutableStateOf("") }
    Column(
        modifier = modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text("Pengaturan perusahaan", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        OutlinedTextField(
            value = name,
            onValueChange = { name = it; message = "" },
            label = { Text("Nama perusahaan") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                if (name.isBlank()) message = "Nama perusahaan tidak boleh kosong."
                else {
                    onSave(name)
                    message = "Nama perusahaan disimpan."
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Simpan") }
        if (message.isNotBlank()) Text(message, color = MaterialTheme.colorScheme.primary)
        Text("Pengaturan alamat, logo, kontak, pengguna, dan peran akan ditambahkan pada fase berikutnya.")
    }
}

@Composable
private fun ComingSoon(modifier: Modifier = Modifier, title: String) {
    Box(modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text("Modul ini dijadwalkan pada fase pengembangan berikutnya.")
        }
    }
}
