package defpackage;
/* compiled from: PG */
/* renamed from: nbp  reason: default package */
/* loaded from: classes.dex */
public final class nbp extends mnz implements mpl {
    public static final nbp a;
    private static volatile mpr d;
    public int b = 0;
    public Object c;

    static {
        nbp nbpVar = new nbp();
        a = nbpVar;
        mnz.registerDefaultInstance(nbp.class, nbpVar);
    }

    private nbp() {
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
                                    synchronized (nbp.class) {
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
                return new nbp();
            }
            return newMessageInfo(a, "\u0004\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001<\u0000", new Object[]{"c", "b", nbq.class});
        }
        return (byte) 1;
    }
}
