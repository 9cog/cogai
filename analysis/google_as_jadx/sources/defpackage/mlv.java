package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mlv  reason: default package */
/* loaded from: classes.dex */
final class mlv implements mod {
    private final /* synthetic */ int c;
    static final mod b = new mlv(1);
    static final mod a = new mlv(0);

    private mlv(int i) {
        this.c = i;
    }

    @Override // defpackage.mod
    public final boolean a(int i) {
        if (this.c != 0) {
            switch (i) {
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
                case 16:
                    return true;
                case 15:
                default:
                    return false;
            }
        }
        switch (i) {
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
                return true;
            default:
                return false;
        }
    }
}
