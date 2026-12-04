package qinchenpu.nowcoder.BISHI;

import java.util.Scanner;

/**
 * @author qinchenpu
 * @project java-code-training
 * @Date 2026/12/03
 * @CopyRight 版权所有 (C) QIN CHENPU.
 */
public class BISHI42 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        long n = in.nextLong();
        long k = in.nextLong();
        System.out.println(sumModFast(n, k));
    }

    /**
     * 暴力枚举：逐项累加 k mod i
     * 逻辑直观，但复杂度 O(min(n, k))，k 接近 10^9 时会超时
     */
    public static long sumMod(long n, long k) {
        long ans = 0;
        if (n < k) {
            for (long i = 2; i <= n; i++) {
                ans += k % i;
            }
        } else {
            for (long i = 2; i <= k - 1; i++) {
                ans += k % i;
            }
            ans += (n - k) * k;
        }
        return ans;
    }

    /**
     * 求 sum_{i=1}^{n} (k mod i)
     * k mod i = k - i * (k / i)，而 k / i 的取值只有 O(sqrt(k)) 种，
     * 因此把 k / i 相同的连续区间合并后整体计算
     */
    public static long sumModFast(long n, long k) {
        long ans = 0;
        long limit = Math.min(n, k);
        long i = 1;
        while (i <= limit) {
            long q = k / i;
            // 取 k / j == q 的最大 j
            long r = k / q;
            if (r > limit) {
                r = limit;
            }
            long cnt = r - i + 1;
            // 该区间内 k mod j 之和 = cnt * k - q * (i + i + 1 + ... + r)
            // (i + r) * cnt 必为偶数，先乘后除避免精度丢失
            long rangeSum = (i + r) * cnt / 2;
            ans += cnt * k - q * rangeSum;
            i = r + 1;
        }
        // i > k 时 k mod i = k
        if (n > k) {
            ans += (n - k) * k;
        }
        return ans;
    }
}
