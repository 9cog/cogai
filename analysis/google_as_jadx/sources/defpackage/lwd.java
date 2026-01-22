package defpackage;
/* compiled from: PG */
/* renamed from: lwd  reason: default package */
/* loaded from: classes.dex */
public final class lwd extends mnz implements mpl {
    public static final lwd a;
    private static volatile mpr e;
    public int b;
    public int c;
    public long d;

    static {
        lwd lwdVar = new lwd();
        a = lwdVar;
        mnz.registerDefaultInstance(lwd.class, lwdVar);
    }

    private lwd() {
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
                                    synchronized (lwd.class) {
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
                return new lwd();
            }
            return newMessageInfo(a, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001", new Object[]{"b", "c", lwa.a, "d"});
        }
        return (byte) 1;
    }
}
