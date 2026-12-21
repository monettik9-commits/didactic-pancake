package kg.tilim.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.compose.ui.text.style.TextAlign

private val Cream = Color(0xFFF6F4EC)
private val Green = Color(0xFF194A38)
private val Mid = Color(0xFF367451)
private val Lime = Color(0xFFD1E69A)
private val Orange = Color(0xFFF47740)
private val Ink = Color(0xFF1D2B23)
private val Muted = Color(0xFF747C73)
private val White = Color(0xFFFFFEFA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { TilimApp() }
    }
}

@Composable
private fun TilimApp() {
    var tab by remember { mutableIntStateOf(0) }
    MaterialTheme(colorScheme = lightColorScheme(
        primary = Green, secondary = Orange, background = Cream, surface = White,
        onPrimary = Color.White, onBackground = Ink, onSurface = Ink
    )) {
        Scaffold(
            containerColor = Cream,
            bottomBar = {
                NavigationBar(containerColor = White, tonalElevation = 0.dp) {
                    val labels = listOf("Башкы", "Сабак", "Сөздүк", "Прогресс")
                    val icons = listOf(Icons.Default.Home, Icons.Default.MenuBook, Icons.Default.Search, Icons.Default.EmojiEvents)
                    labels.forEachIndexed { i, label ->
                        NavigationBarItem(
                            selected = tab == i, onClick = { tab = i },
                            icon = { Icon(icons[i], contentDescription = label) },
                            label = { Text(label, fontSize = 11.sp) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Mid, selectedTextColor = Green,
                                indicatorColor = Color(0xFFE8F0D9),
                                unselectedIconColor = Muted, unselectedTextColor = Muted
                            )
                        )
                    }
                }
            }
        ) { padding ->
            Box(Modifier.fillMaxSize().padding(padding)) {
                when (tab) {
                    0 -> HomeScreen(onStart = { tab = 1 })
                    1 -> LessonScreen()
                    2 -> DictionaryScreen()
                    else -> ProgressScreen()
                }
            }
        }
    }
}

