package defpackage;
/* compiled from: PG */
/* renamed from: lxg  reason: default package */
/* loaded from: classes.dex */
public final class lxg extends mnz implements mpl {
    public static final lxg a;
    private static volatile mpr d;
    public int b;
    public int c;

    static {
        lxg lxgVar = new lxg();
        a = lxgVar;
        mnz.registerDefaultInstance(lxg.class, lxgVar);
    }

    private lxg() {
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
                                    synchronized (lxg.class) {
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
                return new lxg();
            }
            return newMessageInfo(a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"b", "c", lxi.j});
        }
        return (byte) 1;
    }
}
