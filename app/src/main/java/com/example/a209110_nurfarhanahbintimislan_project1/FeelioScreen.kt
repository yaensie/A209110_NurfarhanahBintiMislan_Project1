package com.example.a209110_nurfarhanahbintimislan_project1

import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.collectAsState
import androidx.navigation.compose.rememberNavController
import com.example.a209110_nurfarhanahbintimislan_project1.ui.theme.CheckInScreen
import com.example.a209110_nurfarhanahbintimislan_project1.ui.theme.DashboardScreen
import com.example.a209110_nurfarhanahbintimislan_project1.ui.theme.LoginScreen
import com.example.a209110_nurfarhanahbintimislan_project1.ui.theme.JournalScreen
import com.example.a209110_nurfarhanahbintimislan_project1.ui.theme.MindfulnessScreen
import com.example.a209110_nurfarhanahbintimislan_project1.ui.theme.SleepScreen
import com.example.a209110_nurfarhanahbintimislan_project1.viewmodel.FeelioViewModel

/**
 * 🔵 ROUTES (ENUM CLASS like Cupcake example)
 */
enum class FeelioScreen {
    Login,
    CheckIn,
    Dashboard,
    Mindfulness,
    Sleep,
    Journal
}


@Composable
fun FeelioApp(
    viewModel: FeelioViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
) {

    //  Collect StateFlow
    val uiState by viewModel.uiState.collectAsState()
    val journals by viewModel.journals.collectAsState()
    val sleepEntry by viewModel.sleepEntry.collectAsState()

    val backStackEntry by navController.currentBackStackEntryAsState()


    Scaffold { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = FeelioScreen.Login.name,
            modifier = Modifier.padding(innerPadding)
        ) {

            // ================= LOGIN =================
            composable(FeelioScreen.Login.name) {
                LoginScreen(
                    currentUsername = uiState.username,
                    onLogin = { name ->
                        viewModel.updateUsername(name)

                        if (uiState.hasCheckedIn) {
                            navController.navigate(FeelioScreen.Dashboard.name)
                        } else {
                            navController.navigate(FeelioScreen.CheckIn.name)
                        }
                    }
                )
            }

            // ================= CHECK IN =================
            composable(FeelioScreen.CheckIn.name) {
                CheckInScreen(
                    username = uiState.username,
                    onContinue = { mood ->
                        viewModel.updateMood(mood)
                        viewModel.setCheckedIn(true)

                        navController.navigate(FeelioScreen.Dashboard.name) {
                            launchSingleTop = true
                        }
                    },
                    onSkip = {
                        viewModel.setCheckedIn(false)

                        navController.navigate(FeelioScreen.Dashboard.name) {
                            launchSingleTop = true
                        }
                    }
                )
            }

            // ================= DASHBOARD =================
            composable(FeelioScreen.Dashboard.name) {
                DashboardScreen(
                    name = uiState.username,
                    journals = journals,
                    onOpenJournal = {
                        navController.navigate(FeelioScreen.Journal.name) {
                            launchSingleTop = true
                        }
                    },
                    onLogout = {
                        viewModel.updateMood("")

                        navController.navigate(FeelioScreen.Login.name) {
                            popUpTo(FeelioScreen.Login.name)
                        }
                    },
                    onCheckInClick = {
                        navController.navigate(FeelioScreen.CheckIn.name)
                    },
                    onNameChange = { newName ->
                        viewModel.updateUsername(newName)
                    },
                    hasCheckedIn = uiState.hasCheckedIn,
                    sleepEntry = sleepEntry,
                    onOpenSleep = {
                        if (sleepEntry == null) {
                            navController.navigate(FeelioScreen.Sleep.name)
                        } else {
                            viewModel.showSleepMessage()
                        }
                    },
                    onOpenMindfulness = {
                        navController.navigate(FeelioScreen.Mindfulness.name) {
                            launchSingleTop = true
                        }
                    },
                    mindfulnessChecked = viewModel.mindfulnessCheckedCount,
                    mindfulnessTotal = viewModel.mindfulnessTotalCount,
                    sleepMessage = viewModel.sleepMessage,
                    onClearMessage = {
                        viewModel.clearMessage()
                    },
                    onCheckInStateChange = { checked ->
                        viewModel.setCheckedIn(checked)
                    }
                )
            }

            composable(FeelioScreen.Mindfulness.name) {
                MindfulnessScreen(
                    tasks = viewModel.mindfulnessTasks,
                    onBack = { navController.popBackStack() },
                    onToggleTask = { index, isDone ->
                        viewModel.toggleTask(index, isDone)
                    },
                    onAddTask = { title ->
                        viewModel.addTask(title)
                    },
                    onEditTask = { index, title ->
                        viewModel.editTask(index, title)
                    }
                )
            }

            composable(FeelioScreen.Sleep.name) {
                SleepScreen(
                    onSave = { sleep, wake ->
                        viewModel.addSleepLog(sleep, wake)

                        navController.navigate(FeelioScreen.Dashboard.name) {
                            popUpTo(FeelioScreen.Dashboard.name) { inclusive = true }
                            launchSingleTop = true
                        }
                    },
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }

            // ================= JOURNAL =================
            composable(FeelioScreen.Journal.name) {
                JournalScreen(
                    username = uiState.username,   // ✅ updated
                    mood = uiState.mood,           // ✅ updated
                    onSave = { topic, text ->
                        viewModel.addJournal(topic,text)
                        navController.popBackStack()
                    },
                    onBack = {
                        navController.popBackStack()
                    },
                    onHome = {
                        navController.navigate(FeelioScreen.Dashboard.name) {
                            popUpTo(FeelioScreen.Dashboard.name) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                )
            }
        }
    }
}
