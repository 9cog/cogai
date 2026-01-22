package defpackage;
/* compiled from: PG */
/* renamed from: gmw  reason: default package */
/* loaded from: classes.dex */
public final class gmw extends mnz implements mpl {
    public static final gmw a;
    private static volatile mpr q;
    public int b;
    public long c;
    public int d;
    public long e;
    public int f;
    public long g;
    public int h;
    public long i;
    public int j;
    public int l;
    public int m;
    public int n;
    public int p;
    public String k = "";
    public String o = "";

    static {
        gmw gmwVar = new gmw();
        a = gmwVar;
        mnz.registerDefaultInstance(gmw.class, gmwVar);
    }

    private gmw() {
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
                                mpr mprVar = q;
                                if (mprVar == null) {
                                    synchronized (gmw.class) {
                                        mprVar = q;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            q = mprVar;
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
                return new gmw();
            }
            return newMessageInfo(a, "\u0004\u000e\u0000\u0001\u0001\u000f\u000e\u0000\u0000\u0000\u0001ဂ\u0000\u0002င\u0001\u0003ဂ\u0002\u0004င\u0003\u0005ဂ\u0004\u0006င\u0005\u0007ဂ\u0006\bင\u0007\tဈ\b\u000b᠌\n\f᠌\u000b\r᠌\f\u000eဈ\r\u000fင\u000e", new Object[]{"b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", mye.a, "m", bgd.k, "n", gie.a, "o", "p"});
        }
        return (byte) 1;
    }
}
