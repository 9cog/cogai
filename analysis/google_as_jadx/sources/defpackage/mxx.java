package defpackage;
/* compiled from: PG */
/* renamed from: mxx  reason: default package */
/* loaded from: classes.dex */
public final class mxx extends mnz implements mpl {
    public static final mxx a;
    private static volatile mpr f;
    public int b;
    public int c = 1;
    public int d;
    public int e;

    static {
        mxx mxxVar = new mxx();
        a = mxxVar;
        mnz.registerDefaultInstance(mxx.class, mxxVar);
    }

    private mxx() {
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
                                mpr mprVar = f;
                                if (mprVar == null) {
                                    synchronized (mxx.class) {
                                        mprVar = f;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            f = mprVar;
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
                return new mxx();
            }
            return newMessageInfo(a, "\u0001\u0003\u0000\u0001\u0002\u0004\u0003\u0000\u0000\u0000\u0002᠌\u0000\u0003င\u0001\u0004င\u0002", new Object[]{"b", "c", mxw.a, "d", "e"});
        }
        return (byte) 1;
    }
}
