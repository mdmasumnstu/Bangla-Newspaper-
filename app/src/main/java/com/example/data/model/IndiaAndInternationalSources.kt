package com.example.data.model

/**
 * Verified data sources for:
 * 1. Indian Newspaper & Media (categorized by Kolkata, English, Hindi, Marathi, Urdu, Business,
 *    Tripura, Indian News Media, East-West Indian, TV, ePaper, Magazines, Culture).
 * 2. International News Sites & Broadcasters (CNN, BBC, Reuters, Al Jazeera, AFP, NYT, etc.).
 * 3. International Radio & Global Broadcasters.
 */
object IndiaAndInternationalSources {

    // Subcategory constants for Indian media
    const val SUB_ALL_INDIAN = "All Indian"
    const val SUB_KOLKATA = "Kolkata Newspapers"
    const val SUB_ENGLISH = "English Newspaper"
    const val SUB_HINDI = "Hindi Newspaper"
    const val SUB_MARATHI = "Marathi newspapers"
    const val SUB_URDU = "Urdu newspapers"
    const val SUB_BUSINESS = "Business and financial newspapers"
    const val SUB_TRIPURA = "Tripura Newspapers"
    const val SUB_TRIPURA_PORTAL = "Tripura News Portal"
    const val SUB_INDIAN_MEDIA = "Indian News Media"
    const val SUB_EAST_WEST = "East-West indian Newspaper"
    const val SUB_KOLKATA_TV = "Kolkata and West Bengal"
    const val SUB_TRIPURA_TV = "Tripura"
    const val SUB_EPAPER = "ePaper"
    const val SUB_MAGAZINES = "Magazines & Literature"
    const val SUB_CULTURE = "Literature and Culture"

    val indianSubCategories: List<String> = listOf(
        SUB_ALL_INDIAN,
        SUB_KOLKATA,
        SUB_ENGLISH,
        SUB_HINDI,
        SUB_MARATHI,
        SUB_URDU,
        SUB_BUSINESS,
        SUB_TRIPURA,
        SUB_TRIPURA_PORTAL,
        SUB_INDIAN_MEDIA,
        SUB_EAST_WEST,
        SUB_KOLKATA_TV,
        SUB_TRIPURA_TV,
        SUB_EPAPER,
        SUB_MAGAZINES,
        SUB_CULTURE
    )

    // =========================================================================
    // 1. KOLKATA NEWSPAPERS (15)
    // =========================================================================
    val kolkataNewspapers: List<Newspaper> = listOf(
        Newspaper(
            id = "anandabazar_patrika",
            name = "Anandabazar Patrika",
            banglaName = "আনন্দবাজার পত্রিকা",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://www.anandabazar.com",
            rssUrl = "https://www.anandabazar.com/rss",
            tagline = "Leading Bengali daily from the ABP Group and one of the most widely read newspapers in West Bengal.",
            primaryColorHex = 0xFFD32F2F,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_KOLKATA
        ),
        Newspaper(
            id = "bartaman_patrika",
            name = "Bartaman Patrika",
            banglaName = "বর্তমান পত্রিকা",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://bartamanpatrika.com",
            tagline = "Popular Bengali daily from Kolkata with strong statewide reach and multiple editions across West Bengal.",
            primaryColorHex = 0xFF1565C0,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_KOLKATA
        ),
        Newspaper(
            id = "aajkaal_patrika",
            name = "Aajkaal",
            banglaName = "আজকাল",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://aajkaal.in",
            tagline = "Established Bengali daily from Kolkata covering politics, business, entertainment, and other major news.",
            primaryColorHex = 0xFFC2185B,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_KOLKATA
        ),
        Newspaper(
            id = "sangbad_pratidin",
            name = "Sangbad Pratidin",
            banglaName = "সংবাদ প্রতিদিন",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://www.sangbadpratidin.in",
            tagline = "Well-known Bengali daily from Kolkata with city, state, and feature coverage.",
            primaryColorHex = 0xFFE65100,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_KOLKATA
        ),
        Newspaper(
            id = "ei_samay",
            name = "Ei Samay",
            banglaName = "এই সময়",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://eisamay.com",
            tagline = "Bengali daily from The Times Group focused on Kolkata and West Bengal news.",
            primaryColorHex = 0xFF00796B,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_KOLKATA
        ),
        Newspaper(
            id = "ganashakti_kolkata",
            name = "Ganashakti",
            banglaName = "গণশক্তি",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://ganashakti.com",
            tagline = "Ganashakti is a Bengali daily from Kolkata, launched in 1967. Published by the Ganashakti Trust.",
            primaryColorHex = 0xFFB71C1C,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_KOLKATA
        ),
        Newspaper(
            id = "uttarbanga_sambad",
            name = "Uttarbanga Sambad",
            banglaName = "উত্তরবঙ্গ সংবাদ",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://uttarbangasambad.com",
            tagline = "Bengali-language daily published from Siliguri, North Bengal.",
            primaryColorHex = 0xFF00897B,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_KOLKATA
        ),
        Newspaper(
            id = "aamader_malda",
            name = "Aamader Malda",
            banglaName = "আমাদের মালদা",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://aamadermalda.com",
            tagline = "Local Bengali news outlet based in Malda, West Bengal.",
            primaryColorHex = 0xFF6A1B9A,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_KOLKATA
        ),
        Newspaper(
            id = "ganadabi_weekly",
            name = "Ganadabi",
            banglaName = "গণদাবী",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://ganadabi.in",
            tagline = "Weekly newspaper published by the Socialist Unity Centre of India (Communist).",
            primaryColorHex = 0xFFD84315,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_KOLKATA
        ),
        Newspaper(
            id = "manbhum_sambad",
            name = "Manbhum Sambad",
            banglaName = "মানভূম সংবাদ",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://manbhumsambad.com",
            tagline = "Regional Bengali daily based in Purulia, West Bengal.",
            primaryColorHex = 0xFF4527A0,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_KOLKATA
        ),
        Newspaper(
            id = "ekdin_daily",
            name = "Ekdin",
            banglaName = "একদিন",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://ekdin.org",
            tagline = "The Daily Ekdin is a Bengali-language daily newspaper published from West Bengal.",
            primaryColorHex = 0xFF00838F,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_KOLKATA
        ),
        Newspaper(
            id = "jago_bangla",
            name = "Jago Bangla",
            banglaName = "জাগো বাংলা",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://jagobangla.com",
            tagline = "Bengali-language daily newspaper published from Kolkata and official organ of the AITC.",
            primaryColorHex = 0xFF00695C,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_KOLKATA
        ),
        Newspaper(
            id = "puber_kalom",
            name = "Puber Kalom",
            banglaName = "পুবের কলম",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://puberkalom.com",
            tagline = "Bengali-language daily newspaper from Kolkata.",
            primaryColorHex = 0xFF1565C0,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_KOLKATA
        ),
        Newspaper(
            id = "ajker_deshabrati",
            name = "Ajker Deshabrati",
            banglaName = "আজকের দেশব্রতী",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://deshabrati.org",
            tagline = "Bengali newspaper published from Kolkata, associated with the CPI(ML) Liberation.",
            primaryColorHex = 0xFFC62828,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_KOLKATA
        ),
        Newspaper(
            id = "ebela_kolkata",
            name = "Ebela",
            banglaName = "এবেলা",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://ebela.in",
            tagline = "Popular Bengali digital tabloid and lifestyle portal.",
            primaryColorHex = 0xFFAD1457,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_KOLKATA
        )
    )

