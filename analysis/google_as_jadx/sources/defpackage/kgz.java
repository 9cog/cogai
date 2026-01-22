package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: kgz  reason: default package */
/* loaded from: classes.dex */
public final class kgz extends mnz implements mpl {
    public static final kgz a;
    private static volatile mpr e;
    public int b;
    public mls c;
    public mlm d;
    private byte f = 2;

    static {
        kgz kgzVar = new kgz();
        a = kgzVar;
        mnz.registerDefaultInstance(kgz.class, kgzVar);
    }

    private kgz() {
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
                return newMessageInfo(a, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᐉ\u0000\u0002ᐉ\u0001", new Object[]{"b", "c", "d"});
            case 3:
                return new kgz();
            case 4:
                return new mns(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = e;
                if (mprVar == null) {
                    synchronized (kgz.class) {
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
