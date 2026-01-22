package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: lxi  reason: default package */
/* loaded from: classes.dex */
final class lxi implements mod {
    private final /* synthetic */ int k;
    static final mod j = new lxi(9);
    static final mod i = new lxi(8);
    static final mod h = new lxi(7);
    static final mod g = new lxi(6);
    static final mod f = new lxi(5);
    static final mod e = new lxi(4);
    static final mod d = new lxi(3);
    static final mod c = new lxi(2);
    static final mod b = new lxi(1);
    static final mod a = new lxi(0);

    private lxi(int i2) {
        this.k = i2;
    }

    @Override // defpackage.mod
    public final boolean a(int i2) {
        lxj lxjVar;
        switch (this.k) {
            case 0:
                if (lre.s(i2) != 0) {
                    return true;
                }
                return false;
            case 1:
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
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                        return true;
                    default:
                        return false;
                }
            case 2:
                if (lre.q(i2) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (dor.C(i2) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (lre.s(i2) != 0) {
                    return true;
                }
                return false;
            case Barcode.PRODUCT /* 5 */:
                if (dor.C(i2) != 0) {
                    return true;
                }
                return false;
            case Barcode.SMS /* 6 */:
                if (lre.o(i2) != 0) {
                    return true;
                }
                return false;
            case Barcode.TEXT /* 7 */:
                if (mgb.am(i2) != 0) {
                    return true;
                }
                return false;
            case 8:
                if (dor.C(i2) != 0) {
                    return true;
                }
                return false;
            default:
                switch (i2) {
                    case 0:
                        lxjVar = lxj.UNKNOWN;
                        break;
                    case 1:
                        lxjVar = lxj.GROUP_NOT_FOUND;
                        break;
                    case 2:
                        lxjVar = lxj.NEW_BUILD_ID;
                        break;
                    case 3:
                        lxjVar = lxj.NEW_VARIANT_ID;
                        break;
                    case 4:
                        lxjVar = lxj.NEW_VERSION_NUMBER;
                        break;
                    case Barcode.PRODUCT /* 5 */:
                        lxjVar = lxj.DIFFERENT_FILES;
                        break;
                    case Barcode.SMS /* 6 */:
                        lxjVar = lxj.DIFFERENT_STALE_LIFETIME;
                        break;
                    case Barcode.TEXT /* 7 */:
                        lxjVar = lxj.DIFFERENT_EXPIRATION_DATE;
                        break;
                    case 8:
                        lxjVar = lxj.DIFFERENT_DOWNLOAD_CONDITIONS;
                        break;
                    case Barcode.WIFI /* 9 */:
                        lxjVar = lxj.DIFFERENT_ALLOWED_READERS;
                        break;
                    case Barcode.GEO /* 10 */:
                        lxjVar = lxj.DIFFERENT_DOWNLOAD_POLICY;
                        break;
                    case Barcode.CALENDAR_EVENT /* 11 */:
                        lxjVar = lxj.DIFFERENT_EXPERIMENT_INFO;
                        break;
                    case Barcode.DRIVER_LICENSE /* 12 */:
                        lxjVar = lxj.DIFFERENT_CUSTOM_METADATA;
                        break;
                    default:
                        lxjVar = null;
                        break;
                }
                if (lxjVar != null) {
                    return true;
                }
                return false;
        }
    }
}
