package org.algorithms;

import java.util.*;

/**
 * 常用算法技巧：取模运算 (Modulo)
 * 取模运算在算法中有广泛应用
 */
public class ModuloTechniques {

    private static final int MOD = 1_000_000_007;  // 常用大质数模数

    /**
     * 1. 大数相加取模
     * (a + b) % mod = ((a % mod) + (b % mod)) % mod
     */
    public static long addMod(long a, long b, long mod) {
        return ((a % mod) + (b % mod)) % mod;
    }

    /**
     * 2. 大数相乘取模
     * (a * b) % mod = ((a % mod) * (b % mod)) % mod
     */
    public static long multiplyMod(long a, long b, long mod) {
        return ((a % mod) * (b % mod)) % mod;
    }

    /**
     * 3. 大数相减取模（注意结果可能为负）
     */
    public static long subtractMod(long a, long b, long mod) {
        return ((a % mod) - (b % mod) + mod) % mod;
    }

    /**
     * 4. 快速幂取模
     * 计算 base^exp % mod
     * 时间复杂度: O(log exp)
     */
    public static long fastPower(long base, long exp, long mod) {
        long result = 1;
        base = base % mod;
        while (exp > 0) {
            if ((exp & 1) == 1) {  // exp为奇数
                result = multiplyMod(result, base, mod);
            }
            exp >>= 1;
            base = multiplyMod(base, base, mod);
        }
        return result;
    }

    /**
     * 5. 模逆元（费马小定理）
     * 当 mod 为质数时，a^(-1) ≡ a^(mod-2) (mod mod)
     */
    public static long modInverse(long a, long mod) {
        return fastPower(a, mod - 2, mod);
    }

    /**
     * 6. 除法取模
     * (a / b) % mod = (a * b^(-1)) % mod
     */
    public static long divideMod(long a, long b, long mod) {
        return multiplyMod(a, modInverse(b, mod), mod);
    }

    /**
     * 7. 阶乘取模
     */
    public static long factorialMod(int n, long mod) {
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result = multiplyMod(result, i, mod);
        }
        return result;
    }

    /**
     * 8. 组合数 C(n, k) 取模
     * C(n, k) = n! / (k! * (n-k)!)
     */
    public static long combinationMod(int n, int k, long mod) {
        if (k > n || k < 0) return 0;
        if (k == 0 || k == n) return 1;

        // 预计算阶乘和逆元
        long[] fact = new long[n + 1];
        long[] invFact = new long[n + 1];
        fact[0] = 1;
        for (int i = 1; i <= n; i++) {
            fact[i] = multiplyMod(fact[i - 1], i, mod);
        }
        invFact[n] = modInverse(fact[n], mod);
        for (int i = n - 1; i >= 0; i--) {
            invFact[i] = multiplyMod(invFact[i + 1], i + 1, mod);
        }

        return multiplyMod(multiplyMod(fact[n], invFact[k], mod), invFact[n - k], mod);
    }

    /**
     * 9. 判断素数
     */
    public static boolean isPrime(long n) {
        if (n < 2) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (long i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    /**
     * 10. 最大公约数 (GCD)
     */
    public static long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    /**
     * 11. 最小公倍数 (LCM)
     */
    public static long lcm(long a, long b) {
        return a / gcd(a, b) * b;  // 先除后乘防止溢出
    }

    /**
     * 12. 扩展欧几里得算法
     * 求 ax + by = gcd(a, b) 的解
     * @return gcd(a, b)
     */
    public static long extendedGcd(long a, long b, long[] xy) {
        if (b == 0) {
            xy[0] = 1;
            xy[1] = 0;
            return a;
        }
        long gcd = extendedGcd(b, a % b, xy);
        long temp = xy[0];
        xy[0] = xy[1];
        xy[1] = temp - (a / b) * xy[1];
        return gcd;
    }

    /**
     * 13. 中国剩余定理
     * 求解 x ≡ r1 (mod m1), x ≡ r2 (mod m2) 的最小正整数解
     */
    public static long crt(long r1, long m1, long r2, long m2) {
        long[] xy = new long[2];
        long g = extendedGcd(m1, m2, xy);
        if ((r2 - r1) % g != 0) return -1;  // 无解

        long lcm = m1 / g * m2;
        long x = (r1 + m1 * (r2 - r1) / g % (m2 / g) * xy[0]) % lcm;
        return (x + lcm) % lcm;
    }

    public static void main(String[] args) {
        System.out.println("=== 取模运算技巧 ===\n");

        // 大数运算
        System.out.println("(10^18 + 10^18) % MOD = " + addMod((long)1e18, (long)1e18, MOD));
        System.out.println("(10^9 * 10^9) % MOD = " + multiplyMod((long)1e9, (long)1e9, MOD));

        // 快速幂
        System.out.println("\n2^100 % MOD = " + fastPower(2, 100, MOD));
        System.out.println("3^1000 % MOD = " + fastPower(3, 1000, MOD));

        // 模逆元
        System.out.println("\n3的模逆元 = " + modInverse(3, MOD));
        System.out.println("验证: 3 * " + modInverse(3, MOD) + " % MOD = " +
                          multiplyMod(3, modInverse(3, MOD), MOD));

        // 组合数
        System.out.println("\nC(10, 3) % MOD = " + combinationMod(10, 3, MOD));
        System.out.println("C(100, 50) % MOD = " + combinationMod(100, 50, MOD));

        // GCD/LCM
        System.out.println("\ngcd(48, 18) = " + gcd(48, 18));
        System.out.println("lcm(12, 18) = " + lcm(12, 18));

        // 扩展欧几里得
        long[] xy = new long[2];
        long g = extendedGcd(35, 15, xy);
        System.out.println("\n35x + 15y = gcd(35,15)");
        System.out.println("gcd = " + g + ", x = " + xy[0] + ", y = " + xy[1]);
        System.out.println("验证: 35*" + xy[0] + " + 15*" + xy[1] + " = " + (35*xy[0] + 15*xy[1]));

        // 中国剩余定理
        System.out.println("\n中国剩余定理:");
        System.out.println("x ≡ 2 (mod 3), x ≡ 3 (mod 5)");
        System.out.println("x = " + crt(2, 3, 3, 5));
    }
}