package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mzg  reason: default package */
/* loaded from: classes.dex */
public final class mzg extends mnz implements mpl {
    public static final mzg a;
    private static volatile mpr d;
    public Object c;
    public int b = 0;
    private byte e = 2;

    static {
        mzg mzgVar = new mzg();
        a = mzgVar;
        mnz.registerDefaultInstance(mzg.class, mzgVar);
    }

    private mzg() {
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
                return newMessageInfo(a, "\u0004\u0005\u0001\u0000\u0001\u0005\u0005\u0000\u0000\u0001\u0001<\u0000\u0002<\u0000\u0003м\u0000\u0004<\u0000\u0005<\u0000", new Object[]{"c", "b", mze.class, mzc.class, mzf.class, mzd.class, myk.class});
            case 3:
                return new mzg();
            case 4:
                return new mns(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = d;
                if (mprVar == null) {
                    synchronized (mzg.class) {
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
