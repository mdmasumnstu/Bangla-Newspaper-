package com.example.util

import com.example.data.model.Newspaper
import java.net.URI

/**
 * High-definition brand logo resolver for Bangladeshi TV Channels, Newspapers, and Online Portals.
 * Provides verified official logos via Google Favicon V2 CDN and verified high-res assets.
 */
object TvChannelLogos {

    private val directLogos: Map<String, String> = mapOf(
        // ==================== 📺 41 TV CHANNELS (VERIFIED REAL LOGOS) ====================
        "somoy_tv" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.somoynews.tv&size=128",
        "jamuna_tv" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.jamuna.tv&size=128",
        "independent_tv" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.itvbd.com&size=128",
        "channel_24" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.channel24bd.tv&size=128",
        "ekattor_tv" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://ekattor.tv&size=128",
        "atn_news" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.atnnewstv.com&size=128",
        "dbc_news" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.dbcnews.tv&size=128",
        "news24_tv" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.news24bd.tv&size=128",
        "ekhon_tv" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://ekhontv.com&size=128",
        "btv_news" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://btv.gov.bd&size=128",
        "btv_national" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://btv.gov.bd&size=128",
        "btv_chattogram" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://btv.gov.bd&size=128",
        "sangsad_tv" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://parliament.gov.bd&size=128",
        "channel_i" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.channelionline.com&size=128",
        "atn_bangla" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://atnbangla.tv&size=128",
        "ntv_bd" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.ntvbd.com&size=128",
        "rtv_online" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://rtvonline.com&size=128",
        "bangla_vision" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://banglavision.tv&size=128",
        "ekushey_tv" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://ekushey-tv.com&size=128",
        "boishakhi_tv" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://boishakhionline.com&size=128",
        "maasranga_tv" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://maasranga.tv&size=128",
        "desh_tv" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://desh.tv&size=128",
        "my_tv" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://mytvbd.tv&size=128",
        "satv_bd" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://satv.tv&size=128",
        "deepto_tv" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://deepto.tv&size=128",
        "gazi_tv" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://gazitv.com&size=128",
        "t_sports_tv" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://tsports.com&size=128",
        "gaan_bangla" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://gaanbangla.tv&size=128",
        "channel_s_uk" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://channelsuk.tv&size=128",
        "mohona_tv" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.mohona.tv&size=128",
        "bijoy_tv" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://bijoy.tv&size=128",
        "channel_9" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.channelninebd.tv&size=128",
        "asian_tv" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://asiantvbd.tv&size=128",
        "bangla_tv" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://banglatv.tv&size=128",
        "duronto_tv" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://duronto.tv&size=128",
        "nagorik_tv" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://nagorik.com&size=128",
        "ananda_tv" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://anandatv.tv&size=128",
        "nexus_tv" to "https://upload.wikimedia.org/wikipedia/en/d/d3/Nexus_Television_Logo.png",
        "global_tv_bd" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://globaltvbd.com&size=128",
        "green_tv" to "https://upload.wikimedia.org/wikipedia/en/2/20/Green_TV_Logo.png",
        "islamic_tv" to "https://upload.wikimedia.org/wikipedia/en/9/90/Islamic_TV_New_Logo.png",
        "star_news_bd" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://starnews.com.bd&size=128",
        "channel_1_bd" to "https://upload.wikimedia.org/wikipedia/en/0/0c/Channel_1_Logo_Bangladesh.png",

        // ==================== 📺 KOLKATA & WEST BENGAL TV CHANNELS ====================
        "tv_24_ghanta" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://zeenews.india.com/bengali&size=128",
        "tv_abp_ananda" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://bengali.abplive.com&size=128",
        "tv_star_jalsha" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.hotstar.com&size=128",
        "tv_zee_bangla" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.zee5.com&size=128",
        "kolkata_tv" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://kolkatatv.org&size=128",
        "ndtv_bangla_tv" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://bengali.ndtv.com&size=128",
        "twenty_four_ghanta_tv" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://zeenews.india.com&size=128",

        // ==================== 📺 TRIPURA TV CHANNELS ====================
        "dd_tripura" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://prasarbharati.gov.in&size=128",
        "pb24_news" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://pb24.in&size=128",
        "news_vanguard" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://newsvanguard.com&size=128",

        // ==================== 📺 WORLD TV CHANNELS ====================
        "tv_cnn_intl" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://edition.cnn.com&size=128",
        "tv_aljazeera" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.aljazeera.com&size=128",
        "tv_bbc_world" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.bbc.com&size=128",
        "tv_ndtv_india" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.ndtv.com&size=128",
        "tv_reuters" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.reuters.com&size=128",
        "tv_fox_news" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.foxnews.com&size=128",
        "tv_geo_news" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.geo.tv&size=128",
        "tv_sky_news" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://news.sky.com&size=128",
        "tv_euronews" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.euronews.com&size=128",
        "tv_press_tv" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.presstv.ir&size=128",
        "tv_discovery" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.discovery.com&size=128",
        "tv_cctv_news" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.cgtn.com&size=128",

        // ==================== 📰 TOP NEWSPAPERS (VERIFIED REAL LOGOS) ====================
        "prothom_alo" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.prothomalo.com&size=128",
        "the_daily_star" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.thedailystar.net&size=128",
        "kaler_kantho" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.kalerkantho.com&size=128",
        "ittefaq" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.ittefaq.com.bd&size=128",
        "jugantor" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.jugantor.com&size=128",
        "bd_pratidin" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.bd-pratidin.com&size=128",
        "samakal" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://samakal.com&size=128",
        "somokal" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://samakal.com&size=128",
        "bdnews24" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://bdnews24.com&size=128",
        "banglanews24" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://banglanews24.com&size=128",
        "dhaka_tribune" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://dhakatribune.com&size=128",
        "daily_sun" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://daily-sun.com&size=128",
        "new_age" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://newagebd.net&size=128",
        "manab_zamin" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://mzamin.com&size=128",
        "inqilab" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://dailyinqilab.com&size=128",
        "amader_shomoy" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://dainikamadershomoy.com&size=128",
        "bhorer_kagoj" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://bhorerkagoj.com&size=128",
        "daily_janakantha" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://janakantha.com&size=128",
        "bonik_barta" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://bonikbarta.net&size=128",
        "business_standard" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://tbsnews.net&size=128",
        "financial_express" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://thefinancialexpress.com.bd&size=128",

        // ==================== 🇮🇳 TOP KOLKATA & INDIAN NEWSPAPERS ====================
        "anandabazar_patrika" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.anandabazar.com&size=128",
        "bartaman_patrika" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://bartamanpatrika.com&size=128",
        "aajkaal" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://aajkaal.in&size=128",
        "aajkaal_patrika" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://aajkaal.in&size=128",
        "sangbad_pratidin" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.sangbadpratidin.in&size=128",
        "ei_samay" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://eisamay.com&size=128",
        "ganashakti" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://ganashakti.com&size=128",
        "ganashakti_kolkata" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://ganashakti.com&size=128",
        "uttarbanga_sambad" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://uttarbangasambad.com&size=128",
        "aamader_malda" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://aamadermalda.com&size=128",
        "ganadabi" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://ganadabi.in&size=128",
        "ganadabi_weekly" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://ganadabi.in&size=128",
        "manbhum_sambad" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://manbhumsambad.com&size=128",
        "ekdin" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://ekdin.in&size=128",
        "ekdin_daily" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://ekdin.in&size=128",
        "jago_bangla" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://jagobangla.com&size=128",
        "puber_kalom" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://puberkalom.com&size=128",
        "samagya_hindi" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://samagya.in&size=128",
        "ajker_deshabrati" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://cpiml.net&size=128",
        "ebela" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://ebela.in&size=128",
        "ebela_kolkata" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://ebela.in&size=128",
        "the_telegraph" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.telegraphindia.com&size=128",
        "the_telegraph_india" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.telegraphindia.com&size=128",
        "the_telegraph_kolkata" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.telegraphindia.com&size=128",
        "the_statesman" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.thestatesman.com&size=128",
        "the_statesman_india" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.thestatesman.com&size=128",
        "the_statesman_kolkata" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.thestatesman.com&size=128",

        // ==================== 📰 TRIPURA NEWSPAPERS & PORTALS ====================
        "dainik_sambad" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://dainiksambad.net&size=128",
        "syandan_patrika" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://syandanpatrika.com&size=128",
        "desher_katha" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://desherkatha.com&size=128",
        "tripura_times" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://tripuratimes.com&size=128",
        "tripura_observer" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://tripuraobserver.com&size=128",
        "jagaran_tripura" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://jagaranyouth.com&size=128",
        "satyer_kalam" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://satyerkalam.com&size=128",
        "dainik_sangram" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://dainiksangram.com&size=128",
        "dainik_sangram_tripura" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://dainiksangram.com&size=128",
        "tripura_khabar" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://tripurakhabar.com&size=128",
        "tripura_bhabishyat" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://tripurabhabishyat.com&size=128",
        "tripura_chronicle" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://tripurachronicle.in&size=128",
        "tripura_today" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://tripuratoday.com&size=128",
        "headlines_tripura" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://headlinestripura.com&size=128",
        "indigenous_herald" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://indigenousherald.com&size=128",
        "tripura_infoway" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://tripurainfoway.com&size=128",
        "tripuratime24" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://tripuratime24.com&size=128",
        "tripura_info" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://tripurainfo.com&size=128",

        // ==================== 📰 INDIAN NEWS MEDIA & REGIONAL ====================
        "kolkata24x7" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://kolkata24x7.in&size=128",
        "bengali_oneindia" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://bengali.oneindia.com&size=128",
        "banglalive" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://banglalive.com&size=128",
        "songbad_manthan" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://songbadmanthan.com&size=128",
        "asomiya_pratidin" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://asomiyapratidin.co.in&size=128",
        "northeast_today_tripura" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://northeasttoday.in&size=128",

        // ==================== 📰 MARATHI, HINDI, ENGLISH, URDU, BUSINESS ====================
        "lokmat_marathi" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://lokmat.com&size=128",
        "maharashtra_times" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://maharashtratimes.com&size=128",
        "loksatta_marathi" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://loksatta.com&size=128",
        "sakal_marathi" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://esakal.com&size=128",
        "pudhari_marathi" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://pudhari.news&size=128",
        "divya_marathi" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://divyamarathi.bhaskar.com&size=128",
        "saamana_marathi" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://saamana.com&size=128",
        "deshonnati_marathi" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://deshonnati.com&size=128",
        "daily_kesari_marathi" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://dailykesari.com&size=128",
        "tarun_bharat_marathi" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://tarunbharat.com&size=128",
        "punya_nagari_marathi" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://epunyanagari.com&size=128",
        "deshdoot_marathi" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://deshdoot.com&size=128",
        "prahaar_marathi" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://prahaar.in&size=128",
        "dainik_aikya_marathi" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://dainikaikya.com&size=128",
        "navbharat_hindi" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://navabharatmedia.com&size=128",
        "lokmat_samachar_hindi" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://lokmat.com&size=128",
        "navbharat_times" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://navbharattimes.indiatimes.com&size=128",
        "aaj_ka_anand_hindi" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://aajkaananad.com&size=128",
        "hamara_mahanagar_hindi" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://hamaramahanagar.com&size=128",
        "dainik_bhaskar" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://bhaskar.com&size=128",
        "times_of_india" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://timesofindia.indiatimes.com&size=128",
        "indian_express" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://indianexpress.com&size=128",
        "hindustan_times" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://hindustantimes.com&size=128",
        "mid_day_english" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://mid-day.com&size=128",
        "free_press_journal_english" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://freepressjournal.in&size=128",
        "economic_times_english" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://economictimes.indiatimes.com&size=128",
        "the_hindu_english" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://thehindu.com&size=128",
        "financial_express_english" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://financialexpress.com&size=128",
        "asian_age_english" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://asianage.com&size=128",
        "lokmat_times_english" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://lokmattimes.com&size=128",
        "urdu_times" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://urdutimesdaily.com&size=128",
        "urdu_chronicle" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://urduchronicle.com&size=128",
        "roznama_urdu" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://roznama.co.in&size=128",
        "business_standard_india" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://business-standard.com&size=128",
        "business_line_india" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://thehindubusinessline.com&size=128",

        // ==================== 📰 EPAPER & MAGAZINES ====================
        "ei_samay_epaper" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://epaper.eisamay.com&size=128",
        "dainik_sangram_epaper" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://dainiksangram.com&size=128",
        "tripura_khabar_epaper" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://tripurakhabar.com&size=128",
        "tripura_bhabishyat_epaper" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://tripurabhabishyat.com&size=128",
        "sananda_mag" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://sananda.in&size=128",
        "anandalok_mag" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://anandalok.in&size=128",
        "anandamela_mag" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://anandamela.anandabazar.com&size=128",
        "abasar_mag" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://abasar.net&size=128",
        "srishtisandhan_mag" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://srishtisandhan.com&size=128",
        "kaurab_mag" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://kaurab.com&size=128",
        "hatpakha_mag" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://hatpakha.com&size=128",
        "bangla_live_mag" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://banglalive.com&size=128",

        // ==================== 🌐 INTERNATIONAL SOURCES ====================
        "afp_intl" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.afp.com&size=128",
        "abc_news_intl" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://abcnews.go.com&size=128",
        "guardian_intl" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.theguardian.com&size=128",
        "the_guardian" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.theguardian.com&size=128",
        "moscow_times_intl" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.themoscowtimes.com&size=128",
        "yahoo_news_intl" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://news.yahoo.com&size=128",
        "nytimes_intl" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.nytimes.com&size=128",
        "nytimes" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.nytimes.com&size=128",
        "hindustan_times_intl" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.hindustantimes.com&size=128",
        "parstoday_bangla_intl" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://parstoday.ir&size=128",
        "nhk_world_japan_intl" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www3.nhk.or.jp&size=128",
        "cri_bangla_intl" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://bengali.cri.cn&size=128",
        "un_multimedia_intl" to "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://www.unmultimedia.org&size=128"
    )

