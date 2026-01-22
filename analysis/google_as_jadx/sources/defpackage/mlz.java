package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mlz  reason: default package */
/* loaded from: classes.dex */
public final class mlz extends mnz implements mpl {
    public static final mlz a;
    private static volatile mpr e;
    public int b;
    public int c;
    public int d;
    private byte f = 2;

    static {
        mlz mlzVar = new mlz();
        a = mlzVar;
        mnz.registerDefaultInstance(mlz.class, mlzVar);
    }

    private mlz() {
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
                return newMessageInfo(a, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔄ\u0000\u0002ᔄ\u0001", new Object[]{"b", "c", "d"});
            case 3:
                return new mlz();
            case 4:
                return new mns(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = e;
                if (mprVar == null) {
                    synchronized (mlz.class) {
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
