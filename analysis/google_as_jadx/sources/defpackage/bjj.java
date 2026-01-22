package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: bjj  reason: default package */
/* loaded from: classes.dex */
public final class bjj extends mnz implements mpl {
    public static final bjj a;
    private static volatile mpr f;
    public int b;
    public bjn c;
    public mxi d;
    public bjk e;
    private byte g = 2;

    static {
        bjj bjjVar = new bjj();
        a = bjjVar;
        mnz.registerDefaultInstance(bjj.class, bjjVar);
    }

    private bjj() {
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        byte b;
        switch (mnyVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.g);
            case 1:
                if (obj == null) {
                    b = 0;
                } else {
                    b = 1;
                }
                this.g = b;
                return null;
            case 2:
                return newMessageInfo(a, "\u0001\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0000\u0003\u0001ᐉ\u0000\u0002ᐉ\u0001\u0004ᐉ\u0002", new Object[]{"b", "c", "d", "e"});
            case 3:
                return new bjj();
            case 4:
                return new mns(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = f;
                if (mprVar == null) {
                    synchronized (bjj.class) {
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
