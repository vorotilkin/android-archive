package com.example.archive

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.archive.repository.FakeArchiveRepository
import com.example.archive.ui.screens.main.MainMenuScreen
import com.example.archive.ui.screens.readingroom.ReadingRoomScreen
import com.example.archive.view_model.ReadingRoomViewModel

enum class ArchiveScreen(@StringRes val title: Int) {
    Start(title = R.string.app_name),
    ReadingRoom(title = R.string.reading_room),
//    Pickup(title = R.string.choose_pickup_date),
//    Summary(title = R.string.order_summary)
}

@Composable
fun ArchiveAppBar(
    canNavigateBack: Boolean,
    navigateUp: () -> Unit,
    modifier: Modifier = Modifier,
    navController: NavHostController
) {
    CenterAlignedTopAppBar(
        title = {
            IconButton(onClick = {
                navController.navigate(ArchiveScreen.Start.name)
            }, modifier = Modifier.size(220.dp)) {
                Icon(
                    painter = painterResource(R.drawable.archive_logo),
                    contentDescription = stringResource(R.string.app_name),
                    modifier = Modifier.fillMaxWidth(0.95f),
                    tint = Color.Unspecified
                )
            }
        },
        colors = TopAppBarDefaults.mediumTopAppBarColors(
            containerColor = MaterialTheme.colorScheme.background
        ),
        modifier = modifier,
        actions = {
            IconButton(onClick = {/*TODO something*/ }) {
                Icon(
                    painter = painterResource(R.drawable.account_icon),
                    contentDescription = stringResource(R.string.account),
                    tint = Color.Unspecified
                )
            }
        },
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(onClick = navigateUp) {
                    Icon(
                        painter = painterResource(R.drawable.arrow_left_2),
                        contentDescription = stringResource(R.string.back)
                    )
                }
            }
        }
    )
}


@Composable
fun ArchiveAppBottomBar(
    modifier: Modifier = Modifier,
) {
    BottomAppBar(
        modifier = modifier.verticalScroll(rememberScrollState()),
        containerColor = MaterialTheme.colorScheme.primary
    ) {
        Column(modifier = modifier) {
            Box(modifier = modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                Icon(
                    painter = painterResource(R.drawable.archive_logo_white),
                    contentDescription = stringResource(R.string.app_name),
                    modifier = Modifier.fillMaxWidth(0.8f),
                    tint = Color.Unspecified
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Государственное казённое учреждение Свердловской области «\u200EЦентр документации общественных организаций Свердловской области» (ГКУСО «ЦДООСО»)",
                color = Color(0xFFF5F6F8),
//                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
            )
        }

    }
}

//@Preview
//@Composable
//fun ArchiveAppBarPreview() {
//    ArchiveAppBottomBar()
//}

@Preview
@Composable
fun ArchiveApp(
    navController: NavHostController = rememberNavController(),
    readingRoom: ReadingRoomViewModel = remember { ReadingRoomViewModel(FakeArchiveRepository()) }
) {
    // Get current back stack entry
    val backStackEntry by navController.currentBackStackEntryAsState()
    // Get the name of the current screen
    val currentScreen = ArchiveScreen.valueOf(
        backStackEntry?.destination?.route ?: ArchiveScreen.Start.name
    )

    Scaffold(
        topBar = {
            ArchiveAppBar(
                canNavigateBack = navController.previousBackStackEntry != null,
                navigateUp = { navController.navigateUp() },
                navController = navController,
            )
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = ArchiveScreen.Start.name,
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            composable(route = ArchiveScreen.Start.name) {
                MainMenuScreen(navController, modifier = Modifier)
            }
            composable(route = ArchiveScreen.ReadingRoom.name) {
                ReadingRoomScreen(readingRoom)
            }
        }

    }
}