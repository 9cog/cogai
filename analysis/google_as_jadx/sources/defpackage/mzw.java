package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mzw  reason: default package */
/* loaded from: classes.dex */
public final class mzw extends mnv implements mpl {
    public static final mzw a;
    private static volatile mpr f;
    public int b;
    public naf e;
    private nad g;
    private byte h = 2;
    public moo c = mnz.emptyProtobufList();
    public moo d = emptyProtobufList();

    static {
        mzw mzwVar = new mzw();
        a = mzwVar;
        mnz.registerDefaultInstance(mzw.class, mzwVar);
    }

    private mzw() {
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
                return newMessageInfo(a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0001\u0001\u001a\u0002ဉ\u0000\u0003ဉ\u0001\u0004Л", new Object[]{"b", "c", "g", "e", "d", mzq.class});
            case 3:
                return new mzw();
            case 4:
                return new mnu(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = f;
                if (mprVar == null) {
                    synchronized (mzw.class) {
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
