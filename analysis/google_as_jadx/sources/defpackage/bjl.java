package defpackage;
/* compiled from: PG */
/* renamed from: bjl  reason: default package */
/* loaded from: classes.dex */
public final class bjl extends mnz implements mpl {
    public static final bjl a;
    private static volatile mpr f;
    public int b;
    public int c;
    public int d;
    public mof e = emptyIntList();
    private int g;

    static {
        bjl bjlVar = new bjl();
        a = bjlVar;
        mnz.registerDefaultInstance(bjl.class, bjlVar);
    }

    private bjl() {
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
                                    synchronized (bjl.class) {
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
                return new bjl();
            }
            return newMessageInfo(a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001င\u0000\u0002င\u0001\u0003᠌\u0002\u0004'", new Object[]{"b", "g", "c", "d", mbm.a, "e"});
        }
        return (byte) 1;
    }
}
