package j$.util.stream;

import j$.util.Spliterator;
/* loaded from: classes2.dex */
abstract class K2 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static long a(long j, long j2, long j3) {
        if (j < 0) {
            return -1L;
        }
        return Math.max(-1L, Math.min(j - j2, j3));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long b(long j, long j2) {
        long j3 = j2 >= 0 ? j + j2 : Long.MAX_VALUE;
        if (j3 >= 0) {
            return j3;
        }
        return Long.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Spliterator c(EnumC0170t3 enumC0170t3, Spliterator spliterator, long j, long j2) {
        long j3;
        long j4;
        if (j2 >= 0) {
            j3 = j + j2;
        } else {
            j3 = Long.MAX_VALUE;
        }
        if (j3 >= 0) {
            j4 = j3;
        } else {
            j4 = Long.MAX_VALUE;
        }
        int i = I2.a[enumC0170t3.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return new L3((j$.util.P) spliterator, j, j4);
                    }
                    throw new IllegalStateException("Unknown shape ".concat(String.valueOf(enumC0170t3)));
                }
                return new L3((j$.util.W) spliterator, j, j4);
            }
            return new L3((Spliterator.OfInt) spliterator, j, j4);
        }
        return new M3(spliterator, j, j4);
    }

    private static int d(long j) {
        int i;
        int i2 = EnumC0165s3.t;
        if (j != -1) {
            i = EnumC0165s3.u;
        } else {
            i = 0;
        }
        return i | i2;
    }

    public static DoubleStream e(G g, long j, long j2) {
        if (j >= 0) {
            return new H2(g, d(j2), j, j2);
        }
        throw new IllegalArgumentException("Skip must be non-negative: " + j);
    }

    public static IntStream f(AbstractC0118j0 abstractC0118j0, long j, long j2) {
        if (j >= 0) {
            return new D2(abstractC0118j0, d(j2), j, j2);
        }
        throw new IllegalArgumentException("Skip must be non-negative: " + j);
    }

    public static InterfaceC0177v0 g(AbstractC0157r0 abstractC0157r0, long j, long j2) {
        if (j >= 0) {
            return new F2(abstractC0157r0, d(j2), j, j2);
        }
        throw new IllegalArgumentException("Skip must be non-negative: " + j);
    }

    public static Stream h(AbstractC0159r2 abstractC0159r2, long j, long j2) {
        if (j >= 0) {
            return new B2(abstractC0159r2, d(j2), j, j2);
        }
        throw new IllegalArgumentException("Skip must be non-negative: " + j);
    }
}
