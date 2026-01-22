package defpackage;
/* compiled from: PG */
/* renamed from: mya  reason: default package */
/* loaded from: classes.dex */
public final class mya extends mnz implements mpl {
    public static final mya a;
    private static volatile mpr b;
    private int c;
    private nan d;

    static {
        mya myaVar = new mya();
        a = myaVar;
        mnz.registerDefaultInstance(mya.class, myaVar);
    }

    private mya() {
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
                                    synchronized (mya.class) {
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
                return new mya();
            }
            return newMessageInfo(a, "\u0001\u0001\u0000\u0001\b\b\u0001\u0000\u0000\u0000\bဉ\u0007", new Object[]{"c", "d"});
        }
        return (byte) 1;
    }
}
