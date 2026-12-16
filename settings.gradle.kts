rootProject.name = "gradle-conventions"

pluginManagement {
	includeBuild("gradle/build-logic")
}

plugins {
	id("build-logic.settings-conventions")
}
