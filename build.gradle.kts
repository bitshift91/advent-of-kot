plugins {
    kotlin("jvm") version "2.2.21"
}

dependencies {
	testImplementation(kotlin("test"))
}

tasks {
    wrapper {
        gradleVersion = "9.2.1"
    }
}

tasks.test {
    useJUnitPlatform()
    testLogging {
        events("passed", "failed")
    }
}
