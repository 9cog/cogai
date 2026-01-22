package defpackage;
/* compiled from: PG */
/* renamed from: bgp  reason: default package */
/* loaded from: classes.dex */
public final class bgp extends mnz implements mpl {
    public static final bgp a;
    private static volatile mpr d;
    public int b;
    public int c;

    static {
        bgp bgpVar = new bgp();
        a = bgpVar;
        mnz.registerDefaultInstance(bgp.class, bgpVar);
    }

    private bgp() {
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
                                    synchronized (bgp.class) {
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
                return new bgp();
            }
            return newMessageInfo(a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"b", "c", mru.r});
        }
        return (byte) 1;
    }
}
