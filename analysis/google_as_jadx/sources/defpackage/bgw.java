package defpackage;
/* compiled from: PG */
/* renamed from: bgw  reason: default package */
/* loaded from: classes.dex */
public final class bgw extends mnz implements mpl {
    public static final bgw a;
    private static volatile mpr m;
    public int b;
    public int d;
    public int e;
    public long f;
    public int g;
    public int h;
    public int i;
    public int j;
    public String c = "";
    public String k = "";
    public String l = "";

    static {
        bgw bgwVar = new bgw();
        a = bgwVar;
        mnz.registerDefaultInstance(bgw.class, bgwVar);
    }

    private bgw() {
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
                                mpr mprVar = m;
                                if (mprVar == null) {
                                    synchronized (bgw.class) {
                                        mprVar = m;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            m = mprVar;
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
                return new bgw();
            }
            return newMessageInfo(a, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004ဂ\u0003\u0005င\u0004\u0006င\u0005\u0007င\u0006\bင\u0007\tဈ\b\nဈ\t", new Object[]{"b", "c", "d", mru.u, "e", msd.j, "f", "g", "h", "i", "j", "k", "l"});
        }
        return (byte) 1;
    }
}
