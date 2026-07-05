
package com.ultra.dictionary

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

enum class AppTheme {
    Light, Dark, System
}

private data class CardInfo(
    val title: String,
    val icon: ImageVector,
    val subtitle: String,
    val gradientColors: List<Color>,
    val onClick: () -> Unit
)

@Composable
fun SettingsScreen(
    selectedTheme: AppTheme,
    onThemeChanged: (AppTheme) -> Unit,
    definitionTextSize: Float,
    onDefinitionTextSizeChanged: (Float) -> Unit,
    onClearHistory: () -> Unit,
    navController: NavHostController,
    onOpenDrawer: () -> Unit
) {
    val context = LocalContext.current
    var showClearHistoryDialog by remember { mutableStateOf(false) }

    if (showClearHistoryDialog) {
        AlertDialog(
            onDismissRequest = { showClearHistoryDialog = false },
            title = { Text("Confirm Clear History") },
            text = { Text("Are you sure you want to clear your entire search history? This action cannot be undone.") },
            confirmButton = {
                Button(
                    onClick = {
                        onClearHistory()
                        showClearHistoryDialog = false
                        Toast.makeText(context, "Search history cleared", Toast.LENGTH_SHORT).show()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                ) {
                    Text("Clear")
                }
            },
            dismissButton = {
                TextButton(onClick = { showClearHistoryDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    val openUri: (String, String?) -> Unit = { uri, packageName ->
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(uri))
        if (packageName != null) {
            intent.setPackage(packageName)
        }
        try {
            context.startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse(uri))
            context.startActivity(webIntent)
        }
    }

    val sendEmail: () -> Unit = {
        try {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:akashkailashiyabusiness@gmail.com")
                putExtra(Intent.EXTRA_SUBJECT, "Contact Us - Ultra Dictionary")
            }
            context.startActivity(Intent.createChooser(intent, "Send Email"))
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(context, "No email app installed.", Toast.LENGTH_SHORT).show()
        }
    }

    val connectWithUsCards = listOf(
        CardInfo("Akash Kailashiya YT", Icons.Default.PlayArrow, "Learn New Tech ⚡", listOf(Color(0xFFFF3D00), Color(0xFFD81B60))) { openUri("https://www.youtube.com/@akashkailashiya", "com.google.android.youtube") },
        CardInfo("Developer Profile", Icons.Outlined.Build, "GitHub", listOf(Color(0xFF212121), Color(0xFF00695C))) { openUri("https://github.com/aakashkailashiya", "com.github.mobile") },
        CardInfo("Akash Kailashiya Instagram", Icons.Default.Person, "Profile", listOf(Color(0xFF833AB4), Color(0xFFFCAF45))) { openUri("https://www.instagram.com/akash_kailashiya/", "com.instagram.android") },
        CardInfo("My Website", Icons.Default.Search, "Explore ⚡ tips & insights 💻", listOf(MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.secondary)) { openUri("https://aktipshindi.blogspot.com/?m=1", null) }
    )

    val contactUsCard = CardInfo("Get in Touch", Icons.Outlined.Email, "Reach out to us", listOf(Color(0xFF0288D1), Color(0xFF4FC3F7)), sendEmail)

    val aboutUsCards = listOf(
        CardInfo("Terms & Conditions", Icons.Default.Info, "Our terms of service", listOf(Color(0xFF2E7D32), Color(0xFF81C784))) { openUri("https://aktipshindi.blogspot.com/p/terms-conditions-for-ultra-dictionary.html", null) },
        CardInfo("Privacy Policy", Icons.Default.Info, "How we handle your data", listOf(Color(0xFF2E7D32), Color(0xFF81C784))) { openUri("https://aktipshindi.blogspot.com/p/privacy-policy-for-ultra-dictionary.html", null) },
        CardInfo("Disclaimer", Icons.Default.Info, "Important information", listOf(Color(0xFF2E7D32), Color(0xFF81C784))) { openUri("https://aktipshindi.blogspot.com/p/disclaimer-for-ultra-dictionary.html", null) }
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.background,
                        MaterialTheme.colorScheme.background.copy(alpha = 0.95f)
                    )
                )
            )
            .padding(horizontal = 16.dp, vertical = 24.dp)
    ) {
        item {
            Text(
                text = "Settings",
                style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold, fontSize = 28.sp),
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }

        item { SectionTitle("General") }
        item {
            Card(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp)).shadow(8.dp, RoundedCornerShape(20.dp), ambientColor = Color.Black.copy(alpha = 0.1f)),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.95f))
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth().clickable { showClearHistoryDialog = true },
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Clear Search History", style = MaterialTheme.typography.bodyLarge)
                        Icon(Icons.Default.Delete, contentDescription = "Clear History", tint = MaterialTheme.colorScheme.error)
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                    Column {
                        Text("Definition Text Size: ${definitionTextSize.toInt()}sp", style = MaterialTheme.typography.bodyLarge)
                        Slider(
                            value = definitionTextSize,
                            onValueChange = onDefinitionTextSizeChanged,
                            valueRange = 12f..24f,
                            steps = 5
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
        }

        item { SectionTitle("Theme") }
        item {
            Card(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp)).shadow(8.dp, RoundedCornerShape(20.dp), ambientColor = Color.Black.copy(alpha = 0.1f)),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.95f))
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "Current Theme: ${selectedTheme.name}",
                        color = MaterialTheme.colorScheme.onSurface,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    ThemeOptions(selectedTheme = selectedTheme, onThemeChange = onThemeChanged)
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
        }

        item { SectionTitle("Connect with us") }
        items(connectWithUsCards) { cardInfo ->
            ClickableCard(cardInfo)
            Spacer(modifier = Modifier.height(12.dp))
        }

        item { SectionTitle("Contact Us", modifier = Modifier.padding(top = 12.dp)) }
        item {
            ClickableCard(contactUsCard)
            Spacer(modifier = Modifier.height(12.dp))
        }

        item { SectionTitle("About", modifier = Modifier.padding(top = 12.dp)) }
        items(aboutUsCards) {
            cardInfo ->
            ClickableCard(cardInfo)
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun SectionTitle(title: String, modifier: Modifier = Modifier) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold),
        color = MaterialTheme.colorScheme.onBackground,
        modifier = modifier.padding(vertical = 8.dp)
    )
}

