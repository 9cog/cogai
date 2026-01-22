package defpackage;
/* compiled from: PG */
/* renamed from: gjx  reason: default package */
/* loaded from: classes.dex */
public final class gjx extends mnz implements mpl {
    public static final gjx a;
    private static volatile mpr d;
    public int b;
    public int c;

    static {
        gjx gjxVar = new gjx();
        a = gjxVar;
        mnz.registerDefaultInstance(gjx.class, gjxVar);
    }

    private gjx() {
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
                                    synchronized (gjx.class) {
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
                return new gjx();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"b", "c", jnk.a});
        }
        return (byte) 1;
    }
}
