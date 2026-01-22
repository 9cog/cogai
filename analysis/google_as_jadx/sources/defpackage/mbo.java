package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mbo  reason: default package */
/* loaded from: classes.dex */
public final class mbo extends mnz implements mpl {
    public static final mbo a;
    private static volatile mpr d;
    public int b;
    public mbn c;
    private byte e = 2;

    static {
        mbo mboVar = new mbo();
        a = mboVar;
        mnz.registerDefaultInstance(mbo.class, mboVar);
    }

    private mbo() {
        mnz.emptyProtobufList();
        mnz.emptyProtobufList();
        mnz.emptyProtobufList();
        mnz.emptyProtobufList();
        emptyProtobufList();
        emptyProtobufList();
        mnz.emptyProtobufList();
        mnz.emptyProtobufList();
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
                return newMessageInfo(a, "\u0000\u0001\u0000\u0001\u0007\u0007\u0001\u0000\u0000\u0001\u0007ᐉ\u0000", new Object[]{"b", "c"});
            case 3:
                return new mbo();
            case 4:
                return new mns(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = d;
                if (mprVar == null) {
                    synchronized (mbo.class) {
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
