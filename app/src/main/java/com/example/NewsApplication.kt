package com.example

import android.app.Application
import coil.ImageLoader
import coil.ImageLoaderFactory
import coil.disk.DiskCache
import coil.memory.MemoryCache
import com.example.data.repository.NewsRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

/**
 * Custom Application class that optimizes app startup performance:
 * 1. Pre-warms the Room database in background IO so queries are instantaneous on UI launch.
 * 2. Configures Coil ImageLoader with an in-memory cache and a strict disk cache size to prevent storage bloat.
 */
class NewsApplication : Application(), ImageLoaderFactory {
    private val appScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onCreate() {
        super.onCreate()
        // Pre-warm database and in-memory catalog indexes in background thread immediately
        appScope.launch {
            try {
                NewsRepository.getInstance(this@NewsApplication)
                com.example.data.model.NewspaperDataSource.allNewspapers
            } catch (_: Exception) {}
        }
    }

    override fun newImageLoader(): ImageLoader {
        return ImageLoader.Builder(this)
            .memoryCache {
                MemoryCache.Builder(this)
                    .maxSizePercent(0.12) // 12% memory cache keeps scrolled logos hot without excessive RAM
                    .build()
            }
            .diskCache {
                DiskCache.Builder()
                    .directory(cacheDir.resolve("image_cache"))
                    .maxSizeBytes(12L * 1024 * 1024) // 12 MB disk cache for favicons & thumbnails
                    .build()
            }
            .respectCacheHeaders(false)
            .crossfade(false)
            .build()
    }
}
