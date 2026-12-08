package com.freetime.ssmpc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.freetime.core.FreetimeCore
import com.freetime.ssmpc.ui.navigation.BottomNavigationBar
import com.freetime.ssmpc.ui.navigation.SuperSMPNavigation
import com.freetime.ssmpc.ui.theme.SuperSMPTheme
import com.freetime.warn.FreetimeWarn
import com.freetime.warn.rememberFreetimeWarnState

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            SuperSMPTheme {
                val warning =
                    rememberFreetimeWarnState(
                        context = this@MainActivity,
                        appName = FreetimeCore.appName(this@MainActivity),
                        versionCode = BuildConfig.VERSION_CODE.toLong(),
                    )
                FreetimeWarn(state = warning)

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    val navController = rememberNavController()

                    Scaffold(
                        bottomBar = { BottomNavigationBar(navController) },
                    ) { paddingValues ->
                        SuperSMPNavigation(
                            navController = navController,
                            modifier = Modifier.padding(paddingValues),
                        )
                    }
                }
            }
        }
    }
}
