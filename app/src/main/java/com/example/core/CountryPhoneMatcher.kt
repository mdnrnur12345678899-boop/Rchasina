package com.example.core

import java.util.Locale

data class CountryInfo(
    val code: String,
    val name: String,
    val dialCode: String,
    val timezone: String = "America/New_York",
    val tzOffsetMinutes: Int = 240
)

object CountryPhoneMatcher {

    private val countriesByPrefix: List<CountryInfo> = listOf(
        CountryInfo("BD", "Bangladesh", "+880", "Asia/Dhaka", -360),
        CountryInfo("NP", "Nepal", "+977", "Asia/Kathmandu", -345),
        CountryInfo("AE", "United Arab Emirates", "+971", "Asia/Dubai", -240),
        CountryInfo("SA", "Saudi Arabia", "+966", "Asia/Riyadh", -180),
        CountryInfo("UZ", "Uzbekistan", "+998", "Asia/Tashkent", -300),
        CountryInfo("KG", "Kyrgyzstan", "+996", "Asia/Bishkek", -360),
        CountryInfo("GE", "Georgia", "+995", "Asia/Tbilisi", -240),
        CountryInfo("AZ", "Azerbaijan", "+994", "Asia/Baku", -240),
        CountryInfo("TM", "Turkmenistan", "+993", "Asia/Ashgabat", -300),
        CountryInfo("TJ", "Tajikistan", "+992", "Asia/Dushanbe", -300),
        CountryInfo("QA", "Qatar", "+974", "Asia/Qatar", -180),
        CountryInfo("BH", "Bahrain", "+973", "Asia/Bahrain", -180),
        CountryInfo("IL", "Israel", "+972", "Asia/Jerusalem", -120),
        CountryInfo("OM", "Oman", "+968", "Asia/Muscat", -240),
        CountryInfo("YE", "Yemen", "+967", "Asia/Aden", -180),
        CountryInfo("KW", "Kuwait", "+965", "Asia/Kuwait", -180),
        CountryInfo("IQ", "Iraq", "+964", "Asia/Baghdad", -180),
        CountryInfo("SY", "Syria", "+963", "Asia/Damascus", -180),
        CountryInfo("JO", "Jordan", "+962", "Asia/Amman", -180),
        CountryInfo("LB", "Lebanon", "+961", "Asia/Beirut", -120),
        CountryInfo("TW", "Taiwan", "+886", "Asia/Taipei", -480),
        CountryInfo("LA", "Laos", "+856", "Asia/Vientiane", -420),
        CountryInfo("KH", "Cambodia", "+855", "Asia/Phnom_Penh", -420),
        CountryInfo("HK", "Hong Kong", "+852", "Asia/Hong_Kong", -480),
        CountryInfo("UY", "Uruguay", "+598", "America/Montevideo", 180),
        CountryInfo("PY", "Paraguay", "+595", "America/Asuncion", 240),
        CountryInfo("EC", "Ecuador", "+593", "America/Guayaquil", 300),
        CountryInfo("BO", "Bolivia", "+591", "America/La_Paz", 240),
        CountryInfo("PA", "Panama", "+507", "America/Panama", 300),
        CountryInfo("CR", "Costa Rica", "+506", "America/Costa_Rica", 360),
        CountryInfo("NI", "Nicaragua", "+505", "America/Managua", 360),
        CountryInfo("HN", "Honduras", "+504", "America/Tegucigalpa", 360),
        CountryInfo("SV", "El Salvador", "+503", "America/El_Salvador", 360),
        CountryInfo("GT", "Guatemala", "+502", "America/Guatemala", 360),
        CountryInfo("CZ", "Czechia", "+420", "Europe/Prague", -60),
        CountryInfo("UA", "Ukraine", "+380", "Europe/Kyiv", -120),
        CountryInfo("BY", "Belarus", "+375", "Europe/Minsk", -180),
        CountryInfo("EE", "Estonia", "+372", "Europe/Tallinn", -120),
        CountryInfo("LV", "Latvia", "+371", "Europe/Riga", -120),
        CountryInfo("LT", "Lithuania", "+370", "Europe/Vilnius", -120),
        CountryInfo("BG", "Bulgaria", "+359", "Europe/Sofia", -120),
        CountryInfo("FI", "Finland", "+358", "Europe/Helsinki", -120),
        CountryInfo("IE", "Ireland", "+353", "Europe/Dublin", 0),
        CountryInfo("PT", "Portugal", "+351", "Europe/Lisbon", 0),
        CountryInfo("ZW", "Zimbabwe", "+263", "Africa/Harare", -120),
        CountryInfo("ZM", "Zambia", "+260", "Africa/Lusaka", -120),
        CountryInfo("UG", "Uganda", "+256", "Africa/Kampala", -180),
        CountryInfo("TZ", "Tanzania", "+255", "Africa/Dar_es_Salaam", -180),
        CountryInfo("KE", "Kenya", "+254", "Africa/Nairobi", -180),
        CountryInfo("ET", "Ethiopia", "+251", "Africa/Addis_Ababa", -180),
        CountryInfo("CD", "DR Congo", "+243", "Africa/Kinshasa", -60),
        CountryInfo("CM", "Cameroon", "+237", "Africa/Douala", -60),
        CountryInfo("NG", "Nigeria", "+234", "Africa/Lagos", -60),
        CountryInfo("GH", "Ghana", "+233", "Africa/Accra", 0),
        CountryInfo("BJ", "Benin", "+229", "Africa/Porto-Novo", -60),
        CountryInfo("TG", "Togo", "+228", "Africa/Lome", 0),
        CountryInfo("NE", "Niger", "+227", "Africa/Niamey", -60),
        CountryInfo("BF", "Burkina Faso", "+226", "Africa/Ouagadougou", 0),
        CountryInfo("CI", "Ivory Coast", "+225", "Africa/Abidjan", 0),
        CountryInfo("ML", "Mali", "+223", "Africa/Bamako", 0),
        CountryInfo("SN", "Senegal", "+221", "Africa/Dakar", 0),
        CountryInfo("TN", "Tunisia", "+216", "Africa/Tunis", -60),
        CountryInfo("DZ", "Algeria", "+213", "Africa/Algiers", -60),
        CountryInfo("MA", "Morocco", "+212", "Africa/Casablanca", -60),
        CountryInfo("IR", "Iran", "+98", "Asia/Tehran", -210),
        CountryInfo("MM", "Myanmar", "+95", "Asia/Yangon", -390),
        CountryInfo("LK", "Sri Lanka", "+94", "Asia/Colombo", -330),
        CountryInfo("AF", "Afghanistan", "+93", "Asia/Kabul", -270),
        CountryInfo("PK", "Pakistan", "+92", "Asia/Karachi", -300),
        CountryInfo("IN", "India", "+91", "Asia/Kolkata", -330),
        CountryInfo("TR", "Turkey", "+90", "Europe/Istanbul", -180),
        CountryInfo("CN", "China", "+86", "Asia/Shanghai", -480),
        CountryInfo("VN", "Vietnam", "+84", "Asia/Ho_Chi_Minh", -420),
        CountryInfo("KR", "South Korea", "+82", "Asia/Seoul", -540),
        CountryInfo("JP", "Japan", "+81", "Asia/Tokyo", -540),
        CountryInfo("TH", "Thailand", "+66", "Asia/Bangkok", -420),
        CountryInfo("SG", "Singapore", "+65", "Asia/Singapore", -480),
        CountryInfo("NZ", "New Zealand", "+64", "Pacific/Auckland", -780),
        CountryInfo("PH", "Philippines", "+63", "Asia/Manila", -480),
        CountryInfo("ID", "Indonesia", "+62", "Asia/Jakarta", -420),
        CountryInfo("AU", "Australia", "+61", "Australia/Sydney", -660),
        CountryInfo("MY", "Malaysia", "+60", "Asia/Kuala_Lumpur", -480),
        CountryInfo("VE", "Venezuela", "+58", "America/Caracas", 240),
        CountryInfo("CO", "Colombia", "+57", "America/Bogota", 300),
        CountryInfo("CL", "Chile", "+56", "America/Santiago", 180),
        CountryInfo("BR", "Brazil", "+55", "America/Sao_Paulo", 180),
        CountryInfo("AR", "Argentina", "+54", "America/Argentina/Buenos_Aires", 180),
        CountryInfo("MX", "Mexico", "+52", "America/Mexico_City", 360),
        CountryInfo("PE", "Peru", "+51", "America/Lima", 300),
        CountryInfo("DE", "Germany", "+49", "Europe/Berlin", -60),
        CountryInfo("PL", "Poland", "+48", "Europe/Warsaw", -60),
        CountryInfo("NO", "Norway", "+47", "Europe/Oslo", -60),
        CountryInfo("SE", "Sweden", "+46", "Europe/Stockholm", -60),
        CountryInfo("DK", "Denmark", "+45", "Europe/Copenhagen", -60),
        CountryInfo("GB", "United Kingdom", "+44", "Europe/London", 0),
        CountryInfo("AT", "Austria", "+43", "Europe/Vienna", -60),
        CountryInfo("CH", "Switzerland", "+41", "Europe/Zurich", -60),
        CountryInfo("RO", "Romania", "+40", "Europe/Bucharest", -120),
        CountryInfo("IT", "Italy", "+39", "Europe/Rome", -60),
        CountryInfo("HU", "Hungary", "+36", "Europe/Budapest", -60),
        CountryInfo("ES", "Spain", "+34", "Europe/Madrid", -60),
        CountryInfo("FR", "France", "+33", "Europe/Paris", -60),
        CountryInfo("BE", "Belgium", "+32", "Europe/Brussels", -60),
        CountryInfo("NL", "Netherlands", "+31", "Europe/Amsterdam", -60),
        CountryInfo("GR", "Greece", "+30", "Europe/Athens", -120),
        CountryInfo("ZA", "South Africa", "+27", "Africa/Johannesburg", -120),
        CountryInfo("EG", "Egypt", "+20", "Africa/Cairo", -120),
        CountryInfo("RU", "Russia", "+7", "Europe/Moscow", -180),
        CountryInfo("US", "United States", "+1", "America/New_York", 300)
    )

