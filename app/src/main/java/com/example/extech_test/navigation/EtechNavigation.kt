package com.example.extech_test.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay


@Composable
fun EtechNavgation(){

    val backstack  = rememberNavBackStack(ETechScreenname.Homescreen)
    NavDisplay (
       backStack =  backstack,
      onBack = {
         if (backstack.size > 1)
         {
             backstack.removeLastOrNull()
         }
      },
     entryProvider = entryProvider {
    entry<ETechScreenname.Homescreen> {

    }



     }
    )









}