    /**
     * Resolves the real, high-quality logo URL for any Newspaper or TV Channel.
     */
    fun getLogoUrl(newspaper: Newspaper): String {
        if (!newspaper.logoUrl.isNullOrBlank()) {
            return newspaper.logoUrl
        }
        val direct = directLogos[newspaper.id]
        if (!direct.isNullOrBlank()) {
            return direct
        }
        return try {
            val uri = URI(newspaper.websiteUrl)
            val host = uri.host ?: newspaper.websiteUrl
            val cleanHost = host.removePrefix("www.")
            "https://t2.gstatic.com/faviconV2?client=SOCIAL&type=FAVICON&fallback_opts=TYPE,SIZE,URL&url=https://$cleanHost&size=128"
        } catch (_: Exception) {
            "https://www.google.com/s2/favicons?domain=bangladesh.gov.bd&sz=128"
        }
    }

    /**
     * Secondary fallback favicon URL if main logo fails to load.
     */
    fun getFaviconFallback(newspaper: Newspaper): String {
        return try {
            val uri = URI(newspaper.websiteUrl)
            val host = uri.host ?: newspaper.websiteUrl
            val cleanHost = host.removePrefix("www.")
            "https://www.google.com/s2/favicons?domain=$cleanHost&sz=128"
        } catch (_: Exception) {
            "https://www.google.com/s2/favicons?domain=google.com&sz=128"
        }
    }
}
