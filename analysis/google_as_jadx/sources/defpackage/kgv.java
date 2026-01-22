package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: kgv  reason: default package */
/* loaded from: classes.dex */
public final class kgv extends mnv implements mpl {
    public static final kgv a;
    private static volatile mpr b;
    private int c;
    private mls d;
    private msl e;
    private kgo f;
    private byte g = 2;

    static {
        kgv kgvVar = new kgv();
        a = kgvVar;
        mnz.registerDefaultInstance(kgv.class, kgvVar);
    }

    private kgv() {
        emptyProtobufList();
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        byte b2;
        switch (mnyVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.g);
            case 1:
                if (obj == null) {
                    b2 = 0;
                } else {
                    b2 = 1;
                }
                this.g = b2;
                return null;
            case 2:
                return newMessageInfo(a, "\u0004\u0003\u0000\u0001\b\u0015\u0003\u0000\u0000\u0003\bᐉ\u0007\u0013ᐉ\u0011\u0015ᐉ\u0013", new Object[]{"c", "d", "e", "f"});
            case 3:
                return new kgv();
            case 4:
                return new mnu(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = b;
                if (mprVar == null) {
                    synchronized (kgv.class) {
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
