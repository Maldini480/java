public class Fraction {
    private int numerator;
    private int denominator;

    public Fraction(int numerator, int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Denominator cannot be zero");
        }
        // keep the sign in the numerator
        if (denominator < 0) {
            numerator = -numerator;
            denominator = -denominator;
        }
        this.numerator = numerator;
        this.denominator = denominator;
    }

    private static int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }

    public Fraction reduce() {
        int g = gcd(numerator, denominator);
        if (g == 0) {
            return this;
        }
        return new Fraction(numerator / g, denominator / g);
    }

    // a/b + c/d = (a*d + c*b) / (b*d), then reduced
    public Fraction add(Fraction other) {
        int num = numerator * other.denominator + other.numerator * denominator;
        int den = denominator * other.denominator;
        return new Fraction(num, den).reduce();
    }

    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }
}
