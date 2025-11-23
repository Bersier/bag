
lazy val root = (project in file("."))
  .dependsOn(observable)
  .settings(
    name := "bag",
    version := "0.1.0",
    scalaVersion := "3.7.4",
    scalacOptions ++= Seq(
      "-Wimplausible-patterns",
      "-Wnonunit-statement",
      "-Wsafe-init",
      "-Wunused:all",
      "-Xcook-docs",
      "-Xkind-projector:underscores",
      "-Ycheck-all-patmat",
      "-Ydebug-pos",
      "-Yexplicit-nulls",
      "-Ysafe-init-global",
      "-deprecation",
      "-experimental",
      "-explain",
      "-feature",
      "-language:strictEquality",
      "-new-syntax",
      "-source:future",
      "-unchecked",
    )
  )

lazy val observable = RootProject(uri("https://github.com/Bersier/observable.git"))
