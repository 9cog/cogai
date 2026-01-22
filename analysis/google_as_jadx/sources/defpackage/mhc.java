package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mhc  reason: default package */
/* loaded from: classes.dex */
public final class mhc extends mnz implements mpl {
    public static final mhc a;
    private static volatile mpr g;
    public int b;
    public mha c;
    public mhg d;
    public mgx e;
    public mhh f;
    private byte h = 2;

    static {
        mhc mhcVar = new mhc();
        a = mhcVar;
        mnz.registerDefaultInstance(mhc.class, mhcVar);
    }

    private mhc() {
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        byte b;
        switch (mnyVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.h);
            case 1:
                if (obj == null) {
                    b = 0;
                } else {
                    b = 1;
                }
                this.h = b;
                return null;
            case 2:
                return newMessageInfo(a, "\u0004\u0004\u0000\u0001\u0001\u0006\u0004\u0000\u0000\u0001\u0001ဉ\u0000\u0003ဉ\u0001\u0005ᐉ\u0003\u0006ဉ\u0004", new Object[]{"b", "c", "d", "e", "f"});
            case 3:
                return new mhc();
            case 4:
                return new mns(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = g;
                if (mprVar == null) {
                    synchronized (mhc.class) {
                        mprVar = g;
                        if (mprVar == null) {
                            mprVar = new mnt(a);
                            g = mprVar;
                        }
                    }
                }
                return mprVar;
            default:
                throw null;
        }
    }
}
