//
//    __                          __
//   / /____ ___ ____  ___  ___ _/ /       This script is provided to you by https://github.com/tegonal/gradle-conventions
//  / __/ -_) _ `/ _ \/ _ \/ _ `/ /        Copyright 2026 Tegonal Genossenschaft, Switzerland <info@tegonal.com>
//  \__/\__/\_, /\___/_//_/\_,_/_/         It is licensed under Apache License, Version 2.0
//         /___/                           Please report bugs and contribute back your improvements
//
//                                         Version: v0.1.0-SNAPSHOT
//##################################

import org.jetbrains.kotlin.gradle.dsl.JsSourceMapEmbedMode
import org.jetbrains.kotlin.gradle.targets.js.nodejs.NodeJsEnvSpec
import org.jetbrains.kotlin.gradle.targets.js.testing.KotlinJsTest

plugins {
	id("build-logic.kotlin-multiplatform-conventions")
}

kotlin {
	js {
		nodejs()

		compilerOptions {
			// embed the original kotlin sources into the sourcemaps so that c8 (jsCoverageReport)
			// can remap the collected V8 coverage back to the kotlin sources; by default kotlin
			// only writes null entries into sourcesContent which leaves the coverage per source
			// file with a single line
			sourceMapEmbedSources.set(JsSourceMapEmbedMode.SOURCE_MAP_SOURCE_CONTENT_ALWAYS)
		}
	}
	sourceSets {
		jsTest {
			dependencies {
				//gt-placeholder-jsTest-deps-start
				// used by jsCoverageReport to turn the collected V8 coverage into istanbul-style reports
				implementation(npm("c8", "10.1.3"))
				//gt-placeholder-jsTest-deps-end
			}
		}
	}
}

// this is necessary due to some crazy kotlin plugin voodoo. If we are in a multi-project build and
// define this in the rootProject itself, then it does not work.
rootProject.plugins.withType<org.jetbrains.kotlin.gradle.targets.js.yarn.YarnPlugin> {
	rootProject.configure<org.jetbrains.kotlin.gradle.targets.js.yarn.YarnRootExtension> {
		lockFileDirectoryProperty.set(rootProject.projectDir.resolve("gradle"))
	}
}


// -- code coverage for js ----------------------------------------------------
// Neither jacoco nor Kover can measure js (Kover only supports jvm/android, see
// https://github.com/Kotlin/kotlinx-kover), hence we use the coverage built into V8 instead:
// jsNodeTest runs mocha on node with NODE_V8_COVERAGE set, which makes node write one
// coverage json per process into <module>/build/coverage/js-v8. jsCoverageReport then feeds
// these dumps to c8 which produces istanbul-style reports (lcov for codecov, html for humans)
// under <module>/build/reports/coverage/js, remapping the measured js back to the original
// kotlin sources via the sourcemaps the js compiler produces.
val jsV8CoverageDir = layout.buildDirectory.dir("coverage/js-v8")
val jsCoverageReportDir = layout.buildDirectory.dir("reports/coverage/js")
val nodeExecutable = rootProject.extensions.getByType<NodeJsEnvSpec>().executable
val c8Script = rootProject.layout.buildDirectory.file("js/node_modules/c8/bin/c8.js")

tasks.withType<KotlinJsTest>().matching { it.name == "jsNodeTest" }.configureEach {
	environment("NODE_V8_COVERAGE", jsV8CoverageDir.get().asFile.absolutePath)
	outputs.dir(jsV8CoverageDir)
	// node appends one dump per process, drop the dumps of previous runs before the tests start
	doFirst {
		val dir = jsV8CoverageDir.get().asFile
		dir.deleteRecursively()
		dir.mkdirs()
	}
	finalizedBy("jsCoverageReport")
}


tasks.register<Exec>("jsCoverageReport") {
	group = "verification"
	description = "Turns the V8 coverage collected during jsNodeTest into istanbul-style " +
		"coverage reports (lcov, html) via c8"
	// module has no js tests (or jsNodeTest has not run yet) -> no coverage dumps -> nothing to report
	onlyIf { jsV8CoverageDir.get().asFile.listFiles().orEmpty().any { it.extension == "json" } }

	inputs.files(fileTree(jsV8CoverageDir) { include("*.json") })
	inputs.file(c8Script)
	outputs.dir(jsCoverageReportDir)
	// run c8 from the root project so that the include pattern matches; the compiled js of all
	// modules lives in the rootProject's build dir and c8 only matches files within its cwd
	workingDir(rootProject.projectDir)
	doFirst {
		executable = nodeExecutable.get()
		args(
			listOf(
				c8Script.get().asFile.absolutePath,
				"report",
				"--temp-directory=${jsV8CoverageDir.get().asFile.absolutePath}",
				// only the js compiled from atrium modules; stdlib, mocha & co live next to them
				// in the same kotlin dir or under node_modules and are of no interest to us
				"--include=**/kotlin/atrium-*.js",
				// apply include/exclude before remapping via sourcemaps, i.e. on the compiled js
				"--exclude-after-remap=false",
				"--reporter=lcov",
				"--reporter=html",
				"--reporter=text-summary",
				"--report-dir=${jsCoverageReportDir.get().asFile.absolutePath}"
			)
		)
	}
}
