package defpackage;
/* compiled from: PG */
/* renamed from: bgq  reason: default package */
/* loaded from: classes.dex */
public final class bgq extends mnz implements mpl {
    public static final bgq a;
    private static volatile mpr n;
    public int b;
    public long c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public int h;
    public long i;
    public int j;
    public String k = "";
    public String l = "";
    public String m = "";

    static {
        bgq bgqVar = new bgq();
        a = bgqVar;
        mnz.registerDefaultInstance(bgq.class, bgqVar);
    }

    private bgq() {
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
                                    synchronized (bgq.class) {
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
                return new bgq();
            }
            return newMessageInfo(a, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006င\u0005\u0007ဂ\u0006\bင\u0007\tဈ\b\nဈ\t\u000bဈ\n", new Object[]{"b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m"});
        }
        return (byte) 1;
    }
}
