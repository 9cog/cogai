package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mza  reason: default package */
/* loaded from: classes.dex */
public final class mza extends mnv implements mpl {
    public static final mza a;
    private static volatile mpr m;
    public int b;
    public myo c;
    public mys d;
    public myz e;
    public myu f;
    public mxv h;
    public mxy j;
    public nai k;
    public myn l;
    private mya n;
    private byte o = 2;
    public String g = "";

    static {
        mza mzaVar = new mza();
        a = mzaVar;
        mnz.registerDefaultInstance(mza.class, mzaVar);
    }

    private mza() {
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        byte b;
        switch (mnyVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.o);
            case 1:
                if (obj == null) {
                    b = 0;
                } else {
                    b = 1;
                }
                this.o = b;
                return null;
            case 2:
                return newMessageInfo(a, "\u0001\n\u0000\u0001\u0001\u0014\n\u0000\u0000\u0002\u0001ဉ\u0000\u0002ᐉ\u0001\u0003ᐉ\u0002\u0006ဉ\u0005\u0007ဈ\u0006\tဉ\b\nဉ\t\fဉ\u000b\u0011ဉ\n\u0014ဉ\u0012", new Object[]{"b", "c", "d", "e", "f", "g", "h", "j", "n", "k", "l"});
            case 3:
                return new mza();
            case 4:
                return new mnu(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = m;
                if (mprVar == null) {
                    synchronized (mza.class) {
                        mprVar = m;
                        if (mprVar == null) {
                            mprVar = new mnt(a);
                            m = mprVar;
                        }
                    }
                }
                return mprVar;
            default:
                throw null;
        }
    }
}
