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

	//gt-placeholder-jdk-version-start
	val jdkVersion = 17
	//gt-placeholder-jdk-version-end

	group("jdk") {
		integer("version") {
			defaultValue.set(jdkVersion)
			mandatory.set(true)
			description.set("Default jdk version for source and target compatibility")
		}
	}

	group("kotlin") {
		//gt-placeholder-kotlin-version-start
		val kotlinVersion = KotlinVersion.KOTLIN_2_2.version
		//gt-placeholder-kotlin-version-end

		string("version") {
			fromEnvironment()
			defaultValue.set(kotlinVersion)
			mandatory.set(true)
			description.set("kotlin version used for apiVersion and languageVersion")
		}
		bool("werror") {
			//gt-placeholder-kotlin-werror-start
			defaultValue.set(true)
			//gt-placeholder-kotlin-werror-end
			description.set("Treat kotlinc warnings as errors")
		}
	}


	group("java") {
		//gt-placeholder-java-version-start
		val java = jdkVersion
		//gt-placeholder-java-version-end

		integer("version") {
			fromEnvironment()
			defaultValue.set(java)
			description.set("Java version used for java.toolchain")
		}
		bool("werror") {
			//gt-placeholder-java-werror-start
			defaultValue.set(true)
			//gt-placeholder-java-werror-end
			description.set("Treat javac, javadoc, warnings as errors")
		}
	}

}
