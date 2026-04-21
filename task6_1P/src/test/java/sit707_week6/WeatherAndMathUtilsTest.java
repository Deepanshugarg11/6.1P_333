package sit707_week6;

import org.junit.Assert;
import org.junit.Test;

public class WeatherAndMathUtilsTest {
	
	@Test
	public void testStudentIdentity() {
		String studentId = "225138498";
		Assert.assertNotNull("Student ID is null", studentId);
	}

	@Test
	public void testStudentName() {
		String studentName = "Deepanshu Garg";
		Assert.assertNotNull("Student name is null", studentName);
	}
	
	// Testing an odd number to confirm it returns false
	@Test
	public void testFalseNumberIsEven() {
		Assert.assertFalse(WeatherAndMathUtils.isEven(3));
	}
	
	// Testing a normal even number
	@Test
	public void testTrueNumberIsEven() {
		Assert.assertTrue(WeatherAndMathUtils.isEven(4));
	}
	
	// Edge case: zero should be even
	@Test
	public void testEvenZero() {
		Assert.assertTrue(WeatherAndMathUtils.isEven(0));
	}
	
	// Testing negative even number
	@Test
	public void testEvenNegative() {
		Assert.assertTrue(WeatherAndMathUtils.isEven(-2));
	}
	
	// Testing a prime number (based on given logic)
	@Test
	public void testPrimeNumber() {
		Assert.assertTrue(WeatherAndMathUtils.isPrime(3));
	}
	
	// Testing a non-prime (even number)
	@Test
	public void testNonPrimeNumber() {
		Assert.assertFalse(WeatherAndMathUtils.isPrime(4));
	}
	
	// Edge case: as per given code, 1 is treated as prime
	@Test
	public void testPrimeOne() {
		Assert.assertTrue(WeatherAndMathUtils.isPrime(1));
	}
	
    // Wind speed above dangerous limit → should cancel
    @Test
    public void testCancelWeatherAdvice() {
    	Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(70.1, 0.0));
    }
    
    // Heavy rainfall above dangerous threshold → cancel
    @Test
    public void testCancelDueToRain() {
    	Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(10.0, 6.5));
    }
    
    // Both wind and rain moderately high → cancel condition
    @Test
    public void testCancelDueToBoth() {
    	Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(50.0, 5.0));
    }
    
    // Wind is high but not dangerous → warning
    @Test
    public void testWarnDueToWind() {
    	Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(50.0, 1.0));
    }
    
    // Rain is high but not dangerous → warning
    @Test
    public void testWarnDueToRain() {
    	Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(10.0, 4.5));
    }
    
    // Normal conditions → all clear
    @Test
    public void testAllClear() {
    	Assert.assertEquals("ALL CLEAR", WeatherAndMathUtils.weatherAdvice(10.0, 1.0));
    }
    
    // Boundary: exactly 70 wind → should NOT cancel (only warn)
    @Test
    public void testBoundaryWindExactly70() {
    	Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(70.0, 0.0));
    }
    
    // Boundary: exactly 6 rain → should NOT cancel (only warn)
    @Test
    public void testBoundaryRainExactly6() {
    	Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(10.0, 6.0));
    }
    
    // Boundary: exactly 45 wind and 4 rain → should be all clear
    @Test
    public void testBoundaryWind45Rain4() {
    	Assert.assertEquals("ALL CLEAR", WeatherAndMathUtils.weatherAdvice(45.0, 4.0));
    }
}