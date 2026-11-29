package lab3;

import java.math.BigDecimal;

public final class Area {
    private static final BigDecimal ZERO = BigDecimal.ZERO;
    private static final BigDecimal TWO = new BigDecimal("2");
    private static final BigDecimal FOUR = new BigDecimal("4");

    private Area() {}

    public static boolean contains(BigDecimal x, BigDecimal y, BigDecimal r) {
        boolean xNonNeg = x.compareTo(ZERO) >= 0;
        boolean xNonPos = x.compareTo(ZERO) <= 0;
        boolean yNonNeg = y.compareTo(ZERO) >= 0;
        boolean yNonPos = y.compareTo(ZERO) <= 0;

        if (xNonNeg && yNonNeg) {
            BigDecimal left = x.multiply(x).add(y.multiply(y)).multiply(FOUR);
            return left.compareTo(r.multiply(r)) <= 0;
        }

        if (xNonNeg && yNonPos) {
            return x.compareTo(r) <= 0
                    && y.multiply(TWO).compareTo(r.negate()) >= 0;
        }

        if (xNonPos && yNonPos) {
            BigDecimal side = x.add(y.multiply(TWO)).add(r);
            return side.compareTo(ZERO) >= 0 && x.compareTo(r.negate()) >= 0;
        }

        return false;
    }
}