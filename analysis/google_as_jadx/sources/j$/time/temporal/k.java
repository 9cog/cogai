package j$.time.temporal;

import j$.util.Objects;
/* loaded from: classes2.dex */
public abstract /* synthetic */ class k {
    static final p a = new n(1);
    static final p b = new n(2);
    static final p c = new n(3);
    static final p d = new n(4);
    static final p e = new n(5);
    static final p f = new n(6);
    static final p g = new n(7);

    public static int a(TemporalAccessor temporalAccessor, o oVar) {
        r w = temporalAccessor.w(oVar);
        if (w.h()) {
            long A = temporalAccessor.A(oVar);
            if (w.i(A)) {
                return (int) A;
            }
            String valueOf = String.valueOf(oVar);
            String valueOf2 = String.valueOf(w);
            throw new RuntimeException("Invalid value for " + valueOf + " (valid values " + valueOf2 + "): " + A);
        }
        String valueOf3 = String.valueOf(oVar);
        throw new RuntimeException("Invalid field " + valueOf3 + " for get() method, use getLong() instead");
    }

    public static Temporal b(Temporal temporal, long j, TemporalUnit temporalUnit) {
        long j2;
        if (j == Long.MIN_VALUE) {
            temporal = temporal.e(Long.MAX_VALUE, temporalUnit);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return temporal.e(j2, temporalUnit);
    }

    public static Object c(TemporalAccessor temporalAccessor, p pVar) {
        if (pVar != a && pVar != b && pVar != c) {
            return pVar.h(temporalAccessor);
        }
        return null;
    }

    public static r d(TemporalAccessor temporalAccessor, o oVar) {
        if (oVar instanceof a) {
            if (temporalAccessor.g(oVar)) {
                return ((a) oVar).o();
            }
            throw new RuntimeException("Unsupported field: ".concat(String.valueOf(oVar)));
        }
        Objects.requireNonNull(oVar, "field");
        return oVar.G(temporalAccessor);
    }

    public static p e() {
        return b;
    }

    public static p f() {
        return f;
    }

    public static p g() {
        return g;
    }

    public static /* synthetic */ int h(int i) {
        int i2 = i % 7;
        if (i2 == 0) {
            return 0;
        }
        if ((((i ^ 7) >> 31) | 1) <= 0) {
            return i2 + 7;
        }
        return i2;
    }

    public static p i() {
        return d;
    }

    public static p j() {
        return c;
    }

    public static p k() {
        return e;
    }

    public static p l() {
        return a;
    }
}
