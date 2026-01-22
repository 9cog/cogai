package defpackage;
/* compiled from: PG */
/* renamed from: gjt  reason: default package */
/* loaded from: classes.dex */
public final class gjt extends mnz implements mpl {
    public static final gjt a;
    private static volatile mpr d;
    public int b;
    public int c;

    static {
        gjt gjtVar = new gjt();
        a = gjtVar;
        mnz.registerDefaultInstance(gjt.class, gjtVar);
    }

    private gjt() {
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
                                    synchronized (gjt.class) {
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
                return new gjt();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"b", "c", gju.a});
        }
        return (byte) 1;
    }
}
