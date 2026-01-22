package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: cug  reason: default package */
/* loaded from: classes.dex */
public final class cug extends Exception {
    public final int a;

    public cug(String str, Throwable th) {
        super(str, th);
        this.a = 35;
    }

    public static int a(int i) {
        if (i == 0) {
            return 35;
        }
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 != 5) {
                                return 21;
                            }
                            return 25;
                        }
                        return 24;
                    }
                    return 23;
                }
                return 22;
            }
            return 20;
        }
        return 19;
    }

    public static int b(int i) {
        if (i == 0) {
            return 35;
        }
        switch (i - 1) {
            case 0:
                return 2;
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 5;
            case 4:
                return 6;
            case Barcode.PRODUCT /* 5 */:
                return 7;
            case Barcode.SMS /* 6 */:
                return 8;
            case Barcode.TEXT /* 7 */:
                return 9;
            case 8:
                return 10;
            case Barcode.WIFI /* 9 */:
                return 11;
            case Barcode.GEO /* 10 */:
                return 12;
            case Barcode.CALENDAR_EVENT /* 11 */:
                return 13;
            case Barcode.DRIVER_LICENSE /* 12 */:
                return 14;
            case Barcode.BOARDING_PASS /* 13 */:
                return 15;
            case 14:
                return 17;
            case 15:
                return 16;
            default:
                return 18;
        }
    }

    public cug(String str, Throwable th, int i) {
        super(str, th);
        this.a = i;
    }
}
