package com.cracked.app

/**
 * Interface language. English is the default. When Bangla is chosen, every label that has an entry
 * below is shown in Bangla; anything without an entry stays in English, so nothing breaks.
 * Course lessons and programming terms deliberately stay in English.
 */
object Tr {
    fun hasBengali(s: String): Boolean = s.any { it in 'ঀ'..'৿' }

    fun t(s: String): String {
        if (AppState.lang != "bn" || s.isEmpty()) return s
        val key = s.trim().lowercase()
        BN[key]?.let { return it }
        BN_EXTRA[key]?.let { return it }
        for ((rule, template) in BN_RULES) {
            if (rule.matches(s.trim())) return rule.replace(s.trim(), template)
        }
        return s
    }

    private val BN: Map<String, String> = mapOf(
        // dock and home
        "code" to "কোড", "student" to "শিক্ষার্থী", "settings" to "সেটিংস",
        "learn" to "শিখুন", "compiler" to "কম্পাইলার", "daily quiz" to "দৈনিক কুইজ",
        "certificates" to "সার্টিফিকেট", "handwriting" to "হাতের লেখা", "cover page" to "কভার পেজ",
        "my syllabus" to "আমার সিলেবাস", "points" to "পয়েন্ট", "streak" to "স্ট্রিক", "certs" to "সার্টিফিকেট",
        "pick a language." to "একটি ভাষা বেছে নিন।",
        "assignments in human handwriting" to "অ্যাসাইনমেন্ট মানুষের হাতের লেখায়",
        "cover page with your institution logo" to "প্রতিষ্ঠানের লোগোসহ কভার পেজ",
        "pick only your course topics. easy lessons + certificate" to "শুধু নিজের সিলেবাসের টপিক বেছে নিন। সহজ পাঠ ও সার্টিফিকেট",
        "terminal for 11 languages" to "১১টি ভাষার জন্য টার্মিনাল",
        // courses and exams
        "topic problems" to "টপিক সমস্যা", "final exam" to "চূড়ান্ত পরীক্ষা", "take the exam" to "পরীক্ষা দিন",
        "start exam" to "পরীক্ষা শুরু করুন", "exam locked" to "পরীক্ষা বন্ধ", "mark complete" to "সম্পন্ন করুন",
        "complete + try problems" to "সম্পন্ন করে সমস্যা সমাধান করুন", "in plain words" to "সহজ কথায়",
        "passed" to "উত্তীর্ণ", "not yet" to "এখনও নয়", "back" to "পিছনে", "back to course" to "কোর্সে ফিরুন",
        "view certificate" to "সার্টিফিকেট দেখুন", "none yet." to "এখনও কিছু নেই।",
        "next" to "পরের", "check" to "যাচাই করুন", "submit" to "জমা দিন",
        // compiler
        "run" to "চালান", "running..." to "চলছে...", "press run to start." to "শুরু করতে RUN চাপুন।",
        "enter" to "এন্টার", "preview" to "প্রিভিউ", "open in external browser" to "ব্রাউজারে খুলুন",
        // profile and settings
        "profile" to "প্রোফাইল", "profile picture" to "প্রোফাইল ছবি", "upload photo" to "ছবি আপলোড করুন",
        "remove" to "সরান", "name" to "নাম", "email" to "ইমেইল", "save profile" to "প্রোফাইল সংরক্ষণ করুন",
        "colour theme" to "রঙের থিম", "daily quiz alert" to "দৈনিক কুইজ অ্যালার্ট", "on" to "চালু", "off" to "বন্ধ",
        "ai service" to "এআই সার্ভিস", "open ai service" to "এআই সার্ভিস খুলুন",
        "compiler server" to "কম্পাইলার সার্ভার", "save compiler settings" to "কম্পাইলার সেটিংস সংরক্ষণ করুন",
        "app updates" to "অ্যাপ আপডেট", "check for updates" to "আপডেট দেখুন", "history" to "ইতিহাস",
        "delete history" to "ইতিহাস মুছুন", "yes, delete" to "হ্যাঁ, মুছুন", "cancel" to "বাতিল",
        "language" to "ভাষা", "installed version" to "ইনস্টল করা সংস্করণ",
        "phone" to "ফোন", "institution" to "প্রতিষ্ঠান", "department" to "বিভাগ", "student id" to "শিক্ষার্থী আইডি",
        "location" to "ঠিকানা", "about me" to "আমার সম্পর্কে", "optional details" to "ঐচ্ছিক তথ্য",
        "my profile" to "আমার প্রোফাইল", "save" to "সংরক্ষণ করুন",
        // ai service
        "provider" to "প্রোভাইডার", "model" to "মডেল", "api key" to "এপিআই কী", "get a key" to "কী সংগ্রহ করুন",
        "test connection" to "সংযোগ পরীক্ষা", "save and use this service" to "সংরক্ষণ করে ব্যবহার করুন",
        // student tools
        "generate" to "তৈরি করুন", "generate cover page" to "কভার পেজ তৈরি করুন",
        "save to downloads" to "ডাউনলোডে সংরক্ষণ করুন", "share" to "শেয়ার করুন", "result" to "ফলাফল",
        "format" to "ফরম্যাট", "logo" to "লোগো", "date" to "তারিখ", "solve with ai" to "এআই দিয়ে সমাধান",
        "write my text" to "আমার লেখা লিখুন", "pick my own logo" to "নিজের লোগো বেছে নিন",
        "new syllabus" to "নতুন সিলেবাস", "create my course" to "আমার কোর্স তৈরি করুন",
        "your syllabi" to "আপনার সিলেবাস", "remove this syllabus" to "এই সিলেবাস সরান",
        "all" to "সব", "basic only" to "শুধু বেসিক", "clear" to "মুছুন"
    )
}
