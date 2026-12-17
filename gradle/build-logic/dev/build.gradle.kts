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
	id("org.gradle.kotlin.kotlin-dsl")
}

dependencies {
    api(project(":basics"))
	//gt-placeholder-kotlin-version-start
	api("org.jetbrains.kotlin:kotlin-gradle-plugin:2.5.0")
	//gt-placeholder-kotlin-version-end
}
