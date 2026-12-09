package com.cracked.app

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** Universities, colleges and institutes in Bangladesh, written as "Full name|short name". */
object Institutions {
    private val RAW = listOf(
        // Public universities
        "University of Dhaka|DU", "Bangladesh University of Engineering and Technology|BUET",
        "University of Rajshahi|RU", "University of Chittagong|CU", "Jahangirnagar University|JU",
        "Islamic University, Kushtia|IU", "Khulna University|KU", "Bangladesh Agricultural University|BAU",
        "Shahjalal University of Science and Technology|SUST", "Jagannath University|JNU",
        "Comilla University|CoU", "Begum Rokeya University, Rangpur|BRUR",
        "Jatiya Kabi Kazi Nazrul Islam University|JKKNIU", "Patuakhali Science and Technology University|PSTU",
        "Dhaka University of Engineering and Technology, Gazipur|DUET",
        "Chittagong University of Engineering and Technology|CUET",
        "Khulna University of Engineering and Technology|KUET",
        "Rajshahi University of Engineering and Technology|RUET",
        "Bangabandhu Sheikh Mujibur Rahman Agricultural University|BSMRAU",
        "Hajee Mohammad Danesh Science and Technology University|HSTU",
        "Mawlana Bhashani Science and Technology University|MBSTU",
        "Sher-e-Bangla Agricultural University|SAU", "Chittagong Veterinary and Animal Sciences University|CVASU",
        "Sylhet Agricultural University|SAU Sylhet", "Bangladesh University of Professionals|BUP",
        "Bangladesh University of Textiles|BUTEX", "Jashore University of Science and Technology|JUST",
        "Pabna University of Science and Technology|PUST", "Noakhali Science and Technology University|NSTU",
        "Bangabandhu Sheikh Mujib Medical University|BSMMU", "University of Barishal|BU",
        "Bangladesh Open University|BOU", "National University, Bangladesh|NU",
        "Islamic Arabic University|IAU", "Rangamati Science and Technology University|RMSTU",
        "Bangabandhu Sheikh Mujibur Rahman Science and Technology University, Gopalganj|BSMRSTU",
        "Bangabandhu Sheikh Mujibur Rahman Maritime University|BSMRMU",
        "Bangamata Sheikh Fojilatunnesa Mujib Science and Technology University|BSFMSTU",
        "Chittagong Medical University|CMU", "Rajshahi Medical University|RMU",
        "Khulna Agricultural University|KAU", "Bangladesh Army University of Engineering and Technology|BAUET",
        "Military Institute of Science and Technology|MIST", "Bangladesh Army University of Science and Technology|BAUST",
        // Private universities
        "North South University|NSU", "BRAC University|BRACU", "Independent University, Bangladesh|IUB",
        "American International University-Bangladesh|AIUB", "East West University|EWU",
        "Ahsanullah University of Science and Technology|AUST", "United International University|UIU",
        "Daffodil International University|DIU", "University of Liberal Arts Bangladesh|ULAB",
        "Stamford University Bangladesh|SUB", "Southeast University|SEU", "Dhaka International University|DIU Dhaka",
        "Eastern University|EU", "Northern University Bangladesh|NUB", "Bangladesh University|BU Dhaka",
        "University of Asia Pacific|UAP", "Green University of Bangladesh|GUB", "Uttara University|UU",
        "Prime University|PU", "Primeasia University|PAU", "Atish Dipankar University of Science and Technology|ADUST",
        "Manarat International University|MIU", "Metropolitan University, Sylhet|MU", "Leading University, Sylhet|LU",
        "Sylhet International University|SIU", "Shanto-Mariam University of Creative Technology|SMUCT",
        "Canadian University of Bangladesh|CUB", "Victoria University of Bangladesh|VUB",
        "World University of Bangladesh|WUB", "Presidency University|PRES", "Premier University, Chittagong|PUC",
        "International Islamic University Chittagong|IIUC", "Chittagong Independent University|CIU",
        "Southern University Bangladesh|SUB Chittagong", "BGC Trust University Bangladesh|BGCTUB",
        "University of Information Technology and Sciences|UITS", "State University of Bangladesh|SUB State",
        "Bangladesh University of Business and Technology|BUBT", "Sonargaon University|SU",
        "Gono Bishwabidyalay|GB", "Fareast International University|FIU", "City University|CITY",
        "Varendra University|VU", "Pundra University of Science and Technology|PUSC",
        "North Bengal International University|NBIU", "Khwaja Yunus Ali University|KYAU",
        "Britannia University|BU Comilla", "Z. H. Sikder University of Science and Technology|ZHSUST",
        "Exim Bank Agricultural University Bangladesh|EBAUB", "Hamdard University Bangladesh|HUB",
        "International University of Business Agriculture and Technology|IUBAT",
        "Asian University of Bangladesh|AUB", "Bangladesh Islami University|BIU", "Ranada Prasad Shaha University|RPSU",
        "University of Development Alternative|UODA", "German University Bangladesh|GUB German",
        "Notre Dame University Bangladesh|NDUB", "Royal University of Dhaka|RUD", "Central Women's University|CWU",
        "Daffodil Institute of IT|DIIT", "Port City International University|PCIU",
        "Chittagong University of Engineering and Technology Residential|CUET R",
        "Rajshahi Science and Technology University|RSTU", "Feni University|FU", "Cox's Bazar International University|CBIU",
        "Anwer Khan Modern University|AKMU", "Bangladesh Army International University of Science and Technology|BAIUST",
        "University of Global Village|UGV", "IBAIS University|IBAIS", "Tagore University of Creative Technology|TUCT",
        "Ishakha International University|IIU", "Jatiya Kabi Kazi Nazrul Islam University Trishal|JKKNIU T",
        // Colleges
        "Notre Dame College, Dhaka|NDC", "Dhaka College|DC", "Dhaka City College|DCC",
        "Government Titumir College|GTC", "Eden Mohila College|EMC", "Rajuk Uttara Model College|RUMC",
        "Holy Cross College, Dhaka|HCC", "Viqarunnisa Noon College|VNC", "Adamjee Cantonment College|ACC",
        "Ideal College, Dhaka|IC", "Dhaka Commerce College|DCC Commerce", "Chittagong College|CC",
        "Government Hazi Mohammad Mohsin College|HMM", "Rajshahi College|RC", "Murari Chand College, Sylhet|MC College",
        "Government Brajalal College|BL College", "Khulna Public College|KPC", "Barisal Cadet College|BCC",
        "Government Science College, Dhaka|GSC", "Bangladesh Madrasah College|BMC",
        // Medical colleges
        "Dhaka Medical College|DMC", "Sir Salimullah Medical College|SSMC", "Mymensingh Medical College|MMC",
        "Chittagong Medical College|CMC", "Rajshahi Medical College|RMC", "M A G Osmani Medical College, Sylhet|MAGOMC",
        "Khulna Medical College|KMC", "Shaheed Suhrawardy Medical College|ShSMC",
        // Polytechnic and technical institutes
        "Dhaka Polytechnic Institute|DPI", "Chittagong Polytechnic Institute|CPI", "Mymensingh Polytechnic Institute|MPI",
        "Bangladesh Institute of Technology|BIT", "Institute of Science and Technology, Dhaka|IST",
        "Bangladesh Institute of Management|BIM", "Institute of Business Administration, University of Dhaka|IBA",
        "Institute of Information Technology, Jahangirnagar University|IIT JU"
    )

