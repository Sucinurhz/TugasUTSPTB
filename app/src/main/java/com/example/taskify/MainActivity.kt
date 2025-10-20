package com.example.taskify

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.taskify.model.Task
import com.example.taskify.screens.AddTaskScreen
import com.example.taskify.screens.ProfileScreen
import com.example.taskify.screens.SettingScreen
import com.example.taskify.screens.TaskListScreen
import com.example.taskify.ui.theme.TaskifyTheme
import kotlinx.coroutines.launch

// navigasi
sealed class Screen(val route: String, val title: String, val icon: androidx.compose.ui.graphics.vector.ImageVector? = null) {
    object TaskList : Screen("task_list_home", "My Tasks", Icons.Default.Home)
    object Setting : Screen("setting", "Setting", Icons.Default.Settings)
    object Profile : Screen("profile", "Profile", Icons.Default.Person)

    // Rute detail
    object AddTask : Screen("add_task/{taskId}", "Tambah/Edit Tugas") {
        fun createRoute(taskId: Int? = -1) = "add_task/$taskId" // -1 untuk mode tambah
    }
}

val navItems = listOf(Screen.TaskList, Screen.Profile, Screen.Setting)

// Data Dummy Awal
private val initialTasks = listOf(
    Task(1, "Progress Report 1 PTB", "perkembangan TB", isDone = false),
    Task(2, "UTS PTB", "Buat aplikasi sederhana", isDone = false),
    Task(3, "Laporan TB e-bisnis", "Laporan tugas besar See++", isDone = false),
)

// --- DEFINISI TRANSISI UMUM (Diperhalus) ---
// Transisi diperpanjang menjadi 400ms agar terasa lebih smooth dan menambahkan offset geser.
private val slideInTransition = slideInHorizontally(
    animationSpec = tween(400),
    initialOffsetX = { fullWidth -> fullWidth / 4 } // Masuk dari 1/4 lebar
) + fadeIn(animationSpec = tween(300))

private val slideOutTransition = slideOutHorizontally(
    animationSpec = tween(400),
    targetOffsetX = { fullWidth -> -fullWidth / 4 } // Keluar ke -1/4 lebar
) + fadeOut(animationSpec = tween(300))

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TaskifyTheme {
                TaskifyApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskifyApp() {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    // Daftar Tugas dan ID counter
    val tasks = remember { mutableStateListOf(*initialTasks.toTypedArray()) }
    var nextId by remember { mutableStateOf(initialTasks.size + 1) }

    // Mendapatkan rute saat ini
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route?.split("/")?.first() ?: Screen.TaskList.route

    // judul TopBar
    val currentTitle = navItems.find { it.route == currentRoute }?.title ?: "Taskify"


    // --- Logika Pengelolaan State ---

    val onSaveTask: (Int?, String, String) -> Unit = { taskId, title, description ->
        if (taskId != null && taskId != -1) {
            // Mode Edit
            val index = tasks.indexOfFirst { it.id == taskId }
            if (index != -1) {
                tasks[index] = tasks[index].copy(title = title, description = description)
            }
        } else {
            // newtask
            val newTask = Task(id = nextId, title = title, description = description)
            tasks.add(newTask)
            nextId++
        }
        navController.popBackStack() // Kembali setelah menyimpan
    }

    val onToggleDone: (Task) -> Unit = { taskToUpdate ->
        val index = tasks.indexOfFirst { it.id == taskToUpdate.id }
        if (index != -1) {
            tasks[index] = taskToUpdate.copy(isDone = !taskToUpdate.isDone)
        }
    }

    val getTaskById: (Int) -> Task? = { taskId -> tasks.find { it.id == taskId } }


    // ui nav
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text(
                    text = "Taskify Menu",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(8.dp))

                navItems.forEach { screen ->
                    NavigationDrawerItem(
                        label = { Text(screen.title) },
                        icon = { Icon(screen.icon!!, contentDescription = screen.title) },
                        selected = currentRoute == screen.route,
                        onClick = {
                            scope.launch { drawerState.close() }
                            navController.navigate(screen.route) {
                                launchSingleTop = true
                                popUpTo(Screen.TaskList.route) { saveState = true }
                            }
                        }
                    )
                }
            }
        }
    ) {
        Scaffold(
            topBar = {
                if (currentRoute in navItems.map { it.route }) {
                    TopAppBar(
                        title = { Text(currentTitle) },
                        navigationIcon = {
                            IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                Icon(Icons.Default.Menu, contentDescription = "Buka Menu")
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            titleContentColor = MaterialTheme.colorScheme.onPrimary
                        )
                    )
                }
            },
            bottomBar = {
                if (currentRoute in navItems.map { it.route }) {
                    NavigationBar(containerColor = MaterialTheme.colorScheme.surfaceVariant) {
                        navItems.forEach { screen ->
                            NavigationBarItem(
                                selected = currentRoute == screen.route,
                                onClick = {
                                    navController.navigate(screen.route) {
                                        launchSingleTop = true
                                        restoreState = true
                                        popUpTo(Screen.TaskList.route) { saveState = true }
                                    }
                                },
                                icon = { Icon(screen.icon!!, contentDescription = screen.title) },
                                label = { Text(screen.title) }
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = Screen.TaskList.route,
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
            ) {
                // 1. Homescreen (Diberi Transisi)
                composable(
                    route = Screen.TaskList.route,
                    enterTransition = { slideInTransition },
                    exitTransition = { slideOutTransition }
                ) {
                    TaskListScreen(
                        tasks = tasks,
                        onToggleDone = onToggleDone,
                        onNavigateToAdd = {
                            navController.navigate(Screen.AddTask.createRoute())
                        },
                        onNavigateToEdit = { task ->
                            navController.navigate(Screen.AddTask.createRoute(task.id))
                        }
                    )
                }

                // 2. profile (Diberi Transisi)
                composable(
                    route = Screen.Profile.route,
                    enterTransition = { slideInTransition },
                    exitTransition = { slideOutTransition }
                ) { ProfileScreen() }

                // 3. setting (Diberi Transisi)
                composable(
                    route = Screen.Setting.route,
                    enterTransition = { slideInTransition },
                    exitTransition = { slideOutTransition }
                ) { SettingScreen() }

                // 4.  Tambah/Edit Tugas (Detail Screen) - Tetap Diberi Transisi
                composable(
                    route = Screen.AddTask.route,
                    arguments = listOf(navArgument("taskId") {
                        type = NavType.IntType
                        defaultValue = -1
                    }),
                    // Transisi antar layar (Slide & Fade)
                    enterTransition = { slideInTransition },
                    exitTransition = { slideOutTransition }
                ) { backStackEntry ->
                    val taskId = backStackEntry.arguments?.getInt("taskId") ?: -1
                    val taskToEdit = if (taskId != -1) getTaskById(taskId) else null

                    AddTaskScreen(
                        taskId = taskId,
                        taskToEdit = taskToEdit,
                        onSave = onSaveTask,
                        onBack = { navController.popBackStack() }
                    )
                }
            }
        }
    }
}