@Composable
private fun Page(content: @Composable ColumnScope.() -> Unit) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp), content = content
    )
}
@Composable
private fun BrandHeader(subtitle: String) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Column {
            Text("TILIM", color = Green, fontSize = 23.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.5.sp)
            Text(subtitle, color = Muted, fontSize = 12.sp)
        }
        Surface(shape = CircleShape, color = Color(0xFFFFE8D9), modifier = Modifier.size(42.dp)) {
            Box(contentAlignment = Alignment.Center) { Text("✦", color = Orange, fontSize = 22.sp) }
        }
    }
}
@Composable
private fun HomeScreen(onStart: () -> Unit) {
    Page {
        BrandHeader("Күн сайын 10 мүнөт — чоң жетишкендик")
        Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text("Салам! 👋", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Ink)
            Text("Бүгүн кыргызча сүйлөөгө бир кадам жакында.", color = Muted, fontSize = 13.sp)
        }
        Column(Modifier.fillMaxWidth().background(Green, RoundedCornerShape(24.dp)).padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("СЕНИН БҮГҮНКҮ МАКСАТЫҢ", color = Lime, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Text("10 мүнөт", color = White, fontSize = 31.sp, fontWeight = FontWeight.ExtraBold)
            Text("🔥  7 күн катары менен окуп жатасың!", color = White, fontSize = 13.sp)
            LinearProgressIndicator(progress = { .64f }, modifier = Modifier.fillMaxWidth().height(7.dp), color = Lime, trackColor = Color(0xFF456B57))
        }
        Text("Уланта бер", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Row(Modifier.fillMaxWidth().background(White, RoundedCornerShape(20.dp)).clickable { onStart() }.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(66.dp).background(Color(0xFFE8F0D9), RoundedCornerShape(17.dp)), contentAlignment = Alignment.Center) {
                Text("Аа", color = Green, fontSize = 29.sp, fontWeight = FontWeight.ExtraBold)
            }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Text("Алфавит менен тааныш", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text("1-сабак · 8 мүнөт", color = Muted, fontSize = 12.sp)
                Text("Баштоо →", color = Mid, fontWeight = FontWeight.Bold, fontSize = 13.sp)
            }
        }
        Text("Окуу жолуң", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        listOf("Алиппе" to "Тамгаларды үйрөн", "Сөз байлыгы" to "Күнүнө 5 жаңы сөз", "Сүйлөшүү" to "Турмуштук диалогдор").forEachIndexed { i, item ->
            Row(Modifier.fillMaxWidth().background(White, RoundedCornerShape(15.dp)).padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("0${i+1}", color = Orange, fontWeight = FontWeight.Bold)
                Spacer(Modifier.width(18.dp))
                Column { Text(item.first, fontWeight = FontWeight.Bold); Text(item.second, color = Muted, fontSize = 12.sp) }
            }
        }
    }
}
@Composable
private fun LessonScreen() {
    var done by remember { mutableStateOf(false) }
    Page {
        BrandHeader("Алиппе · 1-бөлүм")
        Text("Тамгаларды үйрөнөлү", fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Text("Бүгүнкү тамга", color = Muted)
        Column(Modifier.fillMaxWidth().background(Green, RoundedCornerShape(24.dp)).padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Ң ң", color = White, fontSize = 76.sp, fontWeight = FontWeight.ExtraBold)
            Text("Ң — мурунчул үнсүз тыбыш", color = White, fontWeight = FontWeight.Bold, fontSize = 17.sp)
            Text("таң  ·  жаңы  ·  көңүл", color = Lime, fontSize = 15.sp)
            OutlinedButton(onClick = { done = !done }, colors = ButtonDefaults.outlinedButtonColors(contentColor = White), border = BorderStroke(1.dp, Lime)) {
                Icon(Icons.Default.VolumeUp, contentDescription = null); Spacer(Modifier.width(8.dp)); Text("Тыбышты угуу")
            }
            Text("Эскертүү: аудио жаздыруу кийинки версияда кошулат.", color = Color(0xFFDCE8D8), fontSize = 10.sp)
        }
        Text("Мисал сүйлөм", fontSize = 19.sp, fontWeight = FontWeight.Bold)
        Column(Modifier.fillMaxWidth().background(White, RoundedCornerShape(16.dp)).padding(18.dp)) {
            Text("«Бүгүн таң эрте атты.»", color = Green, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text("Таң — күн чыга баштаган убак.", color = Muted, fontSize = 12.sp)
        }
        Button(onClick = { done = !done }, modifier = Modifier.fillMaxWidth().height(52.dp), colors = ButtonDefaults.buttonColors(containerColor = Orange), shape = RoundedCornerShape(16.dp)) {
            Text(if (done) "Азаматсың! ✓" else "Көнүгүү жасоо  →", fontWeight = FontWeight.Bold)
        }
    }
}
@Composable
private fun DictionaryScreen() {
    var query by remember { mutableStateOf("") }
    val words = listOf(
        Triple("Салам", "Здравствуйте · Hello", "Учурашуу"),
        Triple("Рахмат", "Спасибо · Thank you", "Ыраазычылык"),
        Triple("Дос", "Друг · Friend", "Адамдар"),
        Triple("Китеп", "Книга · Book", "Буюмдар"),
        Triple("Суу", "Вода · Water", "Табият"),
        Triple("Үй", "Дом · House", "Буюмдар"),
        Triple("Жакшы", "Хорошо · Good", "Сыпат")
    )
    Page {
        BrandHeader("Сөздөрдү чогулт, эсиңде сакта")
        Text("Сөз байлыгы", fontSize = 26.sp, fontWeight = FontWeight.Bold)
        OutlinedTextField(value = query, onValueChange = { query = it }, modifier = Modifier.fillMaxWidth(), placeholder = { Text("Кыргызча сөз издөө…") }, leadingIcon = { Icon(Icons.Default.Search, null) }, shape = RoundedCornerShape(15.dp), singleLine = true)
        Text("Сөздөр", fontSize = 19.sp, fontWeight = FontWeight.Bold)
        words.filter { it.first.contains(query, true) || it.second.contains(query, true) }.forEach { word ->
            var saved by remember { mutableStateOf(false) }
            Row(Modifier.fillMaxWidth().background(White, RoundedCornerShape(16.dp)).padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(word.first, color = Green, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                    Text(word.second, color = Muted, fontSize = 12.sp)
                    Text(word.third, color = Mid, fontSize = 10.sp)
                }
                IconButton(onClick = { saved = !saved }) { Icon(if (saved) Icons.Default.Bookmark else Icons.Default.BookmarkBorder, contentDescription = "Сактоо", tint = Mid) }
            }
        }
    }
}
@Composable
private fun ProgressScreen() {
    Page {
        BrandHeader("Ар бир кадамың маанилүү")
        Text("Жетишкендиктер", fontSize = 26.sp, fontWeight = FontWeight.Bold)
        Column(Modifier.fillMaxWidth().background(Green, RoundedCornerShape(22.dp)).padding(22.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("АЗЫРКЫ ДЕҢГЭЭЛ", color = Lime, fontWeight = FontWeight.Bold, fontSize = 11.sp)
            Text("A1 · Башталгыч", color = White, fontWeight = FontWeight.ExtraBold, fontSize = 24.sp)
            Text("12% аяктады  ·  3 сабак бүттү", color = White, fontSize = 13.sp)
            LinearProgressIndicator(progress = { .12f }, modifier = Modifier.fillMaxWidth().height(7.dp), color = Lime, trackColor = Color(0xFF456B57))
        }
        Text("Бул аптада", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Row(Modifier.fillMaxWidth().background(White, RoundedCornerShape(18.dp)).padding(15.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Bottom) {
            listOf(45,68,36,78,55,24,12).forEachIndexed { i, h ->
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Box(Modifier.width(25.dp).height(h.dp).background(if (i < 5) Mid else Color(0xFFE0E3D9), RoundedCornerShape(7.dp)))
                    Text(listOf("Дш","Шш","Шр","Бш","Жм","Иш","Жк")[i], color = Muted, fontSize = 10.sp)
                }
            }
        }
        Text("Сыйлыктар", fontSize = 19.sp, fontWeight = FontWeight.Bold)
        listOf("🔥" to ("7 күндүк серия" to "Окууну үзгүлтүксүз уланттың"), "📚" to ("Сөз чогултуучу" to "25 жаңы сөз үйрөндүң"), "⭐" to ("Биринчи кадам" to "Биринчи сабакты аяктадың")).forEach {
            Row(Modifier.fillMaxWidth().background(White, RoundedCornerShape(15.dp)).padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(it.first, fontSize = 22.sp); Spacer(Modifier.width(15.dp))
                Column { Text(it.second.first, fontWeight = FontWeight.Bold); Text(it.second.second, color = Muted, fontSize = 11.sp) }
            }
        }
    }
}
