package com.example.a209110_nurfarhanahbintimislan_project1.ui.theme

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.a209110_nurfarhanahbintimislan_project1.R
import com.example.a209110_nurfarhanahbintimislan_project1.ui.theme.A209110_NurfarhanahBintiMislan_Project1Theme
import com.example.a209110_nurfarhanahbintimislan_project1.data.JournalEntry
import com.example.a209110_nurfarhanahbintimislan_project1.data.SleepEntry
import kotlinx.coroutines.launch

@Composable
fun DashboardScreen(
    name: String,
    journals: List<JournalEntry>,
    hasCheckedIn: Boolean,
    onOpenJournal: () -> Unit,
    onLogout: () -> Unit,
    onCheckInClick: () -> Unit,
    onNameChange: (String) -> Unit,
    onCheckInStateChange: (Boolean) -> Unit,
    sleepEntry: SleepEntry?,
    onOpenSleep: () -> Unit,
    onOpenMindfulness: () -> Unit,
    mindfulnessChecked: Int,
    mindfulnessTotal: Int,
    sleepMessage: String?,
    onClearMessage: () -> Unit,
) {
    // State management
    var selectedCard by remember { mutableStateOf("") }

    val finalName = name

    var email by remember { mutableStateOf("far@gmail.com") }
    var phone by remember { mutableStateOf("0123456789") }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(sleepMessage) {
        sleepMessage?.let {
            scope.launch {
                snackbarHostState.showSnackbar(it)
                onClearMessage()
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                if (hasCheckedIn) {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer
                    ) {
                        Text(
                            text = "Check-in ✔",
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                } else {
                    Button(
                        onClick = {
                            onCheckInStateChange(true)
                            onCheckInClick()   // navigate to CheckIn screen
                        }
                    ) {
                        Text("Check-in")
                    }
                }

                IconButton(
                    onClick = onLogout,
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.surfaceDim)
                ) {
                    Icon(
                        painter = painterResource(R.drawable.logout),
                        contentDescription = "Logout",
                        tint = MaterialTheme.colorScheme.outline
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            GreetingText(name = finalName)

            Spacer(modifier = Modifier.height(12.dp))

            // Top Bar
            TopBar(
                name = finalName,
                onIconClick = { selectedCard = it }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Dynamic Content based on selection
            when (selectedCard) {
                "favorite" -> JournalCard(
                    journals = journals,
                    onClose = { selectedCard = "" }
                )
                "profile" -> ProfileCard(
                    value = finalName,
                    onValueChange = { onNameChange(it) },
                    email = email,
                    onEmailChange = { email = it },
                    phone = phone,
                    onPhoneChange = { phone = it },
                    onClose = { selectedCard = "" }
                )
                "notification" -> NotificationCard(onClose = { selectedCard = "" })
            }

            // FAVORITES (same style as yours)
            FavoritesSection(
                items = listOf(
                    R.drawable.favorite to "Mindfulness",
                    R.drawable.meditation to "Meditation",
                    R.drawable.nightlight to "Sleep"
                ),
                onSleepClick = onOpenSleep,
                onMindfulnessClick = onOpenMindfulness
            )

            Spacer(modifier = Modifier.height(16.dp))

            FocusCard(
                    name = name,
                    checked = mindfulnessChecked,
                    total = mindfulnessTotal
                )

            Spacer(modifier = Modifier.height(12.dp))

            BannerCard( sleepEntry = sleepEntry
            )

            Spacer(modifier = Modifier.height(16.dp))

            BottomBar()

            ImageCard(imageRes = R.drawable.meditate)

            Spacer(modifier = Modifier.height(16.dp))

            ActionButton(
                text = "Write Journal",
                onClick = onOpenJournal
            )
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(16.dp)
        )
    }
}

@Composable
fun GreetingText(name: String) {
    Text(
        text = "Hello $name!",
        style = MaterialTheme.typography.displayLarge,
        color = MaterialTheme.colorScheme.onBackground
    )
}

@Composable
fun TopBar(name: String, onIconClick: (String) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = name,
            style = MaterialTheme.typography.labelSmall
        )

        Text(
            text = "Day 1",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier
                .clip(MaterialTheme.shapes.small)
                .background(MaterialTheme.colorScheme.primaryContainer)
                .padding(horizontal = 12.dp, vertical = 6.dp)
        )

        Row {
            IconButton(onClick = { onIconClick("favorite") }) {
                Icon(
                    painter = painterResource(R.drawable.favorite),
                    contentDescription = "Favorite",
                    tint = MaterialTheme.colorScheme.onBackground
                )
            }

            IconButton(onClick = { onIconClick("profile") }) {
                Icon(
                    painter = painterResource(R.drawable.profile),
                    contentDescription = "Profile",
                    tint = MaterialTheme.colorScheme.onBackground
                )
            }

            IconButton(onClick = { onIconClick("notification") }) {
                Icon(
                    painter = painterResource(R.drawable.notification),
                    contentDescription = "Notifications",
                    tint = MaterialTheme.colorScheme.onBackground
                )
            }
        }
    }
}

// Cards

@Composable
fun JournalCard(
    journals: List<JournalEntry>,
    onClose: () -> Unit
) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("My Journals", style = MaterialTheme.typography.displayMedium)

                IconButton(onClick = onClose) {
                    Icon(
                        painter = painterResource(R.drawable.close),
                        contentDescription = "Close"
                    )
                }
            }

            if (journals.isEmpty()) {
                Text("No journals yet...")
            } else {
                journals.forEach { journal ->
                    ExpandableJournalItem(journal)
                }
            }
        }
    }
}