    // =========================================================================
    // 2. ENGLISH NEWSPAPERS (12)
    // =========================================================================
    val englishNewspapers: List<Newspaper> = listOf(
        Newspaper(
            id = "the_telegraph_kolkata",
            name = "The Telegraph",
            banglaName = "দ্য টেলিগ্রাফ",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://www.telegraphindia.com",
            tagline = "Major English daily from Kolkata known for city coverage, opinion, and regional editions.",
            primaryColorHex = 0xFF2E7D32,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_ENGLISH
        ),
        Newspaper(
            id = "the_statesman_kolkata",
            name = "The Statesman",
            banglaName = "দ্য স্টেটসম্যান",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://www.thestatesman.com",
            tagline = "English-language daily based in Kolkata, founded in 1875 and widely regarded as one of India’s oldest newspapers.",
            primaryColorHex = 0xFF37474F,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_ENGLISH
        ),
        Newspaper(
            id = "times_of_india",
            name = "The Times of India",
            banglaName = "টাইমস অফ ইন্ডিয়া",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://timesofindia.indiatimes.com",
            tagline = "India's largest and most widely circulated English daily newspaper.",
            primaryColorHex = 0xFFD32F2F,
            subCategory = SUB_ENGLISH
        ),
        Newspaper(
            id = "indian_express",
            name = "The Indian Express",
            banglaName = "দ্য ইন্ডিয়ান এক্সপ্রেস",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://indianexpress.com",
            tagline = "Journalism of courage with in-depth national reporting and investigative journalism.",
            primaryColorHex = 0xFF1976D2,
            subCategory = SUB_ENGLISH
        ),
        Newspaper(
            id = "hindustan_times_in",
            name = "Hindustan Times",
            banglaName = "হিন্দুস্তান টাইমস",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://hindustantimes.com",
            tagline = "Leading Indian English daily covering national politics, world news, and business.",
            primaryColorHex = 0xFF007791,
            subCategory = SUB_ENGLISH
        ),
        Newspaper(
            id = "mid_day",
            name = "Mid-Day",
            banglaName = "মিড-ডে",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://mid-day.com",
            tagline = "Compact English daily focusing on Mumbai city news, entertainment, and lifestyle.",
            primaryColorHex = 0xFFE65100,
            subCategory = SUB_ENGLISH
        ),
        Newspaper(
            id = "free_press_journal",
            name = "The Free Press Journal",
            banglaName = "ফ্রি প্রেস জার্নাল",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://freepressjournal.in",
            tagline = "One of India's oldest English daily newspapers with fearless journalism.",
            primaryColorHex = 0xFF00796B,
            subCategory = SUB_ENGLISH
        ),
        Newspaper(
            id = "economic_times_en",
            name = "The Economic Times",
            banglaName = "দি ইকোনমিক টাইমস",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://economictimes.indiatimes.com",
            tagline = "India’s leading business and financial daily newspaper from Times Group.",
            primaryColorHex = 0xFFB71C1C,
            subCategory = SUB_ENGLISH
        ),
        Newspaper(
            id = "the_hindu",
            name = "The Hindu",
            banglaName = "দ্য হিন্দু",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://thehindu.com",
            tagline = "India's national newspaper with trusted editorial analysis and credible journalism.",
            primaryColorHex = 0xFF0D47A1,
            subCategory = SUB_ENGLISH
        ),
        Newspaper(
            id = "financial_express_in",
            name = "Financial Express",
            banglaName = "ফাইন্যান্সিয়াল এক্সপ্রেস",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://financialexpress.com",
            tagline = "Leading financial and economy newspaper from the Indian Express Group.",
            primaryColorHex = 0xFF283593,
            subCategory = SUB_ENGLISH
        ),
        Newspaper(
            id = "asian_age",
            name = "The Asian Age",
            banglaName = "দি এশিয়ান এজ",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://asianage.com",
            tagline = "Global perspective with pan-Indian coverage and international analysis.",
            primaryColorHex = 0xFF4527A0,
            subCategory = SUB_ENGLISH
        ),
        Newspaper(
            id = "lokmat_times",
            name = "Lokmat Times",
            banglaName = "লোকমান টাইমস",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://lokmattimes.com",
            tagline = "English edition from the Lokmat Media Group covering Maharashtra and national news.",
            primaryColorHex = 0xFF00838F,
            subCategory = SUB_ENGLISH
        )
    )

    // =========================================================================
    // 3. HINDI NEWSPAPERS (7)
    // =========================================================================
    val hindiNewspapers: List<Newspaper> = listOf(
        Newspaper(
            id = "samagya_hindi",
            name = "Samagya Hindi Dainik",
            banglaName = "সমাগ্যা হিন্দি দৈনিক",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://samagya.com",
            tagline = "Hindi daily newspaper published from Kolkata, West Bengal, launched in 2016.",
            primaryColorHex = 0xFFE65100,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_HINDI
        ),
        Newspaper(
            id = "navbharat_hindi",
            name = "Navbharat",
            banglaName = "নবভারত",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://navabharatmedia.com",
            tagline = "Prominent Hindi daily with editions across Maharashtra, MP, and Chhattisgarh.",
            primaryColorHex = 0xFFD32F2F,
            subCategory = SUB_HINDI
        ),
        Newspaper(
            id = "lokmat_samachar",
            name = "Lokmat Samachar",
            banglaName = "লোকমান সমাচার",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://lokmat.com",
            tagline = "Widely read Hindi daily from Lokmat Media with strong presence in Maharashtra.",
            primaryColorHex = 0xFF1565C0,
            subCategory = SUB_HINDI
        ),
        Newspaper(
            id = "navbharat_times",
            name = "Navbharat Times",
            banglaName = "নবভারত টাইমস",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://navbharattimes.indiatimes.com",
            tagline = "Times Group leading Hindi news brand with nationwide readership.",
            primaryColorHex = 0xFFC2185B,
            subCategory = SUB_HINDI
        ),
        Newspaper(
            id = "aaj_ka_anand",
            name = "Aaj Ka Anand",
            banglaName = "আজ কা আনন্দ",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://aajkaananad.com",
            tagline = "Respected Hindi daily newspaper published from Pune and Maharashtra.",
            primaryColorHex = 0xFF388E3C,
            subCategory = SUB_HINDI
        ),
        Newspaper(
            id = "hamara_mahanagar",
            name = "Hamara Mahanagar",
            banglaName = "হামারা মহানগর",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://hamaramahanagar.com",
            tagline = "Hindi daily covering Mumbai, metropolitan city affairs, and national news.",
            primaryColorHex = 0xFF5D4037,
            subCategory = SUB_HINDI
        ),
        Newspaper(
            id = "dainik_bhaskar",
            name = "Dainik Bhaskar",
            banglaName = "দৈনিক ভাস্কর",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://bhaskar.com",
            tagline = "India's highest circulated Hindi daily newspaper and digital network.",
            primaryColorHex = 0xFFF57C00,
            subCategory = SUB_HINDI
        )
    )

