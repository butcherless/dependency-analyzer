import Dependencies.*
import sbtassembly.AssemblyKeys.{assembly, assemblyMergeStrategy}
import sbtassembly.MergeStrategy
Global / onChangedBuildSource := ReloadOnSourceChanges

ThisBuild / scalaVersion := Versions.scala
ThisBuild / organization := "com.cmartin.learn"

lazy val basicScalacOptions = Seq(
  "-deprecation",
  "-encoding",
  "utf-8",
  "-feature",
  "-unchecked",
  "-language:postfixOps",
  "-language:higherKinds"
)

lazy val commonSettings = Seq(
  libraryDependencies ++= Seq(scalaTest),
  scalacOptions ++= basicScalacOptions
)

lazy val application = (project in file("application"))
  .settings(
    parallelExecution          := false,
    commonSettings,
    name                       := "dependency-analyzer-app",
    libraryDependencies ++= Seq(
      figlet4s,
      json4s,
      justSemver,
      logback,
      sttpCore,
      sttpZio,
      sttpZioJson,
      ulid,
      zio,
      zioStreans,
      zioConfig,
      zioKafka,
      zioLogging
    ),
    dependencyOverrides ++= kafkaOverrides,
    Test / fork                := true,
    Test / envVars             := Map(
      "DL_FILENAME"   -> "/tmp/dep-list.log",
      "DL_EXCLUSIONS" -> "com.cmartin.learn, com.cmartin.poc"
    ),
    Compile / mainClass        := Some("com.cmartin.utils.DependencyAnalyzerApp"),
    assembly / mainClass       := Some("com.cmartin.utils.DependencyAnalyzerApp"),
    assembly / assemblyJarName := "depAnalyzerApp.jar",
    dockerBaseImage            := "eclipse-temurin:21-jdk"
  )
  .enablePlugins(JavaAppPackaging)
  .enablePlugins(DockerPlugin)

lazy val integration = (project in file("integration"))
  .dependsOn(application)
  .settings(
    name           := "dependency-analyzer-int",
    publish / skip := true,
    commonSettings,
    // dependencyOverrides doesn't carry over through dependsOn
    dependencyOverrides ++= kafkaOverrides
  )

lazy val scraper = (project in file("scraper"))
  .settings(
    name := "html-scraper",
    commonSettings,
    libraryDependencies ++= Seq(
      scalaScraper
    )
  )

lazy val `zio-http` = (project in file("zio-http"))
  .settings(
    name := "zio-http-server",
    commonSettings,
    libraryDependencies ++= Seq(
      zioHttp,
      zioJson
    )
  )

// clear screen and banner
lazy val cls = taskKey[Unit]("Prints a separator")
cls := {
  val downArrow     = "\u2193"
  val brs           = "\n".repeat(2)
  val message       = "BUILD BEGINS HERE"
  val spacedMessage = message.mkString(s"$downArrow ", " ", s" $downArrow")
  val chars         = "*".repeat(spacedMessage.length())
  println(s"$brs$chars")
  println(spacedMessage)
  println(s"$chars$brs ")
}

// excludes integration's live-network *ITSpec from the fast/unit test phase; run those
// explicitly via `sbt integration/test` (see CI's separate, non-blocking step)
addCommandAlias("xtest", "application/test;scraper/test;zio-http/test")
addCommandAlias("xcoverage", "clean;coverage;xtest;coverageReport")
addCommandAlias("xreload", "clean;reload")
addCommandAlias("xupdate", "clean;update")
addCommandAlias("xdup", "dependencyUpdates")
addCommandAlias("xdl", "dependencyList")

addCommandAlias("xdeplist", "dependencyList/toFile /tmp/dep-analyzer.log -f")

ThisBuild / assemblyMergeStrategy := {
  case "module-info.class"                                        => MergeStrategy.discard
  case "META-INF/io.netty.versions.properties"                    => MergeStrategy.discard
  case "META-INF/versions/11/module-info.class"                   => MergeStrategy.last
  case "META-INF/versions/9/module-info.class"                    => MergeStrategy.discard
  case "META-INF/versions/9/OSGI-INF/MANIFEST.MF"                 => MergeStrategy.last
  case PathList("scala", "math", "ScalaNumber.class")             => MergeStrategy.first
  case PathList("scala", "annotation", "unroll.class")            => MergeStrategy.first
  case PathList("scala", "annotation", "unroll.tasty")            => MergeStrategy.first
  case x                                                          =>
    val oldStrategy = assemblyMergeStrategy.value
    oldStrategy(x)
}

enablePlugins(PrintModulesTask)
