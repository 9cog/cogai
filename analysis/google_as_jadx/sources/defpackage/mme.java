package defpackage;
/* compiled from: PG */
/* renamed from: mme  reason: default package */
/* loaded from: classes.dex */
public final class mme extends mnz implements mpl {
    public static final mme a;
    private static volatile mpr d;
    public int b;
    public int c;
    private int e;

    static {
        mme mmeVar = new mme();
        a = mmeVar;
        mnz.registerDefaultInstance(mme.class, mmeVar);
    }

    private mme() {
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
                                    synchronized (mme.class) {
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
                return new mme();
            }
            return newMessageInfo(a, "\u0004\u0002\u0000\u0001\u0004\u0005\u0002\u0000\u0000\u0000\u0004င\u0000\u0005င\u0001", new Object[]{"e", "b", "c"});
        }
        return (byte) 1;
    }
}
