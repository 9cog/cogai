package defpackage;
/* compiled from: PG */
/* renamed from: hgx  reason: default package */
/* loaded from: classes.dex */
public final class hgx extends mnz implements mpl {
    public static final hgx a;
    private static volatile mpr d;
    public int b = 0;
    public Object c;

    static {
        hgx hgxVar = new hgx();
        a = hgxVar;
        mnz.registerDefaultInstance(hgx.class, hgxVar);
    }

    private hgx() {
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
                                mpr mprVar = d;
                                if (mprVar == null) {
                                    synchronized (hgx.class) {
                                        mprVar = d;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            d = mprVar;
                                        }
                                    }
                                }
                                return mprVar;
                            }
                            throw null;
                        }
                        return a;
                    }
                    return new mns(a);
                }
                return new hgx();
            }
            return newMessageInfo(a, "\u0004\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000", new Object[]{"c", "b", lwl.class, hgv.class, hgt.class, hgu.class});
        }
        return (byte) 1;
    }
}
