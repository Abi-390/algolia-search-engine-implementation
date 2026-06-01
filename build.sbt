name := """algolia-project"""
organization := "com.algolia"

version := "1.0-SNAPSHOT"

lazy val root = (project in file(".")).enablePlugins(PlayScala)

scalaVersion := "2.13.18"

libraryDependencies ++= Seq(
  guice,
  "io.getquill" %% "quill-jdbc-zio" % "4.8.0", // Quill JDBC
  "mysql" % "mysql-connector-java" % "8.0.33",
  "com.algolia" % "algolia-search-core-jdk8" % "3.16.1",
  "com.fasterxml.jackson.module" %% "jackson-module-scala" % "2.15.2",
  "org.scalatestplus.play" %% "scalatestplus-play" % "5.1.0" % Test
)


// Adds additional packages into Twirl
//TwirlKeys.templateImports += "com.algolia.controllers._"

// Adds additional packages into conf/routes
// play.sbt.routes.RoutesKeys.routesImport += "com.algolia.binders._"
