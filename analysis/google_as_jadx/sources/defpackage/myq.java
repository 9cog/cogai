package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: myq  reason: default package */
/* loaded from: classes.dex */
public final class myq extends mnv implements mpl {
    public static final myq a;
    private static volatile mpr e;
    public int b;
    public int c;
    public int d;
    private byte f = 2;

    static {
        myq myqVar = new myq();
        a = myqVar;
        mnz.registerDefaultInstance(myq.class, myqVar);
    }

    private myq() {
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
                return newMessageInfo(a, "\u0001\u0002\u0000\u0001\u0001\u0005\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0005᠌\u0004", new Object[]{"b", "c", myp.b, "d", myp.a});
            case 3:
                return new myq();
            case 4:
                return new mnu(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = e;
                if (mprVar == null) {
                    synchronized (myq.class) {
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
