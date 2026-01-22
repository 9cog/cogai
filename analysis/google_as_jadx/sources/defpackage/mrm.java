package defpackage;
/* compiled from: PG */
/* renamed from: mrm  reason: default package */
/* loaded from: classes.dex */
public final class mrm extends mnz implements mpl {
    public static final mrm a;
    public static final mnx b;
    private static volatile mpr d;
    public mrl c;
    private int e;

    static {
        mrm mrmVar = new mrm();
        a = mrmVar;
        mnz.registerDefaultInstance(mrm.class, mrmVar);
        b = mnz.newSingularGeneratedExtension(mrj.a, mrmVar, mrmVar, null, 246868562, mqr.MESSAGE, mrm.class);
    }

    private mrm() {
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
                                    synchronized (mrm.class) {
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
                return new mrm();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"e", "c"});
        }
        return (byte) 1;
    }
}
