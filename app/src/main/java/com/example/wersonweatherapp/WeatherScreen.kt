package com.example.wersonweatherapp

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.wersonweatherapp.model.Main
import com.example.wersonweatherapp.model.Sys
import com.example.wersonweatherapp.model.WeatherInfo
import com.example.wersonweatherapp.model.WeatherResponse
import com.example.wersonweatherapp.viewmodel.WeatherState
import com.example.wersonweatherapp.viewmodel.WeatherViewModel
import java.text.SimpleDateFormat
import java.util.*

val AppBackground = Color(0xFF121212)
val CardDarkBackground = Color(0xFF1E1E1E)
val TextWhite = Color(0xFFFFFFFF)
val TextGray = Color(0xFFAAAAAA)
val RedAccent = Color(0xFFD32F2F)

@Composable
fun LoadingScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Default.Cloud,
                contentDescription = null,
                tint = TextGray,
                modifier = Modifier.size(100.dp)
            )
            Spacer(modifier = Modifier.height(24.dp))
            CircularProgressIndicator(
                color = RedAccent,
                modifier = Modifier.size(48.dp),
                strokeWidth = 4.dp
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Checking the skies...",
                color = TextGray,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
        }
        Text(
            text = "Made by Werson Fabian",
            color = TextGray.copy(alpha = 0.5f),
            fontSize = 12.sp,
            fontStyle = FontStyle.Italic,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        )
    }
}

@Composable
fun WeatherAppScreen(viewModel: WeatherViewModel = hiltViewModel()) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Current Weather", "History")
    var cityQuery by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().background(AppBackground)) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextField(
                value = cityQuery,
                onValueChange = { cityQuery = it },
                label = { Text("Search City", color = Color.Gray) },
                leadingIcon = {
                    Icon(Icons.Default.LocationOn, contentDescription = null, tint = RedAccent)
                },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                shape = RoundedCornerShape(12.dp),
                singleLine = true,
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(8.dp))

            IconButton(
                onClick = { viewModel.fetchWeather(cityQuery) },
                modifier = Modifier
                    .size(56.dp)
                    .background(Color.DarkGray, RoundedCornerShape(12.dp))
            ) {
                Icon(Icons.Default.Search, contentDescription = "Search", tint = TextWhite)
            }
        }

        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = AppBackground,
            contentColor = RedAccent,
            indicator = { tabPositions ->
                TabRowDefaults.Indicator(
                    modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                    color = RedAccent
                )
            }
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = {
                        Text(
                            title,
                            color = if (selectedTab == index) RedAccent else TextGray,
                            fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Normal
                        )
                    }
                )
            }
        }

        Box(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            when (selectedTab) {
                0 -> CurrentWeatherTab(viewModel)
                1 -> HistoryTab(viewModel)
            }
        }
    }
}

@Composable
fun CurrentWeatherTab(viewModel: WeatherViewModel) {
    val state by viewModel.weatherState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = Color.Transparent
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.Center
        ) {
            when (state) {
                is WeatherState.Loading -> LoadingScreen()

                is WeatherState.Error -> {
                    val errorMessage = (state as WeatherState.Error).message

                    LaunchedEffect(errorMessage) {
                        snackbarHostState.showSnackbar(
                            message = errorMessage,
                            actionLabel = "Retry",
                            duration = SnackbarDuration.Short
                        )
                    }

                    NoConnectionView { viewModel.fetchWeather("Manila") }
                }

                is WeatherState.Success -> {
                    val weather = (state as WeatherState.Success).data
                    WeatherCard(weather)
                }
            }
        }
    }
}

@Composable
fun NoConnectionView(onRetry: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.padding(24.dp)
    ) {
        Icon(
            imageVector = Icons.Default.CloudOff,
            contentDescription = null,
            tint = TextGray,
            modifier = Modifier.size(120.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Whoops!",
            color = TextWhite,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "We can't seem to find the weather. Check your internet connection.",
            color = TextGray,
            fontSize = 16.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onRetry,
            colors = ButtonDefaults.buttonColors(containerColor = RedAccent),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Try Again", color = TextWhite)
        }
    }
}

