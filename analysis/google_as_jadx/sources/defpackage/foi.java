package defpackage;
/* compiled from: PG */
/* renamed from: foi  reason: default package */
/* loaded from: classes.dex */
public final class foi extends mnz implements mpl {
    public static final foi a;
    private static volatile mpr f;
    public int b;
    public int c;
    public int d;
    public long e;

    static {
        foi foiVar = new foi();
        a = foiVar;
        mnz.registerDefaultInstance(foi.class, foiVar);
    }

    private foi() {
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
                                    synchronized (foi.class) {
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
                return new foi();
            }
            return newMessageInfo(a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003ဂ\u0002", new Object[]{"b", "c", fnx.f, "d", fnx.g, "e"});
        }
        return (byte) 1;
    }
}
