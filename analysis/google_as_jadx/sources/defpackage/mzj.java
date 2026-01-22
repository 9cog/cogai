package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mzj  reason: default package */
/* loaded from: classes.dex */
public final class mzj extends mnv implements mpl {
    public static final mzj a;
    private static volatile mpr d;
    public int b;
    public int c;
    private byte e = 2;

    static {
        mzj mzjVar = new mzj();
        a = mzjVar;
        mnz.registerDefaultInstance(mzj.class, mzjVar);
    }

    private mzj() {
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        byte b;
        switch (mnyVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.e);
            case 1:
                if (obj == null) {
                    b = 0;
                } else {
                    b = 1;
                }
                this.e = b;
                return null;
            case 2:
                return newMessageInfo(a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"b", "c", mzr.b});
            case 3:
                return new mzj();
            case 4:
                return new mnu(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = d;
                if (mprVar == null) {
                    synchronized (mzj.class) {
                        mprVar = d;
                        if (mprVar == null) {
                            mprVar = new mnt(a);
                            d = mprVar;
                        }
                    }
                }
                return mprVar;
            default:
                throw null;
        }
    }
}
