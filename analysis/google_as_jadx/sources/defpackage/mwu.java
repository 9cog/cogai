package defpackage;
/* compiled from: PG */
/* renamed from: mwu  reason: default package */
/* loaded from: classes.dex */
public final class mwu extends mnz implements mpl {
    public static final mwu a;
    private static volatile mpr d;
    public mof b = emptyIntList();
    public mvm c;
    private int e;

    static {
        mwu mwuVar = new mwu();
        a = mwuVar;
        mnz.registerDefaultInstance(mwu.class, mwuVar);
    }

    private mwu() {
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
                                    synchronized (mwu.class) {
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
                return new mwu();
            }
            return newMessageInfo(a, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001'\u0002ဉ\u0000", new Object[]{"e", "b", "c"});
        }
        return (byte) 1;
    }
}
