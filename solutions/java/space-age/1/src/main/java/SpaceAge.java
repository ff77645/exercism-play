import java.math.*;

class SpaceAge {

    private final double ONE_EARTH_YEAR = 31_557_600;
    double seconds;
    SpaceAge(double seconds) {
        this.seconds = seconds;
    }

    double getSeconds() {
        return seconds;
    }

    double onEarth() {
        return new BigDecimal(seconds).divide(new BigDecimal(ONE_EARTH_YEAR),2,RoundingMode.HALF_EVEN).doubleValue();
    }

    double onMercury() {
        return new BigDecimal(onEarth()).divide(new BigDecimal(0.2408467),2,RoundingMode.HALF_EVEN).doubleValue();
    }

    double onVenus() {
        return new BigDecimal(onEarth()).divide(new BigDecimal(0.61519726),2,RoundingMode.HALF_EVEN).doubleValue();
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