@Composable
fun ExpandableJournalItem(journal: JournalEntry) {
    var expanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp)
            .clip(MaterialTheme.shapes.medium)
            .background(MaterialTheme.colorScheme.surfaceContainer)
            .animateContentSize()
            .padding(12.dp)
    ) {

        Row(verticalAlignment = Alignment.CenterVertically) {

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = journal.topic,
                    style = MaterialTheme.typography.displayMedium
                )

                Text(
                    text = journal.dateTime,
                    style = MaterialTheme.typography.labelMedium
                )
            }

            IconButton(onClick = { expanded = !expanded }) {
                Icon(
                    painter = painterResource(
                        if (expanded) R.drawable.expandless
                        else R.drawable.expandmore
                    ),
                    contentDescription = null
                )
            }
        }

        if (expanded) {
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = journal.content,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
fun NotificationCard(onClose: () -> Unit) {
    val notifications = stringArrayResource(R.array.notifications_list)

    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Notifications", style = MaterialTheme.typography.displayMedium)
                IconButton(onClick = onClose) {
                    Icon(painter = painterResource(R.drawable.close), contentDescription = "Close")
                }
            }

            Column {
                notifications.forEach { note ->
                    ExpandableItem(text = note)
                }
            }
        }
    }
}

@Composable
fun ProfileCard(
    value: String,
    onValueChange: (String) -> Unit,
    email: String,
    onEmailChange: (String) -> Unit,
    phone: String,
    onPhoneChange: (String) -> Unit,
    onClose: () -> Unit
) {
    var isEditing by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    ElevatedCard(
        elevation = CardDefaults.cardElevation(6.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Profile Settings", style = MaterialTheme.typography.bodyMedium)
                IconButton(onClick = onClose) {
                    Icon(painter = painterResource(R.drawable.close), contentDescription = "Close")
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Enable Editing", style = MaterialTheme.typography.bodySmall)
                Switch(
                    checked = isEditing,
                    onCheckedChange = { isEditing = it }
                )
            }

            Text("Profile Information", style = MaterialTheme.typography.displayMedium)

            Spacer(modifier = Modifier.height(16.dp))

            ProfileTextField(
                label = R.string.name,
                value = value,
                onValueChange = onValueChange,
                enabled = isEditing,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
            )

            ProfileTextField(
                label = R.string.email,
                value = email,
                onValueChange = onEmailChange,
                enabled = isEditing,
                isError = email.isNotEmpty() && !(email.contains("@") && email.contains(".")),
                errorMessage = "Invalid email format",
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next)
            )

            ProfileTextField(
                label = R.string.phone,
                value = phone,
                onValueChange = onPhoneChange,
                enabled = isEditing,
                isError = phone.isNotEmpty() && !(phone.length >= 10 && phone.all { it.isDigit() }),
                errorMessage = "Invalid phone number",
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone, imeAction = ImeAction.Done)
            )

            val isFormValid = email.contains("@") && email.contains(".") && phone.length >= 10

            Button(
                onClick = { scope.launch { snackbarHostState.showSnackbar("Profile Saved Successfully") } },
                enabled = isEditing && isFormValid,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save Changes")
            }

            SnackbarHost(hostState = snackbarHostState)
        }
    }
}

@Composable
fun FavoritesSection(items: List<Pair<Int, String>>,
                     onSleepClick: () -> Unit,
                     onMindfulnessClick: () -> Unit) {
    Column {
        Text(
            text = "Your Activities",
            modifier = Modifier.padding(top = 16.dp),
            style = MaterialTheme.typography.labelSmall
        )

        LazyRow(
            modifier = Modifier.padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(items) { item ->
                FavoriteItem(
                    icon = item.first,
                    label = item.second,
                    onClick = {
                        when (item.second) {
                            "Sleep" -> onSleepClick()
                            "Mindfulness" -> onMindfulnessClick()
                        }
                    })
            }
        }
    }
}

