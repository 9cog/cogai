package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: fmq  reason: default package */
/* loaded from: classes.dex */
public final class fmq implements mod {
    private final /* synthetic */ int j;
    static final mod i = new fmq(8);
    static final mod h = new fmq(7);
    static final mod g = new fmq(6);
    public static final mod f = new fmq(5);
    static final mod e = new fmq(4);
    static final mod d = new fmq(3);
    static final mod c = new fmq(2);
    static final mod b = new fmq(1);
    static final mod a = new fmq(0);

    private fmq(int i2) {
        this.j = i2;
    }

    @Override // defpackage.mod
    public final boolean a(int i2) {
        fmx fmxVar;
        switch (this.j) {
            case 0:
                return a.M(i2);
            case 1:
                return a.M(i2);
            case 2:
                switch (i2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case Barcode.PRODUCT /* 5 */:
                    case Barcode.SMS /* 6 */:
                    case Barcode.TEXT /* 7 */:
                    case 8:
                    case Barcode.WIFI /* 9 */:
                    case Barcode.GEO /* 10 */:
                    case Barcode.CALENDAR_EVENT /* 11 */:
                    case Barcode.DRIVER_LICENSE /* 12 */:
                    case Barcode.BOARDING_PASS /* 13 */:
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                        return true;
                    default:
                        return false;
                }
            case 3:
                if (dor.z(i2) == 0) {
                    return false;
                }
                return true;
            case 4:
                return a.M(i2);
            case Barcode.PRODUCT /* 5 */:
                if (dor.A(i2) == 0) {
                    return false;
                }
                return true;
            case Barcode.SMS /* 6 */:
                return a.M(i2);
            case Barcode.TEXT /* 7 */:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    fmxVar = null;
                                } else {
                                    fmxVar = fmx.HYPHEN;
                                }
                            } else {
                                fmxVar = fmx.EMPTY;
                            }
                        } else {
                            fmxVar = fmx.NEWLINE;
                        }
                    } else {
                        fmxVar = fmx.SPACE;
                    }
                } else {
                    fmxVar = fmx.UNKNOWN;
                }
                if (fmxVar == null) {
                    return false;
                }
                return true;
            default:
                return a.M(i2);
        }
    }
}
