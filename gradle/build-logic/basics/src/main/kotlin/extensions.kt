//
//    __                          __
//   / /____ ___ ____  ___  ___ _/ /       This script is provided to you by https://github.com/tegonal/gradle-conventions
//  / __/ -_) _ `/ _ \/ _ \/ _ `/ /        Copyright 2026 Tegonal Genossenschaft, Switzerland <info@tegonal.com>
//  \__/\__/\_, /\___/_//_/\_,_/_/         It is licensed under Apache License, Version 2.0
//         /___/                           Please report bugs and contribute back your improvements
//
//                                         Version: v0.1.0-SNAPSHOT
//##################################

@file:Suppress("unused") // some functions are public and are used in consuming projects

import org.gradle.api.DomainObjectCollection
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.plugins.PluginManager
import org.gradle.kotlin.dsl.withType


fun Project.prefixedProject(name: String): Project = project(":${rootProject.name}-$name")

// copied from com.github.vlsi.gradle.dsl.configureEach (also Apache-2.0),
// using this instead so that we don't have to import the function
inline fun <reified E : Any> DomainObjectCollection<in E>.configureEach(noinline configuration: E.() -> Unit) =
	withType().configureEach(configuration)

inline fun <reified T : Plugin<Project>> PluginManager.apply(): Unit = apply(T::class.java)

fun ifEnvVariableTrue(name: String, action: () -> Unit) {
	if (isEnvVariableTrue(name)) {
		action()
	}
}

fun isEnvVariableTrue(name: String): Boolean = System.getenv(name).toBoolean()
