//
//    __                          __
//   / /____ ___ ____  ___  ___ _/ /       This script is provided to you by https://github.com/tegonal/gradle-conventions
//  / __/ -_) _ `/ _ \/ _ \/ _ `/ /        Copyright 2026 Tegonal Genossenschaft, Switzerland <info@tegonal.com>
//  \__/\__/\_, /\___/_//_/\_,_/_/         It is licensed under Apache License, Version 2.0
//         /___/                           Please report bugs and contribute back your improvements
//
//                                         Version: v0.1.0-SNAPSHOT
//##################################

import org.jetbrains.kotlin.gradle.dsl.KotlinVersion

plugins {
	id("org.gradle.kotlin.kotlin-dsl")
	id("org.gradlex.build-parameters") version "1.4.5"
}

buildParameters {
	pluginId("build-logic.build-params")

	group("kotlin") {
		string("apiLanguageVersion") {
			fromEnvironment()
			// you can overwrite the default in the project level gradle.properties file
			defaultValue.set(KotlinVersion.KOTLIN_2_2.version)
			mandatory.set(true)
			description.set("kotlin version used for apiVersion and languageVersion")
		}
		bool("werror") {
			// you can overwrite the default in the project level gradle.properties file
			defaultValue.set(true)
			description.set("Treat kotlinc warnings as errors")
		}
	}


	group("java") {
		// you can overwrite the default in the project level gradle.properties file
		val jdkVersion = 17
		integer("releaseVersion") {
			defaultValue.set(jdkVersion)
			mandatory.set(true)
			description.set("Default jdk version for source and target compatibility")
		}
		integer("toolchainVersion") {
			fromEnvironment()
			// you can overwrite the default in the project level gradle.properties file
			defaultValue.set(jdkVersion)
			description.set("Java version used for java.toolchain")
		}
		bool("werror") {
			// you can overwrite the default in the project level gradle.properties file
			defaultValue.set(true)
			description.set("Treat javac, javadoc, warnings as errors")
		}
	}
}
