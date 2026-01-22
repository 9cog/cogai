package defpackage;
/* compiled from: PG */
/* renamed from: mde  reason: default package */
/* loaded from: classes.dex */
public final class mde extends mnz implements mpl {
    public static final mog a = new mdd(0);
    public static final mde b;
    private static volatile mpr e;
    public int c;
    public mof d = emptyIntList();
    private int f;

    static {
        mde mdeVar = new mde();
        b = mdeVar;
        mnz.registerDefaultInstance(mde.class, mdeVar);
    }

    private mde() {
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
                                    synchronized (mde.class) {
                                        mprVar = e;
                                        if (mprVar == null) {
                                            mprVar = new mnt(b);
                                            e = mprVar;
                                        }
                                    }
                                }
                                return mprVar;
                            }
                            throw null;
                        }
                        return b;
                    }
                    return new mns(b);
                }
                return new mde();
            }
            return newMessageInfo(b, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002ࠞ", new Object[]{"f", "c", mxn.a, "d", msu.a});
        }
        return (byte) 1;
    }
}
