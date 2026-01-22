package defpackage;
/* compiled from: PG */
/* renamed from: lxb  reason: default package */
/* loaded from: classes.dex */
public final class lxb extends mnz implements mpl {
    public static final lxb a;
    private static volatile mpr d;
    public int b;
    public String c = "";
    private int e;

    static {
        lxb lxbVar = new lxb();
        a = lxbVar;
        mnz.registerDefaultInstance(lxb.class, lxbVar);
    }

    private lxb() {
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
                                    synchronized (lxb.class) {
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
                return new lxb();
            }
            return newMessageInfo(a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"e", "b", lxi.c, "c"});
        }
        return (byte) 1;
    }
}
