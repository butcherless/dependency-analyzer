object Versions {
  val scala      = "3.9.0"
  val figlet4s   = "1.0.0"
  val json4s     = "4.0.7"
  val justSemver = "1.4.0"
  val logback    = "1.6.8"
  val scalatest  = "3.2.20"
  val scraper    = "3.3.0"
  val sttp       = "4.1.5"
  val ulid       = "2026.2.5"
  val zio        = "2.1.27"
  val zioConfig  = "4.1.3"
  val zioHttp    = "3.12.0"
  val zioJson    = "1.1.3"
  val zioKafka   = "4.2.0"
  val zioLogging = "2.5.5"

  // Overrides of zio-kafka's transitive dependencies for known vulnerabilities. Remove them when
  // kafka-clients brings these versions or newer ones.
  val lz4Java    = "1.15.0"    // GHSA-mcr4-qmvw-px4g, GHSA-gm45-99xc-r7wv, GHSA-343h-94h5-c4wr
  val snappyJava = "1.1.10.12" // GHSA-gwq9-9ffj-mvrv, GHSA-q233-g92q-qxp6, GHSA-xqrx-qh46-34m7
}