    // =========================================================================
    // 4. MARATHI NEWSPAPERS (14)
    // =========================================================================
    val marathiNewspapers: List<Newspaper> = listOf(
        Newspaper(
            id = "lokmat_marathi",
            name = "Lokmat",
            banglaName = "লোকমান",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://lokmat.com",
            tagline = "Maharashtra’s number one and most widely read Marathi newspaper.",
            primaryColorHex = 0xFFD32F2F,
            subCategory = SUB_MARATHI
        ),
        Newspaper(
            id = "maharashtra_times",
            name = "Maharashtra Times",
            banglaName = "মহারাষ্ট্র টাইমস",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://maharashtratimes.com",
            tagline = "Times Group premier Marathi daily with comprehensive Mumbai and state news.",
            primaryColorHex = 0xFF1976D2,
            subCategory = SUB_MARATHI
        ),
        Newspaper(
            id = "loksatta_marathi",
            name = "Loksatta",
            banglaName = "লোকসত্তা",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://loksatta.com",
            tagline = "Indian Express Group respected Marathi newspaper known for intellectual depth.",
            primaryColorHex = 0xFF00796B,
            subCategory = SUB_MARATHI
        ),
        Newspaper(
            id = "sakal_marathi",
            name = "Sakal",
            banglaName = "সকাল",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://esakal.com",
            tagline = "Leading Marathi daily founded in 1932, covering Pune and western Maharashtra.",
            primaryColorHex = 0xFFE65100,
            subCategory = SUB_MARATHI
        ),
        Newspaper(
            id = "pudhari_marathi",
            name = "Pudhari",
            banglaName = "পুধারী",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://pudhari.news",
            tagline = "Popular Marathi daily with strong reach in Kolhapur, Sangli, and western Maharashtra.",
            primaryColorHex = 0xFF388E3C,
            subCategory = SUB_MARATHI
        ),
        Newspaper(
            id = "divya_marathi",
            name = "Divya Marathi",
            banglaName = "দিব্য মারাঠি",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://divyamarathi.bhaskar.com",
            tagline = "Dainik Bhaskar Group Marathi publication covering central Maharashtra.",
            primaryColorHex = 0xFF7B1FA2,
            subCategory = SUB_MARATHI
        ),
        Newspaper(
            id = "saamana_marathi",
            name = "Saamana",
            banglaName = "সামনা",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://saamana.com",
            tagline = "Influential Marathi newspaper founded by Bal Thackeray.",
            primaryColorHex = 0xFFF57C00,
            subCategory = SUB_MARATHI
        ),
        Newspaper(
            id = "deshonnati",
            name = "Deshonnati",
            banglaName = "দেশোন্নতি",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://deshonnati.com",
            tagline = "Leading Marathi daily in Vidarbha and Akola regions of Maharashtra.",
            primaryColorHex = 0xFF0288D1,
            subCategory = SUB_MARATHI
        ),
        Newspaper(
            id = "daily_kesari",
            name = "Daily Kesari",
            banglaName = "দৈনিক কেশরী",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://dailykesari.com",
            tagline = "Historic Marathi newspaper founded by Lokmanya Bal Gangadhar Tilak in 1881.",
            primaryColorHex = 0xFFB71C1C,
            subCategory = SUB_MARATHI
        ),
        Newspaper(
            id = "tarun_bharat",
            name = "Tarun Bharat",
            banglaName = "তরুণ ভারত",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://tarunbharat.com",
            tagline = "Renowned Marathi daily published from Belagavi and southern Maharashtra.",
            primaryColorHex = 0xFF00897B,
            subCategory = SUB_MARATHI
        ),
        Newspaper(
            id = "punya_nagari",
            name = "Punya Nagari",
            banglaName = "পুণ্য নগরী",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://epunyanagari.com",
            tagline = "Major Marathi daily with editions across Mumbai, Pune, and Thane.",
            primaryColorHex = 0xFFC2185B,
            subCategory = SUB_MARATHI
        ),
        Newspaper(
            id = "deshdoot",
            name = "Deshdoot",
            banglaName = "দেশদূত",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://deshdoot.com",
            tagline = "Leading regional daily newspaper serving Nashik, Jalgaon, and north Maharashtra.",
            primaryColorHex = 0xFF4527A0,
            subCategory = SUB_MARATHI
        ),
        Newspaper(
            id = "prahaar",
            name = "Prahaar",
            banglaName = "প্রহার",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://prahaar.in",
            tagline = "Aggressive Marathi daily covering Mumbai, Konkan, and political commentary.",
            primaryColorHex = 0xFFD84315,
            subCategory = SUB_MARATHI
        ),
        Newspaper(
            id = "dainik_aikya",
            name = "Dainik Aikya",
            banglaName = "দৈনিক ঐক্য",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://dainikaikya.com",
            tagline = "Established Marathi daily published from Satara and southern Maharashtra.",
            primaryColorHex = 0xFF00695C,
            subCategory = SUB_MARATHI
        )
    )

    // =========================================================================
    // 5. URDU NEWSPAPERS (3)
    // =========================================================================
    val urduNewspapers: List<Newspaper> = listOf(
        Newspaper(
            id = "urdu_times",
            name = "Urdu Times",
            banglaName = "উর্দু টাইমস",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://urdutimesdaily.com",
            tagline = "Oldest and most prominent Urdu daily newspaper published from Mumbai.",
            primaryColorHex = 0xFF00796B,
            subCategory = SUB_URDU
        ),
        Newspaper(
            id = "urdu_chronicle",
            name = "Urdu Chronicle",
            banglaName = "উর্দু ক্রনিকল",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://urduchronicle.com",
            tagline = "Digital Urdu news portal covering Indian affairs, community, and world updates.",
            primaryColorHex = 0xFF1565C0,
            subCategory = SUB_URDU
        ),
        Newspaper(
            id = "roznama_urdu",
            name = "Roznama",
            banglaName = "রোজনামা",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://roznama.co.in",
            tagline = "Respected Urdu daily newspaper covering political, social, and cultural news.",
            primaryColorHex = 0xFF512DA8,
            subCategory = SUB_URDU
        )
    )

