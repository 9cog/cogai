package j$.time.format;

import java.math.BigInteger;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class j implements InterfaceC0044f {
    static final long[] f = {0, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000, 10000000000L};
    final j$.time.temporal.o a;
    final int b;
    final int c;
    private final G d;
    final int e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(j$.time.temporal.o oVar, int i, int i2, G g) {
        this.a = oVar;
        this.b = i;
        this.c = i2;
        this.d = g;
        this.e = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ G a(j jVar) {
        return jVar.d;
    }

    long b(z zVar, long j) {
        return j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c(w wVar) {
        int i = this.e;
        if (i != -1 && (i <= 0 || this.b != this.c || this.d != G.NOT_NEGATIVE)) {
            return false;
        }
        return true;
    }

    int d(w wVar, long j, int i, int i2) {
        return wVar.o(this.a, j, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public j e() {
        if (this.e == -1) {
            return this;
        }
        return new j(this.a, this.b, this.c, this.d, -1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public j f(int i) {
        int i2 = this.c;
        G g = this.d;
        return new j(this.a, this.b, i2, g, this.e + i);
    }

    @Override // j$.time.format.InterfaceC0044f
    public boolean o(z zVar, StringBuilder sb) {
        String l;
        j$.time.temporal.o oVar = this.a;
        Long e = zVar.e(oVar);
        if (e == null) {
            return false;
        }
        long b = b(zVar, e.longValue());
        D b2 = zVar.b();
        if (b == Long.MIN_VALUE) {
            l = "9223372036854775808";
        } else {
            l = Long.toString(Math.abs(b));
        }
        int length = l.length();
        int i = this.c;
        if (length <= i) {
            b2.getClass();
            int i2 = this.b;
            G g = this.d;
            if (b >= 0) {
                int i3 = AbstractC0041c.a[g.ordinal()];
                if (i3 != 1) {
                    if (i3 == 2) {
                        sb.append('+');
                    }
                } else if (i2 < 19 && b >= f[i2]) {
                    sb.append('+');
                }
            } else {
                int i4 = AbstractC0041c.a[g.ordinal()];
                if (i4 != 1 && i4 != 2 && i4 != 3) {
                    if (i4 == 4) {
                        String valueOf = String.valueOf(oVar);
                        throw new RuntimeException("Field " + valueOf + " cannot be printed as the value " + b + " cannot be negative according to the SignStyle");
                    }
                } else {
                    sb.append('-');
                }
            }
            for (int i5 = 0; i5 < i2 - l.length(); i5++) {
                sb.append('0');
            }
            sb.append(l);
            return true;
        }
        String valueOf2 = String.valueOf(oVar);
        throw new RuntimeException("Field " + valueOf2 + " cannot be printed as the value " + b + " exceeds the maximum print width of " + i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x0101, code lost:
        r5 = r13;
        r1 = r16;
        r9 = r17;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0171  */
    @Override // j$.time.format.InterfaceC0044f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int r(w wVar, CharSequence charSequence, int i) {
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        int i3;
        int i4;
        BigInteger bigInteger;
        long j;
        long j2;
        int i5;
        boolean z4;
        int length = charSequence.length();
        if (i == length) {
            return ~i;
        }
        char charAt = charSequence.charAt(i);
        wVar.g().getClass();
        int i6 = this.c;
        G g = this.d;
        int i7 = this.b;
        int i8 = 0;
        if (charAt == '+') {
            boolean l = wVar.l();
            if (i7 == i6) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (!g.o(true, l, z4)) {
                return ~i;
            }
            i2 = i + 1;
            z = false;
            z2 = true;
        } else {
            wVar.g().getClass();
            if (charAt == '-') {
                boolean l2 = wVar.l();
                if (i7 == i6) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!g.o(false, l2, z3)) {
                    return ~i;
                }
                i2 = i + 1;
                z = true;
            } else if (g == G.ALWAYS && wVar.l()) {
                return ~i;
            } else {
                i2 = i;
                z = false;
            }
            z2 = false;
        }
        if (!wVar.l() && !c(wVar)) {
            i3 = 1;
        } else {
            i3 = i7;
        }
        int i9 = i2 + i3;
        if (i9 > length) {
            return ~i2;
        }
        if (!wVar.l() && !c(wVar)) {
            i6 = 9;
        }
        int i10 = this.e;
        int max = Math.max(i10, 0) + i6;
        while (true) {
            BigInteger bigInteger2 = null;
            if (i8 < 2) {
                int min = Math.min(max + i2, length);
                int i11 = i2;
                long j3 = 0;
                while (true) {
                    if (i11 >= min) {
                        break;
                    }
                    int i12 = i11 + 1;
                    int a = wVar.g().a(charSequence.charAt(i11));
                    if (a < 0) {
                        if (i11 < i9) {
                            return ~i2;
                        }
                    } else {
                        if (i12 - i2 > 18) {
                            if (bigInteger2 == null) {
                                bigInteger2 = BigInteger.valueOf(j3);
                            }
                            i5 = min;
                            bigInteger2 = bigInteger2.multiply(BigInteger.TEN).add(BigInteger.valueOf(a));
                        } else {
                            i5 = min;
                            j3 = (j3 * 10) + a;
                        }
                        min = i5;
                        i11 = i12;
                    }
                }
                if (i10 <= 0 || i8 != 0) {
                    break;
                }
                max = Math.max(i3, (i11 - i2) - i10);
                i8++;
            } else {
                i4 = i2;
                bigInteger = null;
                j = 0;
                break;
            }
        }
        if (z) {
            if (bigInteger != null) {
                if (bigInteger.equals(BigInteger.ZERO) && wVar.l()) {
                    return ~(i2 - 1);
                }
                bigInteger = bigInteger.negate();
            } else if (j == 0 && wVar.l()) {
                return ~(i2 - 1);
            } else {
                j2 = -j;
                if (bigInteger == null) {
                    if (bigInteger.bitLength() > 63) {
                        bigInteger = bigInteger.divide(BigInteger.TEN);
                        i4--;
                    }
                    return d(wVar, bigInteger.longValue(), i2, i4);
                }
                return d(wVar, j2, i2, i4);
            }
        } else if (g == G.EXCEEDS_PAD && wVar.l()) {
            int i13 = i4 - i2;
            if (z2) {
                if (i13 <= i7) {
                    return ~(i2 - 1);
                }
            } else if (i13 > i7) {
                return ~i2;
            }
        }
        j2 = j;
        if (bigInteger == null) {
        }
    }

    public String toString() {
        j$.time.temporal.o oVar = this.a;
        G g = this.d;
        int i = this.c;
        int i2 = this.b;
        if (i2 == 1 && i == 19 && g == G.NORMAL) {
            String valueOf = String.valueOf(oVar);
            return "Value(" + valueOf + ")";
        } else if (i2 == i && g == G.NOT_NEGATIVE) {
            String valueOf2 = String.valueOf(oVar);
            return "Value(" + valueOf2 + "," + i2 + ")";
        } else {
            String valueOf3 = String.valueOf(oVar);
            String valueOf4 = String.valueOf(g);
            return "Value(" + valueOf3 + "," + i2 + "," + i + "," + valueOf4 + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public j(j$.time.temporal.o oVar, int i, int i2, G g, int i3) {
        this.a = oVar;
        this.b = i;
        this.c = i2;
        this.d = g;
        this.e = i3;
    }
}