@Composable
fun WeatherCard(data: WeatherResponse) {
    val calendar = Calendar.getInstance(TimeZone.getTimeZone("Asia/Manila"))
    val hour = calendar.get(Calendar.HOUR_OF_DAY)
    val isNight = hour >= 18 || hour < 5

    val weatherMain = data.weather.firstOrNull()?.main
    val weatherDesc = data.weather.firstOrNull()?.description?.capitalize(Locale.ROOT) ?: "Unknown"

    val isRainy = weatherMain?.contains("Rain", true) == true
    val isCloudy = weatherMain?.contains("Clouds", true) == true

    val (backgroundBrush, mainIcon) = getWeatherTheme(isNight, isRainy, isCloudy)

    Card(
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        modifier = Modifier.fillMaxWidth().wrapContentHeight()
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .background(backgroundBrush)
                    .padding(24.dp)
            ) {
                Icon(
                    imageVector = mainIcon,
                    contentDescription = null,
                    tint = TextWhite.copy(alpha = 0.9f),
                    modifier = Modifier.size(100.dp).align(Alignment.TopStart)
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(CardDarkBackground)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "${data.main.temp.toInt()}°",
                    fontSize = 80.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextWhite,
                    lineHeight = 80.sp
                )

                Text(
                    text = weatherDesc,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Medium,
                    color = RedAccent,
                    modifier = Modifier.padding(vertical = 8.dp)
                )

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LocationOn, contentDescription = null, tint = TextGray, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${data.name}, ${data.sys.country}",
                        fontSize = 20.sp,
                        color = TextGray
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(text = "☀️ ${formatTime(data.sys.sunrise)}", color = TextGray, fontSize = 14.sp)
                    Spacer(modifier = Modifier.width(24.dp))
                    Text(text = "🌙 ${formatTime(data.sys.sunset)}", color = TextGray, fontSize = 14.sp)
                }

                Spacer(modifier = Modifier.height(24.dp))
                Divider(color = TextGray.copy(alpha = 0.3f), thickness = 1.dp)
                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    DetailItem(Icons.Default.Air, "Wind", "4.5 km/h")
                    VerticalDivider()
                    DetailItem(Icons.Default.WaterDrop, "Humidity", "${data.main.humidity}%")
                    VerticalDivider()
                    DetailItem(Icons.Default.NightsStay, "Feels Like", "${data.main.feels_like.toInt()}°")
                }
            }
        }
    }
}

