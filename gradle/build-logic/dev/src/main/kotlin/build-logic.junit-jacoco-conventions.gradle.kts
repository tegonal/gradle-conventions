//
//    __                          __
//   / /____ ___ ____  ___  ___ _/ /       This script is provided to you by https://github.com/tegonal/gradle-conventions
//  / __/ -_) _ `/ _ \/ _ \/ _ `/ /        Copyright 2026 Tegonal Genossenschaft, Switzerland <info@tegonal.com>
//  \__/\__/\_, /\___/_//_/\_,_/_/         It is licensed under Apache License, Version 2.0
//         /___/                           Please report bugs and contribute back your improvements
//
//                                         Version: v0.1.0-SNAPSHOT
//##################################

import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import org.jetbrains.kotlin.gradle.targets.jvm.KotlinJvmTarget

plugins {
	id("build-logic.java-conventions")
	jacoco
}

val junitImplementation = configurations.create("junitImplementation") {
	isCanBeResolved = false
	isCanBeConsumed = false
}
val junitRuntimeOnly = configurations.create("junitRuntimeOnly") {
	isCanBeResolved = false
	isCanBeConsumed = false
}

dependencies {
	//gt-placeholder-junit-start
	junitImplementation(platform("org.junit:junit-bom:6.1.3"))
	//gt-placeholder-junit-end
	junitImplementation("org.junit.jupiter:junit-jupiter")
	junitRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

jacoco {
	//gt-placeholder-jacoco-start
	toolVersion = "0.8.16"
	//gt-placeholder-jacoco-end
}

project.tasks.configureEach<Test> {
	useJUnitPlatform()
}

// plain java/kotlin-jvm projects
pluginManager.withPlugin("java-base") {
	configurations.named("testImplementation") { extendsFrom(junitImplementation) }
	configurations.named("testRuntimeOnly") { extendsFrom(junitRuntimeOnly) }

	tasks.named<Test>("test") {
		finalizedBy(tasks.named("jacocoTestReport"))
	}
}

pluginManager.withPlugin("org.jetbrains.kotlin.multiplatform") {
	extensions.configure<KotlinMultiplatformExtension> {
		targets.withType<KotlinJvmTarget>().configureEach {
			val main = compilations.getByName("main")
			val testSourceSet = compilations.getByName("test").defaultSourceSet
			val testTask = testRuns.getByName("test").executionTask
			val suffix = name.replaceFirstChar { it.uppercase() }

			configurations.named(testSourceSet.implementationConfigurationName) {
				extendsFrom(junitImplementation)
			}
			configurations.named(testSourceSet.runtimeOnlyConfigurationName) {
				extendsFrom(junitRuntimeOnly)
			}

			val report = tasks.register<JacocoReport>("jacoco${suffix}TestReport") {
				group = LifecycleBasePlugin.VERIFICATION_GROUP
				description = "Generates code coverage for ${suffix}Test task"
				classDirectories.from(main.output.classesDirs)
				val paths = main.allKotlinSourceSets.map { it.kotlin.sourceDirectories }
				println("paths: ${paths.joinToString()}")
				sourceDirectories.from(paths)
				executionData(testTask.get())
			}

			testTask.configure { finalizedBy(report) }
		}
	}
}

