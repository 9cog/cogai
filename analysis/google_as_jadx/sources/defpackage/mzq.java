package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mzq  reason: default package */
/* loaded from: classes.dex */
public final class mzq extends mnv implements mpl {
    public static final mzq a;
    private static volatile mpr g;
    public int b;
    public long d;
    public mzi e;
    private byte h = 2;
    public moo c = mnz.emptyProtobufList();
    public moo f = emptyProtobufList();

    static {
        mzq mzqVar = new mzq();
        a = mzqVar;
        mnz.registerDefaultInstance(mzq.class, mzqVar);
    }

    private mzq() {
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
                return newMessageInfo(a, "\u0001\u0004\u0000\u0001\u0001\u0012\u0004\u0000\u0002\u0000\u0001\u001a\u0002ဂ\u0000\u0003ဉ\u0001\u0012\u001b", new Object[]{"b", "c", "d", "e", "f", nag.class});
            case 3:
                return new mzq();
            case 4:
                return new mnu(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = g;
                if (mprVar == null) {
                    synchronized (mzq.class) {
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
