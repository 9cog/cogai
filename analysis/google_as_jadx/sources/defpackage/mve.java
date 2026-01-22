package defpackage;
/* compiled from: PG */
/* renamed from: mve  reason: default package */
/* loaded from: classes.dex */
public final class mve extends mnz implements mpl {
    public static final mog a = new mvd();
    public static final mve b;
    private static volatile mpr g;
    public String c = "";
    public String d = "";
    public mof e = emptyIntList();
    public String f = "";
    private int h;

    static {
        mve mveVar = new mve();
        b = mveVar;
        mnz.registerDefaultInstance(mve.class, mveVar);
    }

    private mve() {
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        int ordinal = mnyVar.ordinal();
        if (ordinal != 0) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (ordinal != 4) {
                        if (ordinal != 5) {
                            if (ordinal == 6) {
                                mpr mprVar = g;
                                if (mprVar == null) {
                                    synchronized (mve.class) {
                                        mprVar = g;
                                        if (mprVar == null) {
                                            mprVar = new mnt(b);
                                            g = mprVar;
                                        }
                                    }
                                }
                                return mprVar;
                            }
                            throw null;
                        }
                        return b;
                    }
                    return new mns(b);
                }
                return new mve();
            }
            return newMessageInfo(b, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003ࠞ\u0004ဈ\u0003", new Object[]{"h", "c", "d", "e", mvb.a, "f"});
        }
        return (byte) 1;
    }
}
