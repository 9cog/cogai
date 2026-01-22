package defpackage;
/* compiled from: PG */
/* renamed from: fgw  reason: default package */
/* loaded from: classes.dex */
public final class fgw extends mnz implements mpl {
    public static final fgw a;
    private static volatile mpr g;
    public int b;
    public String c = "";
    public String d = "";
    public int e;
    public long f;

    static {
        fgw fgwVar = new fgw();
        a = fgwVar;
        mnz.registerDefaultInstance(fgw.class, fgwVar);
    }

    private fgw() {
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
                                mpr mprVar = g;
                                if (mprVar == null) {
                                    synchronized (fgw.class) {
                                        mprVar = g;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            g = mprVar;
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
                return new fgw();
            }
            return newMessageInfo(a, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004ဃ\u0003", new Object[]{"b", "c", "d", "e", "f"});
        }
        return (byte) 1;
    }
}
