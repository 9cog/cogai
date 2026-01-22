package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mll  reason: default package */
/* loaded from: classes.dex */
public final class mll extends mnz implements mpl {
    public static final mll a;
    private static volatile mpr c;
    public mlk b;
    private int d;
    private mlk e;
    private byte f = 2;

    static {
        mll mllVar = new mll();
        a = mllVar;
        mnz.registerDefaultInstance(mll.class, mllVar);
    }

    private mll() {
        mmy mmyVar = mmy.b;
        emptyProtobufList();
        emptyProtobufList();
        emptyProtobufList();
        emptyProtobufList();
        emptyProtobufList();
        emptyFloatList();
        emptyIntList();
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        byte b;
        switch (mnyVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.f);
            case 1:
                if (obj == null) {
                    b = 0;
                } else {
                    b = 1;
                }
                this.f = b;
                return null;
            case 2:
                return newMessageInfo(a, "\u0001\u0002\u0000\u0001\u0001\u0006\u0002\u0000\u0000\u0002\u0001ᔉ\u0000\u0006ᐉ\u0004", new Object[]{"d", "b", "e"});
            case 3:
                return new mll();
            case 4:
                return new mns(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = c;
                if (mprVar == null) {
                    synchronized (mll.class) {
                        mprVar = c;
                        if (mprVar == null) {
                            mprVar = new mnt(a);
                            c = mprVar;
                        }
                    }
                }
                return mprVar;
            default:
                throw null;
        }
    }
}
