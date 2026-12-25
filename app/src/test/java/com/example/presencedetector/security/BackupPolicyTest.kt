package com.example.presencedetector.security

import java.io.File
import javax.xml.parsers.DocumentBuilderFactory
import org.junit.Assert.assertEquals
import org.junit.Test
import org.w3c.dom.Element

/** The app's settings hold the Telegram token, camera addresses and the PIN hash. */
class BackupPolicyTest {

  private val main = listOf(File("src/main"), File("app/src/main")).first { it.isDirectory }

  private fun parse(path: String): Element =
    DocumentBuilderFactory.newInstance()
      .newDocumentBuilder()
      .parse(File(main, path))
      .documentElement

  @Test
  fun `the manifest turns backups off and points at the transfer rules`() {
    val app = parse("AndroidManifest.xml").getElementsByTagName("application").item(0) as Element
    assertEquals("false", app.getAttribute("android:allowBackup"))
    assertEquals("@xml/data_extraction_rules", app.getAttribute("android:dataExtractionRules"))
  }

  @Test
  fun `nothing leaves in a cloud backup or a phone-to-phone transfer`() {
    val rules = parse("res/xml/data_extraction_rules.xml")
    for (route in listOf("cloud-backup", "device-transfer")) {
      val excludes =
        (rules.getElementsByTagName(route).item(0) as Element).getElementsByTagName("exclude")
      val domains =
        (0 until excludes.length)
          .map { excludes.item(it) as Element }
          .filter { it.getAttribute("path") == "." }
          .map { it.getAttribute("domain") }
      assertEquals(
        route,
        setOf("root", "file", "database", "sharedpref", "external"),
        domains.toSet(),
      )
    }
  }
}
