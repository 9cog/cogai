package defpackage;
/* compiled from: PG */
/* renamed from: naf  reason: default package */
/* loaded from: classes.dex */
public final class naf extends mnz implements mpl {
    public static final naf a;
    private static volatile mpr e;
    public int b;
    public long c;
    public long d;

    static {
        naf nafVar = new naf();
        a = nafVar;
        mnz.registerDefaultInstance(naf.class, nafVar);
    }

    private naf() {
        emptyLongList();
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
                                    synchronized (naf.class) {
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
                return new naf();
            }
            return newMessageInfo(a, "\u0001\u0002\u0000\u0001\u0002\u0007\u0002\u0000\u0000\u0000\u0002ဂ\u0004\u0007ဂ\u0002", new Object[]{"b", "d", "c"});
        }
        return (byte) 1;
    }
}
