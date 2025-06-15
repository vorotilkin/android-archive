package com.example.archive.navigation

//@Composable
//fun AppNavGraph(navController: NavHostController) {
//    NavHost(navController, startDestination = "calendar") {
//        composable("calendar") {
//            CalendarPicker(
//                onDateSelected = { date ->
//                    navController.navigate("time_selection/${date}")
//                }
//            )
//        }
//        composable("time_selection/{date}") { backStackEntry ->
//            val dateString = backStackEntry.arguments?.getString("date")!!
//            val selectedDate = LocalDate.parse(dateString)
//
//            TimeSelectionScreen(
//                selectedDate = selectedDate,
//                onBack = { navController.popBackStack() },
//                onConfirm = { timeSlot ->
//                    // TODO: перейти к экрану с вводом данных
//                }
//            )
//        }
//    }
//}