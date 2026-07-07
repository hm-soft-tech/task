package com.example.dwolla_fintech_sandboxapi.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.dwolla_fintech_sandboxapi.data.model.Transaction
import com.example.dwolla_fintech_sandboxapi.data.model.UserResponse


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
     userResponse: UserResponse,
     isloading : Boolean,
     error: String,
    transactions: List<Transaction>,
    onSendMoney: () -> Unit,
    onViewAll: () -> Unit,
    onLogout: () -> Unit
) {

   var isBalanceVisible by remember { mutableStateOf(false) }

    Scaffold(topBar = {TopAppBar(title = { Text("Home Screen")}
    , colors = TopAppBarDefaults.topAppBarColors(
     containerColor = Color.Blue,
     titleContentColor = Color.White
      )
     , actions = {
            Row(
                modifier = Modifier.width(100.dp),
                horizontalArrangement = Arrangement.End
            ) {

                Text(
                    text = "Logout",
                    modifier = Modifier.clickable { onLogout() },
                    color = Color.Gray
                )
            }


        }


    )}

    ) {innerpadding->

       Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerpadding)
        ) {

           if (isloading)
           {
               CircularProgressIndicator(
                   modifier = Modifier.align(Alignment.CenterHorizontally)
               )
           }

          Spacer(modifier = Modifier.height(5.dp))

            // 💰 Balance Card
            Card(
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(6.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text("Account Title : ${userResponse.data?.name.toString().uppercase()}",
                        modifier = Modifier.fillMaxWidth(),  // ← text fills width
                        )


                    Spacer(modifier = Modifier.height(12.dp))

                    Text("Available Balance",
                        modifier = Modifier.fillMaxWidth(),  // ← text fills width
                        textAlign = TextAlign.Center )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = if (isBalanceVisible) "Rs. %.2f".format(userResponse.data?.balance) else "••••••",
                        style = MaterialTheme.typography.headlineMedium,
                        modifier = Modifier.fillMaxWidth(),  // ← text fills width
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = if (isBalanceVisible) "Hide" else "Show",
                        modifier = Modifier.clickable {
                            isBalanceVisible = !isBalanceVisible
                        },
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // 💸 Send Money Button
            Button(
                onClick = onSendMoney,
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Send Money")
            }

            Spacer(modifier = Modifier.height(24.dp))

            // 📜 Transactions Header
            Row(
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Recent Activity")

                Text(
                    text = "View All",
                    modifier = Modifier.clickable { onViewAll() },
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 📄 Transaction List
            if (transactions.isEmpty()) {
                Text("No transactions yet",modifier = Modifier.padding(8.dp) )
            } else {
                transactions.take(3).forEach { txn ->
                    TransactionItem(txn)
                }
            }
        }




    }






}

@Composable
fun TransactionItem(txn: Transaction) {

    val isCredit = txn.type == "credit"

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Column {
            Text(txn.name)
            Text(txn.date, style = MaterialTheme.typography.bodySmall)
        }

        Text(
            text = (if (isCredit) "+ " else "- ") + "Rs. %.2f".format(txn.amount),
            color = if (isCredit) Color(0xFF2E7D32) else Color.Red
        )
    }
}