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
	id("java-base")
	id("build-logic.basics")
}

java {
	toolchain {
		languageVersion.set(JavaLanguageVersion.of(buildParameters.java.toolchainVersion))
	}
	project.afterEvaluate {
		@Suppress("UnstableApiUsage")
		consistentResolution {
			useCompileClasspathVersions()
		}
	}
}


tasks.configureEach<JavaCompile> {
	options.apply {
		encoding = "UTF-8"
		release.set(buildParameters.java.releaseVersion)
		//gt-placeholder-java-compiler-args-start
		compilerArgs.add("-Xlint:deprecation")
		//gt-placeholder-java-compiler-args-end
		if (buildParameters.java.werror) {
			compilerArgs.add("-Werror")
		}
	}
}
