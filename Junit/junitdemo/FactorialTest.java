package junitdemo;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import org.junit.Test;

/**
 * Tests for Factorial using equivalence partitioning and boundary values.
 * C1: n < 0 (invalid), C2: 0 <= n <= 12 (valid), C3: n > 12 (invalid).
 */
public class FactorialTest {

	@Test
	public void testFactorialNegativeClass() {
		try {
			Factorial.factorial(-10);
			fail();
		} catch (Exception e) {
			if (e instanceof IllegalArgumentException) {
				assertTrue(true);
			} else {
				fail();
			}
		}
	}

	@Test
	public void testFactorialValidClass() {
		try {
			assertEquals(5040, Factorial.factorial(7));
		} catch (Exception e) {
			fail();
		}
	}

	@Test
	public void testFactorialTooLargeClass() {
		try {
			Factorial.factorial(58);
			fail();
		} catch (Exception e) {
			if (e instanceof IllegalArgumentException) {
				assertTrue(true);
			} else {
				fail();
			}
		}
	}

	@Test
	public void testFactorial0() {
		try {
			assertEquals(1, Factorial.factorial(0));
		} catch (Exception e) {
			fail();
		}
	}

	@Test
	public void testFactorial12() {
		try {
			assertEquals(479001600, Factorial.factorial(12));
		} catch (Exception e) {
			fail();
		}
	}

	@Test
	public void testFactorialMinus1() {
		try {
			Factorial.factorial(-1);
			fail();
		} catch (Exception e) {
			if (e instanceof IllegalArgumentException) {
				assertTrue(true);
			} else {
				fail();
			}
		}
	}

	@Test
	public void testFactorial1() {
		try {
			assertEquals(1, Factorial.factorial(1));
		} catch (Exception e) {
			fail();
		}
	}

	@Test
	public void testFactorial11() {
		try {
			assertEquals(39916800, Factorial.factorial(11));
		} catch (Exception e) {
			fail();
		}
	}

	@Test
	public void testFactorial13() {
		try {
			Factorial.factorial(13);
			fail();
		} catch (Exception e) {
			if (e instanceof IllegalArgumentException) {
				assertTrue(true);
			} else {
				fail();
			}
		}
	}
}
