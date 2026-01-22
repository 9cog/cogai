package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: nce  reason: default package */
/* loaded from: classes.dex */
public final class nce extends mnz implements mpl {
    public static final nce a;
    private static volatile mpr f;
    public long b;
    public long c;
    public mzz e;
    private int g;
    private byte h = 2;
    public moo d = emptyProtobufList();

    static {
        nce nceVar = new nce();
        a = nceVar;
        mnz.registerDefaultInstance(nce.class, nceVar);
    }

    private nce() {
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
                return newMessageInfo(a, "\u0004\u0004\u0000\u0001\u0001\u0005\u0004\u0000\u0001\u0001\u0001\u0002\u0002\u0002\u0004\u001b\u0005ᐉ\u0000", new Object[]{"g", "b", "c", "d", ncd.class, "e"});
            case 3:
                return new nce();
            case 4:
                return new mns(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = f;
                if (mprVar == null) {
                    synchronized (nce.class) {
                        mprVar = f;
                        if (mprVar == null) {
                            mprVar = new mnt(a);
                            f = mprVar;
                        }
                    }
                }
                return mprVar;
            default:
                throw null;
        }
    }
}
