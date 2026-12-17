package com.tegonal.gradle.samples

import org.junit.jupiter.api.Assumptions.assumeTrue
import kotlin.test.Test
import kotlin.test.assertEquals

class FooTest {

	@Test
	fun foo() {
		assertEquals("foo", Foo().foo())
	}

	@Test
	fun bar() {
		assumeTrue(false, "because we want to see skipped in the output")
	}
}
