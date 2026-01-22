package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: lsc  reason: default package */
/* loaded from: classes.dex */
public final class lsc implements Comparable, Serializable {
    public final double a;

    public lsc(double d) {
        this.a = d;
    }

    public static lsc a(double d) {
        return new lsc(d * 0.017453292519943295d);
    }

    public static lsc b(int i) {
        return a(i * 1.0E-7d);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        double d = ((lsc) obj).a;
        double d2 = this.a;
        if (d2 < d) {
            return -1;
        }
        if (d2 <= d) {
            return 0;
        }
        return 1;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lsc) || this.a != ((lsc) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.a);
        return (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
    }

    public final String toString() {
        return (this.a * 57.29577951308232d) + "d";
    }

    public lsc() {
        this(0.0d);
    }
}