    // =========================================================================
    // 6. BUSINESS AND FINANCIAL NEWSPAPERS (4)
    // =========================================================================
    val businessNewspapers: List<Newspaper> = listOf(
        Newspaper(
            id = "economic_times_biz",
            name = "The Economic Times",
            banglaName = "দি ইকোনমিক টাইমস",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://economictimes.indiatimes.com",
            tagline = "India's premier financial daily on stock markets, economy, and corporate affairs.",
            primaryColorHex = 0xFFB71C1C,
            subCategory = SUB_BUSINESS
        ),
        Newspaper(
            id = "financial_express_biz",
            name = "Financial Express",
            banglaName = "ফাইন্যান্সিয়াল এক্সপ্রেস",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://financialexpress.com",
            tagline = "Comprehensive coverage of Indian business, policy, trade, and markets.",
            primaryColorHex = 0xFF283593,
            subCategory = SUB_BUSINESS
        ),
        Newspaper(
            id = "business_standard_biz",
            name = "Business Standard",
            banglaName = "বিজনেস স্ট্যান্ডার্ড",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://business-standard.com",
            tagline = "Trusted authority on financial markets, industry news, and macroeconomic policy.",
            primaryColorHex = 0xFF0277BD,
            subCategory = SUB_BUSINESS
        ),
        Newspaper(
            id = "business_line_biz",
            name = "Business Line",
            banglaName = "বিজনেস লাইন",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://thehindubusinessline.com",
            tagline = "Financial daily from The Hindu Group on agribusiness, trade, and economic trends.",
            primaryColorHex = 0xFF00695C,
            subCategory = SUB_BUSINESS
        )
    )

    // =========================================================================
    // 7. TRIPURA NEWSPAPERS (10)
    // =========================================================================
    val tripuraNewspapers: List<Newspaper> = listOf(
        Newspaper(
            id = "dainik_sambad_tripura",
            name = "Dainik Sambad",
            banglaName = "দৈনিক সংবাদ",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://dainiksambad.net",
            tagline = "Major Bengali-language daily newspaper published from Agartala, Tripura.",
            primaryColorHex = 0xFFB71C1C,
            region = "Tripura",
            subCategory = SUB_TRIPURA
        ),
        Newspaper(
            id = "syandan_patrika_tripura",
            name = "Syandan Patrika",
            banglaName = "স্যন্দন পত্রিকা",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://syandanpatrika.com",
            tagline = "Bengali-language daily newspaper covering Tripura news and regional affairs. ePaper (login required).",
            primaryColorHex = 0xFF1565C0,
            region = "Tripura",
            subCategory = SUB_TRIPURA
        ),
        Newspaper(
            id = "daily_desher_katha_tripura",
            name = "Desher Katha",
            banglaName = "ডেইলি দেশের কথা",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://dailydesherkatha.net",
            tagline = "Bengali-language daily newspaper based in Agartala with local reporting.",
            primaryColorHex = 0xFFC2185B,
            region = "Tripura",
            subCategory = SUB_TRIPURA
        ),
        Newspaper(
            id = "tripura_times",
            name = "Tripura Times",
            banglaName = "ত্রিপুরা টাইমস",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://tripuratimes.com",
            tagline = "English-language news site covering politics, society and current affairs.",
            primaryColorHex = 0xFF2E7D32,
            region = "Tripura",
            subCategory = SUB_TRIPURA
        ),
        Newspaper(
            id = "tripura_observer",
            name = "Tripura Observer",
            banglaName = "ত্রিপুরা অবজারভার",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://tripuraobserver.com",
            tagline = "English-language daily newspaper focused on Tripura news.",
            primaryColorHex = 0xFF37474F,
            region = "Tripura",
            subCategory = SUB_TRIPURA
        ),
        Newspaper(
            id = "jagaran_tripura",
            name = "Jagaran Tripura",
            banglaName = "জাগরণ ত্রিপুরা",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://jagarangroup.com",
            tagline = "Regional news outlet covering Tripura and North East India.",
            primaryColorHex = 0xFFE65100,
            region = "Tripura",
            subCategory = SUB_TRIPURA
        ),
        Newspaper(
            id = "satyer_kalam_tripura",
            name = "Satyer Kalam",
            banglaName = "সত্যের কলম",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://satyerkalam.com",
            tagline = "Tripura-based Bengali newspaper publishing local news and regional updates.",
            primaryColorHex = 0xFF00796B,
            region = "Tripura",
            subCategory = SUB_TRIPURA
        ),
        Newspaper(
            id = "dainik_sangram_tripura",
            name = "Dainik Sangram",
            banglaName = "দৈনিক সংগ্রাম",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://dainiksangramtripura.com",
            tagline = "Bengali daily from Agartala covering Tripura state and local news.",
            primaryColorHex = 0xFFD84315,
            region = "Tripura",
            subCategory = SUB_TRIPURA
        ),
        Newspaper(
            id = "tripura_khabar_paper",
            name = "Tripura Khabar",
            banglaName = "ত্রিপুরা খবর",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://tripurakhabar.com",
            tagline = "Tripura-focused newspaper providing regional and community news.",
            primaryColorHex = 0xFF00838F,
            region = "Tripura",
            subCategory = SUB_TRIPURA
        ),
        Newspaper(
            id = "tripura_bhabishyat_paper",
            name = "Tripura Bhabishyat",
            banglaName = "ত্রিপুরা ভবিষ্যৎ",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://tripurabhabishyat.com",
            tagline = "Local Tripura newspaper with regular state and district coverage.",
            primaryColorHex = 0xFF4527A0,
            region = "Tripura",
            subCategory = SUB_TRIPURA
        )
    )

    // =========================================================================
    // 8. INDIAN NEWS MEDIA (5)
    // =========================================================================
    val indianNewsMedia: List<Newspaper> = listOf(
        Newspaper(
            id = "kolkata_24x7_media",
            name = "Kolkata24x7",
            banglaName = "কলকাতা ২৪x৭",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://kolkata24x7.in",
            tagline = "Digital-first Bengali news portal serving Kolkata and West Bengal.",
            primaryColorHex = 0xFF283593,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_INDIAN_MEDIA
        ),
        Newspaper(
            id = "bengali_oneindia_media",
            name = "Bengali Oneindia",
            banglaName = "ওয়ানইন্ডিয়া বাংলা",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://bengali.oneindia.com",
            tagline = "Bengali edition of Oneindia news portal covering West Bengal and India.",
            primaryColorHex = 0xFF1565C0,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_INDIAN_MEDIA
        ),
        Newspaper(
            id = "banglalive_media",
            name = "BanglaLive",
            banglaName = "বাংলা লাইভ",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://banglalive.com",
            tagline = "Premier Bengali web portal offering culture, literature, and news online.",
            primaryColorHex = 0xFF00796B,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_INDIAN_MEDIA
        ),
        Newspaper(
            id = "songbad_manthan_media",
            name = "Songbad Manthan",
            banglaName = "সংবাদ মন্থন",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://songbadmanthan.com",
            tagline = "Bengali news portal focused on regional issues and grassroots reporting.",
            primaryColorHex = 0xFFE65100,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_INDIAN_MEDIA
        ),
        Newspaper(
            id = "ndtv_bangla_media",
            name = "NDTV Bangla",
            banglaName = "এনডিটিভি বাংলা",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://bengali.ndtv.com",
            tagline = "NDTV digital Bengali portal bringing credible news from Bengal & India.",
            primaryColorHex = 0xFF37474F,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_INDIAN_MEDIA
        )
    )

