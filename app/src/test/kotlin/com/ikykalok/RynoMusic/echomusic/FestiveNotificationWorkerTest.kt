package com.ikykalok.RynoMusic.echomusic

import java.time.LocalDate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class FestiveNotificationWorkerTest {

  private val expectedDates: Map<String, List<String>> =
    linkedMapOf(
      // 2026
      "2026-12-25" to listOf("Christmas Day"),
      "2026-12-31" to listOf("New Year's Eve"),
      // Jan 2027
      "2027-01-01" to listOf("New Year's Day"),
      "2027-01-09" to listOf("Pravasi Bharatiya Divas"),
      "2027-01-12" to listOf("National Youth Day"),
      "2027-01-13" to listOf("Lohri"),
      "2027-01-14" to listOf("Makar Sankranti"),
      "2027-01-15" to listOf("Pongal", "Indian Army Day"),
      "2027-01-23" to listOf("Parakram Diwas"),
      "2027-01-24" to listOf("National Girl Child Day"),
      "2027-01-25" to listOf("National Voters' Day", "National Tourism Day"),
      "2027-01-26" to listOf("Republic Day"),
      "2027-01-30" to listOf("Martyrs' Day"),
      // Feb 2027
      "2027-02-11" to listOf("Basant Panchami"),
      "2027-02-13" to listOf("National Women's Day"),
      "2027-02-19" to listOf("Chhatrapati Shivaji Maharaj Jayanti"),
      "2027-02-28" to listOf("National Science Day"),
      // Mar 2027
      "2027-03-06" to listOf("Maha Shivratri"),
      "2027-03-08" to listOf("International Women's Day"),
      "2027-03-10" to listOf("Eid-ul-Fitr"),
      "2027-03-21" to listOf("Holika Dahan"),
      "2027-03-22" to listOf("Holi"),
      "2027-03-23" to listOf("Shaheed Diwas"),
      "2027-03-26" to listOf("Good Friday"),
      "2027-03-28" to listOf("Easter Sunday"),
      // Apr 2027
      "2027-04-07" to listOf("Ugadi / Gudi Padwa"),
      "2027-04-13" to listOf("Jallianwala Bagh Remembrance Day"),
      "2027-04-14" to listOf("Ambedkar Jayanti", "Baisakhi", "Tamil New Year"),
      "2027-04-15" to listOf("Ram Navami", "Vishu", "Bengali New Year"),
      "2027-04-19" to listOf("Mahavir Jayanti"),
      "2027-04-20" to listOf("Hanuman Jayanti"),
      "2027-04-21" to listOf("National Civil Services Day"),
      "2027-04-24" to listOf("National Panchayati Raj Day"),
      // May 2027
      "2027-05-01" to listOf("Labour Day"),
      "2027-05-09" to listOf("Mother's Day", "Rabindranath Tagore Jayanti", "Akshaya Tritiya"),
      "2027-05-11" to listOf("National Technology Day"),
      "2027-05-17" to listOf("Eid-ul-Adha / Bakrid"),
      "2027-05-20" to listOf("Buddha Purnima"),
      "2027-05-21" to listOf("National Anti-Terrorism Day"),
      // Jun 2027
      "2027-06-05" to listOf("World Environment Day"),
      "2027-06-14" to listOf("World Blood Donor Day"),
      "2027-06-16" to listOf("Muharram"),
      "2027-06-20" to listOf("Father's Day"),
      "2027-06-21" to listOf("International Yoga Day"),
      "2027-06-29" to listOf("National Statistics Day"),
      // Jul 2027
      "2027-07-01" to listOf("National Doctors' Day"),
      "2027-07-05" to listOf("Rath Yatra"),
      "2027-07-18" to listOf("Guru Purnima"),
      "2027-07-26" to listOf("Kargil Vijay Diwas"),
      "2027-07-29" to listOf("International Tiger Day"),
      // Aug 2027
      "2027-08-06" to listOf("Nag Panchami"),
      "2027-08-07" to listOf("National Handloom Day"),
      "2027-08-09" to listOf("Quit India Movement Day"),
      "2027-08-12" to listOf("International Youth Day"),
      "2027-08-15" to listOf("Independence Day", "Parsi New Year", "Milad-un-Nabi"),
      "2027-08-17" to listOf("Raksha Bandhan"),
      "2027-08-25" to listOf("Krishna Janmashtami"),
      "2027-08-29" to listOf("National Sports Day"),
      // Sep 2027
      "2027-09-03" to listOf("Hartalika Teej"),
      "2027-09-04" to listOf("Ganesh Chaturthi"),
      "2027-09-05" to listOf("Teachers' Day"),
      "2027-09-12" to listOf("Onam"),
      "2027-09-14" to listOf("Hindi Diwas", "Anant Chaturdashi"),
      "2027-09-15" to listOf("Engineers' Day"),
      "2027-09-30" to listOf("Sharad Navratri Begins"),
      // Oct 2027
      "2027-10-02" to listOf("Gandhi Jayanti"),
      "2027-10-08" to listOf("Indian Air Force Day"),
      "2027-10-09" to listOf("Dussehra / Vijayadashami"),
      "2027-10-15" to listOf("Valmiki Jayanti"),
      "2027-10-18" to listOf("Karwa Chauth"),
      "2027-10-28" to listOf("Naraka Chaturdashi"),
      "2027-10-29" to listOf("Diwali"),
      "2027-10-30" to listOf("Govardhan Puja"),
      "2027-10-31" to listOf("Bhai Dooj", "National Unity Day"),
      // Nov 2027
      "2027-11-04" to listOf("Chhath Puja"),
      "2027-11-07" to listOf("National Cancer Awareness Day"),
      "2027-11-11" to listOf("National Education Day"),
      "2027-11-14" to listOf("Children's Day", "Guru Nanak Jayanti", "World Diabetes Day"),
      "2027-11-19" to listOf("International Men's Day"),
      "2027-11-26" to listOf("Constitution Day"),
      // Dec 2027
      "2027-12-01" to listOf("World AIDS Day"),
      "2027-12-04" to listOf("Indian Navy Day"),
      "2027-12-07" to listOf("Armed Forces Flag Day"),
      "2027-12-10" to listOf("Human Rights Day"),
      "2027-12-16" to listOf("Vijay Diwas"),
      "2027-12-22" to listOf("National Mathematics Day"),
      "2027-12-23" to listOf("National Farmers' Day"),
      "2027-12-24" to listOf("National Consumer Rights Day"),
      "2027-12-25" to listOf("Christmas Day", "Good Governance Day"),
      "2027-12-31" to listOf("New Year's Eve"),
    )

  @Test
  fun allExpectedDatesIn2026And2027AreScheduledAndMatchExactOccasions() {
    val count2026 = expectedDates.keys.count { it.startsWith("2026-") }
    val count2027 = expectedDates.keys.count { it.startsWith("2027-") }
    assertEquals(2, count2026)
    assertEquals(88, count2027)
    assertEquals(expectedDates.size, FestiveNotificationWorker.SCHEDULE.size)

    for ((dateStr, expectedNames) in expectedDates) {
      val date = LocalDate.parse(dateStr)
      val built = FestiveNotificationWorker.buildNotificationContent(date)
      assertNotNull("Missing schedule for $dateStr", built)
      built!!
      assertEquals(expectedNames, built.occasions.map { it.name })
      assertTrue("Title blank for $dateStr", built.title.isNotBlank())
      assertTrue("Summary blank for $dateStr", built.summary.isNotBlank())
      assertTrue("Expanded body blank for $dateStr", built.expandedBody.isNotBlank())
    }
  }

  @Test
  fun solemnDaysUseRespectfulWordingWithoutHappy() {
    val solemnDates =
      listOf(
        "2027-01-30",
        "2027-03-23",
        "2027-03-26",
        "2027-04-13",
        "2027-05-21",
        "2027-06-16",
        "2027-07-26",
        "2027-08-09",
        "2027-11-07",
        "2027-12-01",
        "2027-12-07",
        "2027-12-16",
      )
    for (dateStr in solemnDates) {
      val built = FestiveNotificationWorker.buildNotificationContent(LocalDate.parse(dateStr))
      assertNotNull("Missing solemn date $dateStr", built)
      built!!
      assertTrue("$dateStr should be marked solemn", built.isSolemn)
      assertFalse(
        "Solemn date $dateStr must not use 'Happy' in title: ${built.title}",
        built.title.contains("Happy", ignoreCase = true),
      )
      assertFalse(
        "Solemn date $dateStr must not use 'Happy' in body: ${built.expandedBody}",
        built.expandedBody.contains("Happy", ignoreCase = true),
      )
    }
  }

  @Test
  fun multiOccasionDatesCombineAllEventsIntoSingleNotification() {
    val multiDates =
      listOf(
        "2027-01-15",
        "2027-01-25",
        "2027-04-14",
        "2027-04-15",
        "2027-05-09",
        "2027-08-15",
        "2027-09-14",
        "2027-10-31",
        "2027-11-14",
        "2027-12-25",
      )
    for (dateStr in multiDates) {
      val expectedNames = expectedDates.getValue(dateStr)
      val built = FestiveNotificationWorker.buildNotificationContent(LocalDate.parse(dateStr))!!
      assertEquals(expectedNames.size, built.occasions.size)
      for (name in expectedNames) {
        assertTrue(
          "Multi-occasion body for $dateStr missing $name",
          built.expandedBody.contains(name),
        )
      }
    }
  }

  @Test
  fun unlistedDateReturnsNull() {
    assertNull(FestiveNotificationWorker.buildNotificationContent(LocalDate.of(2027, 1, 2)))
  }
}
