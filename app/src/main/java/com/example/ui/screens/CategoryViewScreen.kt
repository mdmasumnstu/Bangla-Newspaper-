package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.IndiaAndInternationalSources
import com.example.data.model.NewspaperCategory
import com.example.data.model.NewspaperDataSource
import com.example.ui.NewsViewModel
import com.example.ui.components.NewspaperGridCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryViewScreen(
    category: NewspaperCategory,
    viewModel: NewsViewModel,
    onBack: () -> Unit,
    onOpenNewspaper: (String) -> Unit,
    onOpenSearch: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)
    val strings by viewModel.appStrings.collectAsStateWithLifecycle()
    val isBn = strings == com.example.util.AppStrings.Bangla
    val favoriteIds by viewModel.favoriteNewspaperIds.collectAsStateWithLifecycle()
    var selectedIndianSubCat by remember(category) { mutableStateOf(IndiaAndInternationalSources.SUB_ALL_INDIAN) }
    val allCategoryNewspapers = rememberNewspapersForCategory(category, favoriteIds)
    val newspapers = remember(category, selectedIndianSubCat, allCategoryNewspapers) {
        if (category == NewspaperCategory.INDIAN && selectedIndianSubCat != IndiaAndInternationalSources.SUB_ALL_INDIAN) {
            allCategoryNewspapers.filter { it.subCategory == selectedIndianSubCat || it.region == selectedIndianSubCat }
        } else {
            allCategoryNewspapers
        }
    }

    val title = if (isBn) {
        when (category) {
            NewspaperCategory.BENGALI -> "বাংলা পত্রিকা"
            NewspaperCategory.ONLINE -> "অনলাইন পোর্টাল"
            NewspaperCategory.LOCAL -> "স্থানীয় পত্রিকা"
            NewspaperCategory.JOBS -> "চাকরির পোর্টাল"
            NewspaperCategory.RADIO -> "এফএম রেডিও পোর্টাল"
            NewspaperCategory.GOVERNMENT -> "সরকারি বাতায়ন ও মন্ত্রণালয়"
            NewspaperCategory.STOCK_MARKET -> "শেয়ার বাজার পত্রিকা"
            NewspaperCategory.MAGAZINE -> "বাংলা ম্যাগাজিন"
            NewspaperCategory.TECH -> "টেক সাইট ও ব্লগ"
            NewspaperCategory.BUSINESS -> "বাণিজ্য সংবাদ"
            NewspaperCategory.SPORTS -> "খেলাধুলার খবর"
            NewspaperCategory.EDUCATION -> "শিক্ষা সংবাদ"
            NewspaperCategory.ENGLISH -> "ইংরেজি পত্রিকা"
            NewspaperCategory.AGENCIES -> "সংবাদ সংস্থা"
            NewspaperCategory.INTERNATIONAL -> "আন্তর্জাতিক সংবাদ"
            NewspaperCategory.TV_NEWS -> "টিভি নিউজ পোর্টাল"
            NewspaperCategory.INDIAN -> "ভারতীয় মিডিয়া ও পত্রিকা"
            NewspaperCategory.ALL -> "সকল পত্রিকা ও সাইট"
        }
    } else {
        when (category) {
            NewspaperCategory.BENGALI -> "Bengali Newspapers"
            NewspaperCategory.ONLINE -> "Online Portals"
            NewspaperCategory.LOCAL -> "Local Newspapers"
            NewspaperCategory.JOBS -> "Job Portals"
            NewspaperCategory.RADIO -> "FM Radio Stations"
            NewspaperCategory.GOVERNMENT -> "Government Portals"
            NewspaperCategory.STOCK_MARKET -> "Stock Market News"
            NewspaperCategory.MAGAZINE -> "Bangla Magazines"
            NewspaperCategory.TECH -> "Tech Sites & Blogs"
            NewspaperCategory.BUSINESS -> "Business News"
            NewspaperCategory.SPORTS -> "Sports News"
            NewspaperCategory.EDUCATION -> "Education News"
            NewspaperCategory.ENGLISH -> "English Newspapers"
            NewspaperCategory.AGENCIES -> "News Agencies"
            NewspaperCategory.INTERNATIONAL -> "International News"
            NewspaperCategory.TV_NEWS -> "TV News Portals"
            NewspaperCategory.INDIAN -> "Indian Media & Press"
            NewspaperCategory.ALL -> "All Newspapers"
        }
    }

    Column(modifier = modifier.fillMaxSize()) {
        CenterAlignedTopAppBar(
            title = {
                Text(
                    text = "$title (${newspapers.size})",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            },
            navigationIcon = {
                IconButton(onClick = onBack, modifier = Modifier.testTag("category_back_btn")) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
            },
            actions = {
                IconButton(onClick = onOpenSearch, modifier = Modifier.testTag("category_search_btn")) {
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

        if (category == NewspaperCategory.INDIAN) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 14.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                IndiaAndInternationalSources.indianSubCategories.forEach { subCat ->
                    val isSelected = selectedIndianSubCat == subCat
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
                        onClick = { selectedIndianSubCat = subCat },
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
                        modifier = Modifier.testTag("cat_indian_chip_${subCat.replace(" ", "_")}")
                    )
                }
            }
        }

        // 3-Column Grid
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = Modifier
                .fillMaxSize()
                .testTag("category_grid"),
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(newspapers, key = { it.id }) { newspaper ->
                NewspaperGridCard(
                    newspaper = newspaper,
                    onClick = { onOpenNewspaper(newspaper.id) },
                    onToggleFavorite = {
                        viewModel.toggleFavoriteNewspaper(newspaper.id)
                    }
                )
            }

            item(key = "category_bottom_spacer", span = { GridItemSpan(3) }) {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun rememberNewspapersForCategory(
    category: NewspaperCategory,
    favoriteIds: List<String>
): List<com.example.data.model.Newspaper> {
    val favSet = androidx.compose.runtime.remember(favoriteIds) { favoriteIds.toSet() }
    return androidx.compose.runtime.remember(category, favSet) {
        NewspaperDataSource.getByCategory(category).map {
            it.copy(isFavorite = favSet.contains(it.id))
        }
    }
}
