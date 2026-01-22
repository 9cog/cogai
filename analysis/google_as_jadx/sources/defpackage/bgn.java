package defpackage;
/* compiled from: PG */
/* renamed from: bgn  reason: default package */
/* loaded from: classes.dex */
public final class bgn extends mnz implements mpl {
    public static final bgn a;
    private static volatile mpr t;
    public int b;
    public long c;
    public String d = "";
    public int e;
    public int f;
    public boolean g;
    public long h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public long n;
    public boolean o;
    public boolean p;
    public long q;
    public long r;
    public long s;

    static {
        bgn bgnVar = new bgn();
        a = bgnVar;
        mnz.registerDefaultInstance(bgn.class, bgnVar);
    }

    private bgn() {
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
                                    synchronized (bgn.class) {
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
                return new bgn();
            }
            return newMessageInfo(a, "\u0001\u0011\u0000\u0001\u0001\u0011\u0011\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003᠌\u0002\u0004᠌\u0003\u0005ဇ\u0004\u0006ဂ\u0005\u0007᠌\u0006\bင\u0007\tင\b\n᠌\t\u000b᠌\n\fဂ\u000b\rဇ\f\u000eဇ\r\u000fဂ\u000e\u0010ဂ\u000f\u0011ဂ\u0010", new Object[]{"b", "c", "d", "e", msd.j, "f", mru.b, "g", "h", "i", mru.a, "j", "k", "l", msd.f, "m", gbd.a, "n", "o", "p", "q", "r", "s"});
        }
        return (byte) 1;
    }
}
