package com.mate8.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mate8.app.ui.PracticaScreen
import com.mate8.app.ui.screens.InicioScreen
import com.mate8.app.ui.screens.LeccionScreen
import com.mate8.app.ui.screens.UnidadScreen
import com.mate8.app.ui.theme.Mate8Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Mate8Theme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    val nav = rememberNavController()
                    NavHost(navController = nav, startDestination = "inicio") {

                        composable("inicio") {
                            InicioScreen(nav)
                        }

                        composable("unidad/{uid}") { backStackEntry ->
                            UnidadScreen(
                                nav,
                                backStackEntry.arguments?.getString("uid") ?: ""
                            )
                        }

                        composable("leccion/{uid}/{tid}") { backStackEntry ->
                            LeccionScreen(
                                nav,
                                backStackEntry.arguments?.getString("uid") ?: "",
                                backStackEntry.arguments?.getString("tid") ?: ""
                            )
                        }

                        composable("practica/{uid}/{tid}") { backStackEntry ->
                            PracticaScreen(
                                nav,
                                backStackEntry.arguments?.getString("uid") ?: "",
                                backStackEntry.arguments?.getString("tid") ?: ""
                            )
                        }
                    }
                }
            }
        }
    }
}
