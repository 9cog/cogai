package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: hue  reason: default package */
/* loaded from: classes.dex */
public final class hue extends mnv implements mpl {
    public static final hue a;
    private static volatile mpr j;
    public int b;
    public int e;
    public int f;
    public mmm g;
    public boolean h;
    private byte k = 2;
    public String c = "";
    public String d = "";

    static {
        hue hueVar = new hue();
        a = hueVar;
        mnz.registerDefaultInstance(hue.class, hueVar);
    }

    private hue() {
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        byte b;
        switch (mnyVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.k);
            case 1:
                if (obj == null) {
                    b = 0;
                } else {
                    b = 1;
                }
                this.k = b;
                return null;
            case 2:
                return newMessageInfo(a, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004င\u0003\u0005ဉ\u0004\u0006ဇ\u0005", new Object[]{"b", "c", "d", "e", "f", "g", "h"});
            case 3:
                return new hue();
            case 4:
                return new mnu(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = j;
                if (mprVar == null) {
                    synchronized (hue.class) {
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
