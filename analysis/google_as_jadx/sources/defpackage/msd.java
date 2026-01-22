package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: msd  reason: default package */
/* loaded from: classes.dex */
public final class msd implements mod {
    private final /* synthetic */ int m;
    public static final mod l = new msd(11);
    public static final mod k = new msd(10);
    public static final mod j = new msd(9);
    public static final mod i = new msd(8);
    public static final mod h = new msd(7);
    public static final mod g = new msd(6);
    public static final mod f = new msd(5);
    public static final mod e = new msd(4);
    public static final mod d = new msd(3);
    public static final mod c = new msd(2);
    public static final mod b = new msd(1);
    public static final mod a = new msd(0);

    private msd(int i2) {
        this.m = i2;
    }

    @Override // defpackage.mod
    public final boolean a(int i2) {
        switch (this.m) {
            case 0:
                if (mse.b(i2) != null) {
                    return true;
                }
                break;
            case 1:
                if (msc.b(i2) != null) {
                    return true;
                }
                return false;
            case 2:
                if (msf.b(i2) != null) {
                    return true;
                }
                return false;
            case 3:
                if (msg.b(i2) != null) {
                    return true;
                }
                return false;
            case 4:
                if (msh.b(i2) != null) {
                    return true;
                }
                return false;
            case Barcode.PRODUCT /* 5 */:
                if (mic.N(i2) != 0) {
                    return true;
                }
                return false;
            case Barcode.SMS /* 6 */:
                return a.M(i2);
            case Barcode.TEXT /* 7 */:
                if (dor.J(i2) != 0) {
                    return true;
                }
                return false;
            case 8:
                return a.P(i2);
            case Barcode.WIFI /* 9 */:
                if (msi.b(i2) != null) {
                    return true;
                }
                return false;
            case Barcode.GEO /* 10 */:
                if (msj.b(i2) != null) {
                    return true;
                }
                return false;
            default:
                if (mic.L(i2) != 0) {
                    return true;
                }
                break;
        }
        return false;
    }
}
