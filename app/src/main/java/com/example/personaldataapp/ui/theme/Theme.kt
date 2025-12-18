package com.example.personaldataapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/**
 * Technologiczna, zielono-niebieska kolorystyka
 * Jasny motyw (bez dark mode i dynamic colors)
 */

private val TechLightColorScheme = lightColorScheme(

    // 🔹 GŁÓWNY KOLOR APLIKACJI (TEAL / BLUE TECH)
    primary = Color(0xFF1BA39C),      // zielono-niebieski, stabilny

    // 🔹 AKCENTY (np. delete, secondary actions)
    secondary = Color(0xFF2D6CDF),    // czysty niebieski

    // 🔹 TŁO
    background = Color(0xFFF9FBFB),   // bardzo jasne, neutralne

    // 🔹 KAFELKI / KARTY / TOPBAR / BOTTOMBAR
    surface = Color(0xFFE6F4F3),      // lekko zielonkawy, ale neutralny

    // 🔹 KOLORY TEKSTU
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color(0xFF102A43),
    onSurface = Color(0xFF102A43)
)

@Composable
fun PersonalDataAppTheme(
    darkTheme: Boolean = false,     // nieużywane, zostawione
    dynamicColor: Boolean = false,  // WYŁĄCZONE
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = TechLightColorScheme,
        typography = Typography,
        content = content
    )
}