    // =========================================================================
    // 9. EAST-WEST INDIAN NEWSPAPER (2)
    // =========================================================================
    val eastWestIndianNewspapers: List<Newspaper> = listOf(
        Newspaper(
            id = "asomiya_pratidin_east",
            name = "Asomiya Pratidin",
            banglaName = "অসমীয়া প্রতিদিন",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://asomiyapratidin.co.in",
            tagline = "Highest-circulated regional newspaper in Assam and the Northeast.",
            primaryColorHex = 0xFF0277BD,
            subCategory = SUB_EAST_WEST
        ),
        Newspaper(
            id = "northeast_today_tripura_east",
            name = "Northeast Today — Tripura",
            banglaName = "নর্থইস্ট টুডে ত্রিপুরা",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://northeasttoday.in",
            tagline = "Regional news platform publishing Tripura-related stories and North East updates.",
            primaryColorHex = 0xFF7B1FA2,
            region = "Tripura",
            subCategory = SUB_EAST_WEST
        )
    )

    // =========================================================================
    // 10. TRIPURA NEWS PORTAL (7)
    // =========================================================================
    val tripuraNewsPortals: List<Newspaper> = listOf(
        Newspaper(
            id = "tripura_chronicle_portal",
            name = "Tripura Chronicle",
            banglaName = "ত্রিপুরা ক্রনিকল",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://tripurachronicle.in",
            tagline = "Digital news outlet covering Tripura politics, society and current affairs.",
            primaryColorHex = 0xFF1565C0,
            region = "Tripura",
            subCategory = SUB_TRIPURA_PORTAL
        ),
        Newspaper(
            id = "tripura_today_portal",
            name = "Tripura Today",
            banglaName = "ত্রিপুরা টুডে",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://tripuratoday.com",
            tagline = "Online news site covering jobs, education, sports and lifestyle.",
            primaryColorHex = 0xFF00897B,
            region = "Tripura",
            subCategory = SUB_TRIPURA_PORTAL
        ),
        Newspaper(
            id = "headlines_tripura_portal",
            name = "Headlines Tripura",
            banglaName = "হেডলাইন্স ত্রিপুরা",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://headlinestripura.net",
            tagline = "Trilingual news portal in English, Bengali and Kokborok.",
            primaryColorHex = 0xFFC2185B,
            region = "Tripura",
            subCategory = SUB_TRIPURA_PORTAL
        ),
        Newspaper(
            id = "indigenous_herald_portal",
            name = "Indigenous Herald",
            banglaName = "ইন্ডিজেনাস হেরাল্ড",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://indigenousherald.com",
            tagline = "News and commentary focusing on indigenous and regional issues.",
            primaryColorHex = 0xFF5D4037,
            region = "Tripura",
            subCategory = SUB_TRIPURA_PORTAL
        ),
        Newspaper(
            id = "tripura_infoway_portal",
            name = "TripuraInfoWay",
            banglaName = "ত্রিপুরা ইনফোওয়ে",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://tripurainfoway.com",
            tagline = "Local news portal covering Tripura updates and public affairs.",
            primaryColorHex = 0xFF2E7D32,
            region = "Tripura",
            subCategory = SUB_TRIPURA_PORTAL
        ),
        Newspaper(
            id = "tripura_time24_portal",
            name = "TripuraTime24",
            banglaName = "ত্রিপুরা টাইম ২৪",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://tripuratime24.com",
            tagline = "Online news portal focused on Tripura headlines and breaking news.",
            primaryColorHex = 0xFFE65100,
            region = "Tripura",
            subCategory = SUB_TRIPURA_PORTAL
        ),
        Newspaper(
            id = "tripura_info_portal",
            name = "Tripura Info",
            banglaName = "ত্রিপুরা ইনফো",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://tripurainfo.com",
            tagline = "Local information and news portal serving Tripura readers.",
            primaryColorHex = 0xFF0288D1,
            region = "Tripura",
            subCategory = SUB_TRIPURA_PORTAL
        )
    )

    // =========================================================================
    // 11. KOLKATA AND WEST BENGAL TV (5)
    // =========================================================================
    val kolkataWestBengalTv: List<Newspaper> = listOf(
        Newspaper(
            id = "tv_24_ghanta",
            name = "Zee 24 Ghanta",
            banglaName = "২৪ ঘণ্টা টিভি",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://zeenews.india.com/bengali/live-tv",
            tagline = "Bengali news channel from Zee News with live updates and breaking headlines.",
            primaryColorHex = 0xFFD32F2F,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_KOLKATA_TV
        ),
        Newspaper(
            id = "tv_abp_ananda",
            name = "ABP Ananda",
            banglaName = "এবিপি আনন্দ",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://bengali.abplive.com/live-tv",
            tagline = "Bengali news coverage with breaking stories, videos, and live-update pages.",
            primaryColorHex = 0xFFC2185B,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_KOLKATA_TV
        ),
        Newspaper(
            id = "kolkata_tv",
            name = "Kolkata TV",
            banglaName = "কলকাতা টিভি",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://kolkatatv.org",
            tagline = "24-hour Bengali news channel from Kolkata with statewide and national reporting.",
            primaryColorHex = 0xFF1976D2,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_KOLKATA_TV
        ),
        Newspaper(
            id = "ndtv_bangla_tv",
            name = "NDTV Bangla",
            banglaName = "এনডিটিভি বাংলা",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://bengali.ndtv.com",
            tagline = "Bengali digital news and live updates from NDTV network.",
            primaryColorHex = 0xFF212121,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_KOLKATA_TV
        ),
        Newspaper(
            id = "twenty_four_ghanta_tv",
            name = "24 Ghanta",
            banglaName = "২৪ ঘণ্টা",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://zeenews.india.com/bengali",
            tagline = "Leading round-the-clock Bengali news platform and television broadcast.",
            primaryColorHex = 0xFFD32F2F,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_KOLKATA_TV
        ),
        Newspaper(
            id = "tv_star_jalsha",
            name = "Star Jalsha",
            banglaName = "স্টার জলসা",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://www.hotstar.com/in/channels/star-jalsha",
            tagline = "Leading Bengali general entertainment television channel.",
            primaryColorHex = 0xFFE91E63,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_KOLKATA_TV
        ),
        Newspaper(
            id = "tv_zee_bangla",
            name = "Zee Bangla",
            banglaName = "জি বাংলা",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://www.zee5.com/channels/details/zee-bangla/0-9-zeebangla",
            tagline = "Popular Bengali drama, shows, and cultural entertainment channel.",
            primaryColorHex = 0xFF7B1FA2,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_KOLKATA_TV
        )
    )

