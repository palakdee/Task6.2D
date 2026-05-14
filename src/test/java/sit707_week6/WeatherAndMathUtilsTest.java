package sit707_week6;

import org.junit.Assert;
import org.junit.Test;

public class WeatherAndMathUtilsTest {

    @Test
    public void testStudentIdentity() {
        String studentId = "YOUR_STUDENT_ID";
        Assert.assertNotNull("Student ID is null", studentId);
    }

    @Test
    public void testStudentName() {
        String studentName = "Palak Deep Kaur";
        Assert.assertNotNull("Student name is null", studentName);
    }

    @Test
    public void testTrueNumberIsEven() {
        Assert.assertTrue(WeatherAndMathUtils.isEven(10));
    }

    @Test
    public void testFalseNumberIsEven() {
        Assert.assertFalse(WeatherAndMathUtils.isEven(7));
    }

    @Test
    public void testZeroIsEven() {
        Assert.assertTrue(WeatherAndMathUtils.isEven(0));
    }

    @Test
    public void testNegativeEvenNumber() {
        Assert.assertTrue(WeatherAndMathUtils.isEven(-4));
    }

    @Test
    public void testPrimeNumber() {
        Assert.assertTrue(WeatherAndMathUtils.isPrime(7));
    }

    @Test
    public void testOneIsNotPrime() {
        Assert.assertFalse(WeatherAndMathUtils.isPrime(1));
    }

    @Test
    public void testNegativeNumberIsNotPrime() {
        Assert.assertFalse(WeatherAndMathUtils.isPrime(-5));
    }

    @Test
    public void testCompositeNumberIsNotPrime() {
        Assert.assertFalse(WeatherAndMathUtils.isPrime(9));
    }

    @Test
    public void testCancelWeatherAdviceByWindSpeed() {
        Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(70.1, 0.0));
    }

    @Test
    public void testCancelWeatherAdviceByRainfall() {
        Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(20.0, 6.1));
    }

    @Test
    public void testCancelWeatherAdviceByCombinedConditions() {
        Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(46.0, 4.1));
    }

    @Test
    public void testWarnWeatherAdviceByWindSpeed() {
        Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(46.0, 0.0));
    }

    @Test
    public void testWarnWeatherAdviceByRainfall() {
        Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(20.0, 4.1));
    }

    @Test
    public void testAllClearWeatherAdvice() {
        Assert.assertEquals("ALL CLEAR", WeatherAndMathUtils.weatherAdvice(20.0, 2.0));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNegativeWindSpeedThrowsException() {
        WeatherAndMathUtils.weatherAdvice(-1.0, 2.0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNegativeRainfallThrowsException() {
        WeatherAndMathUtils.weatherAdvice(20.0, -1.0);
    }
}