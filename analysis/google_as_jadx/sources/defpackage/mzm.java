package defpackage;
/* compiled from: PG */
/* renamed from: mzm  reason: default package */
/* loaded from: classes.dex */
public final class mzm extends mnz implements mpl {
    public static final mzm a;
    private static volatile mpr b;
    private mpf c = mpf.a;

    static {
        mzm mzmVar = new mzm();
        a = mzmVar;
        mnz.registerDefaultInstance(mzm.class, mzmVar);
    }

    private mzm() {
        emptyIntList();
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
                                mpr mprVar = b;
                                if (mprVar == null) {
                                    synchronized (mzm.class) {
                                        mprVar = b;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            b = mprVar;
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
                return new mzm();
            }
            return newMessageInfo(a, "\u0001\u0001\u0000\u0000\u0007\u0007\u0001\u0001\u0000\u0000\u00072", new Object[]{"c", mzl.a});
        }
        return (byte) 1;
    }
}
