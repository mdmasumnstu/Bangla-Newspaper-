package com.example.util

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.widget.Toast
import com.example.data.local.entity.ArticleEntity

/**
 * Centralized Android ShareIntent utility for sharing news articles and media links
 * to external social media platforms, messaging apps, and email clients.
 */
object ShareHelper {

    fun buildArticleShareText(article: ArticleEntity, isBangla: Boolean = false): String {
        val sourceLabel = if (isBangla) {
            article.newspaperBanglaName.ifBlank { article.newspaperName }
        } else {
            article.newspaperName.ifBlank { article.newspaperBanglaName }
        }
        val readMorePrompt = if (isBangla) {
            "বিস্তারিত পড়ুন:"
        } else {
            "Read full story:"
        }

        return buildString {
            append(article.title.trim())
            if (sourceLabel.isNotBlank()) {
                append("\n— ")
                append(sourceLabel)
            }
            if (article.articleUrl.isNotBlank()) {
                append("\n\n")
                append(readMorePrompt)
                append('\n')
                append(article.articleUrl.trim())
            }
        }
    }

    fun buildArticleSendIntent(article: ArticleEntity, isBangla: Boolean = false): Intent {
        val title = article.title.trim()
        return Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, title)
            putExtra(Intent.EXTRA_TITLE, title)
            putExtra(Intent.EXTRA_TEXT, buildArticleShareText(article, isBangla))
        }
    }

    fun buildArticleChooserIntent(article: ArticleEntity, isBangla: Boolean = false): Intent {
        val chooserTitle = if (isBangla) "সংবাদটি শেয়ার করুন" else "Share Article"
        return Intent.createChooser(buildArticleSendIntent(article, isBangla), chooserTitle)
    }

    fun shareArticle(context: Context, article: ArticleEntity, isBangla: Boolean = false) {
        val chooserIntent = buildArticleChooserIntent(article, isBangla)
        if (context !is Activity) {
            chooserIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(chooserIntent)
        } catch (_: Exception) {
            Toast.makeText(
                context,
                if (isBangla) "শেয়ার করার জন্য কোনো অ্যাপ পাওয়া যায়নি" else "No app available to share",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    fun shareLink(
        context: Context,
        title: String,
        url: String,
        chooserTitle: String? = null,
        isBangla: Boolean = false
    ) {
        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, title)
            putExtra(Intent.EXTRA_TITLE, title)
            putExtra(Intent.EXTRA_TEXT, "$title\n$url")
        }
        val chooser = Intent.createChooser(
            sendIntent,
            chooserTitle ?: if (isBangla) "শেয়ার করুন" else "Share"
        )
        if (context !is Activity) {
            chooser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(chooser)
        } catch (_: Exception) {
            Toast.makeText(
                context,
                if (isBangla) "শেয়ার করার জন্য কোনো অ্যাপ পাওয়া যায়নি" else "No app available to share",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
