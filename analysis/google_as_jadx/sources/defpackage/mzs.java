package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mzs  reason: default package */
/* loaded from: classes.dex */
public final class mzs extends mnv implements mpl {
    public static final mzs a;
    private static volatile mpr h;
    public int b;
    public int d;
    public int f;
    public int g;
    private byte j = 2;
    public moo c = emptyProtobufList();
    public moo e = mnz.emptyProtobufList();

    static {
        mzs mzsVar = new mzs();
        a = mzsVar;
        mnz.registerDefaultInstance(mzs.class, mzsVar);
    }

    private mzs() {
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        byte b;
        switch (mnyVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.j);
            case 1:
                if (obj == null) {
                    b = 0;
                } else {
                    b = 1;
                }
                this.j = b;
                return null;
            case 2:
                return newMessageInfo(a, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0001\u0001Л\u0002᠌\u0000\u0003᠌\u0001\u0004\u001a\u0005᠌\u0002", new Object[]{"b", "c", mzt.class, "d", mzr.d, "f", mzr.c, "e", "g", mzr.a});
            case 3:
                return new mzs();
            case 4:
                return new mnu(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = h;
                if (mprVar == null) {
                    synchronized (mzs.class) {
                        mprVar = h;
                        if (mprVar == null) {
                            mprVar = new mnt(a);
                            h = mprVar;
                        }
                    }
                }
                return mprVar;
            default:
                throw null;
        }
    }
}
