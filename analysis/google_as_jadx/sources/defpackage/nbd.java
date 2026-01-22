package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: nbd  reason: default package */
/* loaded from: classes.dex */
public final class nbd extends mnv implements mpl {
    public static final nbd a;
    private static volatile mpr j;
    public int b;
    public nba d;
    public nbo e;
    public int f;
    public mxv g;
    public boolean h;
    private boolean k;
    private mzp l;
    private byte m = 2;
    public boolean c = true;

    static {
        nbd nbdVar = new nbd();
        a = nbdVar;
        mnz.registerDefaultInstance(nbd.class, nbdVar);
    }

    private nbd() {
    }

    public static /* synthetic */ void a(nbd nbdVar) {
        nbdVar.b |= 2;
        nbdVar.k = false;
    }

    public static /* synthetic */ void d(nbd nbdVar) {
        nbdVar.b |= 1;
        nbdVar.c = true;
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        byte b;
        switch (mnyVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.m);
            case 1:
                if (obj == null) {
                    b = 0;
                } else {
                    b = 1;
                }
                this.m = b;
                return null;
            case 2:
                return newMessageInfo(a, "\u0001\b\u0000\u0001\u0002\u0014\b\u0000\u0000\u0001\u0002ဇ\u0000\u0003ဇ\u0001\u0004ဉ\u0003\u0005ᐉ\u0005\tင\u0007\nဉ\b\fဇ\n\u0014ဉ\u0010", new Object[]{"b", "c", "k", "d", "e", "f", "g", "h", "l"});
            case 3:
                return new nbd();
            case 4:
                return new mnu(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = j;
                if (mprVar == null) {
                    synchronized (nbd.class) {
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
