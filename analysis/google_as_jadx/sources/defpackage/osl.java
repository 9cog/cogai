package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: osl  reason: default package */
/* loaded from: classes.dex */
public final class osl extends mnz implements mpl {
    public static final osl a;
    private static volatile mpr k;
    public int b;
    public int c;
    public int e;
    public int f;
    public bjj g;
    public bjj h;
    public mnj i;
    public osk j;
    private byte l = 2;
    public moo d = emptyProtobufList();

    static {
        osl oslVar = new osl();
        a = oslVar;
        mnz.registerDefaultInstance(osl.class, oslVar);
    }

    private osl() {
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
                return newMessageInfo(a, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0003\u0001᠌\u0000\u0002Л\u0003င\u0001\u0004င\u0002\u0005ᐉ\u0003\u0006ᐉ\u0004\u0007ဉ\u0005\bဉ\u0006", new Object[]{"b", "c", osj.a, "d", bjj.class, "e", "f", "g", "h", "i", "j"});
            case 3:
                return new osl();
            case 4:
                return new mns(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = k;
                if (mprVar == null) {
                    synchronized (osl.class) {
                        mprVar = k;
                        if (mprVar == null) {
                            mprVar = new mnt(a);
                            k = mprVar;
                        }
                    }
                }
                return mprVar;
            default:
                throw null;
        }
    }
}