@Composable
private fun ThemeOptions(selectedTheme: AppTheme, onThemeChange: (AppTheme) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        AppTheme.values().forEach { theme ->
            val isSelected = selectedTheme == theme
            Button(
                onClick = { onThemeChange(theme) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Text(
                    text = theme.name,
                    color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun ClickableCard(info: CardInfo) {
    var isPressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(targetValue = if (isPressed) 0.98f else 1f, animationSpec = spring(dampingRatio = 0.8f, stiffness = 400f))
    val elevation by animateFloatAsState(targetValue = if (isPressed) 4f else 12f, animationSpec = tween(durationMillis = 100))

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .scale(scale)
            .shadow(elevation.dp, RoundedCornerShape(16.dp), ambientColor = Color.Black.copy(alpha = 0.2f))
            .clip(RoundedCornerShape(16.dp))
            .border(0.5.dp, Color.White.copy(alpha = 0.2f), RoundedCornerShape(16.dp))
            .pointerInput(Unit) {
                detectTapGestures(
                    onPress = {
                        isPressed = true
                        tryAwaitRelease()
                        isPressed = false
                    },
                    onTap = { info.onClick() }
                )
            },
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = info.gradientColors,
                        start = Offset.Zero,
                        end = Offset.Infinite
                    )
                )
                .padding(20.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = info.icon,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier
                        .size(36.dp)
                        .background(Color.Black.copy(alpha = 0.2f), shape = CircleShape)
                        .padding(8.dp)
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(
                        text = info.title,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Medium, fontSize = 18.sp),
                        color = Color.White
                    )
                    Text(
                        text = info.subtitle,
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Normal, fontSize = 14.sp),
                        color = Color.White.copy(alpha = 0.8f)
                    )
                }
            }
        }
    }
}
