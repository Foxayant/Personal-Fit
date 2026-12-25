
package com.foxayant.personalfit.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF090909)
private val CardColor = Color(0xFF191919)
private val Red = Color(0xFFFF3030)

@Composable
fun PersonalFitApp() {
    var selectedPage by remember { mutableIntStateOf(0) }

    val pages = listOf(
        "Accueil",
        "Programme",
        "Séances",
        "Stats",
        "Récompenses",
        "Profil"
    )

    val symbols = listOf("⌂", "▤", "▶", "▥", "★", "●")

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Red,
            background = Background,
            surface = CardColor
        )
    ) {
        Scaffold(
            containerColor = Background,
            bottomBar = {
                NavigationBar(
                    containerColor = CardColor
                ) {
                    pages.forEachIndexed { index, page ->
                        NavigationBarItem(
                            selected = selectedPage == index,
                            onClick = { selectedPage = index },
                            icon = {
                                Text(
                                    text = symbols[index],
                                    fontSize = 19.sp
                                )
                            },
                            label = {
                                Text(page, fontSize = 9.sp)
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Red,
                                selectedTextColor = Red,
                                indicatorColor = Color(0xFF351515),
                                unselectedIconColor = Color.Gray,
                                unselectedTextColor = Color.Gray
                            )
                        )
                    }
                }
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp)
            ) {
                Text(
                    text = "PERSONAL FIT",
                    color = Red,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Black
                )

                Spacer(Modifier.height(24.dp))

                when (selectedPage) {
                    0 -> HomePage()
                    1 -> ProgramPage()
                    2 -> SessionsPage()
                    3 -> StatsPage()
                    4 -> RewardsPage()
                    5 -> ProfilePage()
                }
            }
        }
    }
}

@Composable
private fun PageTitle(title: String, subtitle: String) {
    Text(
        text = title,
        color = Color.White,
        fontSize = 25.sp,
        fontWeight = FontWeight.Bold
    )
    Spacer(Modifier.height(6.dp))
    Text(
        text = subtitle,
        color = Color.LightGray,
        fontSize = 14.sp
    )
    Spacer(Modifier.height(22.dp))
}

@Composable
private fun InfoCard(title: String, description: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 14.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardColor
        )
    ) {
        Column(Modifier.padding(18.dp)) {
            Text(
                text = title,
                color = Red,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = description,
                color = Color.LightGray,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
private fun HomePage() {
    PageTitle("ACCUEIL", "Bienvenue sur ton espace personnel.")

    InfoCard(
        "SÉANCE DU JOUR",
        "Ton entraînement apparaîtra ici."
    )

    InfoCard(
        "TA PROGRESSION",
        "Suis tes séances et tes progrès au fil des semaines."
    )

    InfoCard(
        "OBJECTIF",
        "Construire un physique athlétique, fort et endurant."
    )
}

@Composable
private fun ProgramPage() {
    PageTitle("PROGRAMME", "Organise ton entraînement.")

    InfoCard("LUNDI", "Renforcement complet A")
    InfoCard("MARDI", "Endurance")
    InfoCard("MERCREDI", "Renforcement complet B")
    InfoCard("JEUDI", "Mobilité et gainage")
    InfoCard("VENDREDI", "Renforcement complet C")
    InfoCard("SAMEDI - DIMANCHE", "Repos")
}

@Composable
private fun SessionsPage() {
    PageTitle("SÉANCES", "Ton espace d'entraînement.")

    InfoCard(
        "ENTRAÎNEMENT",
        "Les exercices, les séries et le chronomètre seront disponibles ici."
    )
}

@Composable
private fun StatsPage() {
    PageTitle("STATISTIQUES", "Observe ton évolution.")

    InfoCard("SÉANCES TERMINÉES", "0 séance")
    InfoCard("TEMPS D'ENTRAÎNEMENT", "0 minute")
    InfoCard("HISTORIQUE", "Tes entraînements apparaîtront ici.")
}

@Composable
private fun RewardsPage() {
    PageTitle("RÉCOMPENSES", "Chaque effort compte.")

    InfoCard("NIVEAU", "Niveau 1")
    InfoCard("EXPÉRIENCE", "0 XP")
    InfoCard("BADGES", "Tes futurs succès apparaîtront ici.")
    InfoCard("DÉFIS", "Tes défis quotidiens et hebdomadaires.")
}

@Composable
private fun ProfilePage() {
    PageTitle("PROFIL", "Tes informations personnelles.")

    InfoCard("MON PROFIL", "Configure ton profil sportif.")
    InfoCard("MES OBJECTIFS", "Définis tes objectifs.")
    InfoCard("PARAMÈTRES", "Personnalise ton application.")
    InfoCard("SAUVEGARDE", "Importe ou exporte tes données.")
}
