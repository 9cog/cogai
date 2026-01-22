package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mru  reason: default package */
/* loaded from: classes.dex */
public final class mru implements mod {
    private final /* synthetic */ int v;
    public static final mod u = new mru(20);
    public static final mod t = new mru(19);
    public static final mod s = new mru(18);
    public static final mod r = new mru(17);
    public static final mod q = new mru(16);
    public static final mod p = new mru(15);
    public static final mod o = new mru(14);
    public static final mod n = new mru(13);
    public static final mod m = new mru(12);
    public static final mod l = new mru(11);
    public static final mod k = new mru(10);
    public static final mod j = new mru(9);
    public static final mod i = new mru(8);
    public static final mod h = new mru(7);
    public static final mod g = new mru(6);
    public static final mod f = new mru(5);
    public static final mod e = new mru(4);
    public static final mod d = new mru(3);
    public static final mod c = new mru(2);
    public static final mod b = new mru(1);
    public static final mod a = new mru(0);

    private mru(int i2) {
        this.v = i2;
    }

    @Override // defpackage.mod
    public final boolean a(int i2) {
        switch (this.v) {
            case 0:
                if (mrv.b(i2) != null) {
                    return true;
                }
                break;
            case 1:
                if (mrt.b(i2) != null) {
                    return true;
                }
                return false;
            case 2:
                return a.M(i2);
            case 3:
                return a.M(i2);
            case 4:
                return a.M(i2);
            case Barcode.PRODUCT /* 5 */:
                if (dor.J(i2) != 0) {
                    return true;
                }
                return false;
            case Barcode.SMS /* 6 */:
                if (mrw.b(i2) != null) {
                    return true;
                }
                return false;
            case Barcode.TEXT /* 7 */:
                return a.M(i2);
            case 8:
                if (mrx.b(i2) != null) {
                    return true;
                }
                return false;
            case Barcode.WIFI /* 9 */:
                if (dor.z(i2) != 0) {
                    return true;
                }
                return false;
            case Barcode.GEO /* 10 */:
                if (mic.M(i2) != 0) {
                    return true;
                }
                return false;
            case Barcode.CALENDAR_EVENT /* 11 */:
                if (mry.b(i2) != null) {
                    return true;
                }
                return false;
            case Barcode.DRIVER_LICENSE /* 12 */:
                return a.P(i2);
            case Barcode.BOARDING_PASS /* 13 */:
                return a.O(i2);
            case 14:
                return a.L(i2);
            case 15:
                if (mic.N(i2) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (mic.N(i2) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (mrz.b(i2) != null) {
                    return true;
                }
                return false;
            case 18:
                if (msa.b(i2) != null) {
                    return true;
                }
                return false;
            case 19:
                if (dor.A(i2) != 0) {
                    return true;
                }
                return false;
            default:
                if (msb.b(i2) != null) {
                    return true;
                }
                break;
        }
        return false;
    }
}
