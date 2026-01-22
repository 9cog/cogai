package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mlr  reason: default package */
/* loaded from: classes.dex */
public final class mlr extends mnz implements mpl {
    public static final mlr a;
    private static volatile mpr c;
    public float b;
    private int d;
    private int e;
    private mlk f;
    private mlk g;
    private mlk h;
    private mlk i;
    private mln j;
    private byte k = 2;

    static {
        mlr mlrVar = new mlr();
        a = mlrVar;
        mnz.registerDefaultInstance(mlr.class, mlrVar);
    }

    private mlr() {
        emptyIntList();
        emptyProtobufList();
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        byte b;
        switch (mnyVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.k);
            case 1:
                if (obj == null) {
                    b = 0;
                } else {
                    b = 1;
                }
                this.k = b;
                return null;
            case 2:
                return newMessageInfo(a, "\u0001\u0007\u0000\u0001\u0001\b\u0007\u0000\u0000\u0006\u0001ᔄ\u0000\u0002ᔉ\u0001\u0003ᐉ\u0002\u0005ခ\u0004\u0006ᐉ\u0005\u0007ᐉ\u0006\bᐉ\u0007", new Object[]{"d", "e", "f", "g", "b", "h", "i", "j"});
            case 3:
                return new mlr();
            case 4:
                return new mns(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = c;
                if (mprVar == null) {
                    synchronized (mlr.class) {
                        mprVar = c;
                        if (mprVar == null) {
                            mprVar = new mnt(a);
                            c = mprVar;
                        }
                    }
                }
                return mprVar;
            default:
                throw null;
        }
    }
}
