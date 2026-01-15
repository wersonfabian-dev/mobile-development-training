package com.example.miniprofilev2

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            // Apply your app's theme here
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MiniProfileApp()
                }
            }
        }
    }
}
// --- Navigation Setup ---
sealed class Screen(val route: String, val label: String, val icon: androidx.compose.ui.graphics.vector.ImageVector) {
    object Home : Screen("home", "Home", Icons.Default.Home)
    object Profile : Screen("profile", "Profile", Icons.Default.Person)
    object Settings : Screen("settings", "Settings", Icons.Default.Settings)
}

@Composable
fun MiniProfileApp() {
    val navController = rememberNavController()
    Scaffold(
        bottomBar = { BottomNavigationBar(navController) }
    ) { innerPadding ->
        NavHost(navController, startDestination = Screen.Home.route, Modifier.padding(innerPadding)) {
            composable(Screen.Home.route) { HomeScreen() }
            composable(Screen.Profile.route) { ProfileScreen() }
            composable(Screen.Settings.route) { SettingsScreen() }
        }
    }
}

// --- 1. Home Screen (Editable Feed) ---
data class Post(val id: Int, val title: String, val content: String)

@Composable
fun HomeScreen() {
    // MutableStateList allows the UI to react to changes in the list
    val posts = remember { mutableStateListOf(
        Post(1, "Werson Fabian", "Just finished setting up the new Home Fragment! Moving from a single activity to a multi-fragment layout is much cleaner."),
        Post(2, "Android Development", "Tip: Use Fragments for different screens when building apps with a Bottom Navigation Bar.")
    )}

    var editingPost by remember { mutableStateOf<Post?>(null) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Home Feed", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(posts) { post ->
                Card(
                    modifier = Modifier.fillMaxWidth().clickable { editingPost = post },
                    elevation = CardDefaults.cardElevation(2.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(post.title, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text("${System.currentTimeMillis()/1000000} hours ago • Public", fontSize = 12.sp, color = Color.Gray)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(post.content)
                    }
                }
            }
        }
    }

    // Edit Dialog
    editingPost?.let { post ->
        var text by remember { mutableStateOf(post.content) }
        AlertDialog(
            onDismissRequest = { editingPost = null },
            title = { Text("Edit Post") },
            text = { TextField(value = text, onValueChange = { text = it }) },
            confirmButton = {
                TextButton(onClick = {
                    val index = posts.indexOfFirst { it.id == post.id }
                    posts[index] = post.copy(content = text)
                    editingPost = null
                }) { Text("Save") }
            }
        )
    }
}

// --- 2. Profile Screen ---
@Preview(showBackground = true)
@Composable
fun ProfileScreen() {
    val menuItems = listOf("Personal Information", "Time Spent", "Privacy Policy", "Terms & Conditions")
    var showDialog by remember { mutableStateOf(false) }

    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxSize().padding(24.dp)) {
        Text("Profile", modifier = Modifier.align(Alignment.Start), fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(20.dp))

        // Profile Image (Replace with your actual resource)
        Box(modifier = Modifier.size(120.dp).clip(CircleShape).background(Color.LightGray)) {
            Image(painter = painterResource(id = R.drawable.profile), contentDescription = null, contentScale = ContentScale.Crop)
        }

        Spacer(modifier = Modifier.height(12.dp))
        Text("Werson Fabian", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("wersonfabian@77global.biz", color = Color.Gray)
        Text("Become a Publisher", color = Color.Blue, modifier = Modifier.clickable { })

        Spacer(modifier = Modifier.height(32.dp))

        LazyColumn {
            items(menuItems) { item ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp).clickable { showDialog = true },
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(item, fontSize = 18.sp)
                    Icon(Icons.Default.ArrowForward, contentDescription = null)
                }
            }
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            confirmButton = {
                Button(onClick = { showDialog = false }, colors = ButtonDefaults.buttonColors(containerColor = Color.Blue)) {
                    Text("CLOSE", color = Color.White)
                }
            },
            title = { Text("Personal Information", fontWeight = FontWeight.Bold) },
            text = { Text("Manage your account details.") }
        )
    }
}

// --- 3. Settings Screen (Functional Logout) ---
@Composable
fun SettingsScreen() {
    val context = LocalContext.current
    Column(modifier = Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Settings", modifier = Modifier.align(Alignment.Start), fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = { context.findActivity()?.finish() },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F)),
            shape = RoundedCornerShape(4.dp)
        ) {
            Text("LOG OUT", color = Color.White, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text("Version 1.0.0", color = Color.Gray)
    }
}

// --- Helpers ---
@Composable
fun BottomNavigationBar(navController: NavHostController) {
    val items = listOf(Screen.Home, Screen.Profile, Screen.Settings)
    NavigationBar(containerColor = Color.White) {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route
        items.forEach { screen ->
            NavigationBarItem(
                icon = { Icon(screen.icon, contentDescription = null) },
                label = { Text(screen.label) },
                selected = currentRoute == screen.route,
                onClick = { navController.navigate(screen.route) }
            )
        }
    }
}

fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}