package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import java.math.RoundingMode;
/* compiled from: PG */
/* renamed from: lxl  reason: default package */
/* loaded from: classes.dex */
public final class lxl {
    static {
        Math.log(2.0d);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
        if (java.lang.Math.abs(r8 - r4) == 0.5d) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(double d, RoundingMode roundingMode) {
        double d2;
        long j;
        long j2;
        int i;
        boolean z;
        if (mgb.ak(d)) {
            boolean z2 = true;
            switch (lxk.a[roundingMode.ordinal()]) {
                case 1:
                    mgb.af(b(d));
                    d2 = d;
                    break;
                case 2:
                    if (d < 0.0d && !b(d)) {
                        j = (long) d;
                        j2 = -1;
                        d2 = j + j2;
                        break;
                    }
                    d2 = d;
                    break;
                case 3:
                    if (d > 0.0d && !b(d)) {
                        j = (long) d;
                        j2 = 1;
                        d2 = j + j2;
                        break;
                    }
                    d2 = d;
                    break;
                case 4:
                    d2 = d;
                    break;
                case Barcode.PRODUCT /* 5 */:
                    if (!b(d)) {
                        j = (long) d;
                        if (d > 0.0d) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        j2 = i;
                        d2 = j + j2;
                        break;
                    }
                    d2 = d;
                    break;
                case Barcode.SMS /* 6 */:
                    d2 = Math.rint(d);
                    break;
                case Barcode.TEXT /* 7 */:
                    d2 = Math.rint(d);
                    if (Math.abs(d - d2) == 0.5d) {
                        d2 = d + Math.copySign(0.5d, d);
                        break;
                    }
                    break;
                case 8:
                    d2 = Math.rint(d);
                    break;
                default:
                    throw new AssertionError();
            }
            if (d2 > -2.147483649E9d) {
                z = true;
            } else {
                z = false;
            }
            if (d2 >= 2.147483648E9d) {
                z2 = false;
            }
            if (z & z2) {
                return (int) d2;
            }
            throw new ArithmeticException("rounded value is out of range for input " + d + " and rounding mode " + String.valueOf(roundingMode));
        }
        throw new ArithmeticException("input is infinite or NaN");
    }

    public static boolean b(double d) {
        long j;
        if (!mgb.ak(d)) {
            return false;
        }
        if (d == 0.0d) {
            return true;
        }
        hgz.ab(mgb.ak(d), "not a normal value");
        int exponent = Math.getExponent(d);
        long doubleToRawLongBits = Double.doubleToRawLongBits(d) & 4503599627370495L;
        if (exponent == -1023) {
            j = doubleToRawLongBits + doubleToRawLongBits;
        } else {
            j = doubleToRawLongBits | 4503599627370496L;
        }
        if (52 - Long.numberOfTrailingZeros(j) > Math.getExponent(d)) {
            return false;
        }
        return true;
    }
}
