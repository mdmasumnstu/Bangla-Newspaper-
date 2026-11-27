package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.LiveTv
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.IndiaAndInternationalSources
import com.example.data.model.Newspaper
import com.example.ui.NewsViewModel
import com.example.ui.components.NewspaperGridCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IndianMediaScreen(
    viewModel: NewsViewModel,
    onOpenNewspaper: (String) -> Unit,
    onOpenSearch: () -> Unit,
    onOpenMenu: () -> Unit,
    modifier: Modifier = Modifier
) {
    val strings by viewModel.appStrings.collectAsStateWithLifecycle()
    val isBn = strings == com.example.util.AppStrings.Bangla
    val favoriteIds by viewModel.favoriteNewspaperIds.collectAsStateWithLifecycle()

    var selectedSubCat by remember { mutableStateOf(IndiaAndInternationalSources.SUB_ALL_INDIAN) }
    var searchQuery by remember { mutableStateOf("") }

    val favSet = remember(favoriteIds) { favoriteIds.toSet() }
    val allIndianSources = remember(favSet) {
        IndiaAndInternationalSources.indianNewspapersList.map { newspaper ->
            newspaper.copy(isFavorite = favSet.contains(newspaper.id))
        }
    }

    val filteredList = remember(selectedSubCat, searchQuery, allIndianSources) {
        val bySubCat = if (selectedSubCat == IndiaAndInternationalSources.SUB_ALL_INDIAN) {
            allIndianSources
        } else {
            allIndianSources.filter { it.subCategory == selectedSubCat || it.region == selectedSubCat }
        }

        if (searchQuery.isBlank()) {
            bySubCat
        } else {
            val tokens = searchQuery.trim().lowercase().split(INDIAN_WHITESPACE_REGEX).filter { it.isNotEmpty() }
            bySubCat.filter { item ->
                val searchable = "${item.name} ${item.banglaName} ${item.tagline} ${item.subCategory.orEmpty()} ${item.region.orEmpty()}".lowercase()
                tokens.all { searchable.contains(it) }
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        CenterAlignedTopAppBar(
            title = {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = if (isBn) "ভারতীয় মিডিয়া ও পত্রিকা" else "Indian Media & Press",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "${filteredList.size} " + (if (isBn) "টি পত্রিকা ও চ্যানেল" else "sources available"),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            },
            navigationIcon = {
                IconButton(onClick = onOpenMenu, modifier = Modifier.testTag("indian_media_menu_btn")) {
                    Icon(
                        imageVector = Icons.Filled.Menu,
                        contentDescription = "Menu",
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
            },
            actions = {
                IconButton(
                    onClick = { viewModel.openTvChannels() },
                    modifier = Modifier.testTag("indian_media_tv_btn")
                ) {
                    Icon(
                        imageVector = Icons.Filled.LiveTv,
                        contentDescription = "Live TV Channels",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                IconButton(onClick = onOpenSearch, modifier = Modifier.testTag("indian_media_search_btn")) {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = "Search",
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
            },
            colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        )

        // Search Input
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text(if (isBn) "কলকাতা, ত্রিপুরা বা ভারতীয় পত্রিকা খুঁজুন..." else "Search Kolkata, Tripura or Indian papers...") },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Filled.Search,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { searchQuery = "" }) {
                        Icon(imageVector = Icons.Filled.Clear, contentDescription = "Clear")
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                focusedBorderColor = MaterialTheme.colorScheme.primary
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 6.dp)
                .testTag("indian_search_input")
        )

        // Subcategory Filter Chips Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 14.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            IndiaAndInternationalSources.indianSubCategories.forEach { subCat ->
                val isSelected = selectedSubCat == subCat
                val labelText = if (isBn) {
                    when (subCat) {
                        IndiaAndInternationalSources.SUB_ALL_INDIAN -> "সকল ভারতীয়"
                        IndiaAndInternationalSources.SUB_KOLKATA -> "কলকাতা পত্রিকা"
                        IndiaAndInternationalSources.SUB_ENGLISH -> "ইংরেজি পত্রিকা"
                        IndiaAndInternationalSources.SUB_HINDI -> "হিন্দি পত্রিকা"
                        IndiaAndInternationalSources.SUB_MARATHI -> "মারাঠি পত্রিকা"
                        IndiaAndInternationalSources.SUB_URDU -> "উর্দু পত্রিকা"
                        IndiaAndInternationalSources.SUB_BUSINESS -> "বাণিজ্য ও অর্থনীতি"
                        IndiaAndInternationalSources.SUB_TRIPURA -> "ত্রিপুরা পত্রিকা"
                        IndiaAndInternationalSources.SUB_TRIPURA_PORTAL -> "ত্রিপুরা পোর্টাল"
                        IndiaAndInternationalSources.SUB_INDIAN_MEDIA -> "ভারতীয় মিডিয়া"
                        IndiaAndInternationalSources.SUB_EAST_WEST -> "উত্তর-পূর্ব ও পূর্ব ভারত"
                        IndiaAndInternationalSources.SUB_KOLKATA_TV -> "কলকাতা টিভি"
                        IndiaAndInternationalSources.SUB_TRIPURA_TV -> "ত্রিপুরা টিভি"
                        IndiaAndInternationalSources.SUB_EPAPER -> "ই-পেপার"
                        IndiaAndInternationalSources.SUB_MAGAZINES -> "ম্যাগাজিন"
                        IndiaAndInternationalSources.SUB_CULTURE -> "সাহিত্য ও সংস্কৃতি"
                        else -> subCat
                    }
                } else subCat

                FilterChip(
                    selected = isSelected,
                    onClick = { selectedSubCat = subCat },
                    label = {
                        Text(
                            text = labelText,
                            fontSize = 12.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = Color(0xFFFF9933),
                        selectedLabelColor = Color.White
                    ),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.testTag("indian_chip_${subCat.replace(" ", "_")}")
                )
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        if (filteredList.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier.size(64.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Filled.Public,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = if (isBn) "কোনো পত্রিকা খুঁজে পাওয়া যায়নি" else "No newspapers found",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (isBn) "\"$searchQuery\" এর সাথে মিলছে না" else "No sources matching \"$searchQuery\"",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Button(onClick = {
                        searchQuery = ""
                        selectedSubCat = IndiaAndInternationalSources.SUB_ALL_INDIAN
                    }) {
                        Text(if (isBn) "সব ভারতীয় পত্রিকা দেখুন" else "View All Indian Sources")
                    }
                }
            }
        } else {
            // 3-Column Grid of Indian Newspapers and Media
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                modifier = Modifier
                    .fillMaxSize()
                    .testTag("indian_media_grid"),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // TV channels quick shortcut banner
                item(key = "indian_tv_banner", span = { GridItemSpan(3) }) {
                    Card(
                        onClick = { viewModel.openTvChannels() },
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 6.dp)
                            .testTag("indian_tv_banner")
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Surface(
                                    shape = CircleShape,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(36.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = Icons.Filled.LiveTv,
                                            contentDescription = null,
                                            tint = Color.White,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.padding(start = 10.dp))
                                Column {
                                    Text(
                                        text = if (isBn) "কলকাতা ও ত্রিপুরা লাইভ টিভি দেখুন" else "Watch Kolkata & Tripura Live TV",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                    Text(
                                        text = if (isBn) "২৪ ঘণ্টা, এবিপি আনন্দ, ডিডি ত্রিপুরা ও বিশ্ব সংবাদ" else "Zee 24 Ghanta, ABP Ananda, DD Tripura & World News",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.75f)
                                    )
                                }
                            }
                            Text(
                                text = "→",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }

                items(filteredList, key = { it.id }) { newspaper ->
                    NewspaperGridCard(
                        newspaper = newspaper,
                        onClick = { onOpenNewspaper(newspaper.id) },
                        onToggleFavorite = {
                            viewModel.toggleFavoriteNewspaper(newspaper.id)
                        }
                    )
                }

                item(key = "indian_bottom_spacer", span = { GridItemSpan(3) }) {
                    Spacer(modifier = Modifier.height(24.dp))
                }
            }
        }
    }
}

private val INDIAN_WHITESPACE_REGEX = "\\s+".toRegex()
