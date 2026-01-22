package defpackage;
/* compiled from: PG */
/* renamed from: mdj  reason: default package */
/* loaded from: classes.dex */
public final class mdj extends mnz implements mpl {
    public static final mdj a;
    private static volatile mpr e;
    public int b = 0;
    public Object c;
    public mmd d;
    private int f;

    static {
        mdj mdjVar = new mdj();
        a = mdjVar;
        mnz.registerDefaultInstance(mdj.class, mdjVar);
    }

    private mdj() {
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
                                    synchronized (mdj.class) {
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
                return new mdj();
            }
            return newMessageInfo(a, "\u0004\u0002\u0001\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002ဉ\u0000", new Object[]{"c", "b", "f", mmf.class, "d"});
        }
        return (byte) 1;
    }
}
