package lab3;

import java.math.BigDecimal;

public final class Area {
    private Area() {}

    public static boolean contains(BigDecimal x, BigDecimal y, BigDecimal r) {
        BigDecimal halfR = r.divide(BigDecimal.valueOf(2));

        boolean rect = x.signum() >= 0 && x.compareTo(halfR) <= 0
                && y.signum() >= 0 && y.compareTo(r) <= 0;

        boolean triangle = x.signum() >= 0 && x.compareTo(r) <= 0
                && y.signum() <= 0 && y.compareTo(x.subtract(r)) >= 0;

        boolean circle = y.signum() >= 0 && x.multiply(x).add(y.multiply(y))
                .compareTo(r.multiply(r).divide(BigDecimal.valueOf(4))) <= 0;

        return rect || triangle || circle;
    }
}
