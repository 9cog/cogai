package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mys  reason: default package */
/* loaded from: classes.dex */
public final class mys extends mnv implements mpl {
    public static final mys a;
    private static volatile mpr e;
    public int b;
    private byte f = 2;
    public moo c = emptyProtobufList();
    public boolean d = true;

    static {
        mys mysVar = new mys();
        a = mysVar;
        mnz.registerDefaultInstance(mys.class, mysVar);
    }

    private mys() {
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
                return newMessageInfo(a, "\u0001\u0002\u0000\u0001\u0002\t\u0002\u0000\u0001\u0000\u0002\u001b\tဇ\f", new Object[]{"b", "c", myr.class, "d"});
            case 3:
                return new mys();
            case 4:
                return new mnu(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = e;
                if (mprVar == null) {
                    synchronized (mys.class) {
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
