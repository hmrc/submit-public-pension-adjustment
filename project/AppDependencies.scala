import sbt.*

object AppDependencies {

  private val bootstrapVersion = "10.9.0"
  private val hmrcMongoVersion = "2.14.0"

  val compile: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"             %% "bootstrap-backend-play-30"    % bootstrapVersion,
    "uk.gov.hmrc.mongo"       %% "hmrc-mongo-play-30"           % hmrcMongoVersion,
    "uk.gov.hmrc"             %% "internal-auth-client-play-30" % "4.4.0",
    "uk.gov.hmrc.objectstore" %% "object-store-client-play-30"  % "2.6.0",
    "uk.gov.hmrc"             %% "crypto-json-play-30"          % "8.4.0",
    "org.apache.xmlgraphics"   % "fop"                          % "2.12",
    "com.beachape"            %% "enumeratum-play-json"         % "1.9.9",
    "org.typelevel"           %% "cats-core"                    % "2.13.0",
    "commons-io"               % "commons-io"                   % "2.22.0"
  )

  val test: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"         %% "bootstrap-test-play-30"  % bootstrapVersion % Test,
    "uk.gov.hmrc.mongo"   %% "hmrc-mongo-test-play-30" % hmrcMongoVersion % Test,
    "com.vladsch.flexmark" % "flexmark-all"            % "0.64.8"         % Test,
    "org.scalatestplus"   %% "scalacheck-1-17"         % "3.2.18.0"       % Test,
    "org.scalatestplus"   %% "mockito-4-11"            % "3.2.18.0"       % Test,
    "org.apache.pdfbox"    % "pdfbox"                  % "2.0.37"         % Test
  )

  val itDependencies = Seq(
    "uk.gov.hmrc" %% "bootstrap-test-play-30" % bootstrapVersion % Test
  )
}
