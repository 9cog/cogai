package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mlo  reason: default package */
/* loaded from: classes.dex */
public final class mlo extends mnv implements mpl {
    public static final mlo a;
    private static volatile mpr h;
    public int b;
    public mlk d;
    public mlk e;
    public int g;
    private mlk j;
    private mll k;
    private byte l = 2;
    public moo c = emptyProtobufList();
    public String f = "";

    static {
        mlo mloVar = new mlo();
        a = mloVar;
        mnz.registerDefaultInstance(mlo.class, mloVar);
    }

    private mlo() {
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
                return newMessageInfo(a, "\u0001\u0007\u0000\u0001\u0001\u0013\u0007\u0000\u0001\u0005\u0001Л\u0002ᐉ\u0000\u0003ᐉ\u0001\u0004ဈ\u0003\u000fᐉ\u000b\u0011င\r\u0013ᐉ\u0002", new Object[]{"b", "c", mlt.class, "d", "j", "f", "k", "g", "e"});
            case 3:
                return new mlo();
            case 4:
                return new mnu(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = h;
                if (mprVar == null) {
                    synchronized (mlo.class) {
                        mprVar = h;
                        if (mprVar == null) {
                            mprVar = new mnt(a);
                            h = mprVar;
                        }
                    }
                }
                return mprVar;
            default:
                throw null;
        }
    }
}