    // =========================================================================
    // 12. TRIPURA TV (3)
    // =========================================================================
    val tripuraTv: List<Newspaper> = listOf(
        Newspaper(
            id = "dd_tripura",
            name = "Doordarshan / Prasar Bharati Tripura",
            banglaName = "দূরদর্শন ত্রিপুরা",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://prasarbharati.gov.in",
            tagline = "Public broadcaster providing regional programming and news for Tripura.",
            primaryColorHex = 0xFF0D47A1,
            region = "Tripura",
            subCategory = SUB_TRIPURA_TV
        ),
        Newspaper(
            id = "pb24_news",
            name = "PB24 News",
            banglaName = "পিবি২৪ নিউজ",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://www.youtube.com/@PB24News",
            tagline = "Tripura-focused video news channel providing live and recorded updates.",
            primaryColorHex = 0xFFB71C1C,
            region = "Tripura",
            subCategory = SUB_TRIPURA_TV
        ),
        Newspaper(
            id = "news_vanguard",
            name = "News Vanguard",
            banglaName = "নিউজ ভ্যানগার্ড",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://newsvanguard.com",
            tagline = "Bengali news channel with Tripura-oriented coverage and live updates.",
            primaryColorHex = 0xFF00796B,
            region = "Tripura",
            subCategory = SUB_TRIPURA_TV
        )
    )

    // =========================================================================
    // 13. EPAPER (4)
    // =========================================================================
    val epapers: List<Newspaper> = listOf(
        Newspaper(
            id = "ei_samay_epaper",
            name = "Ei Samay ePaper",
            banglaName = "এই সময় ই-পেপার",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://epaper.eisamay.com",
            tagline = "Complete digital edition of Ei Samay daily newspaper.",
            primaryColorHex = 0xFF00796B,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_EPAPER
        ),
        Newspaper(
            id = "dainik_sangram_epaper",
            name = "Dainik Sangram ePaper",
            banglaName = "দৈনিক সংগ্রাম ই-পেপার",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://dainiksangramtripura.com",
            tagline = "Online ePaper edition of Dainik Sangram from Agartala.",
            primaryColorHex = 0xFFD84315,
            region = "Tripura",
            subCategory = SUB_EPAPER
        ),
        Newspaper(
            id = "tripura_khabar_epaper",
            name = "Tripura Khabar ePaper",
            banglaName = "ত্রিপুরা খবর ই-পেপার",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://tripurakhabar.com",
            tagline = "Tripura community news via digital ePaper edition.",
            primaryColorHex = 0xFF00838F,
            region = "Tripura",
            subCategory = SUB_EPAPER
        ),
        Newspaper(
            id = "tripura_bhabishyat_epaper",
            name = "Tripura Bhabishyat ePaper",
            banglaName = "ত্রিপুরা ভবিষ্যৎ ই-পেপার",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://tripurabhabishyat.com",
            tagline = "Tripura regional news digital ePaper edition.",
            primaryColorHex = 0xFF4527A0,
            region = "Tripura",
            subCategory = SUB_EPAPER
        )
    )

    // =========================================================================
    // 14. MAGAZINES & LITERATURE (3)
    // =========================================================================
    val magazinesLiterature: List<Newspaper> = listOf(
        Newspaper(
            id = "sananda_mag",
            name = "Sananda",
            banglaName = "সানন্দা",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://sananda.in",
            tagline = "Women’s magazine published by Ananda Publishers in Kolkata.",
            primaryColorHex = 0xFFE91E63,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_MAGAZINES
        ),
        Newspaper(
            id = "anandalok_mag",
            name = "Anandalok",
            banglaName = "আনন্দলোক",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://anandalok.in",
            tagline = "Popular celebrity and entertainment magazine based in Kolkata.",
            primaryColorHex = 0xFF8E24AA,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_MAGAZINES
        ),
        Newspaper(
            id = "anandamela_mag",
            name = "Anandamela",
            banglaName = "আনন্দমেলা",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://anandamela.in",
            tagline = "Well-known Bengali children’s magazine published by ABP Limited.",
            primaryColorHex = 0xFFFFB300,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_MAGAZINES
        )
    )

    // =========================================================================
    // 15. LITERATURE AND CULTURE (5)
    // =========================================================================
    val literatureCulture: List<Newspaper> = listOf(
        Newspaper(
            id = "abasar_culture",
            name = "Abasar",
            banglaName = "অবসর",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://abasar.net",
            tagline = "Bengali portal on society, health, science, technology, environment, and law.",
            primaryColorHex = 0xFF43A047,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_CULTURE
        ),
        Newspaper(
            id = "srishtisandhan_culture",
            name = "Srishtisandhan",
            banglaName = "সৃষ্টিসন্ধান",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://srishtisandhan.com",
            tagline = "Bengali little magazine from Kolkata featuring contemporary music, art, and cultural writing.",
            primaryColorHex = 0xFF00ACC1,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_CULTURE
        ),
        Newspaper(
            id = "kaurab_culture",
            name = "Kaurab",
            banglaName = "কৌরব",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://kaurab.com",
            tagline = "Bengali poetry web magazine showcasing contemporary verse.",
            primaryColorHex = 0xFF5E35B1,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_CULTURE
        ),
        Newspaper(
            id = "hatpakha_culture",
            name = "Hatpakha Bengali Magazine",
            banglaName = "হাতপাখা ম্যাগাজিন",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://hatpakha.com",
            tagline = "Bengali online magazine featuring essays, literature, and independent writing.",
            primaryColorHex = 0xFF3949AB,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_CULTURE
        ),
        Newspaper(
            id = "bangla_live_culture",
            name = "Bangla Live",
            banglaName = "বাংলা লাইভ",
            category = NewspaperCategory.INDIAN,
            websiteUrl = "https://banglalive.com",
            tagline = "Bengali digital magazine covering entertainment, lifestyle, culture, and current topics.",
            primaryColorHex = 0xFFD81B60,
            region = "Kolkata (West Bengal)",
            subCategory = SUB_CULTURE
        )
    )

    /**
     * All Indian newspapers, channels, and portals grouped together.
     */
    val indianNewspapersList: List<Newspaper> by lazy {
        kolkataNewspapers +
            englishNewspapers +
            hindiNewspapers +
            marathiNewspapers +
            urduNewspapers +
            businessNewspapers +
            tripuraNewspapers +
            indianNewsMedia +
            eastWestIndianNewspapers +
            tripuraNewsPortals +
            kolkataWestBengalTv +
            tripuraTv +
            epapers +
            magazinesLiterature +
            literatureCulture
    }

