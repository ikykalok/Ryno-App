package com.ikykalok.RynoMusic.echomusic

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import androidx.work.CoroutineWorker
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import com.ikykalok.RynoMusic.MainActivity
import com.ikykalok.RynoMusic.R
import java.time.Duration
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.util.Locale
import java.util.concurrent.TimeUnit
import timber.log.Timber

/**
 * Battery-friendly daily WorkManager + startup notification engine for 2026–2027 Indian festivals
 * and important national/international days.
 */
class FestiveNotificationWorker(
  appContext: Context,
  workerParams: WorkerParameters,
) : CoroutineWorker(appContext, workerParams) {

  override suspend fun doWork(): Result {
    checkAndShowForDate(applicationContext, LocalDate.now())
    return Result.success()
  }

  companion object {
    const val CHANNEL_ID = "festivals_and_greetings"
    const val CHANNEL_NAME = "Festivals & Greetings"
    private const val WORK_NAME = "ryno_festive_daily_check"
    private const val PREFS_NAME = "ryno_festive_notifications"
    private const val KEY_NOTIFIED_DATES = "notified_dates"

    private val lock = Any()

    enum class OccasionTone {
      FESTIVE,
      OBSERVANCE,
      SOLEMN,
    }

    data class FestiveOccasion(
      val name: String,
      val tone: OccasionTone,
      val title: String,
      val message: String,
    )

    data class BuiltNotification(
      val dateKey: String,
      val title: String,
      val summary: String,
      val expandedBody: String,
      val isSolemn: Boolean,
      val occasions: List<FestiveOccasion>,
    )

    private fun festive(name: String, title: String, message: String) =
      FestiveOccasion(name = name, tone = OccasionTone.FESTIVE, title = title, message = message)

    private fun observance(name: String, title: String, message: String) =
      FestiveOccasion(name = name, tone = OccasionTone.OBSERVANCE, title = title, message = message)

    private fun solemn(name: String, title: String, message: String) =
      FestiveOccasion(name = name, tone = OccasionTone.SOLEMN, title = title, message = message)

    internal val SCHEDULE: Map<String, List<FestiveOccasion>> =
      linkedMapOf(
        // 2026
        "2026-12-25" to
          listOf(
            festive(
              "Christmas Day",
              "Merry Christmas! \uD83C\uDF84",
              "Wishing you peace, warmth, and joyful music this Christmas from Ryno Music.",
            ),
          ),
        "2026-12-31" to
          listOf(
            festive(
              "New Year's Eve",
              "Happy New Year's Eve! \uD83C\uDF86",
              "Turn up your favorite soundtrack and welcome 2027 with Ryno Music.",
            ),
          ),

        // JANUARY 2027
        "2027-01-01" to
          listOf(
            festive(
              "New Year's Day",
              "Happy New Year 2027! \uD83C\uDF89",
              "Wishing you a year filled with fresh rhythms and unforgettable moments with Ryno Music.",
            ),
          ),
        "2027-01-09" to
          listOf(
            observance(
              "Pravasi Bharatiya Divas",
              "Pravasi Bharatiya Divas \uD83C\uDDEE\uD83C\uDDF3",
              "Celebrating the global Indian community and their enduring bond with India.",
            ),
          ),
        "2027-01-12" to
          listOf(
            observance(
              "National Youth Day",
              "National Youth Day \u2728",
              "Celebrating Swami Vivekananda's timeless vision, courage, and youthful spirit.",
            ),
          ),
        "2027-01-13" to
          listOf(
            festive(
              "Lohri",
              "Happy Lohri! \uD83D\uDD25",
              "May the warmth of the bonfire bring joy, prosperity, and great music to your home.",
            ),
          ),
        "2027-01-14" to
          listOf(
            festive(
              "Makar Sankranti",
              "Happy Makar Sankranti! \u2600\uFE0F",
              "Wishing you bright skies, sweetness, and soaring melodies this Sankranti.",
            ),
          ),
        "2027-01-15" to
          listOf(
            festive(
              "Pongal",
              "Happy Pongal! \uD83C\uDF3E",
              "May this harvest season fill your home with abundance and happiness.",
            ),
            observance(
              "Indian Army Day",
              "Indian Army Day \uD83C\uDDEE\uD83C\uDDF3",
              "Saluting the courage, dedication, and selfless service of the Indian Army.",
            ),
          ),
        "2027-01-23" to
          listOf(
            observance(
              "Parakram Diwas",
              "Parakram Diwas \uD83C\uDDEE\uD83C\uDDF3",
              "Honoring Netaji Subhas Chandra Bose's fearless leadership and legacy of courage.",
            ),
          ),
        "2027-01-24" to
          listOf(
            observance(
              "National Girl Child Day",
              "National Girl Child Day \uD83C\uDF38",
              "Empowering every girl to dream, learn, and shine brightly.",
            ),
          ),
        "2027-01-25" to
          listOf(
            observance(
              "National Voters' Day",
              "National Voters' Day",
              "Celebrating every citizen's voice in shaping India's democracy.",
            ),
            observance(
              "National Tourism Day",
              "National Tourism Day",
              "Exploring the vibrant culture, heritage, and natural wonders across India.",
            ),
          ),
        "2027-01-26" to
          listOf(
            festive(
              "Republic Day",
              "Happy Republic Day! \uD83C\uDDEE\uD83C\uDDF3",
              "Celebrating unity, pride, and the spirit of the Indian Constitution with Ryno Music.",
            ),
          ),
        "2027-01-30" to
          listOf(
            solemn(
              "Martyrs' Day",
              "Martyrs' Day \u2014 Remembering Our Heroes",
              "Paying humble tribute to Mahatma Gandhi and all martyrs who sacrificed for India's freedom.",
            ),
          ),

        // FEBRUARY 2027
        "2027-02-11" to
          listOf(
            festive(
              "Basant Panchami",
              "Happy Basant Panchami! \uD83C\uDFB5",
              "Welcoming spring and celebrating wisdom, art, and music on Saraswati Puja.",
            ),
          ),
        "2027-02-13" to
          listOf(
            observance(
              "National Women's Day",
              "National Women's Day \uD83C\uDF3A",
              "Remembering Sarojini Naidu and celebrating the strength and grace of women across India.",
            ),
          ),
        "2027-02-19" to
          listOf(
            observance(
              "Chhatrapati Shivaji Maharaj Jayanti",
              "Chhatrapati Shivaji Maharaj Jayanti",
              "Honoring the valor, wisdom, and visionary legacy of Chhatrapati Shivaji Maharaj.",
            ),
          ),
        "2027-02-28" to
          listOf(
            observance(
              "National Science Day",
              "National Science Day \uD83D\uDD2C",
              "Celebrating curiosity, innovation, and Sir C.V. Raman's landmark discovery.",
            ),
          ),

        // MARCH 2027
        "2027-03-06" to
          listOf(
            festive(
              "Maha Shivratri",
              "Happy Maha Shivratri! \uD83D\uDD49\uFE0F",
              "Wishing you peace, inner strength, and serene devotional melodies.",
            ),
          ),
        "2027-03-08" to
          listOf(
            observance(
              "International Women's Day",
              "Happy International Women's Day! \uD83D\uDC9C",
              "Celebrating women's achievements, resilience, and inspiring voices everywhere.",
            ),
          ),
        "2027-03-10" to
          listOf(
            festive(
              "Eid-ul-Fitr",
              "Eid Mubarak! \uD83C\uDF19",
              "Wishing you peace, gratitude, and joyful celebrations on Eid-ul-Fitr.",
            ),
          ),
        "2027-03-21" to
          listOf(
            festive(
              "Holika Dahan",
              "Happy Holika Dahan! \uD83D\uDD25",
              "May the sacred bonfire burn away negativity and welcome light and joy.",
            ),
          ),
        "2027-03-22" to
          listOf(
            festive(
              "Holi",
              "Happy Holi! \uD83C\uDFA8",
              "Wishing you a vibrant festival of colors, happiness, and uplifting beats.",
            ),
          ),
        "2027-03-23" to
          listOf(
            solemn(
              "Shaheed Diwas",
              "Shaheed Diwas \u2014 Remembering Our Martyrs",
              "Remembering Bhagat Singh, Shivaram Rajguru, and Sukhdev Thapar with deep respect.",
            ),
          ),
        "2027-03-26" to
          listOf(
            solemn(
              "Good Friday",
              "Good Friday \u2014 Day of Reflection",
              "Wishing you a peaceful and reflective Good Friday.",
            ),
          ),
        "2027-03-28" to
          listOf(
            festive(
              "Easter Sunday",
              "Happy Easter! \u2728",
              "Wishing you hope, renewal, and bright moments with family and friends.",
            ),
          ),

        // APRIL 2027
        "2027-04-07" to
          listOf(
            festive(
              "Ugadi / Gudi Padwa",
              "Happy Ugadi & Gudi Padwa! \uD83C\uDF3F",
              "Wishing you new beginnings, joy, and prosperity this festive new year.",
            ),
          ),
        "2027-04-13" to
          listOf(
            solemn(
              "Jallianwala Bagh Remembrance Day",
              "Jallianwala Bagh Remembrance Day",
              "Paying solemn tribute to the innocent lives lost at Jallianwala Bagh in 1919.",
            ),
          ),
        "2027-04-14" to
          listOf(
            observance(
              "Ambedkar Jayanti",
              "Ambedkar Jayanti",
              "Honoring Dr. B.R. Ambedkar's enduring legacy of equality, justice, and education.",
            ),
            festive(
              "Baisakhi",
              "Happy Baisakhi!",
              "Wishing you a joyful harvest season filled with music and abundance.",
            ),
            festive(
              "Tamil New Year",
              "Puthandu Vazthukal! (Tamil New Year)",
              "Wishing you happiness, good health, and prosperity in the Tamil New Year.",
            ),
          ),
        "2027-04-15" to
          listOf(
            festive(
              "Ram Navami",
              "Happy Ram Navami!",
              "Wishing you peace, harmony, and blessings on the auspicious occasion of Ram Navami.",
            ),
            festive(
              "Vishu",
              "Vishu Ashamsakal!",
              "May Vishu bring golden hopes, prosperity, and joy to your home.",
            ),
            festive(
              "Bengali New Year",
              "Shubho Noboborsho! (Bengali New Year)",
              "Wishing you a bright, musical, and prosperous Pohela Boishakh.",
            ),
          ),
        "2027-04-19" to
          listOf(
            festive(
              "Mahavir Jayanti",
              "Happy Mahavir Jayanti! \uD83D\uDD4A\uFE0F",
              "Remembering Lord Mahavira's message of peace, compassion, and non-violence.",
            ),
          ),
        "2027-04-20" to
          listOf(
            festive(
              "Hanuman Jayanti",
              "Happy Hanuman Jayanti! \uD83D\uDE4F",
              "Wishing you strength, devotion, and courage on Hanuman Jayanti.",
            ),
          ),
        "2027-04-21" to
          listOf(
            observance(
              "National Civil Services Day",
              "National Civil Services Day",
              "Appreciating public servants dedicated to building and serving India.",
            ),
          ),
        "2027-04-24" to
          listOf(
            observance(
              "National Panchayati Raj Day",
              "National Panchayati Raj Day",
              "Celebrating grassroots democracy and strengthened local communities across India.",
            ),
          ),

        // MAY 2027
        "2027-05-01" to
          listOf(
            observance(
              "Labour Day",
              "International Labour Day",
              "Honoring the hard work, dignity, and dedication of workers everywhere.",
            ),
          ),
        "2027-05-09" to
          listOf(
            festive(
              "Mother's Day",
              "Happy Mother's Day!",
              "Celebrating every mother's endless love, care, and warmth.",
            ),
            observance(
              "Rabindranath Tagore Jayanti",
              "Rabindranath Tagore Jayanti",
              "Remembering Gurudev Rabindranath Tagore's timeless poetry, music, and humanism.",
            ),
            festive(
              "Akshaya Tritiya",
              "Happy Akshaya Tritiya!",
              "Wishing you lasting prosperity, peace, and fortunate beginnings.",
            ),
          ),
        "2027-05-11" to
          listOf(
            observance(
              "National Technology Day",
              "National Technology Day \u26A1",
              "Celebrating Indian scientific breakthroughs, engineering, and digital innovation.",
            ),
          ),
        "2027-05-17" to
          listOf(
            festive(
              "Eid-ul-Adha / Bakrid",
              "Eid-ul-Adha Mubarak! \uD83C\uDF19",
              "Wishing you peace, sacrifice, generosity, and warm gatherings on Bakrid.",
            ),
          ),
        "2027-05-20" to
          listOf(
            festive(
              "Buddha Purnima",
              "Happy Buddha Purnima! \u2638\uFE0F",
              "May the teachings of Lord Buddha guide us toward compassion and calm.",
            ),
          ),
        "2027-05-21" to
          listOf(
            solemn(
              "National Anti-Terrorism Day",
              "National Anti-Terrorism Day",
              "Standing united for peace, harmony, and humanity on this solemn day of remembrance.",
            ),
          ),

        // JUNE 2027
        "2027-06-05" to
          listOf(
            observance(
              "World Environment Day",
              "World Environment Day \uD83C\uDF31",
              "Protecting our planet for cleaner skies, greener forests, and brighter tomorrows.",
            ),
          ),
        "2027-06-14" to
          listOf(
            observance(
              "World Blood Donor Day",
              "World Blood Donor Day \u2764\uFE0F",
              "Thanking voluntary blood donors whose generosity saves lives every single day.",
            ),
          ),
        "2027-06-16" to
          listOf(
            solemn(
              "Muharram",
              "Muharram \u2014 Day of Reflection",
              "Observing Muharram with solemn respect, remembrance, and prayers for peace.",
            ),
          ),
        "2027-06-20" to
          listOf(
            festive(
              "Father's Day",
              "Happy Father's Day! \uD83D\uDC99",
              "Celebrating every father's guidance, strength, and quiet support.",
            ),
          ),
        "2027-06-21" to
          listOf(
            observance(
              "International Yoga Day",
              "International Yoga Day \uD83E\uDDD8",
              "Breathe deep, find balance, and pair mindful movement with calm music.",
            ),
          ),
        "2027-06-29" to
          listOf(
            observance(
              "National Statistics Day",
              "National Statistics Day",
              "Honoring Prof. P.C. Mahalanobis and the role of data in informed progress.",
            ),
          ),

        // JULY 2027
        "2027-07-01" to
          listOf(
            observance(
              "National Doctors' Day",
              "National Doctors' Day \uD83E\uDE7A",
              "Thanking doctors across India for their tireless care, skill, and compassion.",
            ),
          ),
        "2027-07-05" to
          listOf(
            festive(
              "Rath Yatra",
              "Happy Rath Yatra! \uD83D\uDE4F",
              "Wishing you devotion, joy, and Lord Jagannath's blessings on Rath Yatra.",
            ),
          ),
        "2027-07-18" to
          listOf(
            festive(
              "Guru Purnima",
              "Happy Guru Purnima! \uD83D\uDE4F",
              "Expressing gratitude to all teachers and mentors who light the path of knowledge.",
            ),
          ),
        "2027-07-26" to
          listOf(
            solemn(
              "Kargil Vijay Diwas",
              "Kargil Vijay Diwas \u2014 Honoring Our Bravehearts",
              "Remembering the supreme sacrifice and valor of India's Kargil heroes.",
            ),
          ),
        "2027-07-29" to
          listOf(
            observance(
              "International Tiger Day",
              "International Tiger Day \uD83D\uDC2F",
              "Supporting wildlife conservation and protecting India's majestic tigers.",
            ),
          ),

        // AUGUST 2027
        "2027-08-06" to
          listOf(
            festive(
              "Nag Panchami",
              "Happy Nag Panchami! \uD83D\uDE4F",
              "Wishing you harmony with nature and peaceful blessings on Nag Panchami.",
            ),
          ),
        "2027-08-07" to
          listOf(
            observance(
              "National Handloom Day",
              "National Handloom Day \uD83E\uDDF5",
              "Celebrating India's master weavers and rich handloom heritage.",
            ),
          ),
        "2027-08-09" to
          listOf(
            solemn(
              "Quit India Movement Day",
              "Quit India Movement Day \u2014 August Kranti Remembrance",
              "Remembering the courage and unity of those who marched for India's independence.",
            ),
          ),
        "2027-08-12" to
          listOf(
            observance(
              "International Youth Day",
              "International Youth Day \u2728",
              "Celebrating young creators, dreamers, and changemakers shaping tomorrow.",
            ),
          ),
        "2027-08-15" to
          listOf(
            festive(
              "Independence Day",
              "Happy Independence Day! \uD83C\uDDEE\uD83C\uDDF3",
              "Celebrating India's freedom, unity, and spirit with pride and music.",
            ),
            festive(
              "Parsi New Year",
              "Navroz Mubarak! (Parsi New Year)",
              "Wishing you joy, good health, and prosperity on Pateti / Navroz.",
            ),
            observance(
              "Milad-un-Nabi",
              "Eid-e-Milad-un-Nabi",
              "Remembering the message of compassion, peace, and kindness.",
            ),
          ),
        "2027-08-17" to
          listOf(
            festive(
              "Raksha Bandhan",
              "Happy Raksha Bandhan! \uD83E\uDDF6",
              "Celebrating lifelong bonds of love, trust, and family.",
            ),
          ),
        "2027-08-25" to
          listOf(
            festive(
              "Krishna Janmashtami",
              "Happy Krishna Janmashtami! \uD83E\uDE88",
              "May Lord Krishna fill your life with flute melodies, peace, and joy.",
            ),
          ),
        "2027-08-29" to
          listOf(
            observance(
              "National Sports Day",
              "National Sports Day \uD83C\uDFC6",
              "Honoring Major Dhyan Chand and the spirit of Indian sports.",
            ),
          ),

        // SEPTEMBER 2027
        "2027-09-03" to
          listOf(
            festive(
              "Hartalika Teej",
              "Happy Hartalika Teej! \uD83C\uDF38",
              "Wishing you joy, devotion, and heartfelt blessings on Hartalika Teej.",
            ),
          ),
        "2027-09-04" to
          listOf(
            festive(
              "Ganesh Chaturthi",
              "Happy Ganesh Chaturthi! \uD83D\uDE4F",
              "Ganpati Bappa Morya! Wishing you wisdom, prosperity, and joyful rhythms.",
            ),
          ),
        "2027-09-05" to
          listOf(
            observance(
              "Teachers' Day",
              "Happy Teachers' Day! \uD83D\uDCDA",
              "Thanking teachers everywhere for inspiring curiosity and guiding young minds.",
            ),
          ),
        "2027-09-12" to
          listOf(
            festive(
              "Onam",
              "Happy Onam! \uD83C\uDF3C",
              "Wishing you a joyful Thiruvonam filled with warmth, harmony, and abundance.",
            ),
          ),
        "2027-09-14" to
          listOf(
            observance(
              "Hindi Diwas",
              "Hindi Diwas",
              "Celebrating the beauty and rich literary heritage of the Hindi language.",
            ),
            festive(
              "Anant Chaturdashi",
              "Happy Anant Chaturdashi!",
              "Wishing you peace and Lord Ganesha's eternal blessings on Anant Chaturdashi.",
            ),
          ),
        "2027-09-15" to
          listOf(
            observance(
              "Engineers' Day",
              "Happy Engineers' Day! \u2699\uFE0F",
              "Honoring Sir M. Visvesvaraya and celebrating builders and innovators everywhere.",
            ),
          ),
        "2027-09-30" to
          listOf(
            festive(
              "Sharad Navratri Begins",
              "Happy Sharad Navratri! \uD83E\uDE94",
              "Wishing you nine vibrant nights of devotion, garba beats, and celebration.",
            ),
          ),

        // OCTOBER 2027
        "2027-10-02" to
          listOf(
            observance(
              "Gandhi Jayanti",
              "Gandhi Jayanti \uD83D\uDD4A\uFE0F",
              "Remembering Mahatma Gandhi's enduring message of truth, peace, and non-violence.",
            ),
          ),
        "2027-10-08" to
          listOf(
            observance(
              "Indian Air Force Day",
              "Indian Air Force Day \u2708\uFE0F",
              "Saluting the skill, vigilance, and courage of the Indian Air Force.",
            ),
          ),
        "2027-10-09" to
          listOf(
            festive(
              "Dussehra / Vijayadashami",
              "Happy Dussehra! \uD83C\uDFF9",
              "Celebrating the triumph of truth and goodness this Vijayadashami.",
            ),
          ),
        "2027-10-15" to
          listOf(
            observance(
              "Valmiki Jayanti",
              "Valmiki Jayanti",
              "Remembering Maharishi Valmiki and his timeless literary legacy.",
            ),
          ),
        "2027-10-18" to
          listOf(
            festive(
              "Karwa Chauth",
              "Happy Karwa Chauth! \uD83C\uDF19",
              "Wishing you love, togetherness, and moonlit blessings on Karwa Chauth.",
            ),
          ),
        "2027-10-28" to
          listOf(
            festive(
              "Naraka Chaturdashi",
              "Happy Naraka Chaturdashi! \uD83E\uDE94",
              "Wishing you brightness, peace, and festive cheer on Choti Diwali.",
            ),
          ),
        "2027-10-29" to
          listOf(
            festive(
              "Diwali",
              "Happy Diwali! \uD83E\uDE94",
              "May the festival of lights fill your days with warmth, prosperity, and great music.",
            ),
          ),
        "2027-10-30" to
          listOf(
            festive(
              "Govardhan Puja",
              "Happy Govardhan Puja! \uD83D\uDE4F",
              "Wishing you gratitude, abundance, and festive warmth on Govardhan Puja.",
            ),
          ),
        "2027-10-31" to
          listOf(
            festive(
              "Bhai Dooj",
              "Happy Bhai Dooj!",
              "Celebrating the cherished bond between brothers and sisters.",
            ),
            observance(
              "National Unity Day",
              "National Unity Day (Rashtriya Ekta Diwas)",
              "Remembering Sardar Vallabhbhai Patel and celebrating India's unity in diversity.",
            ),
          ),

        // NOVEMBER 2027
        "2027-11-04" to
          listOf(
            festive(
              "Chhath Puja",
              "Happy Chhath Puja! \u2600\uFE0F",
              "Wishing you purity, gratitude, and blessings on Chhath Puja.",
            ),
          ),
        "2027-11-07" to
          listOf(
            solemn(
              "National Cancer Awareness Day",
              "National Cancer Awareness Day",
              "Promoting early detection, compassionate care, and collective hope.",
            ),
          ),
        "2027-11-11" to
          listOf(
            observance(
              "National Education Day",
              "National Education Day \uD83D\uDCD6",
              "Honoring Maulana Abul Kalam Azad and the transformative power of learning.",
            ),
          ),
        "2027-11-14" to
          listOf(
            festive(
              "Children's Day",
              "Happy Children's Day!",
              "Celebrating curiosity, laughter, and the bright dreams of children.",
            ),
            festive(
              "Guru Nanak Jayanti",
              "Happy Gurpurab (Guru Nanak Jayanti)!",
              "May Guru Nanak Dev Ji's teachings inspire kindness, humility, and peace.",
            ),
            observance(
              "World Diabetes Day",
              "World Diabetes Day",
              "Raising awareness for healthier living, prevention, and supportive care.",
            ),
          ),
        "2027-11-19" to
          listOf(
            observance(
              "International Men's Day",
              "International Men's Day",
              "Appreciating men's positive contributions to families and communities.",
            ),
          ),
        "2027-11-26" to
          listOf(
            observance(
              "Constitution Day",
              "Constitution Day (Samvidhan Diwas) \uD83C\uDDEE\uD83C\uDDF3",
              "Honoring the values of justice, liberty, equality, and fraternity in India's Constitution.",
            ),
          ),

        // DECEMBER 2027
        "2027-12-01" to
          listOf(
            solemn(
              "World AIDS Day",
              "World AIDS Day \u2014 Awareness & Solidarity",
              "Standing with empathy, awareness, and support for communities affected by HIV/AIDS.",
            ),
          ),
        "2027-12-04" to
          listOf(
            observance(
              "Indian Navy Day",
              "Indian Navy Day \u2693",
              "Saluting the courage and vigilance of the Indian Navy guarding our seas.",
            ),
          ),
        "2027-12-07" to
          listOf(
            solemn(
              "Armed Forces Flag Day",
              "Armed Forces Flag Day \u2014 Honoring Our Forces",
              "Expressing deep gratitude for the service and sacrifice of India's Armed Forces.",
            ),
          ),
        "2027-12-10" to
          listOf(
            observance(
              "Human Rights Day",
              "Human Rights Day",
              "Upholding dignity, equality, and fundamental rights for every human being.",
            ),
          ),
        "2027-12-16" to
          listOf(
            solemn(
              "Vijay Diwas",
              "Vijay Diwas \u2014 Honoring Our Heroes",
              "Remembering the bravery and sacrifice of India's armed forces in 1971.",
            ),
          ),
        "2027-12-22" to
          listOf(
            observance(
              "National Mathematics Day",
              "National Mathematics Day",
              "Honoring Srinivasa Ramanujan's extraordinary brilliance in mathematics.",
            ),
          ),
        "2027-12-23" to
          listOf(
            observance(
              "National Farmers' Day",
              "National Farmers' Day (Kisan Diwas) \uD83C\uDF3E",
              "Thanking India's farmers whose hard work nourishes the entire nation.",
            ),
          ),
        "2027-12-24" to
          listOf(
            observance(
              "National Consumer Rights Day",
              "National Consumer Rights Day",
              "Encouraging informed choices and fair protections for every consumer.",
            ),
          ),
        "2027-12-25" to
          listOf(
            festive(
              "Christmas Day",
              "Merry Christmas! \uD83C\uDF84",
              "Wishing you peace, warmth, and joyful music this Christmas.",
            ),
            observance(
              "Good Governance Day",
              "Good Governance Day",
              "Remembering Atal Bihari Vajpayee and honoring transparent, people-first governance.",
            ),
          ),
        "2027-12-31" to
          listOf(
            festive(
              "New Year's Eve",
              "Happy New Year's Eve! \uD83C\uDF86",
              "Celebrate the year's best tracks and step into the new year with Ryno Music.",
            ),
          ),
      )

    fun dateKey(date: LocalDate): String =
      String.format(Locale.US, "%04d-%02d-%02d", date.year, date.monthValue, date.dayOfMonth)

    fun buildNotificationContent(date: LocalDate): BuiltNotification? {
      val key = dateKey(date)
      val occasions = SCHEDULE[key] ?: return null
      val isSolemn = occasions.any { it.tone == OccasionTone.SOLEMN }

      return if (occasions.size == 1) {
        val single = occasions.first()
        BuiltNotification(
          dateKey = key,
          title = single.title,
          summary = single.message,
          expandedBody = single.message,
          isSolemn = isSolemn,
          occasions = occasions,
        )
      } else {
        val namesJoined = occasions.joinToString(" • ") { it.name }
        val combinedTitle =
          if (isSolemn) {
            namesJoined
          } else if (occasions.all { it.tone == OccasionTone.FESTIVE }) {
            "$namesJoined ✨"
          } else {
            namesJoined
          }
        val summary = "Today in India: ${occasions.joinToString(", ") { it.name }}"
        val expanded =
          occasions.joinToString("\n\n") { item -> "• ${item.name}\n${item.message}" }
        BuiltNotification(
          dateKey = key,
          title = combinedTitle,
          summary = summary,
          expandedBody = expanded,
          isSolemn = isSolemn,
          occasions = occasions,
        )
      }
    }

    /**
     * Schedules a daily WorkManager periodic check (targeting ~08:30 AM local time) and immediately
     * evaluates today's date in case the app was opened or updated directly on an occasion date.
     */
    fun schedule(context: Context) {
      val appContext = context.applicationContext
      checkAndShowForDate(appContext, LocalDate.now())

      val now = LocalDateTime.now()
      val targetTime = LocalTime.of(8, 30)
      var nextMorning = now.toLocalDate().atTime(targetTime)
      if (!nextMorning.isAfter(now)) {
        nextMorning = nextMorning.plusDays(1)
      }
      val initialDelayMinutes =
        Duration.between(now, nextMorning).toMinutes().coerceIn(1L, 24L * 60L)

      val request =
        PeriodicWorkRequestBuilder<FestiveNotificationWorker>(24, TimeUnit.HOURS)
          .setInitialDelay(initialDelayMinutes, TimeUnit.MINUTES)
          .build()

      try {
        WorkManager.getInstance(appContext)
          .enqueueUniquePeriodicWork(WORK_NAME, ExistingPeriodicWorkPolicy.KEEP, request)
      } catch (e: Exception) {
        Timber.w(e, "Failed to schedule FestiveNotificationWorker")
      }
    }

    internal fun checkAndShowForDate(context: Context, date: LocalDate): Boolean {
      val built = buildNotificationContent(date) ?: return false

      synchronized(lock) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val existingSet = prefs.getStringSet(KEY_NOTIFIED_DATES, emptySet()).orEmpty()
        if (built.dateKey in existingSet) return false

        if (
          Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) !=
              PackageManager.PERMISSION_GRANTED
        ) {
          return false
        }

        val nm = context.getSystemService(NotificationManager::class.java) ?: return false
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
          val channel =
            NotificationChannel(
                CHANNEL_ID,
                CHANNEL_NAME,
                NotificationManager.IMPORTANCE_DEFAULT,
              )
              .apply {
                description = "Indian festivals, national days, and special greetings from Ryno Music"
              }
          nm.createNotificationChannel(channel)
        }

        val intent =
          Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
          }
        val pendingIntent =
          PendingIntent.getActivity(
            context,
            date.dayOfYear,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
          )

        val notification =
          NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.echomusicnotification)
            .setContentTitle(built.title)
            .setContentText(built.summary)
            .setStyle(NotificationCompat.BigTextStyle().bigText(built.expandedBody))
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .build()

        val notificationId =
          date.year * 10000 + date.monthValue * 100 + date.dayOfMonth
        return try {
          nm.notify(notificationId, notification)
          val updated = HashSet(existingSet).apply { add(built.dateKey) }
          prefs.edit().putStringSet(KEY_NOTIFIED_DATES, updated).apply()
          true
        } catch (se: SecurityException) {
          Timber.w(se, "POST_NOTIFICATIONS denied while posting festive notification")
          false
        }
      }
    }
  }
}
