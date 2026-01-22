package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: kgu  reason: default package */
/* loaded from: classes.dex */
public final class kgu extends mnv implements mpl {
    public static final kgu a;
    private static volatile mpr b;
    private int c;
    private byte e = 2;
    private String d = "";

    static {
        kgu kguVar = new kgu();
        a = kguVar;
        mnz.registerDefaultInstance(kgu.class, kguVar);
    }

    private kgu() {
    }

    public static /* synthetic */ void a(kgu kguVar) {
        kguVar.c |= 2;
        kguVar.d = "ScreenOcr";
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        byte b2;
        switch (mnyVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.e);
            case 1:
                if (obj == null) {
                    b2 = 0;
                } else {
                    b2 = 1;
                }
                this.e = b2;
                return null;
            case 2:
                return newMessageInfo(a, "\u0004\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002ဈ\u0001", new Object[]{"c", "d"});
            case 3:
                return new kgu();
            case 4:
                return new mnu(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = b;
                if (mprVar == null) {
                    synchronized (kgu.class) {
                        mprVar = b;
                        if (mprVar == null) {
                            mprVar = new mnt(a);
                            b = mprVar;
                        }
                    }
                }
                return mprVar;
            default:
                throw null;
        }
    }
}
