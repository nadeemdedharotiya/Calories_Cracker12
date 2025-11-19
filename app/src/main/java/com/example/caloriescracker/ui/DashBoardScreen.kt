package com.example.caloriescracker.ui


import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.caloriescracker.viewmodel.CaloriesViewModel
import androidx.compose.runtime.collectAsState

@Composable
fun DashboardScreen(
    userName: String,
    viewModel: CaloriesViewModel
) {
    val foods by viewModel.foodEntries.collectAsState()
    val totalCalories = foods.sumOf { it.calories }

    var foodName by remember { mutableStateOf("") }
    var foodCalories by remember { mutableStateOf("") }

    val background = Brush.verticalGradient(
        colors = listOf(Color(0xFFF5F5F5), Color(0xFFFFFFFF))
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(background)
            .padding(16.dp)
    ) {

        /* --------- Top gradient card --------- */
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.Transparent),
            shape = RoundedCornerShape(24.dp)
        ) {
            Box(
                modifier = Modifier
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(Color(0xFFFF416C), Color(0xFFFF4B2B))
                        )
                    )
                    .padding(16.dp)
            ) {
                Column {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(46.dp)
                                    .clip(CircleShape)
                                    .background(Color.White)
                            )
                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = userName,
                                color = Color.White,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Weight: 60   Height: 178   Male",
                                color = Color.White,
                                fontSize = 13.sp
                            )
                        }

                        Text(
                            text = "$totalCalories kcal",
                            color = Color.White,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Calories eaten today",
                        color = Color.White,
                        fontSize = 12.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        /* --------- Fake statistics graph --------- */
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "DETAILED STATISTICS",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row {
                    Text("TODAY", fontWeight = FontWeight.Bold, fontSize = 13.sp,
                        modifier = Modifier.padding(end = 16.dp))
                    Text("WEEK", fontSize = 13.sp, modifier = Modifier.padding(end = 16.dp))
                    Text("MONTH", fontSize = 13.sp)
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                        .padding(horizontal = 4.dp),
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    listOf(40, 80, 60, 100, 55).forEach { h ->
                        Box(
                            modifier = Modifier
                                .width(18.dp)
                                .height(h.dp)
                                .clip(RoundedCornerShape(50))
                                .background(Color(0xFFFF416C))
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        /* --------- Health + heart --------- */
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "HEALTH",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    modifier = Modifier.align(Alignment.Start)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "145",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )

                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                        .padding(vertical = 8.dp)
                ) {
                    val w = size.width
                    val h = size.height / 2

                    drawLine(
                        color = Color.Red,
                        start = Offset(0f, h),
                        end = Offset(w, h),
                        strokeWidth = 4f,
                        cap = StrokeCap.Round
                    )

                    val step = w / 6
                    val points = listOf(
                        Offset(step, h),
                        Offset(step * 2, h - 25),
                        Offset(step * 2.5f, h + 25),
                        Offset(step * 3, h),
                        Offset(step * 4, h - 25),
                        Offset(step * 5, h)
                    )
                    for (i in 0 until points.size - 1) {
                        drawLine(
                            color = Color.Red,
                            start = points[i],
                            end = points[i + 1],
                            strokeWidth = 4f,
                            cap = StrokeCap.Round
                        )
                    }
                }

                Button(
                    onClick = { /* start tracking action later */ },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFF416C),
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(50)
                ) {
                    Text("START NOW", fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Foods saved today: ${foods.size}",
                    fontSize = 11.sp,
                    color = Color.Gray,
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        /* --------- Add Food (writes to database) --------- */
        Text(
            text = "Add Food (stored in database)",
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = foodName,
            onValueChange = { foodName = it },
            label = { Text("Food name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = foodCalories,
            onValueChange = { foodCalories = it },
            label = { Text("Calories (kcal)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row {
            Button(
                onClick = {
                    val cals = foodCalories.toIntOrNull() ?: 0
                    if (foodName.isNotBlank() && cals > 0) {
                        viewModel.addFood(foodName, cals)
                        foodName = ""
                        foodCalories = ""
                    }
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("SAVE FOOD")
            }

            Spacer(modifier = Modifier.width(8.dp))

            OutlinedButton(
                onClick = { viewModel.clearAll() },
                modifier = Modifier.weight(1f)
            ) {
                Text("CLEAR ALL")
            }
        }
    }
}
