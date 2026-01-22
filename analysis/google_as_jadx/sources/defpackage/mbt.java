package defpackage;
/* compiled from: PG */
/* renamed from: mbt  reason: default package */
/* loaded from: classes.dex */
public final class mbt extends mnz implements mpl {
    public static final mbt a;
    public static final mnx b;
    private static volatile mpr e;
    public int c;
    public mbs d;

    static {
        mbt mbtVar = new mbt();
        a = mbtVar;
        mnz.registerDefaultInstance(mbt.class, mbtVar);
        b = mnz.newSingularGeneratedExtension(mbn.a, mbtVar, mbtVar, null, 172998261, mqr.MESSAGE, mbt.class);
    }

    private mbt() {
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
                                mpr mprVar = e;
                                if (mprVar == null) {
                                    synchronized (mbt.class) {
                                        mprVar = e;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            e = mprVar;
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
                return new mbt();
            }
            return newMessageInfo(a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"c", "d"});
        }
        return (byte) 1;
    }
}
