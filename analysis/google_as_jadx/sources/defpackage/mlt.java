package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mlt  reason: default package */
/* loaded from: classes.dex */
public final class mlt extends mnz implements mpl {
    public static final mlt a;
    private static volatile mpr j;
    public int b;
    public mlk d;
    public float f;
    public boolean g;
    public int h;
    public int i;
    private mlk k;
    private byte l = 2;
    public moo c = emptyProtobufList();
    public String e = "";

    static {
        mlt mltVar = new mlt();
        a = mltVar;
        mnz.registerDefaultInstance(mlt.class, mltVar);
    }

    private mlt() {
        emptyProtobufList();
        emptyProtobufList();
        emptyProtobufList();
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
                return newMessageInfo(a, "\u0001\b\u0000\u0001\u0001\u0011\b\u0000\u0001\u0003\u0001Л\u0002ᔉ\u0000\u0003ᐉ\u0001\u0004ဈ\u0002\u0005ခ\u0003\u000eဇ\t\u000fင\u000b\u0011င\r", new Object[]{"b", "c", mlr.class, "d", "k", "e", "f", "g", "h", "i"});
            case 3:
                return new mlt();
            case 4:
                return new mns(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = j;
                if (mprVar == null) {
                    synchronized (mlt.class) {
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
