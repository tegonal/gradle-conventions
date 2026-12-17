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
	kotlin("jvm")
	id("build-logic.kotlin-jvm-conventions")
}

dependencies {
	testImplementation(kotlin("test"))

	testImplementation(platform("org.junit:junit-bom:5.10.2"))
	testImplementation("org.junit.jupiter:junit-jupiter")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")

}
