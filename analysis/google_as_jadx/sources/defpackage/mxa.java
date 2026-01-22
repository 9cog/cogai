package defpackage;
/* compiled from: PG */
/* renamed from: mxa  reason: default package */
/* loaded from: classes.dex */
public final class mxa extends mnz implements mpl {
    public static final mxa a;
    private static volatile mpr d;
    public int b;
    public mwz c;

    static {
        mxa mxaVar = new mxa();
        a = mxaVar;
        mnz.registerDefaultInstance(mxa.class, mxaVar);
    }

    private mxa() {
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
                                    synchronized (mxa.class) {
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
                return new mxa();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002ဉ\u0001", new Object[]{"b", "c"});
        }
        return (byte) 1;
    }
}
