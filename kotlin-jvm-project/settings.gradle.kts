rootProject.name = "kotlin-jvm-project"

pluginManagement {
	includeBuild("../gradle/build-logic")
}

plugins {
	id("build-logic.settings-conventions")
}
