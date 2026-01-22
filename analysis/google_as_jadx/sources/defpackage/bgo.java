package defpackage;
/* compiled from: PG */
/* renamed from: bgo  reason: default package */
/* loaded from: classes.dex */
public final class bgo extends mnz implements mpl {
    public static final bgo a;
    private static volatile mpr t;
    public int b;
    public int c;
    public long d;
    public String e = "";
    public String f = "";
    public int g;
    public long h;
    public long i;
    public int j;
    public int k;
    public long l;
    public long m;
    public long n;
    public long o;
    public long p;
    public long q;
    public long r;
    public int s;

    static {
        bgo bgoVar = new bgo();
        a = bgoVar;
        mnz.registerDefaultInstance(bgo.class, bgoVar);
    }

    private bgo() {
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
                                mpr mprVar = t;
                                if (mprVar == null) {
                                    synchronized (bgo.class) {
                                        mprVar = t;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            t = mprVar;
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
                return new bgo();
            }
            mod modVar = msd.c;
            return newMessageInfo(a, "\u0001\u0011\u0000\u0001\u0001\u0011\u0011\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005᠌\u0004\u0006ဂ\u0005\u0007ဂ\u0006\b᠌\u0007\t᠌\b\nဂ\t\u000bဂ\n\fဂ\u000b\rဂ\f\u000eဂ\r\u000fဂ\u000e\u0010ဂ\u000f\u0011᠌\u0010", new Object[]{"b", "c", "d", "e", "f", "g", msd.e, "h", "i", "j", modVar, "k", modVar, "l", "m", "n", "o", "p", "q", "r", "s", modVar});
        }
        return (byte) 1;
    }
}
