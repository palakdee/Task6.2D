package sit707_week6;

public class WeatherAndMathUtils {

    public static final double DANGEROUS_WINDSPEED = 70.0;
    public static final double DANGEROUS_RAINFALL = 6.0;
    public static final double CONCERNING_WINDSPEED = 45.0;
    public static final double CONCERNING_RAINFALL = 4.0;

    public static String weatherAdvice(double windSpeed, double precipitation) {

        if (windSpeed < 0 || precipitation < 0) {
            throw new IllegalArgumentException("Weather values cannot be negative");
        }

        if (windSpeed > DANGEROUS_WINDSPEED || precipitation > DANGEROUS_RAINFALL
                || (windSpeed > CONCERNING_WINDSPEED && precipitation > CONCERNING_RAINFALL)) {
            return "CANCEL";
        } else if (windSpeed > CONCERNING_WINDSPEED || precipitation > CONCERNING_RAINFALL) {
            return "WARN";
        }

        return "ALL CLEAR";
    }

    public static boolean isEven(int a) {
        return a % 2 == 0;
    }

    public static boolean isPrime(int n) {

        if (n <= 1) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }
}