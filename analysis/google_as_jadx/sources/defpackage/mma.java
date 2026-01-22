package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mma  reason: default package */
/* loaded from: classes.dex */
public final class mma extends mnz implements mpl {
    public static final mma a;
    private static volatile mpr b;
    private int c;
    private byte e = 2;
    private String d = "";

    static {
        mma mmaVar = new mma();
        a = mmaVar;
        mnz.registerDefaultInstance(mma.class, mmaVar);
    }

    private mma() {
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        byte b2;
        switch (mnyVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.e);
            case 1:
                if (obj == null) {
                    b2 = 0;
                } else {
                    b2 = 1;
                }
                this.e = b2;
                return null;
            case 2:
                return newMessageInfo(a, "\u0004\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0001\u0002ᔈ\u0001", new Object[]{"c", "d"});
            case 3:
                return new mma();
            case 4:
                return new mns(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = b;
                if (mprVar == null) {
                    synchronized (mma.class) {
                        mprVar = b;
                        if (mprVar == null) {
                            mprVar = new mnt(a);
                            b = mprVar;
                        }
                    }
                }
                return mprVar;
            default:
                throw null;
        }
    }
}
