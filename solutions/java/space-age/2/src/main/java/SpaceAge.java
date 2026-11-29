import java.math.*;

class SpaceAge {

    private final double ONE_EARTH_YEAR = 31_557_600;
    double seconds;
    double earth_year;
    SpaceAge(double seconds) {
        this.seconds = seconds;
        earth_year = seconds / ONE_EARTH_YEAR;
    }

    double getSeconds() {
        return seconds;
    }

    double onEarth() {
        return earth_year;
    }

    double onMercury() {
        return earth_year / 0.2408467;
    }

    double onVenus() {
        // return new BigDecimal(onEarth()).divide(new BigDecimal(0.61519726),2,RoundingMode.HALF_EVEN).doubleValue();
        return earth_year / 0.61519726;
    }

    double onMars() {
        return new BigDecimal(onEarth()).divide(new BigDecimal(1.8808158),2,RoundingMode.HALF_EVEN).doubleValue();
    }

    double onJupiter() {
        return new BigDecimal(onEarth()).divide(new BigDecimal(11.862615),2,RoundingMode.HALF_EVEN).doubleValue();
    }

    double onSaturn() {
        return new BigDecimal(onEarth()).divide(new BigDecimal(29.447498),2,RoundingMode.HALF_EVEN).doubleValue();
    }

    double onUranus() {
        return new BigDecimal(onEarth()).divide(new BigDecimal(84.016846),2,RoundingMode.HALF_EVEN).doubleValue();
    }

    double onNeptune() {
        return new BigDecimal(onEarth()).divide(new BigDecimal(164.79132),2,RoundingMode.HALF_EVEN).doubleValue();
    }

}
