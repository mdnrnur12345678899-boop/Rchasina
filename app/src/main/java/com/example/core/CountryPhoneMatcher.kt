package com.example.core

data class CountryInfo(
    val code: String,
    val name: String,
    val dialCode: String
)

object CountryPhoneMatcher {

    fun countryFromPhone(phone: String?): CountryInfo? {
        if (phone.isNullOrBlank()) return null
        val digits = phone.filter { it.isDigit() }
        if (digits.isBlank()) return null
        return when {
            digits.startsWith("880") -> CountryInfo("BD", "Bangladesh", "+880")
            digits.startsWith("91") -> CountryInfo("IN", "India", "+91")
            digits.startsWith("1") -> CountryInfo("US", "United States", "+1")
            digits.startsWith("44") -> CountryInfo("GB", "United Kingdom", "+44")
            digits.startsWith("62") -> CountryInfo("ID", "Indonesia", "+62")
            digits.startsWith("63") -> CountryInfo("PH", "Philippines", "+63")
            digits.startsWith("84") -> CountryInfo("VN", "Vietnam", "+84")
            digits.startsWith("234") -> CountryInfo("NG", "Nigeria", "+234")
            digits.startsWith("92") -> CountryInfo("PK", "Pakistan", "+92")
            digits.startsWith("254") -> CountryInfo("KE", "Kenya", "+254")
            digits.startsWith("55") -> CountryInfo("BR", "Brazil", "+55")
            digits.startsWith("20") -> CountryInfo("EG", "Egypt", "+20")
            digits.startsWith("212") -> CountryInfo("MA", "Morocco", "+212")
            digits.startsWith("213") -> CountryInfo("DZ", "Algeria", "+213")
            digits.startsWith("216") -> CountryInfo("TN", "Tunisia", "+216")
            digits.startsWith("27") -> CountryInfo("ZA", "South Africa", "+27")
            digits.startsWith("33") -> CountryInfo("FR", "France", "+33")
            digits.startsWith("49") -> CountryInfo("DE", "Germany", "+49")
            digits.startsWith("39") -> CountryInfo("IT", "Italy", "+39")
            digits.startsWith("34") -> CountryInfo("ES", "Spain", "+34")
            digits.startsWith("7") -> CountryInfo("RU", "Russia", "+7")
            digits.startsWith("81") -> CountryInfo("JP", "Japan", "+81")
            digits.startsWith("82") -> CountryInfo("KR", "South Korea", "+82")
            digits.startsWith("90") -> CountryInfo("TR", "Turkey", "+90")
            digits.startsWith("966") -> CountryInfo("SA", "Saudi Arabia", "+966")
            digits.startsWith("971") -> CountryInfo("AE", "United Arab Emirates", "+971")
            digits.startsWith("60") -> CountryInfo("MY", "Malaysia", "+60")
            digits.startsWith("66") -> CountryInfo("TH", "Thailand", "+66")
            digits.startsWith("977") -> CountryInfo("NP", "Nepal", "+977")
            digits.startsWith("94") -> CountryInfo("LK", "Sri Lanka", "+94")
            digits.startsWith("52") -> CountryInfo("MX", "Mexico", "+52")
            digits.startsWith("57") -> CountryInfo("CO", "Colombia", "+57")
            digits.startsWith("54") -> CountryInfo("AR", "Argentina", "+54")
            digits.startsWith("56") -> CountryInfo("CL", "Chile", "+56")
            digits.startsWith("51") -> CountryInfo("PE", "Peru", "+51")
            digits.startsWith("48") -> CountryInfo("PL", "Poland", "+48")
            digits.startsWith("40") -> CountryInfo("RO", "Romania", "+40")
            digits.startsWith("380") -> CountryInfo("UA", "Ukraine", "+380")
            digits.startsWith("998") -> CountryInfo("UZ", "Uzbekistan", "+998")
            else -> CountryInfo("US", "United States", "+1")
        }
    }
}
