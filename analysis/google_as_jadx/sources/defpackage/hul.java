package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: hul  reason: default package */
/* loaded from: classes.dex */
public final class hul extends mnv implements mpl {
    public static final hul a;
    private static volatile mpr j;
    public int b;
    public int e;
    public ncm f;
    public mmm h;
    private byte k = 2;
    public String c = "";
    public String d = "";
    public String g = "";

    static {
        hul hulVar = new hul();
        a = hulVar;
        mnz.registerDefaultInstance(hul.class, hulVar);
    }

    private hul() {
        emptyProtobufList();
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
                return newMessageInfo(a, "\u0001\u0006\u0000\u0001\u0002\u0015\u0006\u0000\u0000\u0000\u0002ဈ\u0001\u0004င\u0002\u0007ဈ\u0000\u000bဉ\u0005\u000eဈ\u0006\u0015ဉ\r", new Object[]{"b", "d", "e", "c", "f", "g", "h"});
            case 3:
                return new hul();
            case 4:
                return new mnu(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = j;
                if (mprVar == null) {
                    synchronized (hul.class) {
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
