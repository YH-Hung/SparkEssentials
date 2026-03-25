name := "SparkEssentials"
version := "0.1.0-SNAPSHOT"

scalaVersion := "2.13.18"

resolvers ++= Seq(
  "bintray-spark-packages" at "https://dl.bintray.com/spark-packages/maven",
  "Typesafe Simple Repository" at "https://repo.typesafe.com/typesafe/simple/maven-releases",
  "MavenRepository" at "https://mvnrepository.com"
)

val sparkVersion = "4.1.1"
val vegasVersion = "0.3.11"
val postgresVersion = "42.7.10"

libraryDependencies ++= Seq(
  "org.apache.spark" %% "spark-core" % sparkVersion,
  "org.apache.spark" %% "spark-sql" % sparkVersion,
  // logging
  "org.apache.logging.log4j" % "log4j-api" % "2.25.3",
  "org.apache.logging.log4j" % "log4j-core" % "2.25.3",
  // postgres for DB connectivity
  "org.postgresql" % "postgresql" % postgresVersion
)

