package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mzk  reason: default package */
/* loaded from: classes.dex */
public final class mzk extends mnv implements mpl {
    public static final mzk a;
    private static volatile mpr g;
    public int b;
    public nad e;
    public naf f;
    private mzp h;
    private byte j = 2;
    public moo c = mnz.emptyProtobufList();
    public moo d = emptyProtobufList();

    static {
        mzk mzkVar = new mzk();
        a = mzkVar;
        mnz.registerDefaultInstance(mzk.class, mzkVar);
    }

    private mzk() {
        emptyProtobufList();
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
                return newMessageInfo(a, "\u0001\u0005\u0000\u0001\u0001\r\u0005\u0000\u0002\u0001\u0001\u001a\u0004ဉ\u0005\u0007ဉ\u0007\nЛ\rဉ\u0004", new Object[]{"b", "c", "e", "f", "d", mzq.class, "h"});
            case 3:
                return new mzk();
            case 4:
                return new mnu(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = g;
                if (mprVar == null) {
                    synchronized (mzk.class) {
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
