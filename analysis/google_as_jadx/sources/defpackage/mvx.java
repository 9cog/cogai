package defpackage;
/* compiled from: PG */
/* renamed from: mvx  reason: default package */
/* loaded from: classes.dex */
public final class mvx extends mnz implements mpl {
    public static final mog a = new mvu(0);
    public static final mvx b;
    private static volatile mpr g;
    public int c;
    public mvv d;
    public int e;
    public mof f = emptyIntList();

    static {
        mvx mvxVar = new mvx();
        b = mvxVar;
        mnz.registerDefaultInstance(mvx.class, mvxVar);
    }

    private mvx() {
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
                                    synchronized (mvx.class) {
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
                return new mvx();
            }
            return newMessageInfo(b, "\u0004\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0003\f\u0004,", new Object[]{"c", "d", "e", "f"});
        }
        return (byte) 1;
    }
}
