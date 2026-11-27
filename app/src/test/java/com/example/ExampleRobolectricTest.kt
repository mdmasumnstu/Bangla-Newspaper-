package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("NewsHub BD", appName)
  }

  @Test
  fun `verify newspaper data source has all 120+ newspapers and categories`() {
    val allPapers = com.example.data.model.NewspaperDataSource.allNewspapers
    org.junit.Assert.assertTrue("Should have over 120 newspapers", allPapers.size >= 120)
    
    val prothomAlo = com.example.data.model.NewspaperDataSource.getById("prothom_alo")
    org.junit.Assert.assertNotNull(prothomAlo)
    assertEquals("Prothom Alo", prothomAlo?.name)
    assertEquals("https://www.prothomalo.com", prothomAlo?.websiteUrl)

    val bengaliPapers = com.example.data.model.NewspaperDataSource.getByCategory(com.example.data.model.NewspaperCategory.BENGALI)
    org.junit.Assert.assertTrue("Should have Bengali newspapers", bengaliPapers.isNotEmpty())

    val tvNews = com.example.data.model.NewspaperDataSource.getByCategory(com.example.data.model.NewspaperCategory.TV_NEWS)
    org.junit.Assert.assertTrue("Should have 27 TV channels", tvNews.size >= 27)

    val somoy = com.example.data.model.NewspaperDataSource.getById("somoy_tv")
    org.junit.Assert.assertNotNull(somoy)
    assertEquals("https://www.somoynews.tv", somoy?.websiteUrl)

    val channelS = com.example.data.model.NewspaperDataSource.getById("channel_s_uk")
    org.junit.Assert.assertNotNull(channelS)
    assertEquals("https://chsuk.tv", channelS?.websiteUrl)
  }

  @Test
  fun `verify TV categories and channel assignments`() {
    val newsCat = com.example.ui.screens.TvChannelCategory.NEWS
    assertEquals(13, newsCat.channelIds.size)
    org.junit.Assert.assertTrue(newsCat.channelIds.contains("somoy_tv"))
    org.junit.Assert.assertTrue(newsCat.channelIds.contains("jamuna_tv"))
    org.junit.Assert.assertTrue(newsCat.channelIds.contains("global_tv_bd"))

    val entCat = com.example.ui.screens.TvChannelCategory.ENTERTAINMENT
    assertEquals(26, entCat.channelIds.size)
    org.junit.Assert.assertTrue(entCat.channelIds.contains("channel_i"))
    org.junit.Assert.assertTrue(entCat.channelIds.contains("ntv_bd"))
    org.junit.Assert.assertTrue(entCat.channelIds.contains("duronto_tv"))
    org.junit.Assert.assertTrue(entCat.channelIds.contains("nagorik_tv"))

    val sportsMusicCat = com.example.ui.screens.TvChannelCategory.SPORTS_MUSIC
    assertEquals(3, sportsMusicCat.channelIds.size)
    org.junit.Assert.assertTrue(sportsMusicCat.channelIds.contains("gazi_tv"))
    org.junit.Assert.assertTrue(sportsMusicCat.channelIds.contains("t_sports_tv"))
    org.junit.Assert.assertTrue(sportsMusicCat.channelIds.contains("gaan_bangla"))

    val intlCat = com.example.ui.screens.TvChannelCategory.INTERNATIONAL
    assertEquals(1, intlCat.channelIds.size)
    org.junit.Assert.assertTrue(intlCat.channelIds.contains("channel_s_uk"))

    val kolkataCat = com.example.ui.screens.TvChannelCategory.KOLKATA
    assertEquals(7, kolkataCat.channelIds.size)
    org.junit.Assert.assertTrue(kolkataCat.channelIds.contains("tv_24_ghanta"))
    org.junit.Assert.assertTrue(kolkataCat.channelIds.contains("tv_abp_ananda"))
    org.junit.Assert.assertTrue(kolkataCat.channelIds.contains("kolkata_tv"))
    org.junit.Assert.assertTrue(kolkataCat.channelIds.contains("ndtv_bangla_tv"))

    val tripuraCat = com.example.ui.screens.TvChannelCategory.TRIPURA
    assertEquals(3, tripuraCat.channelIds.size)
    org.junit.Assert.assertTrue(tripuraCat.channelIds.contains("dd_tripura"))

    val worldTvCat = com.example.ui.screens.TvChannelCategory.WORLD_TV
    assertEquals(12, worldTvCat.channelIds.size)
    org.junit.Assert.assertTrue(worldTvCat.channelIds.contains("tv_cnn_intl"))
    org.junit.Assert.assertTrue(worldTvCat.channelIds.contains("tv_bbc_world"))

    // Total 65 channels across all categories
    val totalCategorized = com.example.ui.screens.TvChannelCategory.entries.sumOf { it.channelIds.size }
    assertEquals(65, totalCategorized)

    // All channels must have valid URLs starting with http
    com.example.ui.screens.TvChannelCategory.entries.flatMap { it.channelIds }.forEach { channelId ->
      val channel = com.example.data.model.NewspaperDataSource.getById(channelId)
      org.junit.Assert.assertNotNull("Channel $channelId must exist in data source", channel)
      org.junit.Assert.assertTrue("Channel URL must be valid", channel!!.websiteUrl.startsWith("http"))
    }
  }

  @Test
  fun `verify new categories and sources are added to data source`() {
    val allPapers = com.example.data.model.NewspaperDataSource.allNewspapers
    org.junit.Assert.assertTrue("Total sources should exceed 400", allPapers.size >= 400)

    val jobSites = com.example.data.model.NewspaperDataSource.getByCategory(com.example.data.model.NewspaperCategory.JOBS)
    assertEquals(12, jobSites.size)
    org.junit.Assert.assertNotNull(com.example.data.model.NewspaperDataSource.getById("bdjobs"))
    org.junit.Assert.assertNotNull(com.example.data.model.NewspaperDataSource.getById("bikroy_jobs"))

    val radioStations = com.example.data.model.NewspaperDataSource.getByCategory(com.example.data.model.NewspaperCategory.RADIO)
    org.junit.Assert.assertTrue("Radio stations should exceed 35", radioStations.size >= 35)
    org.junit.Assert.assertNotNull(com.example.data.model.NewspaperDataSource.getById("radio_today_bd"))
    org.junit.Assert.assertNotNull(com.example.data.model.NewspaperDataSource.getById("bangladesh_betar"))
    org.junit.Assert.assertNotNull(com.example.data.model.NewspaperDataSource.getById("voa_bangla_radio"))

    val govtPortals = com.example.data.model.NewspaperDataSource.getByCategory(com.example.data.model.NewspaperCategory.GOVERNMENT)
    org.junit.Assert.assertTrue("Govt portals should exceed 50", govtPortals.size >= 50)
    org.junit.Assert.assertNotNull(com.example.data.model.NewspaperDataSource.getById("bangladesh_gov"))
    org.junit.Assert.assertNotNull(com.example.data.model.NewspaperDataSource.getById("most_gov"))
    org.junit.Assert.assertNotNull(com.example.data.model.NewspaperDataSource.getById("ministry_of_finance"))
    org.junit.Assert.assertNotNull(com.example.data.model.NewspaperDataSource.getById("pmo_gov"))
    org.junit.Assert.assertNotNull(com.example.data.model.NewspaperDataSource.getById("cabinet_division"))
    org.junit.Assert.assertNotNull(com.example.data.model.NewspaperDataSource.getById("supremecourt_gov"))
    org.junit.Assert.assertNotNull(com.example.data.model.NewspaperDataSource.getById("parliament_gov"))

    val stockMarket = com.example.data.model.NewspaperDataSource.getByCategory(com.example.data.model.NewspaperCategory.STOCK_MARKET)
    assertEquals(20, stockMarket.size)
    org.junit.Assert.assertNotNull(com.example.data.model.NewspaperDataSource.getById("share_news_24"))
    org.junit.Assert.assertNotNull(com.example.data.model.NewspaperDataSource.getById("arthosuchak"))

    val magazines = com.example.data.model.NewspaperDataSource.getByCategory(com.example.data.model.NewspaperCategory.MAGAZINE)
    org.junit.Assert.assertTrue("Magazines should exceed 25", magazines.size >= 25)
    org.junit.Assert.assertNotNull(com.example.data.model.NewspaperDataSource.getById("kali_o_kalam"))
    org.junit.Assert.assertNotNull(com.example.data.model.NewspaperDataSource.getById("kishor_alo"))
    org.junit.Assert.assertNotNull(com.example.data.model.NewspaperDataSource.getById("sananda_mag"))
    org.junit.Assert.assertNotNull(com.example.data.model.NewspaperDataSource.getById("anandamela_mag"))

    val techSites = com.example.data.model.NewspaperDataSource.getByCategory(com.example.data.model.NewspaperCategory.TECH)
    assertEquals(15, techSites.size)
    org.junit.Assert.assertNotNull(com.example.data.model.NewspaperDataSource.getById("courstika"))
    org.junit.Assert.assertNotNull(com.example.data.model.NewspaperDataSource.getById("techtunes"))

    // Ensure all extra sources have valid URLs starting with http
    com.example.data.model.ExtraSourcesDataSource.extraSources.forEach { source ->
      org.junit.Assert.assertTrue("Source ${source.id} must have valid URL", source.websiteUrl.startsWith("http"))
      org.junit.Assert.assertTrue("Source ${source.id} must have non-empty banglaName", source.banglaName.isNotBlank())
    }
  }

  @Test
  fun `verify Indian Media navigation and real logo resolution`() {
    // Verify BottomTab.INDIAN_MEDIA exists
    val indianTab = com.example.ui.BottomTab.INDIAN_MEDIA
    org.junit.Assert.assertNotNull(indianTab)

    // Verify Indian media sources list
    val indianList = com.example.data.model.IndiaAndInternationalSources.indianNewspapersList
    org.junit.Assert.assertTrue("Indian sources should exceed 50", indianList.size >= 50)

    // Verify Kolkata newspapers
    org.junit.Assert.assertNotNull(com.example.data.model.NewspaperDataSource.getById("anandabazar_patrika"))
    org.junit.Assert.assertNotNull(com.example.data.model.NewspaperDataSource.getById("bartaman_patrika"))
    org.junit.Assert.assertNotNull(com.example.data.model.NewspaperDataSource.getById("the_telegraph_kolkata"))

    // Verify Real Logo Resolution for TV channels and newspapers
    val anandabazar = com.example.data.model.NewspaperDataSource.getById("anandabazar_patrika")!!
    val anandabazarLogo = com.example.util.TvChannelLogos.getLogoUrl(anandabazar)
    org.junit.Assert.assertTrue("Must resolve real logo URL", anandabazarLogo.startsWith("http"))

    val cnnTv = com.example.data.model.NewspaperDataSource.getById("tv_cnn_intl")!!
    val cnnLogo = com.example.util.TvChannelLogos.getLogoUrl(cnnTv)
    org.junit.Assert.assertTrue("Must resolve real CNN TV logo", cnnLogo.startsWith("http"))

    val zee24 = com.example.data.model.NewspaperDataSource.getById("tv_24_ghanta")!!
    val zee24Logo = com.example.util.TvChannelLogos.getLogoUrl(zee24)
    org.junit.Assert.assertTrue("Must resolve real Zee 24 Ghanta logo", zee24Logo.startsWith("http"))
  }

  @Test
  fun `verify zero duplicate newspaper ids and category ordering`() {
    val allPapers = com.example.data.model.NewspaperDataSource.allNewspapers
    val uniqueIds = allPapers.map { it.id }.toSet()
    assertEquals("All newspaper IDs must be unique", allPapers.size, uniqueIds.size)

    // Verify NewspaperCategory.INDIAN immediately follows NewspaperCategory.LOCAL
    val categories = com.example.data.model.NewspaperCategory.entries
    val localIndex = categories.indexOf(com.example.data.model.NewspaperCategory.LOCAL)
    val indianIndex = categories.indexOf(com.example.data.model.NewspaperCategory.INDIAN)
    assertEquals(localIndex + 1, indianIndex)

    // Verify all TV channels resolve back to their owning category via O(1) lookup
    com.example.ui.screens.TvChannelCategory.entries.forEach { category ->
      category.channelIds.forEach { id ->
        assertEquals(category, com.example.ui.screens.TvChannelCategory.findCategory(id))
      }
    }
  }

  @Test
  fun `verify ShareHelper builds valid Android ShareIntent for articles`() {
    val sampleArticle = com.example.data.local.entity.ArticleEntity(
      id = "share_test_1",
      title = "Bangladesh Wins Cricket Series",
      description = "Historic victory in Dhaka",
      content = "Full match report...",
      imageUrl = "https://example.com/img.jpg",
      articleUrl = "https://www.prothomalo.com/sports/cricket/123",
      newspaperId = "prothom_alo",
      newspaperName = "Prothom Alo",
      newspaperBanglaName = "প্রথম আলো",
      category = "Sports",
      publishedAt = 1_700_000_000_000L,
      formattedTime = "10m ago"
    )

    val sendIntent = com.example.util.ShareHelper.buildArticleSendIntent(sampleArticle, isBangla = false)
    assertEquals(android.content.Intent.ACTION_SEND, sendIntent.action)
    assertEquals("text/plain", sendIntent.type)
    assertEquals(sampleArticle.title, sendIntent.getStringExtra(android.content.Intent.EXTRA_SUBJECT))
    assertEquals(sampleArticle.title, sendIntent.getStringExtra(android.content.Intent.EXTRA_TITLE))
    val shareText = sendIntent.getStringExtra(android.content.Intent.EXTRA_TEXT)!!
    org.junit.Assert.assertTrue(shareText.contains(sampleArticle.title))
    org.junit.Assert.assertTrue(shareText.contains(sampleArticle.newspaperName))
    org.junit.Assert.assertTrue(shareText.contains(sampleArticle.articleUrl))

    val chooserIntent = com.example.util.ShareHelper.buildArticleChooserIntent(sampleArticle, isBangla = true)
    assertEquals(android.content.Intent.ACTION_CHOOSER, chooserIntent.action)
    val wrappedIntent = chooserIntent.getParcelableExtra<android.content.Intent>(android.content.Intent.EXTRA_INTENT)
    org.junit.Assert.assertNotNull(wrappedIntent)
    assertEquals(android.content.Intent.ACTION_SEND, wrappedIntent?.action)
  }

  @Test
  fun `verify article reading progress calculation`() {
    assertEquals(0f, com.example.ui.screens.calculateReadingProgress(0, 1000), 0.001f)
    assertEquals(0.5f, com.example.ui.screens.calculateReadingProgress(500, 1000), 0.001f)
    assertEquals(1f, com.example.ui.screens.calculateReadingProgress(1000, 1000), 0.001f)
    assertEquals(1f, com.example.ui.screens.calculateReadingProgress(1200, 1000), 0.001f)
    assertEquals(0f, com.example.ui.screens.calculateReadingProgress(0, 0), 0.001f)
    assertEquals(0f, com.example.ui.screens.calculateReadingProgress(10, Int.MAX_VALUE), 0.001f)
  }

  @Test
  fun `verify WebView render process gone handler recovers safely`() {
    var cleanedUp = false
    var recovered = false
    val handled = com.example.ui.screens.handleWebViewRenderProcessGone(
      deadView = null,
      onCleanupActiveView = { cleanedUp = true },
      onRecover = { recovered = true }
    )
    org.junit.Assert.assertTrue("Must return true so app does not crash", handled)
    org.junit.Assert.assertTrue("Must clear dead WebView reference", cleanedUp)
    org.junit.Assert.assertTrue("Must trigger recovery callback", recovered)
  }
}
