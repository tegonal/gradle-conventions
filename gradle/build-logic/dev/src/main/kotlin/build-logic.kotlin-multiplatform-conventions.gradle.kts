//
//    __                          __
//   / /____ ___ ____  ___  ___ _/ /       This script is provided to you by https://github.com/tegonal/gradle-conventions
//  / __/ -_) _ `/ _ \/ _ \/ _ `/ /        Copyright 2026 Tegonal Genossenschaft, Switzerland <info@tegonal.com>
//  \__/\__/\_, /\___/_//_/\_,_/_/         It is licensed under Apache License, Version 2.0
//         /___/                           Please report bugs and contribute back your improvements
//
//                                         Version: v0.1.0-SNAPSHOT
//##################################

plugins {
	kotlin("multiplatform")
	id("build-logic.kotlin-conventions")
}

kotlin {
	sourceSets {
		commonMain {
			dependencies {
				//gt-placeholder-commonMain-deps-start
				api(kotlin("reflect"))
				//gt-placeholder-commonMain-deps-end
			}
		}

		commonTest {
			dependencies {
				//gt-placeholder-commonTest-deps-start
				implementation(kotlin("test"))
				//gt-placeholder-commonTest-deps-end
			}
		}

		// necessary due to https://youtrack.jetbrains.com/issue/KT-65352/KMP-Gradle-impossible-to-set-language-apiVersion-for-common-to-1.4
		all {
			languageSettings {
				languageVersion = buildParameters.kotlin.apiLanguageVersion
				apiVersion = buildParameters.kotlin.apiLanguageVersion
			}
		}
	}
}

