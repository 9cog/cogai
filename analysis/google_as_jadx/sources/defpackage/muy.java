package defpackage;
/* compiled from: PG */
/* renamed from: muy  reason: default package */
/* loaded from: classes.dex */
public final class muy extends mnz implements mpl {
    public static final muy a;
    private static volatile mpr d;
    public int b;
    public int c;

    static {
        muy muyVar = new muy();
        a = muyVar;
        mnz.registerDefaultInstance(muy.class, muyVar);
    }

    private muy() {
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
                                    synchronized (muy.class) {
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
                return new muy();
            }
            return newMessageInfo(a, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\f", new Object[]{"b", "c"});
        }
        return (byte) 1;
    }
}
