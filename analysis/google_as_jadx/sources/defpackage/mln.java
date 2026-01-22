package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mln  reason: default package */
/* loaded from: classes.dex */
public final class mln extends mnz implements mpl {
    public static final mln a;
    private static volatile mpr b;
    private int c;
    private mlk e;
    private byte f = 2;
    private mmy d = mmy.b;

    static {
        mln mlnVar = new mln();
        a = mlnVar;
        mnz.registerDefaultInstance(mln.class, mlnVar);
    }

    private mln() {
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        byte b2;
        switch (mnyVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.f);
            case 1:
                if (obj == null) {
                    b2 = 0;
                } else {
                    b2 = 1;
                }
                this.f = b2;
                return null;
            case 2:
                return newMessageInfo(a, "\u0001\u0002\u0000\u0001\u0001\u0004\u0002\u0000\u0000\u0002\u0001ᔊ\u0000\u0004ᐉ\u0003", new Object[]{"c", "d", "e"});
            case 3:
                return new mln();
            case 4:
                return new mns(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = b;
                if (mprVar == null) {
                    synchronized (mln.class) {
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