    class Entry(val name: String, val short: String) {
        val key: String = norm(name)
    }

    val ALL: List<Entry> = RAW.map {
        val parts = it.split("|")
        Entry(parts[0], parts.getOrElse(1) { "" })
    }

    private fun norm(s: String): String =
        s.lowercase().replace(Regex("[^a-z0-9 ]"), " ").replace(Regex("\\s+"), " ").trim()

    /** Matching institutions for what has been typed so far, best matches first. */
    fun search(typed: String, limit: Int = 6): List<Entry> {
        val q = norm(typed)
        if (q.isEmpty()) return emptyList()
        if (ALL.any { it.name.equals(typed.trim(), ignoreCase = true) }) return emptyList()
        val scored = ArrayList<Pair<Int, Entry>>()
        for (e in ALL) {
            val shortKey = norm(e.short)
            val score = when {
                shortKey == q -> 0
                e.key.startsWith(q) -> 1
                shortKey.startsWith(q) -> 2
                e.key.split(" ").any { it.startsWith(q) } -> 3
                e.key.contains(q) -> 4
                else -> -1
            }
            if (score >= 0) scored.add(Pair(score, e))
        }
        return scored.sortedWith(compareBy({ it.first }, { it.second.name.length })).take(limit).map { it.second }
    }
}

/** A text field that suggests Bangladeshi institutions while you type. You can still type any other name. */
@Composable
fun InstitutionField(
    value: String,
    onChange: (String) -> Unit,
    label: String = "institution",
    hint: String = "Start typing, e.g. East West"
) {
    val p = LocalPalette.current
    var showList by remember { mutableStateOf(false) }
    val matches = remember(value) { Institutions.search(value) }
    Column {
        BrutalField(value, { showList = true; onChange(it) }, label = label, hint = hint, singleLine = true)
        if (showList && matches.isNotEmpty()) {
            val shape = RoundedCornerShape(10.dp)
            Column(
                Modifier
                    .padding(top = 6.dp)
                    .fillMaxWidth()
                    .background(p.surface, shape)
                    .border(3.dp, p.fg, shape)
            ) {
                matches.forEach { e ->
                    Column(
                        Modifier
                            .fillMaxWidth()
                            .clickable {
                                Feedback.click()
                                onChange(e.name)
                                showList = false
                            }
                            .padding(horizontal = 12.dp, vertical = 10.dp)
                    ) {
                        BText(e.name, 14.sp, FontWeight.Bold)
                        if (e.short.isNotEmpty()) BText(e.short, 11.sp, FontWeight.Normal, color = p.dim)
                    }
                }
            }
        }
    }
}
