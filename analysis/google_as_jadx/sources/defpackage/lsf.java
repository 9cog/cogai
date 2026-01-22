package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: lsf  reason: default package */
/* loaded from: classes.dex */
public final class lsf implements Serializable {
    public final double a;
    public final double b;

    private lsf(double d, double d2) {
        this.a = d;
        this.b = d2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lsf) {
            lsf lsfVar = (lsf) obj;
            if (this.a == lsfVar.a && this.b == lsfVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.a) + 646;
        long doubleToLongBits2 = doubleToLongBits + (37 * doubleToLongBits) + Double.doubleToLongBits(this.b);
        return (int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32));
    }

    public final String toString() {
        return "(" + this.a + ", " + this.b + ")";
    }

    public lsf() {
        this(0.0d, 0.0d);
    }

    public lsf(lsc lscVar, lsc lscVar2) {
        this(lscVar.a, lscVar2.a);
    }
}
