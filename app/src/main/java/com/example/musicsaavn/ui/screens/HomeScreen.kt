package com.example.musicsaavn.ui.screens

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import com.example.musicsaavn.ui.components.BottomBar
import com.example.musicsaavn.ui.components.SongItemList
import com.example.musicsaavn.ui.components.TopBar
import com.example.musicsaavn.ui.theme.primary
import com.example.musicsaavn.viewmodel.HomeViewModel
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(navController: NavController) {
    val viewModel: HomeViewModel = hiltViewModel()
    val pagingItems = viewModel.songs.collectAsLazyPagingItems()
    val tabs = listOf("Suggested", "Songs", "Artists", "Albums")
    var selectedTab by rememberSaveable { mutableStateOf(2) }

    Scaffold(
        topBar = { TopBar() },
        bottomBar = { BottomBar() },
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(Color.White)
        ) {
            ScrollableTabRow(
                selectedTabIndex = selectedTab,
                containerColor = Color.White,
                contentColor = TabRowDefaults.primaryContentColor,
                edgePadding = 16.dp,
                divider = {
                    HorizontalDivider(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 16.dp), // Aligns with your tabs
                        thickness = 1.dp,
                        color = Color.LightGray
                    )
                },
                indicator = { tabPosition ->
                    TabRowDefaults.PrimaryIndicator(
                        modifier = Modifier
                            .tabIndicatorOffset(tabPosition[selectedTab]),
                        color = primary,
                        width = tabPosition[selectedTab].width
                    )
                }
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = {
                            selectedTab = index
                            val route = when(index) {
                                0 -> "home"
                                1 -> "home"
                                else -> "artist"
                            }
                            navController.navigate(route) {
                                // Pop up to the start destination to avoid building a huge backstack
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            } },
                        text = {
                            Text(
                                text = title,
                                color = if (selectedTab == index)
                                    primary
                                else Color.Gray
                            )
                        }
                    )
                }
            }
            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = pagingItems.itemCount.toString(),
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "Ascending ↑↓",
                    color = primary
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn {
                items(
                    count = pagingItems.itemCount,
                ) { index ->
                    val song = pagingItems[index]
                    SongItemList(song)
                }
            }
        }
    }
}

