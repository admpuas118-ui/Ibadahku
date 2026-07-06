package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import java.util.Calendar

data class DayModel(
    val date: Int,
    val month: Int,
    val year: Int,
    val dayOfWeek: Int,
    val isFasting: Boolean,
    val fastingName: String?
)

data class MonthModel(
    val monthName: String,
    val monthNumber: Int,
    val year: Int,
    val days: List<DayModel>,
    val startDayOfWeek: Int
)

object CalendarData {
    fun getMonths2026(): List<MonthModel> {
        val months = mutableListOf<MonthModel>()
        val cal = Calendar.getInstance()
        cal.set(Calendar.YEAR, 2026)
        
        val monthNames = listOf("Januari", "Februari", "Maret", "April", "Mei", "Juni", "Juli", "Agustus", "September", "Oktober", "November", "Desember")
        
        for (i in 0..11) {
            cal.set(Calendar.MONTH, i)
            cal.set(Calendar.DAY_OF_MONTH, 1)
            
            val startDayOfWeek = cal.get(Calendar.DAY_OF_WEEK)
            val maxDays = cal.getActualMaximum(Calendar.DAY_OF_MONTH)
            
            val days = mutableListOf<DayModel>()
            for (d in 1..maxDays) {
                cal.set(Calendar.DAY_OF_MONTH, d)
                val dow = cal.get(Calendar.DAY_OF_WEEK)
                
                var isFasting = false
                var fastingName: String? = null
                
                // Puasa Senin-Kamis
                if (dow == Calendar.MONDAY || dow == Calendar.THURSDAY) {
                    isFasting = true
                    fastingName = "Senin-Kamis"
                }
                
                // Puasa Arafah (Perkiraan 26 Mei 2026)
                if (i == 4 && d == 26) {
                    isFasting = true
                    fastingName = "Arafah"
                }
                
                // Puasa Asyura (Perkiraan 25 Juni 2026)
                if (i == 5 && d == 25) {
                    isFasting = true
                    fastingName = "Asyura"
                }
                
                // Puasa Tasu'a (Perkiraan 24 Juni 2026)
                if (i == 5 && d == 24) {
                    isFasting = true
                    fastingName = "Tasu'a"
                }

                days.add(DayModel(
                    date = d,
                    month = i,
                    year = 2026,
                    dayOfWeek = dow,
                    isFasting = isFasting,
                    fastingName = fastingName
                ))
            }
            months.add(MonthModel(monthNames[i], i, 2026, days, startDayOfWeek))
        }
        return months
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PuasaScreen(navController: NavController) {
    val months = remember { CalendarData.getMonths2026() }
    var selectedDay by remember { mutableStateOf<DayModel?>(null) }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Kalender Puasa 2026", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
            
            // Legend
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Box(modifier = Modifier.size(16.dp).clip(CircleShape).background(MaterialTheme.colorScheme.tertiary))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Hari Puasa Sunnah", style = MaterialTheme.typography.bodyMedium)
            }
            
            selectedDay?.let { day ->
                if (day.isFasting) {
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "${day.date} ${months[day.month].monthName} ${day.year}",
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                            Text(
                                text = "Puasa: ${day.fastingName ?: "Sunnah"}",
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                        }
                    }
                }
            }
            
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(months) { month ->
                    MonthView(month = month, onDayClick = { selectedDay = it })
                }
            }
        }
    }
}

@Composable
fun MonthView(month: MonthModel, onDayClick: (DayModel) -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = month.monthName,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 16.dp).fillMaxWidth(),
                textAlign = TextAlign.Center
            )
            
            val daysOfWeek = listOf("Min", "Sen", "Sel", "Rab", "Kam", "Jum", "Sab")
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                daysOfWeek.forEach { day ->
                    Text(
                        text = day,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f),
                        textAlign = TextAlign.Center,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Grid for days
            val totalCells = month.days.size + (month.startDayOfWeek - 1)
            val rows = Math.ceil(totalCells / 7.0).toInt()
            
            var dayIndex = 0
            for (r in 0 until rows) {
                Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    for (c in 0 until 7) {
                        val cellIndex = r * 7 + c
                        if (cellIndex < month.startDayOfWeek - 1 || dayIndex >= month.days.size) {
                            Box(modifier = Modifier.weight(1f).aspectRatio(1f)) // Empty box
                        } else {
                            val day = month.days[dayIndex]
                            DayCell(day = day, modifier = Modifier.weight(1f), onClick = { onDayClick(day) })
                            dayIndex++
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DayCell(day: DayModel, modifier: Modifier = Modifier, onClick: () -> Unit) {
    val bgColor = if (day.isFasting) MaterialTheme.colorScheme.tertiary else Color.Transparent
    val textColor = if (day.isFasting) MaterialTheme.colorScheme.onTertiary else MaterialTheme.colorScheme.onSurfaceVariant
    
    Box(
        modifier = modifier
            .aspectRatio(1f)
            .padding(2.dp)
            .clip(CircleShape)
            .background(bgColor)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = day.date.toString(),
            color = textColor,
            fontWeight = if (day.isFasting) FontWeight.Bold else FontWeight.Normal,
            fontSize = 14.sp
        )
    }
}
