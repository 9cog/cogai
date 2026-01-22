package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mls  reason: default package */
/* loaded from: classes.dex */
public final class mls extends mnz implements mpl {
    public static final mls a;
    private static volatile mpr g;
    public int b;
    public mlq e;
    public mlp f;
    private byte h = 2;
    public mmy c = mmy.b;
    public moo d = emptyProtobufList();

    static {
        mls mlsVar = new mls();
        a = mlsVar;
        mnz.registerDefaultInstance(mls.class, mlsVar);
    }

    private mls() {
        emptyProtobufList();
        emptyProtobufList();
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
                return newMessageInfo(a, "\u0001\u0004\u0000\u0001\u0001\u0007\u0004\u0000\u0001\u0002\u0001ᔊ\u0000\u0003Л\u0006ဉ\u0005\u0007ဉ\u0006", new Object[]{"b", "c", "d", mlo.class, "e", "f"});
            case 3:
                return new mls();
            case 4:
                return new mns(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = g;
                if (mprVar == null) {
                    synchronized (mls.class) {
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
