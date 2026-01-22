package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mzt  reason: default package */
/* loaded from: classes.dex */
public final class mzt extends mnv implements mpl {
    public static final mzt a;
    private static volatile mpr d;
    public int b;
    private byte e = 2;
    public String c = "";

    static {
        mzt mztVar = new mzt();
        a = mztVar;
        mnz.registerDefaultInstance(mzt.class, mztVar);
    }

    private mzt() {
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        byte b;
        switch (mnyVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.e);
            case 1:
                if (obj == null) {
                    b = 0;
                } else {
                    b = 1;
                }
                this.e = b;
                return null;
            case 2:
                return newMessageInfo(a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"b", "c"});
            case 3:
                return new mzt();
            case 4:
                return new mnu(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = d;
                if (mprVar == null) {
                    synchronized (mzt.class) {
                        mprVar = d;
                        if (mprVar == null) {
                            mprVar = new mnt(a);
                            d = mprVar;
                        }
                    }
                }
                return mprVar;
            default:
                throw null;
        }
    }
}
