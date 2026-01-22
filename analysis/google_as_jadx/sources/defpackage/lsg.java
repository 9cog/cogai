package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: lsg  reason: default package */
/* loaded from: classes.dex */
public final class lsg implements Comparable, Serializable {
    public final double a;
    public final double b;
    public final double c;

    public lsg(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0024, code lost:
        if (r10.c < r11.c) goto L19;
     */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        lsg lsgVar = (lsg) obj;
        double d = lsgVar.a;
        double d2 = this.a;
        int i = -1;
        if (d2 >= d) {
            if (d >= d2) {
                double d3 = this.b;
                double d4 = lsgVar.b;
                if (d3 >= d4) {
                    if (d4 >= d3) {
                    }
                }
            }
            i = 1;
            if (d2 == d && this.b == lsgVar.b && this.c == lsgVar.c) {
                return 0;
            }
        }
        return i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lsg)) {
            return false;
        }
        lsg lsgVar = (lsg) obj;
        if (this.a != lsgVar.a || this.b != lsgVar.b || this.c != lsgVar.c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(Math.abs(this.a)) + 646;
        long doubleToLongBits2 = doubleToLongBits + (doubleToLongBits * 37) + Double.doubleToLongBits(Math.abs(this.b));
        long doubleToLongBits3 = doubleToLongBits2 + (37 * doubleToLongBits2) + Double.doubleToLongBits(Math.abs(this.c));
        return (int) (doubleToLongBits3 ^ (doubleToLongBits3 >>> 32));
    }

    public final String toString() {
        return "(" + this.a + ", " + this.b + ", " + this.c + ")";
    }

    public lsg() {
        this(0.0d, 0.0d, 0.0d);
    }
}