    // =========================================================================
    // 16. INTERNATIONAL OPTION SOURCES (21 Channels & News Sites)
    // =========================================================================
    val internationalSources: List<Newspaper> = listOf(
        Newspaper(
            id = "tv_cnn_intl",
            name = "CNN",
            banglaName = "সিএনএন",
            category = NewspaperCategory.INTERNATIONAL,
            websiteUrl = "https://edition.cnn.com",
            tagline = "Cable News Network international 24/7 breaking news and world reports.",
            primaryColorHex = 0xFFCC0000
        ),
        Newspaper(
            id = "tv_aljazeera",
            name = "Al Jazeera",
            banglaName = "আল জাজিরা",
            category = NewspaperCategory.INTERNATIONAL,
            websiteUrl = "https://www.aljazeera.com",
            tagline = "Global news network covering world affairs and investigative reports.",
            primaryColorHex = 0xFFE65100
        ),
        Newspaper(
            id = "tv_bbc_world",
            name = "BBC News",
            banglaName = "বিবিসি নিউজ",
            category = NewspaperCategory.INTERNATIONAL,
            websiteUrl = "https://www.bbc.com",
            tagline = "British Broadcasting Corporation 24/7 world television and digital news.",
            primaryColorHex = 0xFFB71C1C
        ),
        Newspaper(
            id = "tv_reuters",
            name = "Reuters",
            banglaName = "রয়টার্স",
            category = NewspaperCategory.INTERNATIONAL,
            websiteUrl = "https://www.reuters.com",
            tagline = "Global business, financial markets, and multimedia world news coverage.",
            primaryColorHex = 0xFFFF8000
        ),
        Newspaper(
            id = "tv_fox_news",
            name = "Fox News",
            banglaName = "ফক্স নিউজ",
            category = NewspaperCategory.INTERNATIONAL,
            websiteUrl = "https://www.foxnews.com",
            tagline = "American news, politics, opinion, and live breaking analysis channel.",
            primaryColorHex = 0xFF003366
        ),
        Newspaper(
            id = "tv_geo_news",
            name = "GEO News",
            banglaName = "জিও নিউজ",
            category = NewspaperCategory.INTERNATIONAL,
            websiteUrl = "https://www.geo.tv",
            tagline = "South Asia’s leading news network covering international affairs.",
            primaryColorHex = 0xFF00838F
        ),
        Newspaper(
            id = "tv_sky_news",
            name = "Sky News",
            banglaName = "স্কাই নিউজ",
            category = NewspaperCategory.INTERNATIONAL,
            websiteUrl = "https://news.sky.com",
            tagline = "First for breaking news, video, and live analysis from London.",
            primaryColorHex = 0xFF990000
        ),
        Newspaper(
            id = "tv_euronews",
            name = "Euronews",
            banglaName = "ইউরোনিউজ",
            category = NewspaperCategory.INTERNATIONAL,
            websiteUrl = "https://www.euronews.com",
            tagline = "Pan-European news channel broadcasting across the continent and world.",
            primaryColorHex = 0xFF003399
        ),
        Newspaper(
            id = "tv_press_tv",
            name = "Press TV",
            banglaName = "প্রেস টিভি",
            category = NewspaperCategory.INTERNATIONAL,
            websiteUrl = "https://www.presstv.ir",
            tagline = "24-hour global news and analysis network in English.",
            primaryColorHex = 0xFF1565C0
        ),
        Newspaper(
            id = "tv_ndtv_india",
            name = "NDTV",
            banglaName = "এনডিটিভি",
            category = NewspaperCategory.INTERNATIONAL,
            websiteUrl = "https://www.ndtv.com",
            tagline = "India’s premier independent English news television channel and portal.",
            primaryColorHex = 0xFF212121
        ),
        Newspaper(
            id = "afp_intl",
            name = "AFP",
            banglaName = "এএফপি",
            category = NewspaperCategory.INTERNATIONAL,
            websiteUrl = "https://www.afp.com",
            tagline = "Agence France-Presse global wire service and news network.",
            primaryColorHex = 0xFF0277BD
        ),
        Newspaper(
            id = "abc_news_intl",
            name = "ABC News",
            banglaName = "এবিসি নিউজ",
            category = NewspaperCategory.INTERNATIONAL,
            websiteUrl = "https://abcnews.go.com",
            tagline = "Breaking news, US politics, world headlines, and investigative analysis.",
            primaryColorHex = 0xFF212121
        ),
        Newspaper(
            id = "guardian_intl",
            name = "The Guardian",
            banglaName = "দ্য গার্ডিয়ান",
            category = NewspaperCategory.INTERNATIONAL,
            websiteUrl = "https://www.theguardian.com",
            tagline = "Independent UK journalism, world news, politics, and culture.",
            primaryColorHex = 0xFF052962
        ),
        Newspaper(
            id = "moscow_times_intl",
            name = "The Moscow Times",
            banglaName = "মস্কো টাইমস",
            category = NewspaperCategory.INTERNATIONAL,
            websiteUrl = "https://www.themoscowtimes.com",
            tagline = "Independent English-language news reporting on Russia and world affairs.",
            primaryColorHex = 0xFF37474F
        ),
        Newspaper(
            id = "yahoo_news_intl",
            name = "Yahoo News",
            banglaName = "ইয়াহু নিউজ",
            category = NewspaperCategory.INTERNATIONAL,
            websiteUrl = "https://news.yahoo.com",
            tagline = "Comprehensive world news aggregator with global reporting.",
            primaryColorHex = 0xFF6001D2
        ),
        Newspaper(
            id = "nytimes_intl",
            name = "The New York Times",
            banglaName = "দ্য নিউ ইয়র্ক টাইমস",
            category = NewspaperCategory.INTERNATIONAL,
            websiteUrl = "https://www.nytimes.com",
            tagline = "Live news, investigative reporting, world opinion, and culture.",
            primaryColorHex = 0xFF121212
        ),
        Newspaper(
            id = "hindustan_times_intl",
            name = "Hindustan Times",
            banglaName = "হিন্দুস্তান টাইমস",
            category = NewspaperCategory.INTERNATIONAL,
            websiteUrl = "https://www.hindustantimes.com",
            tagline = "Top Indian English daily covering national and international affairs.",
            primaryColorHex = 0xFF007791
        ),
        Newspaper(
            id = "parstoday_bangla_intl",
            name = "Pars Today Bangla",
            banglaName = "পার্স টুডে বাংলা",
            category = NewspaperCategory.INTERNATIONAL,
            websiteUrl = "https://parstoday.ir/bn",
            tagline = "আন্তর্জাতিক সংবাদ ও মধ্যপ্রাচ্য বিশ্লেষণ বাংলা বেতার।",
            primaryColorHex = 0xFF00796B
        ),
        Newspaper(
            id = "nhk_world_japan_intl",
            name = "NHK World Japan",
            banglaName = "এনএইচকে ওয়ার্ল্ড জাপান",
            category = NewspaperCategory.INTERNATIONAL,
            websiteUrl = "https://www3.nhk.or.jp/nhkworld",
            tagline = "Japan's international broadcasting service with global English & Japanese news.",
            primaryColorHex = 0xFFEA580C
        ),
        Newspaper(
            id = "cri_bangla_intl",
            name = "China Radio International Bangla",
            banglaName = "সিআরআই বাংলা",
            category = NewspaperCategory.INTERNATIONAL,
            websiteUrl = "https://bengali.cri.cn",
            tagline = "চীন ও বিশ্বের সংবাদ ও তথ্যবহুল রেডিও অনুষ্ঠান।",
            primaryColorHex = 0xFFC026D3
        ),
        Newspaper(
            id = "un_multimedia_intl",
            name = "UN Multimedia",
            banglaName = "ইউএন মাল্টিমিডিয়া",
            category = NewspaperCategory.INTERNATIONAL,
            websiteUrl = "https://www.unmultimedia.org",
            tagline = "United Nations international peace, development and humanitarian news.",
            primaryColorHex = 0xFF0288D1
        ),
        Newspaper(
            id = "tv_discovery",
            name = "Discovery",
            banglaName = "ডিসকভারি",
            category = NewspaperCategory.INTERNATIONAL,
            websiteUrl = "https://www.discovery.com",
            tagline = "Global documentary, science, history, nature and infotainment television.",
            primaryColorHex = 0xFF005691
        ),
        Newspaper(
            id = "tv_cctv_news",
            name = "CCTV / CGTN News",
            banglaName = "সিসিটিভি / সিজিটিএন",
            category = NewspaperCategory.INTERNATIONAL,
            websiteUrl = "https://www.cgtn.com",
            tagline = "China Global Television Network 24/7 world news and international reporting.",
            primaryColorHex = 0xFFC62828
        )
    )