    private val countriesByCode: Map<String, CountryInfo> =
        countriesByPrefix.associateBy { it.code.uppercase(Locale.US) } + mapOf(
            "UK" to CountryInfo("GB", "United Kingdom", "+44", "Europe/London", 0),
            "CA" to CountryInfo("CA", "Canada", "+1", "America/Toronto", 300)
        )

    private val countriesByName: Map<String, CountryInfo> =
        countriesByPrefix.associateBy { it.name.lowercase(Locale.US) } + mapOf(
            "usa" to CountryInfo("US", "United States", "+1", "America/New_York", 300),
            "america" to CountryInfo("US", "United States", "+1", "America/New_York", 300),
            "united states of america" to CountryInfo("US", "United States", "+1", "America/New_York", 300),
            "uk" to CountryInfo("GB", "United Kingdom", "+44", "Europe/London", 0),
            "england" to CountryInfo("GB", "United Kingdom", "+44", "Europe/London", 0),
            "britain" to CountryInfo("GB", "United Kingdom", "+44", "Europe/London", 0),
            "uae" to CountryInfo("AE", "United Arab Emirates", "+971", "Asia/Dubai", -240),
            "korea" to CountryInfo("KR", "South Korea", "+82", "Asia/Seoul", -540),
            "cote d'ivoire" to CountryInfo("CI", "Ivory Coast", "+225", "Africa/Abidjan", 0)
        )

    fun allCountries(): List<CountryInfo> = countriesByPrefix

    fun countryFromPhone(phone: String?): CountryInfo? {
        if (phone.isNullOrBlank()) return null
        val digits = phone.filter { it.isDigit() }
        if (digits.isBlank()) return null
        return countriesByPrefix.firstOrNull { info ->
            digits.startsWith(info.dialCode.removePrefix("+"))
        } ?: CountryInfo("US", "United States", "+1", "America/New_York", 300)
    }

    fun countryFromCode(code: String?): CountryInfo? {
        val clean = code?.trim()?.uppercase(Locale.US).orEmpty()
        if (clean.isBlank()) return null
        return countriesByCode[clean] ?: run {
            if (clean.length == 2 && clean.all { it.isLetter() }) {
                val name = Locale("", clean).getDisplayCountry(Locale.ENGLISH).ifBlank { clean }
                CountryInfo(clean, name, "", "America/New_York", 300)
            } else {
                null
            }
        }
    }

    fun countryFromLabel(label: String?): CountryInfo? {
        val clean = label?.trim().orEmpty()
        if (clean.isBlank()) return null
        countryFromCode(clean)?.let { return it }
        return countriesByName[clean.lowercase(Locale.US)]
    }
}
