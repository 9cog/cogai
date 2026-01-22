package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: msl  reason: default package */
/* loaded from: classes.dex */
public final class msl extends mnz implements mpl {
    public static final msl a;
    private static volatile mpr b;
    private int c;
    private long d;
    private msk e;
    private msm f;
    private byte g = 2;

    static {
        msl mslVar = new msl();
        a = mslVar;
        mnz.registerDefaultInstance(msl.class, mslVar);
    }

    private msl() {
        mnz.emptyProtobufList();
        mmy mmyVar = mmy.b;
        emptyProtobufList();
        emptyProtobufList();
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        byte b2;
        switch (mnyVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.g);
            case 1:
                if (obj == null) {
                    b2 = 0;
                } else {
                    b2 = 1;
                }
                this.g = b2;
                return null;
            case 2:
                return newMessageInfo(a, "\u0001\u0003\u0000\u0001\u0001\u0018\u0003\u0000\u0000\u0003\u0001ᔂ\u0000\u0017ᐉ\u0007\u0018ᐉ\u0005", new Object[]{"c", "d", "f", "e"});
            case 3:
                return new msl();
            case 4:
                return new mns(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = b;
                if (mprVar == null) {
                    synchronized (msl.class) {
                        mprVar = b;
                        if (mprVar == null) {
                            mprVar = new mnt(a);
                            b = mprVar;
                        }
                    }
                }
                return mprVar;
            default:
                throw null;
        }
    }
}
