package lab.fibonacci;

import java.math.BigInteger;

public class P16Fibonacci {
    public static BigInteger[] generate(int count) {
        if (count < 0) {
            throw new IllegalArgumentException("The term count cannot be negative.");
        }

        BigInteger[] terms = new BigInteger[count];
        BigInteger a = BigInteger.ZERO;
        BigInteger b = BigInteger.ONE;
        for (int i = 0; i < count; i++) {
            terms[i] = a;
            BigInteger next = a.add(b);
            a = b;
            b = next;
        }
        return terms;
    }
}
