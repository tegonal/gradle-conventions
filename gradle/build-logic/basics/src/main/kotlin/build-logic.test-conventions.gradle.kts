//
//    __                          __
//   / /____ ___ ____  ___  ___ _/ /       This script is provided to you by https://github.com/tegonal/gradle-conventions
//  / __/ -_) _ `/ _ \/ _ \/ _ `/ /        Copyright 2026 Tegonal Genossenschaft, Switzerland <info@tegonal.com>
//  \__/\__/\_, /\___/_//_/\_,_/_/         It is licensed under Apache License, Version 2.0
//         /___/                           Please report bugs and contribute back your improvements
//
//                                         Version: v0.1.0-SNAPSHOT
//######  Description  #############
//
//  Prints test results also in case the a test task doesn't run this time (because it is up to date).
//
//##################################

import org.gradle.api.tasks.testing.logging.TestLogEvent


project.tasks.configureEach<AbstractTestTask> {
	val memoizedTestStatusProvider = determineMemoizedTestStatusProvider(name)
	outputs.file(memoizedTestStatusProvider)

	testLogging {
		events(
			TestLogEvent.STANDARD_OUT,
			TestLogEvent.STANDARD_ERROR
		)
	}

	addTestListener(object : TestListener {
		override fun beforeSuite(suite: TestDescriptor) {}
		override fun beforeTest(testDescriptor: TestDescriptor) {}
		override fun afterTest(testDescriptor: TestDescriptor, result: TestResult) {}
		override fun afterSuite(suite: TestDescriptor, result: TestResult) {
			val memoizedTestStatus = memoizedTestStatusProvider.get().asFile

			// vlsi-gradle-extension shows summary only on failure, we want to see succeeded and skipped also in other cases
			if (suite.parent == null && result.failedTestCount == 0L) {
				val status =
					"Result: ${result.resultType} (${result.successfulTestCount} succeeded, ${result.failedTestCount} failed, ${result.skippedTestCount} skipped)"
				logger.lifecycle(status)
				memoizedTestStatus.writeText(status)
			} else {
				memoizedTestStatus.delete()
			}
		}
	})
}

project.afterEvaluate {
	project.tasks.withType<AbstractTestTask>().forEach { testTask ->
		val outputTask = outputLastTestStatus(testTask.name)

		testTask.finalizedBy(outputTask)
	}
}

private fun determineMemoizedTestStatusProvider(name: String) =
	project.layout.buildDirectory.file(
		"test-results/memoize-previous-state-$name.txt"
	)

private fun outputLastTestStatus(
	testTaskName: String,
): TaskProvider<Task> {
	val memoizedStatusProvider = determineMemoizedTestStatusProvider(testTaskName)

	return project.tasks.register("output-last-status-for-$testTaskName") {
		description = "output the last test status if the task does not need to be re-run"

		// Note, we don't define an input on memoizedStatusProvider on purpose because we want
		// that the task always runs (Gradle cannot determine if the task is up-to-date or not and re-executes)
		// Similarly, we don't define an output because otherwise Gradle will re-run the test task which defines the
		// output as well.

		doLast {
			val memoizedStatus = memoizedStatusProvider.get().asFile
			if (memoizedStatus.exists()) {
				val status = memoizedStatus.readText()
				val prefix = "Result: "
				if (status.startsWith(prefix)) {
					memoizedStatus.writeText(status.substringAfter(prefix))
				} else {
					logger.lifecycle("Last status of :$testTaskName was: $status")
				}
			}
		}
	}
}
