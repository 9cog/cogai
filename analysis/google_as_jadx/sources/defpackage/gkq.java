package defpackage;
/* compiled from: PG */
/* renamed from: gkq  reason: default package */
/* loaded from: classes.dex */
public final class gkq extends mnz implements mpl {
    public static final gkq a;
    private static volatile mpr d;
    public int b;
    public int c;

    static {
        gkq gkqVar = new gkq();
        a = gkqVar;
        mnz.registerDefaultInstance(gkq.class, gkqVar);
    }

    private gkq() {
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
                                    synchronized (gkq.class) {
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
                return new gkq();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"b", "c", gkr.a});
        }
        return (byte) 1;
    }
}