@Composable
fun FavoriteItem(
    @DrawableRes icon: Int,
    label: String,
    onClick: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(80.dp)
                .clip(MaterialTheme.shapes.extraSmall)
                .background(MaterialTheme.colorScheme.inversePrimary.copy(alpha = 0.2f))
                .clickable {onClick()},
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(icon),
                contentDescription = label,
                tint = MaterialTheme.colorScheme.tertiary,
                modifier = Modifier.size(32.dp)
            )
        }
        Text(text = label, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
fun FocusCard(name: String, checked: Int, total: Int) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(MaterialTheme.colorScheme.surfaceContainerHigh)
            .padding(16.dp)
    ) {
        Column {
            Text("Start To-Do Routine:", style = MaterialTheme.typography.labelSmall)

            Spacer(Modifier.height(8.dp))

            Text("Eyes on the goal, not the obstacles.", style = MaterialTheme.typography.labelMedium)

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Progress: $checked / $total tasks completed",
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

@Composable
fun BannerCard(sleepEntry: SleepEntry?) {
    if (sleepEntry != null) {
        SleepBannerCard(sleepEntry)
    } else {
        DefaultBannerCard()
    }
}

@Composable
fun SleepBannerCard(entry: SleepEntry) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(MaterialTheme.colorScheme.tertiaryContainer)
            .padding(16.dp)
    ) {
        Column {
            Text("Sleep Summary", style = MaterialTheme.typography.labelSmall)
            Text("Hours: ${entry.totalHours} hrs")
            Text("Quality: ${entry.quality}")
            Text("Date: ${entry.dateTime}")
        }
    }
}

@Composable
fun DefaultBannerCard() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(140.dp)
            .padding(vertical = 8.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(MaterialTheme.colorScheme.tertiaryContainer)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
        ) {
            Text("Daily Reflection:",
                style = MaterialTheme.typography.labelSmall,
                )
            Text("Appreciate the little things daily.",
                style = MaterialTheme.typography.bodySmall,
                )
        }
    }
}

@Composable
fun ImageCard(imageRes: Int) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
            .padding(vertical = 16.dp)
            .clip(MaterialTheme.shapes.large)
    ) {
        Image(
            painter = painterResource(imageRes),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Surface(
            modifier = Modifier
                .padding(12.dp)
                .align(Alignment.TopStart),
            color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.9f),
            shape = MaterialTheme.shapes.extraLarge
        ) {
            Text(
                text = "1/3",
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
fun ExpandableItem(text: String) {
    var expanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp)
            .clip(MaterialTheme.shapes.medium)
            .background(MaterialTheme.colorScheme.surfaceContainer)
            .animateContentSize()
            .padding(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = text, style = MaterialTheme.typography.labelSmall, modifier = Modifier.weight(1f))
            IconButton(onClick = { expanded = !expanded }) {
                Icon(
                    painter = painterResource(if (expanded) R.drawable.expandless else R.drawable.expandmore),
                    contentDescription = null
                )
            }
        }
        if (expanded) {
            Text(text = "More details here ✨", style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 8.dp))
        }
    }
}

@Composable
fun ProfileTextField(
    @StringRes label: Int,
    value: String,
    onValueChange: (String) -> Unit,
    enabled: Boolean,
    keyboardOptions: KeyboardOptions,
    isError: Boolean = false,
    errorMessage: String = ""
) {
    Column(modifier = Modifier.padding(bottom = 12.dp)) {
        TextField(
            value = value,
            onValueChange = onValueChange,
            label = { Text(stringResource(label)) },
            singleLine = true,
            enabled = enabled,
            isError = isError,
            keyboardOptions = keyboardOptions,
            modifier = Modifier.fillMaxWidth()
        )
        if (isError) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(start = 16.dp, top = 4.dp)
            )
        }
    }
}

@Composable
fun BottomBar() {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Discover More", style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.width(8.dp))
        Icon(painter = painterResource(R.drawable.menu), contentDescription = null)
    }
}

@Composable
fun ActionButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(30.dp)
    ) {
        Text(text)
    }
}

@Preview
@Composable
fun GreetingPreview() {
    A209110_NurfarhanahBintiMislan_Project1Theme(darkTheme = false) {
        DashboardScreen(
            name = "Farhanah",
            journals = emptyList(),
            hasCheckedIn = true,
            sleepEntry = null,
            onOpenJournal = {},
            onLogout = {},
            onCheckInClick = {},
            onNameChange = {},
            onCheckInStateChange = {},
            onOpenSleep = {},
            onOpenMindfulness = {},
            mindfulnessChecked = 0,
            mindfulnessTotal = 4,
            sleepMessage = null,
            onClearMessage = {},
        )
    }
}

@Preview
@Composable
fun GreetingPreviewDarkTheme() {
    A209110_NurfarhanahBintiMislan_Project1Theme(darkTheme = true) {
        DashboardScreen(
            name = "Farhanah",
            journals = emptyList(),
            hasCheckedIn = true,
            sleepEntry = null,
            onOpenJournal = {},
            onLogout = {},
            onCheckInClick = {},
            onNameChange = {},
            onCheckInStateChange = {},
            onOpenSleep = {},
            onOpenMindfulness = {},
            mindfulnessChecked = 0,
            mindfulnessTotal = 4,
            sleepMessage = null,
            onClearMessage = {},
        )
    }
}