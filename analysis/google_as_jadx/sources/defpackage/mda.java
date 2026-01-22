package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mda  reason: default package */
/* loaded from: classes.dex */
public final class mda extends mnz implements mpl {
    public static final mda a;
    private static volatile mpr e;
    public int b;
    public moo d;
    private byte f = 2;
    public String c = "";

    static {
        mda mdaVar = new mda();
        a = mdaVar;
        mnz.registerDefaultInstance(mda.class, mdaVar);
    }

    private mda() {
        emptyProtobufList();
        emptyProtobufList();
        this.d = emptyProtobufList();
        emptyProtobufList();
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
                return newMessageInfo(a, "\u0004\u0002\u0000\u0001\u0001\u0006\u0002\u0000\u0001\u0001\u0001ᔈ\u0000\u0006\u001b", new Object[]{"b", "c", "d", mdc.class});
            case 3:
                return new mda();
            case 4:
                return new mns(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = e;
                if (mprVar == null) {
                    synchronized (mda.class) {
                        mprVar = e;
                        if (mprVar == null) {
                            mprVar = new mnt(a);
                            e = mprVar;
                        }
                    }
                }
                return mprVar;
            default:
                throw null;
        }
    }
}
