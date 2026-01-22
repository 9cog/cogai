package defpackage;
/* compiled from: PG */
/* renamed from: fmm  reason: default package */
/* loaded from: classes.dex */
public final class fmm extends mnz implements mpl {
    public static final fmm a;
    private static volatile mpr b;

    static {
        fmm fmmVar = new fmm();
        a = fmmVar;
        mnz.registerDefaultInstance(fmm.class, fmmVar);
    }

    private fmm() {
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
                                    synchronized (fmm.class) {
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
                return new fmm();
            }
            return newMessageInfo(a, "\u0004\u0000", null);
        }
        return (byte) 1;
    }
}
