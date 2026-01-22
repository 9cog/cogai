package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: fnx  reason: default package */
/* loaded from: classes.dex */
final class fnx implements mod {
    private final /* synthetic */ int l;
    static final mod k = new fnx(10);
    static final mod j = new fnx(9);
    static final mod i = new fnx(8);
    static final mod h = new fnx(7);
    static final mod g = new fnx(6);
    static final mod f = new fnx(5);
    static final mod e = new fnx(4);
    static final mod d = new fnx(3);
    static final mod c = new fnx(2);
    static final mod b = new fnx(1);
    static final mod a = new fnx(0);

    private fnx(int i2) {
        this.l = i2;
    }

    @Override // defpackage.mod
    public final boolean a(int i2) {
        switch (this.l) {
            case 0:
                return a.O(i2);
            case 1:
                return a.N(i2);
            case 2:
                return a.M(i2);
            case 3:
                return a.L(i2);
            case 4:
                if (dor.E(i2) != 0) {
                    return true;
                }
                return false;
            case Barcode.PRODUCT /* 5 */:
                if (foh.b(i2) != null) {
                    return true;
                }
                return false;
            case Barcode.SMS /* 6 */:
                return a.O(i2);
            case Barcode.TEXT /* 7 */:
                return a.P(i2);
            case 8:
                return a.O(i2);
            case Barcode.WIFI /* 9 */:
                return a.N(i2);
            default:
                if (dor.F(i2) != 0) {
                    return true;
                }
                return false;
        }
    }
}
