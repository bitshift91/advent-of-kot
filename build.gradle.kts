plugins {
    kotlin("jvm") version "2.2.21"
    application
}

dependencies {
    testImplementation(kotlin("test"))
}

tasks {
    wrapper {
        gradleVersion = "9.2.1"
    }
}

application {
    mainClass = "wtf.bitshift.aoc.MainKt"
}

tasks.test {
    useJUnitPlatform()
    testLogging {
        events("passed", "failed")
    }
}
