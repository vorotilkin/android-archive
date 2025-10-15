package com.example.archive

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.archive.di.ServiceLocator
import com.example.archive.nav.Route
import com.example.archive.ui.components.ArchiveTopBar
import com.example.archive.ui.screens.AuthGateScreen
import com.example.archive.ui.screens.BookingSuccessScreen
import com.example.archive.ui.screens.DocumentScreen
import com.example.archive.ui.screens.FundDetailsScreen
import com.example.archive.ui.screens.LoginScreen
import com.example.archive.ui.screens.MainScreen
import com.example.archive.ui.screens.MyBookingsScreen
import com.example.archive.ui.screens.NewsDetailsScreen
import com.example.archive.ui.screens.PdfViewerScreen
import com.example.archive.ui.screens.ProfileScreen
import com.example.archive.ui.screens.ReadingRoomDateScreen
import com.example.archive.ui.screens.ReadingRoomTimeScreen
import com.example.archive.ui.screens.RegisterScreen
import com.example.archive.ui.theme.ArchiveTheme
import com.example.archive.vm.AuthViewModel
import com.example.archive.vm.DocumentViewModel
import com.example.archive.vm.ReadingRoomViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ArchiveRoot() }
    }
}

@Composable
fun ArchiveRoot() {
    val nav = rememberNavController()

    val authVm: AuthViewModel =
        viewModel(factory = vmFactory { AuthViewModel(ServiceLocator.repo) })
    val bookingVm: ReadingRoomViewModel =
        viewModel(factory = vmFactory { ReadingRoomViewModel(ServiceLocator.repo) })
    val docVm: DocumentViewModel =
        viewModel(factory = vmFactory { DocumentViewModel(ServiceLocator.repo) })

    val backStackEntry by nav.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val canNavigateBack = currentRoute != Route.Main.route   // мы не на главном → показать стрелку


    ArchiveTheme {
        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
            topBar = {
                ArchiveTopBar(
                    canNavigateBack = canNavigateBack,
                    onBack = { nav.navigateUp() },
                    onLogoClick = { nav.navigate(Route.Main.route) },
                    onAccountClick = { nav.navigate(Route.AuthGate.route) }
                )
            },
        ) { padding ->
            NavHost(
                navController = nav,
                startDestination = Route.Main.route,
                modifier = Modifier.padding(padding)
            ) {
                composable(Route.Main.route) {
                    MainScreen(
                        onOpenBooking = { nav.navigate(Route.BookingDate.route) },
                        onOpenMyBookings = { nav.navigate(Route.MyBookings.route) },
                        onOpenAuth = { nav.navigate(Route.AuthGate.route) },
                        onOpenDoc = { fundId -> nav.navigate(Route.FundDetails.build(fundId)) },
                        onOpenNews = { nav.navigate(Route.NewsDetails.build(it)) }
                    )
                }
                composable(Route.BookingDate.route) {
                    ReadingRoomDateScreen(
                        vm = bookingVm,
                        onNextToTime = { nav.navigate(Route.BookingTime.route) }
                    )
                }
                // Auth
                composable(Route.AuthGate.route) {
                    AuthGateScreen(
                        vm = authVm,
                        onGoLogin = { nav.navigate(Route.Login.route) },
                        onGoRegister = { nav.navigate(Route.Register.route) },
                        onGoProfile = {
                            nav.navigate(Route.Profile.route) {
                                popUpTo(Route.AuthGate.route) { inclusive = true }
                            }
                        }
                    )
                }
                composable(Route.Login.route) {
                    LoginScreen(vm = authVm) {
                        nav.navigate(Route.Profile.route) {
                            popUpTo(Route.AuthGate.route) { inclusive = true }
                        }
                    }
                }
                composable(Route.Register.route) {
                    RegisterScreen(vm = authVm) {
                        nav.navigate(Route.Profile.route) {
                            popUpTo(Route.AuthGate.route) { inclusive = true }
                        }
                    }
                }
                composable(Route.Profile.route) {
                    ProfileScreen(
                        vm = authVm,
                        onOpenMyBookings = { nav.navigate(Route.MyBookings.route) },
                        onLoggedOut = {
                            nav.navigate(Route.AuthGate.route) {
                                popUpTo(nav.graph.findStartDestination().id) { saveState = false }
                                launchSingleTop = true
                                restoreState = false
                            }
                        }
                    )
                }

                // Бронирование и др.
                composable(Route.BookingDate.route) {
                    ReadingRoomDateScreen(bookingVm) {
                        nav.navigate(
                            Route.BookingTime.route
                        )
                    }
                }
                composable(Route.BookingTime.route) {
                    ReadingRoomTimeScreen(
                        vm = bookingVm,
                        onBackToCalendar = { nav.popBackStack(Route.BookingDate.route, false) },
                        onAuthRequired = { nav.navigate(Route.AuthGate.route) },
                        onSuccess = { id -> nav.navigate(Route.BookingSuccess.build(id)) },
                    )
                }

                composable(Route.BookingSuccess.route) { backStack ->
                    val id = backStack.arguments?.getString(Route.BookingSuccess.ArgBookingId) ?: ""
                    BookingSuccessScreen(
                        bookingId = id,
                        vm = bookingVm,
                        onBackToCalendar = {
                            // Возврат к календарю (оставим историю дат/времени)
                            nav.popBackStack(Route.BookingDate.route, false)
                        }
                    )
                }
                composable(Route.MyBookings.route) { MyBookingsScreen(bookingVm) }
                composable(Route.Document.route) { backStack ->
                    val id = backStack.arguments?.getString(Route.Document.ArgDocId) ?: ""
                    DocumentScreen(id, docVm)
                }
                composable(Route.FundDetails.route) { backStack ->
                    val fundId = backStack.arguments?.getString(Route.FundDetails.ArgFundId) ?: ""
                    FundDetailsScreen(
                        fundId = fundId,
                        onOpenPdf = { fileId -> nav.navigate(Route.PdfViewer.build(fileId)) }
                    )
                }
                composable(Route.PdfViewer.route) { backStack ->
                    val fileId = backStack.arguments?.getString(Route.PdfViewer.ArgFundFileId) ?: ""
                    PdfViewerScreen(fundFileId = fileId)
                }
                composable(Route.NewsDetails.route) { backStack ->
                    val id = backStack.arguments?.getString(Route.NewsDetails.ArgNewsId) ?: ""
                    NewsDetailsScreen(newsId = id)
                }
            }
        }
    }
}

private fun <T : ViewModel> vmFactory(block: () -> T) = object : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T = block() as T
}