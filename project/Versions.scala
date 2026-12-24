// Renovate reads the `renovate:` comments (see renovate.json), because it can't resolve these
// values from Dependencies.scala. A new version needs its own comment. `scala` has none on purpose.
object Versions {
  val scala      = "3.9.0"
  // renovate: datasource=maven depName=com.colofabrix.scala:figlet4s-core_3
  val figlet4s   = "1.0.0"
  // renovate: datasource=maven depName=org.json4s:json4s-native_3
  val json4s     = "4.0.7"
  // renovate: datasource=maven depName=io.kevinlee:just-semver-core_3
  val justSemver = "1.4.0"
  // renovate: datasource=maven depName=ch.qos.logback:logback-classic
  val logback    = "1.6.10"
  // renovate: datasource=maven depName=org.scalatest:scalatest_3
  val scalatest  = "3.2.20"
  // renovate: datasource=maven depName=net.ruippeixotog:scala-scraper_3
  val scraper    = "3.3.0"
  // renovate: datasource=maven depName=com.softwaremill.sttp.client4:core_3
  val sttp       = "4.1.6"
  // renovate: datasource=maven depName=org.wvlet.airframe:airframe-ulid_3
  val ulid       = "2026.2.5"
  // renovate: datasource=maven depName=dev.zio:zio_3
  val zio        = "2.1.28"
  // renovate: datasource=maven depName=dev.zio:zio-config_3
  val zioConfig  = "4.1.3"
  // renovate: datasource=maven depName=dev.zio:zio-http_3
  val zioHttp    = "3.12.0"
  // renovate: datasource=maven depName=dev.zio:zio-json_3
  val zioJson    = "1.1.3"
  // renovate: datasource=maven depName=dev.zio:zio-kafka_3
  val zioKafka   = "4.2.0"
  // renovate: datasource=maven depName=dev.zio:zio-logging-slf4j_3
  val zioLogging = "2.5.5"

  // Overrides of zio-kafka's transitive dependencies for known vulnerabilities. Remove them when
  // kafka-clients brings these versions or newer ones.
  // renovate: datasource=maven depName=at.yawk.lz4:lz4-java
  val lz4Java    = "1.16.0"    // GHSA-mcr4-qmvw-px4g, GHSA-gm45-99xc-r7wv, GHSA-343h-94h5-c4wr
  // renovate: datasource=maven depName=org.xerial.snappy:snappy-java
  val snappyJava = "1.1.10.12" // GHSA-gwq9-9ffj-mvrv, GHSA-q233-g92q-qxp6, GHSA-xqrx-qh46-34m7
}
