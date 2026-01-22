package defpackage;
/* compiled from: PG */
/* renamed from: fmv  reason: default package */
/* loaded from: classes.dex */
public final class fmv extends mnz implements mpl {
    public static final fmv a;
    private static volatile mpr d;
    public int b;
    public boolean c;

    static {
        fmv fmvVar = new fmv();
        a = fmvVar;
        mnz.registerDefaultInstance(fmv.class, fmvVar);
    }

    private fmv() {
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
                                    synchronized (fmv.class) {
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
                return new fmv();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0001\u0005\u0005\u0001\u0000\u0000\u0000\u0005ဇ\u0004", new Object[]{"b", "c"});
        }
        return (byte) 1;
    }
}
