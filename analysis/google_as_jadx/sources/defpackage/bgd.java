package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: bgd  reason: default package */
/* loaded from: classes.dex */
public final class bgd implements mod {
    private final /* synthetic */ int l;
    public static final mod k = new bgd(10);
    static final mod j = new bgd(9);
    static final mod i = new bgd(8);
    static final mod h = new bgd(7);
    public static final mod g = new bgd(6);
    static final mod f = new bgd(5);
    static final mod e = new bgd(4);
    static final mod d = new bgd(3);
    static final mod c = new bgd(2);
    static final mod b = new bgd(1);
    static final mod a = new bgd(0);

    private bgd(int i2) {
        this.l = i2;
    }

    @Override // defpackage.mod
    public final boolean a(int i2) {
        switch (this.l) {
            case 0:
                return a.K(i2);
            case 1:
                if (bgc.b(i2) != null) {
                    return true;
                }
                return false;
            case 2:
                return a.L(i2);
            case 3:
                if (bge.b(i2) != null) {
                    return true;
                }
                return false;
            case 4:
                if (bgf.b(i2) != null) {
                    return true;
                }
                return false;
            case Barcode.PRODUCT /* 5 */:
                if (bgg.b(i2) != null) {
                    return true;
                }
                return false;
            case Barcode.SMS /* 6 */:
                return a.M(i2);
            case Barcode.TEXT /* 7 */:
                return a.N(i2);
            case 8:
                return a.M(i2);
            case Barcode.WIFI /* 9 */:
                return a.M(i2);
            default:
                return a.M(i2);
        }
    }
}