    // =========================================================================
    // 17. EXTRA RADIO CHANNELS (Ensuring all specified radio channels exist)
    // =========================================================================
    val extraRadioChannels: List<Newspaper> = listOf(
        Newspaper(
            id = "voa_bangla_radio",
            name = "VOA Bangla",
            banglaName = "ভয়েস অব আমেরিকা বাংলা",
            category = NewspaperCategory.RADIO,
            websiteUrl = "https://www.voabangla.com",
            tagline = "আন্তর্জাতিক সংবাদ ও আমেরিকা পরিপ্রেক্ষিত বাংলা বেতার",
            primaryColorHex = 0xFF1E3A8A,
            region = "International Radio"
        ),
        Newspaper(
            id = "dw_bangla_radio",
            name = "DW Bangla",
            banglaName = "ডয়চে ভেলে বাংলা",
            category = NewspaperCategory.RADIO,
            websiteUrl = "https://www.dw.com/bn",
            tagline = "জার্মানি ও আন্তর্জাতিক নিরপেক্ষ সংবাদের বাংলা রেডিও",
            primaryColorHex = 0xFF0284C7,
            region = "International Radio"
        ),
        Newspaper(
            id = "parstoday_bangla_radio",
            name = "Pars Today Bangla",
            banglaName = "পার্স টুডে বাংলা বেতার",
            category = NewspaperCategory.RADIO,
            websiteUrl = "https://parstoday.ir/bn",
            tagline = "আন্তর্জাতিক সংবাদ ও মধ্যপ্রাচ্য বিশ্লেষণ বাংলা বেতার।",
            primaryColorHex = 0xFF00796B,
            region = "International Radio"
        ),
        Newspaper(
            id = "nhk_world_bangla_radio",
            name = "NHK World Japan",
            banglaName = "এনএইচকে ওয়ার্ল্ড জাপান বেতার",
            category = NewspaperCategory.RADIO,
            websiteUrl = "https://www3.nhk.or.jp/nhkworld",
            tagline = "জাপান ও আন্তর্জাতিক সংবাদ ও বাংলা সার্ভিস।",
            primaryColorHex = 0xFFEA580C,
            region = "International Radio"
        ),
        Newspaper(
            id = "cri_bangla_radio",
            name = "China Radio International Bangla",
            banglaName = "সিআরআই বাংলা বেতার",
            category = NewspaperCategory.RADIO,
            websiteUrl = "https://bengali.cri.cn",
            tagline = "চীন ও বিশ্বের সংবাদ ও তথ্যবহুল রেডিও অনুষ্ঠান।",
            primaryColorHex = 0xFFC026D3,
            region = "International Radio"
        ),
        Newspaper(
            id = "un_multimedia_radio",
            name = "UN Multimedia",
            banglaName = "ইউএন মাল্টিমিডিয়া বেতার",
            category = NewspaperCategory.RADIO,
            websiteUrl = "https://www.unmultimedia.org",
            tagline = "জাতিসংঘ শান্তি, উন্নয়ন ও আন্তর্জাতিক মানবিক অনুষ্ঠান।",
            primaryColorHex = 0xFF0288D1,
            region = "International Radio"
        ),
        Newspaper(
            id = "radio_today_bd",
            name = "Radio Today",
            banglaName = "রেডিও টুডে ৮৯.৬",
            category = NewspaperCategory.RADIO,
            websiteUrl = "https://radiotodaybd.fm",
            tagline = "দেশের প্রথম ২৪ ঘণ্টার এফএম রেডিও স্টেশন",
            primaryColorHex = 0xFFE65100,
            region = "Top 10 FM"
        ),
        Newspaper(
            id = "bangla_radio_24",
            name = "Bangla Radio 24",
            banglaName = "বাংলা রেডিও ২৪",
            category = NewspaperCategory.RADIO,
            websiteUrl = "https://banglaradio24.com",
            tagline = "২৪ ঘণ্টা অনলাইন বাংলা গান ও খবরের সঙ্গী",
            primaryColorHex = 0xFF388E3C,
            region = "Private FM Online"
        ),
        Newspaper(
            id = "radio_goongoon",
            name = "Radio GoonGoon",
            banglaName = "রেডিও গুনগুন",
            category = NewspaperCategory.RADIO,
            websiteUrl = "https://radiogoongoon.com",
            tagline = "সুরের ছন্দে হৃদয় জুড়ানো অনলাইন বাংলা রেডিও",
            primaryColorHex = 0xFF7B1FA2,
            region = "Private FM Online"
        )
    )

    /**
     * Combined list of all added Indian Newspapers, International Sources, and Radio.
     */
    val allSources: List<Newspaper> by lazy {
        indianNewspapersList +
            internationalSources +
            extraRadioChannels
    }
}
