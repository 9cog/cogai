package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mzz  reason: default package */
/* loaded from: classes.dex */
public final class mzz extends mnv implements mpl {
    public static final mzz a;
    private static volatile mpr g;
    public Object c;
    public int d;
    private int h;
    public int b = 0;
    private byte j = 2;
    public moo e = emptyProtobufList();
    public String f = "";

    static {
        mzz mzzVar = new mzz();
        a = mzzVar;
        mnz.registerDefaultInstance(mzz.class, mzzVar);
    }

    private mzz() {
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
                return newMessageInfo(a, "\u0001\u0006\u0001\u0001\u0001\b\u0006\u0000\u0001\u0003\u0001м\u0000\u0002м\u0000\u0003᠌\u0000\u0004м\u0000\u0007\u001b\bဈ\u0002", new Object[]{"c", "b", "h", mzk.class, mzw.class, "d", naw.a, mzy.class, "e", mzu.class, "f"});
            case 3:
                return new mzz();
            case 4:
                return new mnu(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = g;
                if (mprVar == null) {
                    synchronized (mzz.class) {
                        mprVar = g;
                        if (mprVar == null) {
                            mprVar = new mnt(a);
                            g = mprVar;
                        }
                    }
                }
                return mprVar;
            default:
                throw null;
        }
    }
}
