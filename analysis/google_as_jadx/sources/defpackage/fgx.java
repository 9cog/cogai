package defpackage;
/* compiled from: PG */
/* renamed from: fgx  reason: default package */
/* loaded from: classes.dex */
public final class fgx extends mnz implements mpl {
    public static final fgx a;
    private static volatile mpr j;
    public int b;
    public int d;
    public long e;
    public int i;
    public String c = "";
    public String f = "";
    public String g = "";
    public String h = "";

    static {
        fgx fgxVar = new fgx();
        a = fgxVar;
        mnz.registerDefaultInstance(fgx.class, fgxVar);
    }

    private fgx() {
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
                                mpr mprVar = j;
                                if (mprVar == null) {
                                    synchronized (fgx.class) {
                                        mprVar = j;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            j = mprVar;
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
                return new fgx();
            }
            return newMessageInfo(a, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဋ\u0001\u0003ဃ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007င\u0006", new Object[]{"b", "c", "d", "e", "f", "g", "h", "i"});
        }
        return (byte) 1;
    }
}
