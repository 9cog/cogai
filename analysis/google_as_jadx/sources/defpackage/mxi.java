package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mxi  reason: default package */
/* loaded from: classes.dex */
public final class mxi extends mnv implements mpl {
    public static final mxi a;
    private static volatile mpr e;
    public int b;
    public mqg c;
    public mxh d;
    private byte f = 2;

    static {
        mxi mxiVar = new mxi();
        a = mxiVar;
        mnz.registerDefaultInstance(mxi.class, mxiVar);
    }

    private mxi() {
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        byte b;
        switch (mnyVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.f);
            case 1:
                if (obj == null) {
                    b = 0;
                } else {
                    b = 1;
                }
                this.f = b;
                return null;
            case 2:
                return newMessageInfo(a, "\u0001\u0002\u0000\u0001\u0001\u0006\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0006ဉ\u0001", new Object[]{"b", "c", "d"});
            case 3:
                return new mxi();
            case 4:
                return new mnu(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = e;
                if (mprVar == null) {
                    synchronized (mxi.class) {
                        mprVar = e;
                        if (mprVar == null) {
                            mprVar = new mnt(a);
                            e = mprVar;
                        }
                    }
                }
                return mprVar;
            default:
                throw null;
        }
    }
}
