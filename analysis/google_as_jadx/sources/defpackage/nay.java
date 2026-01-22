package defpackage;
/* compiled from: PG */
/* renamed from: nay  reason: default package */
/* loaded from: classes.dex */
public final class nay extends mnz implements mpl {
    public static final nay a;
    private static volatile mpr e;
    public int b;
    public int c;
    public myh d;

    static {
        nay nayVar = new nay();
        a = nayVar;
        mnz.registerDefaultInstance(nay.class, nayVar);
    }

    private nay() {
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
                                mpr mprVar = e;
                                if (mprVar == null) {
                                    synchronized (nay.class) {
                                        mprVar = e;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            e = mprVar;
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
                return new nay();
            }
            return newMessageInfo(a, "\u0004\u0002\u0000\u0001\u0001\u0003\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0003ဉ\u0002", new Object[]{"b", "c", nax.a, "d"});
        }
        return (byte) 1;
    }
}
