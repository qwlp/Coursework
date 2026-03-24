ThisBuild / scalaVersion := "3.8.2"
ThisBuild / organization := "dmuc"
ThisBuild / version      := "1.0"

lazy val coursework = (project in file("."))
  .settings(
    name                := "Coursework",
    Compile / mainClass := Some("cw.GameApp"),
    Compile / unmanagedSources ++= {
      val sourceDir = baseDirectory.value / "src" / "cw"
      Seq(sourceDir / "Game.scala", sourceDir / "GameApp.scala")
    },
    Test / unmanagedSources += baseDirectory.value / "src" / "cw" / "GameTest.scala",
    libraryDependencies ++= Seq(
      "junit"          % "junit"           % "4.13.2" % Test,
      "com.github.sbt" % "junit-interface" % "0.13.3" % Test,
    ),
    Test / testOptions += Tests.Argument(TestFrameworks.JUnit, "-a", "-v"),
  )
