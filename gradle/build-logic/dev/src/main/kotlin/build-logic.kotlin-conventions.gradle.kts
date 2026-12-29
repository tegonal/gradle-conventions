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
import org.jetbrains.kotlin.gradle.tasks.KotlinCompilationTask

plugins {
	id("build-logic.basics")
}
tasks.configureEach<KotlinCompilationTask<*>> {
	compilerOptions {
		val kotlinVersion = KotlinVersion.fromVersion(buildParameters.kotlin.apiLanguageVersion)
		languageVersion.set(kotlinVersion)
		apiVersion.set(kotlinVersion)

		//gt-placeholder-kotlin-compiler-args-start
		freeCompilerArgs.add("-opt-in=kotlin.RequiresOptIn")
		// suppress warnings about Kotlin Language version X.Y is deprecated
		// We usually try to support a Kotlin version as long as feasible for us.
		freeCompilerArgs.add("-Xsuppress-version-warnings")
		//gt-placeholder-kotlin-compiler-args-end
	}
}