@Composable
fun DetailItem(icon: ImageVector, label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(icon, contentDescription = null, tint = TextGray, modifier = Modifier.size(24.dp))
        Spacer(modifier = Modifier.height(8.dp))
        Text(label, color = TextGray, fontSize = 12.sp)
        Text(value, color = TextWhite, fontSize = 16.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun VerticalDivider() {
    Box(
        modifier = Modifier
            .height(40.dp)
            .width(1.dp)
            .background(TextGray.copy(alpha = 0.3f))
    )
}

@Composable
fun getWeatherTheme(isNight: Boolean, isRainy: Boolean, isCloudy: Boolean): Pair<Brush, ImageVector> {
    return when {
        isRainy -> Brush.verticalGradient(listOf(Color(0xFF546E7A), Color(0xFF263238))) to Icons.Default.WaterDrop
        isCloudy && !isNight -> Brush.verticalGradient(listOf(Color(0xFF90A4AE), Color(0xFF546E7A))) to Icons.Default.Cloud
        isNight -> Brush.verticalGradient(listOf(Color(0xFF1A237E), Color(0xFF000000))) to Icons.Default.NightsStay
        else -> Brush.verticalGradient(listOf(Color(0xFFFFB300), Color(0xFFFF6F00))) to Icons.Default.WbSunny
    }
}

@Composable
fun HistoryTab(viewModel: WeatherViewModel) {
    val history by viewModel.searchHistory.collectAsState()
    val context = LocalContext.current

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            if (history.isNotEmpty()) {
                Button(
                    onClick = { viewModel.clearHistory() },
                    colors = ButtonDefaults.buttonColors(containerColor = RedAccent),
                    modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
                ) {
                    Text("Clear All History", color = TextWhite)
                }
            }

            LazyColumn(
                contentPadding = PaddingValues(bottom = 80.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(history) { weather ->
                    HistoryItemCard(weather, viewModel)
                }
            }
        }

        FloatingActionButton(
            onClick = {
                Toast.makeText(context, "Hello, hindi ako gumagana", Toast.LENGTH_SHORT).show()
            },
            containerColor = RedAccent,
            shape = CircleShape,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(15.dp)
                .size(64.dp)
                .border(width = 5.dp, color = RedAccent, shape = CircleShape)
        ) {
            Image(
                painter = painterResource(id = R.drawable.alicia),
                contentDescription = "AI Chatbot Alicia",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize().clip(CircleShape)
            )
        }
    }
}

@Composable
fun HistoryItemCard(weather: WeatherResponse, viewModel: WeatherViewModel) {
    val isNight = weather.weather.firstOrNull()?.icon?.endsWith("n") == true
    val isRainy = weather.weather.firstOrNull()?.main?.contains("Rain", true) == true
    val isCloudy = weather.weather.firstOrNull()?.main?.contains("Clouds", true) == true

    val targetColor = when {
        isRainy -> Color(0xFF546E7A)
        isCloudy && !isNight -> Color(0xFF90A4AE)
        isNight -> Color(0xFF1A237E)
        else -> Color(0xFFFFB300)
    }

    val backgroundBrush = Brush.horizontalGradient(
        colors = listOf(CardDarkBackground, CardDarkBackground, targetColor),
        startX = 0f,
        endX = Float.POSITIVE_INFINITY
    )

    val iconVector = when {
        isRainy -> Icons.Default.WaterDrop
        isNight -> Icons.Default.NightsStay
        isCloudy -> Icons.Default.Cloud
        else -> Icons.Default.WbSunny
    }

    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .background(backgroundBrush)
                .padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = weather.name,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            color = TextWhite
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = ", ${weather.sys.country}",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = TextGray
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = formatTime(weather.dt),
                        fontSize = 14.sp,
                        color = TextGray
                    )
                }

                Column(horizontalAlignment = Alignment.End) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "${weather.main.temp.toInt()}°",
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextWhite
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = iconVector,
                            contentDescription = null,
                            tint = TextWhite,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                    Text(
                        text = weather.weather.firstOrNull()?.description?.replaceFirstChar { it.uppercase() } ?: "",
                        fontSize = 12.sp,
                        color = TextWhite,
                        fontStyle = FontStyle.Italic
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))
                IconButton(onClick = { viewModel.removeHistoryItem(weather) }) {
                    Icon(Icons.Default.Delete, contentDescription = "Delete", tint = TextWhite.copy(alpha = 0.7f))
                }
            }
        }
    }
}

fun formatTime(timestamp: Long): String {
    val date = Date(timestamp * 1000L)
    val sdf = SimpleDateFormat("h:mm a", Locale.getDefault())
    sdf.timeZone = TimeZone.getTimeZone("Asia/Manila")
    return sdf.format(date)
}

@Preview(showBackground = true)
@Composable
fun WeatherCardPreviewRainy() {
    val mockData = WeatherResponse(
        name = "Rainy City",
        sys = Sys(country = "PH", sunrise = 1707688800L, sunset = 1707732000L),
        main = Main(temp = 25.0, humidity = 80, feels_like = 28.0, pressure = 1000),
        weather = listOf(WeatherInfo(id = 500, main = "Rain", description = "light rain", icon = "10d")),
        dt = 12345678L
    )
    WeatherCard(mockData)
}

@Preview(showBackground = true)
@Composable
fun WeatherCardPreviewCloudy() {
    val mockData = WeatherResponse(
        name = "Cloudy City",
        sys = Sys(country = "PH", sunrise = 1707688800L, sunset = 1707732000L),
        main = Main(temp = 15.0, humidity = 69, feels_like = 28.0, pressure = 1000),
        weather = listOf(WeatherInfo(id = 801, main = "Clouds", description = "Cloudy", icon = "03d")),
        dt = 12345678L
    )
    WeatherCard(mockData)
}

@Preview(showBackground = true)
@Composable
fun WeatherCardPreviewSunny() {
    val mockData = WeatherResponse(
        name = "Sunny City",
        sys = Sys(country = "PH", sunrise = 1707688800L, sunset = 1707732000L),
        main = Main(temp = 24.0, humidity = 82, feels_like = 26.0, pressure = 1012),
        weather = listOf(WeatherInfo(id = 800, main = "Clear", description = "clear sky", icon = "01d")),
        dt = 1707746400L
    )
    WeatherCard(data = mockData)
}