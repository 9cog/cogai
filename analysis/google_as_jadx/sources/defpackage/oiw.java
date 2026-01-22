package defpackage;
/* compiled from: PG */
/* renamed from: oiw  reason: default package */
/* loaded from: classes.dex */
public final class oiw implements Comparable {
    public static final /* synthetic */ int b = 0;
    private static final long c;
    private static final long d;
    public final long a;

    static {
        int i = oix.a;
        c = ogy.f(4611686018427387903L);
        d = ogy.f(-4611686018427387903L);
    }

    public /* synthetic */ oiw(long j) {
        this.a = j;
    }

    public static int a(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 >= 0 && (((int) j3) & 1) != 0) {
            int i = (((int) j) & 1) - (((int) j2) & 1);
            if (k(j)) {
                return -i;
            }
            return i;
        }
        int i2 = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        if (i2 < 0) {
            return -1;
        }
        if (i2 != 0) {
            return 1;
        }
        return 0;
    }

    public static final long b(long j) {
        if (h(j) && g(j)) {
            return c(j);
        }
        return d(j, oiy.c);
    }

    public static final long c(long j) {
        return j >> 1;
    }

    public static final long d(long j, oiy oiyVar) {
        oiy oiyVar2;
        ogo.e(oiyVar, "unit");
        if (j == c) {
            return Long.MAX_VALUE;
        }
        if (j == d) {
            return Long.MIN_VALUE;
        }
        if (i(j)) {
            oiyVar2 = oiy.a;
        } else {
            oiyVar2 = oiy.c;
        }
        return ogl.w(c(j), oiyVar2, oiyVar);
    }

    public static String e(long j) {
        int d2;
        int d3;
        int d4;
        long j2;
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        if (j == 0) {
            return "0s";
        }
        if (j == c) {
            return "Infinity";
        }
        if (j == d) {
            return "-Infinity";
        }
        StringBuilder sb = new StringBuilder();
        boolean k = k(j);
        if (k) {
            sb.append('-');
        }
        if (k(j)) {
            long c2 = c(j);
            int i3 = oix.a;
            long j3 = -c2;
            j = (((int) j) & 1) + j3 + j3;
        }
        long d5 = d(j, oiy.g);
        int i4 = 0;
        if (j(j)) {
            d2 = 0;
        } else {
            d2 = (int) (d(j, oiy.f) % 24);
        }
        if (j(j)) {
            d3 = 0;
        } else {
            d3 = (int) (d(j, oiy.e) % 60);
        }
        if (j(j)) {
            d4 = 0;
        } else {
            d4 = (int) (d(j, oiy.d) % 60);
        }
        if (j(j)) {
            i = 0;
        } else {
            boolean h = h(j);
            long c3 = c(j);
            if (h) {
                j2 = ogy.g(c3 % 1000);
            } else {
                j2 = c3 % 1000000000;
            }
            i = (int) j2;
        }
        if (d5 != 0) {
            z = true;
        } else {
            z = false;
        }
        if (d2 != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (d3 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (d4 == 0) {
            if (i != 0) {
                z4 = true;
                d4 = 0;
            } else {
                i = 0;
                d4 = 0;
                z4 = false;
            }
        } else {
            z4 = true;
        }
        if (z) {
            sb.append(d5);
            sb.append('d');
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (z2 || (z && (z3 || z4))) {
            int i5 = i2 + 1;
            if (i2 > 0) {
                sb.append(' ');
            }
            sb.append(d2);
            sb.append('h');
            i2 = i5;
        }
        if (z3 || (z4 && (z2 || z))) {
            int i6 = i2 + 1;
            if (i2 > 0) {
                sb.append(' ');
            }
            sb.append(d3);
            sb.append('m');
            i2 = i6;
        }
        if (z4) {
            int i7 = i2 + 1;
            if (i2 > 0) {
                sb.append(' ');
            }
            if (d4 == 0) {
                if (!z && !z2 && !z3) {
                    if (i >= 1000000) {
                        m(sb, i / 1000000, i % 1000000, 6, "ms");
                    } else if (i >= 1000) {
                        m(sb, i / 1000, i % 1000, 3, "us");
                    } else {
                        sb.append(i);
                        sb.append("ns");
                    }
                    i2 = i7;
                }
            } else {
                i4 = d4;
            }
            m(sb, i4, i, 9, "s");
            i2 = i7;
        }
        if (k && i2 > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }

    public static final boolean f(long j, long j2) {
        if (j == j2) {
            return true;
        }
        return false;
    }

    public static final boolean g(long j) {
        if (!j(j)) {
            return true;
        }
        return false;
    }

    public static final boolean h(long j) {
        if ((((int) j) & 1) == 1) {
            return true;
        }
        return false;
    }

    public static final boolean i(long j) {
        if ((((int) j) & 1) == 0) {
            return true;
        }
        return false;
    }

    public static final boolean j(long j) {
        if (j != c && j != d) {
            return false;
        }
        return true;
    }

    public static final boolean k(long j) {
        if (j < 0) {
            return true;
        }
        return false;
    }

    public static final long l(long j, long j2) {
        long h = ogy.h(j2);
        long j3 = j + h;
        if (j3 >= -4611686018426L && j3 < 4611686018427L) {
            long g = j2 - ogy.g(h);
            int i = oix.a;
            long g2 = ogy.g(j3) + g;
            return g2 + g2;
        }
        return ogy.f(ogl.m(j3, -4611686018427387903L, 4611686018427387903L));
    }

    private static final void m(StringBuilder sb, int i, int i2, int i3, String str) {
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            String H = ogy.H(String.valueOf(i2), i3);
            int i4 = -1;
            int length = H.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (H.charAt(length) != '0') {
                        i4 = length;
                        break;
                    } else if (i5 < 0) {
                        break;
                    } else {
                        length = i5;
                    }
                }
            }
            int i6 = i4 + 1;
            if (i6 < 3) {
                sb.append((CharSequence) H, 0, i6);
            } else {
                sb.append((CharSequence) H, 0, ((i4 + 3) / 3) * 3);
            }
        }
        sb.append(str);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return a(this.a, ((oiw) obj).a);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof oiw) && this.a == ((oiw) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return a.l(this.a);
    }

    public final String toString() {
        return e(this.a);
    }
}
