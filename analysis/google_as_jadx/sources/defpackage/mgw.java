package defpackage;
/* compiled from: PG */
/* renamed from: mgw  reason: default package */
/* loaded from: classes.dex */
public final class mgw extends mnz implements mpl {
    public static final mgw a;
    private static volatile mpr n;
    public int b;
    public mlw c;
    public int f;
    public int g;
    public int h;
    public long i;
    public long j;
    public int k;
    public boolean m;
    public String d = "";
    public String e = "";
    public String l = "";

    static {
        mgw mgwVar = new mgw();
        a = mgwVar;
        mnz.registerDefaultInstance(mgw.class, mgwVar);
    }

    private mgw() {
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
                                mpr mprVar = n;
                                if (mprVar == null) {
                                    synchronized (mgw.class) {
                                        mprVar = n;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            n = mprVar;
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
                return new mgw();
            }
            return newMessageInfo(a, "\u0004\u000b\u0000\u0001\n\u0015\u000b\u0000\u0000\u0000\nဈ\u0001\u000bဈ\u0002\fင\u0003\rင\u0004\u000eင\u0005\u000fဃ\u0006\u0010ဃ\u0007\u0011᠌\b\u0012ဉ\u0000\u0013ဈ\t\u0015ဇ\n", new Object[]{"b", "d", "e", "f", "g", "h", "i", "j", "k", mgv.a, "c", "l", "m"});
        }
        return (byte) 1;
    }
}
