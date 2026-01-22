package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: hvg  reason: default package */
/* loaded from: classes.dex */
final class hvg implements mod {
    private final /* synthetic */ int j;
    static final mod i = new hvg(8);
    static final mod h = new hvg(7);
    static final mod g = new hvg(6);
    static final mod f = new hvg(5);
    static final mod e = new hvg(4);
    static final mod d = new hvg(3);
    static final mod c = new hvg(2);
    static final mod b = new hvg(1);
    static final mod a = new hvg(0);

    private hvg(int i2) {
        this.j = i2;
    }

    @Override // defpackage.mod
    public final boolean a(int i2) {
        switch (this.j) {
            case 0:
                return a.K(i2);
            case 1:
                return a.K(i2);
            case 2:
                return a.K(i2);
            case 3:
                return a.M(i2);
            case 4:
                return a.K(i2);
            case Barcode.PRODUCT /* 5 */:
                return a.K(i2);
            case Barcode.SMS /* 6 */:
                return a.M(i2);
            case Barcode.TEXT /* 7 */:
                return a.M(i2);
            default:
                if (hvr.b(i2) != null) {
                    return true;
                }
                return false;
        }
    }
}
