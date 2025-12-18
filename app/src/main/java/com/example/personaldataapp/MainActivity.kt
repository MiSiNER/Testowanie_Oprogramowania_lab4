package com.example.personaldataapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.personaldataapp.ui.AppScaffold
import com.example.personaldataapp.ui.theme.PersonalDataAppTheme
import com.example.personaldataapp.vm.PersonViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val nav = rememberNavController()
            val vm: PersonViewModel = viewModel()

            PersonalDataAppTheme {
                Surface {
                    AppScaffold(navController = nav, vm = vm)
                }
            }
        }
    }
}
