package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: kgs  reason: default package */
/* loaded from: classes.dex */
public final class kgs extends mnz implements mpl {
    public static final kgs a;
    private static volatile mpr h;
    public int b;
    public Object d;
    public kgw e;
    public boolean f;
    public int g;
    public int c = 0;
    private byte i = 2;

    static {
        kgs kgsVar = new kgs();
        a = kgsVar;
        mnz.registerDefaultInstance(kgs.class, kgsVar);
    }

    private kgs() {
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        byte b;
        switch (mnyVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.i);
            case 1:
                if (obj == null) {
                    b = 0;
                } else {
                    b = 1;
                }
                this.i = b;
                return null;
            case 2:
                return newMessageInfo(a, "\u0004\u0005\u0001\u0001\u0001\b\u0005\u0000\u0000\u0001\u0001ᐉ\u0000\u0002ဇ\u0001\u0005:\u0000\u0006:\u0000\bင\u0005", new Object[]{"d", "c", "b", "e", "f", "g"});
            case 3:
                return new kgs();
            case 4:
                return new mns(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = h;
                if (mprVar == null) {
                    synchronized (kgs.class) {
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
