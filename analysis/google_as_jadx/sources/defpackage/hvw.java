package defpackage;
/* compiled from: PG */
/* renamed from: hvw  reason: default package */
/* loaded from: classes.dex */
public final class hvw extends mnz implements mpl {
    public static final hvw a;
    private static volatile mpr h;
    public int b;
    public long d;
    public int f;
    public ncm g;
    public String c = "";
    public String e = "";

    static {
        hvw hvwVar = new hvw();
        a = hvwVar;
        mnz.registerDefaultInstance(hvw.class, hvwVar);
    }

    private hvw() {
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
                                mpr mprVar = h;
                                if (mprVar == null) {
                                    synchronized (hvw.class) {
                                        mprVar = h;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            h = mprVar;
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
                return new hvw();
            }
            return newMessageInfo(a, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဈ\u0002\u0004᠌\u0003\u0005ဉ\u0004", new Object[]{"b", "c", "d", "e", "f", hvg.d, "g"});
        }
        return (byte) 1;
    }
}
