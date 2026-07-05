package com.ultra.dictionary

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.ultra.dictionary.R

@Composable
fun DrawerContent(
    navController: NavHostController,
    onCloseDrawer: () -> Unit
) {
    ModalDrawerSheet(
        modifier = Modifier.width(300.dp) // Slightly wider for better readability
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState())
        ) {
         //   Spacer(Modifier.height(24.dp)) // Increased spacing

       //     ProfileHeader(navController, onCloseDrawer)

            Spacer(Modifier.height(16.dp))

            Divider(thickness = 1.dp)

            NavigationSection(navController, onCloseDrawer)

            Spacer(Modifier.weight(1f)) // Push theme options to the bottom

            SettingsShortcut(navController, onCloseDrawer)

            Spacer(Modifier.height(24.dp))
        }
    }
}
/*
@Composable
fun ProfileHeader(navController: NavHostController, onCloseDrawer: () -> Unit) {
    val context = LocalContext.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                // Profile click action - could navigate to about screen or do nothing
            }
            .padding(vertical = 12.dp)
            .semantics { contentDescription = "Open YouTube channel" },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Surface( // Use Surface for consistent theming
            shape = RoundedCornerShape(12.dp), // Slightly rounded profile image
            color = MaterialTheme.colorScheme.surfaceVariant, // Use surfaceVariant for subtle contrast
            modifier = Modifier.size(64.dp)
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_launcher_foreground),
                    contentDescription = "Profile Picture",
                    modifier = Modifier.size(64.dp)
                )
            }
        }

        Column {
            Text(
                text = "Ultra Dictionary",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "Dictionary App",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f),
                fontSize = 14.sp
            )
        }
    }
}                   */

@Composable
fun NavigationSection(navController: NavHostController, onCloseDrawer: () -> Unit) {
    Text(
        text = "Menu",
        modifier = Modifier.padding(vertical = 12.dp),
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary // Emphasize the title
    )

    NavigationDrawerItem(
        label = { Text("Home") },
        selected = navController.currentDestination?.route == "home",
        onClick = {
            navController.navigate("home")
            onCloseDrawer()
        },
        icon = { Icon(Icons.Outlined.Home, contentDescription = "Home") },
        modifier = Modifier.padding(horizontal = 8.dp),
        colors = NavigationDrawerItemDefaults.colors(selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer)
    )
    NavigationDrawerItem(
        label = { Text("Settings") },
        selected = navController.currentDestination?.route == "settings",
        onClick = {
            navController.navigate("settings")
            onCloseDrawer()
        },
        icon = { Icon(Icons.Outlined.Settings, contentDescription = "Settings") },
        modifier = Modifier.padding(horizontal = 8.dp),
        colors = NavigationDrawerItemDefaults.colors(selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer)
    )

}

@Composable
fun SettingsShortcut(
    navController: NavHostController,
    onCloseDrawer: () -> Unit
) {
    var triggerAnimation by remember { mutableStateOf(false) }

    val pulseScale by animateFloatAsState(
        targetValue = if (triggerAnimation) 1.2f else 1f,
        animationSpec = keyframes {
            durationMillis = 1300
            1f at 0
            1.2f at 600
            1f at 800
        },
        label = "pulseScaleAnimation"
    )
    val rotation by animateFloatAsState(
        targetValue = if (triggerAnimation) 360f else 0f,
        animationSpec = tween(durationMillis = 400),
        label = "rotationAnimation"
    )

    LaunchedEffect(triggerAnimation) {
        if (triggerAnimation) {
            kotlinx.coroutines.delay(800)
            triggerAnimation = false
        }
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Spacer(Modifier.weight(1f))

        IconButton(
            onClick = {
                triggerAnimation = true
                navController.navigate("settings")
                onCloseDrawer()
            },
            modifier = Modifier
                .size(56.dp)
                .clip(RoundedCornerShape(12.dp))
                .semantics { contentDescription = "Open settings" }
        ) {
            Icon(
                Icons.Outlined.Settings,
                contentDescription = "Settings",
                modifier = Modifier
                    .size(32.dp)
                    .scale(pulseScale)
                    .rotate(rotation),
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
