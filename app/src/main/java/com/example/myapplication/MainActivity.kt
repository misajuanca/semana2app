package com.example.myapplication
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Transaction(
    val title: String,
    val date: String,
    val time: String,
    val amount: Double,
    val type: String // "ingreso" o "gasto"
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                TransactionApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionApp() {
    val transactions = listOf(
        Transaction("Propina", "2025-08-29", "09:30", 20.0, "ingreso"),
        Transaction("café", "2025-08-28", "14:10", -6.0, "gasto"),
        Transaction("Préstamo Juan", "2025-08-27", "16:00", -10.0, "gasto"),
        Transaction("Devolución ", "2025-08-26", "18:45", 10.0, "ingreso"),
        Transaction("transporte", "2025-08-25", "12:00", -8.0, "gasto"),
        Transaction("Ingreso mensual", "2025-08-24", "21:30", 50.0, "ingreso")
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "Control de Gastos e Ingresos",
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            TransactionList(transactions)
        }
    }
}

@Composable
fun TransactionList(transactions: List<Transaction>) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
    ) {
        items(transactions) { transaction ->
            TransactionItem(transaction)
        }
    }
}

@Composable
fun TransactionItem(transaction: Transaction) {
    val color = if (transaction.type == "ingreso") Color(0xFF1E88E5) else Color(0xFFD32F2F)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(transaction.title, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text("${transaction.date} | ${transaction.time}", fontSize = 14.sp, color = Color.Gray)
            }
            Text(
                text = "${if (transaction.amount > 0) "+" else ""}${transaction.amount} $",
                color = color,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
        }
    }
}


