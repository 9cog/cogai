package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mrj  reason: default package */
/* loaded from: classes.dex */
public final class mrj extends mnv implements mpl {
    public static final mrj a;
    private static volatile mpr j;
    public mrg b;
    public float d;
    public float e;
    public float f;
    public float g;
    public moo h;
    private int k;
    private byte l = 2;
    public moo c = emptyProtobufList();

    static {
        mrj mrjVar = new mrj();
        a = mrjVar;
        mnz.registerDefaultInstance(mrj.class, mrjVar);
    }

    private mrj() {
        emptyProtobufList();
        this.h = emptyProtobufList();
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        byte b;
        switch (mnyVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.l);
            case 1:
                if (obj == null) {
                    b = 0;
                } else {
                    b = 1;
                }
                this.l = b;
                return null;
            case 2:
                return newMessageInfo(a, "\u0001\u0007\u0000\u0001\u0001\r\u0007\u0000\u0002\u0000\u0001ဉ\u0000\u0002\u001b\u0004ခ\u0002\u0005ခ\u0003\u0006ခ\u0004\b\u001b\rခ\u0005", new Object[]{"k", "b", "c", mri.class, "d", "e", "f", "h", mrf.class, "g"});
            case 3:
                return new mrj();
            case 4:
                return new mnu(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = j;
                if (mprVar == null) {
                    synchronized (mrj.class) {
                        mprVar = j;
                        if (mprVar == null) {
                            mprVar = new mnt(a);
                            j = mprVar;
                        }
                    }
                }
                return mprVar;
            default:
                throw null;
        }
    }
}
