package defpackage;
/* compiled from: PG */
/* renamed from: fgq  reason: default package */
/* loaded from: classes.dex */
public final class fgq extends mnz implements mpl {
    public static final fgq a;
    private static volatile mpr c;
    public mpf b = mpf.a;

    static {
        fgq fgqVar = new fgq();
        a = fgqVar;
        mnz.registerDefaultInstance(fgq.class, fgqVar);
    }

    private fgq() {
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
                                mpr mprVar = c;
                                if (mprVar == null) {
                                    synchronized (fgq.class) {
                                        mprVar = c;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            c = mprVar;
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
                return new fgq();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"b", fgp.a});
        }
        return (byte) 1;
    }
}
