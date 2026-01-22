package defpackage;
/* compiled from: PG */
/* renamed from: hfr  reason: default package */
/* loaded from: classes.dex */
public final class hfr extends mnz implements mpl {
    public static final hfr a;
    private static volatile mpr d;
    public int b;
    public int c;

    static {
        hfr hfrVar = new hfr();
        a = hfrVar;
        mnz.registerDefaultInstance(hfr.class, hfrVar);
    }

    private hfr() {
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
                                    synchronized (hfr.class) {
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
                return new hfr();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"b", "c", hfs.a});
        }
        return (byte) 1;
    }
}
