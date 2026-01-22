package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: naa  reason: default package */
/* loaded from: classes.dex */
public final class naa extends mnv implements mpl {
    public static final naa a;
    private static volatile mpr k;
    public int b;
    public mzp c;
    public mzz d;
    public mzj e;
    public mzh f;
    public myc h;
    public mzs j;
    private naq l;
    private mzv m;
    private mzm n;
    private nae o;
    private nad p;
    private byte q = 2;
    public String g = "";

    static {
        naa naaVar = new naa();
        a = naaVar;
        mnz.registerDefaultInstance(naa.class, naaVar);
    }

    private naa() {
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        byte b;
        switch (mnyVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.q);
            case 1:
                if (obj == null) {
                    b = 0;
                } else {
                    b = 1;
                }
                this.q = b;
                return null;
            case 2:
                return newMessageInfo(a, "\u0001\f\u0000\u0001\u0001\u001c\f\u0000\u0000\u0005\u0001ဉ\u0000\u0002ᐉ\u0001\u0003ᐉ\u0003\u0005ဉ\u0005\u0006ဈ\u0007\u0007ᐉ\b\tဉ\u000f\nဉ\u0010\rဉ\u0014\u0012ᐉ\u0018\u001aᐉ\u001a\u001cဉ\u001b", new Object[]{"b", "c", "d", "e", "f", "g", "l", "m", "n", "h", "j", "o", "p"});
            case 3:
                return new naa();
            case 4:
                return new mnu(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = k;
                if (mprVar == null) {
                    synchronized (naa.class) {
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
