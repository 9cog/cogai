package defpackage;
/* compiled from: PG */
/* renamed from: bgu  reason: default package */
/* loaded from: classes.dex */
public final class bgu extends mnz implements mpl {
    public static final bgu a;
    private static volatile mpr l;
    public int b;
    public int c;
    public String d = "";
    public String e = "";
    public int f;
    public long g;
    public int h;
    public int i;
    public int j;
    public long k;

    static {
        bgu bguVar = new bgu();
        a = bguVar;
        mnz.registerDefaultInstance(bgu.class, bguVar);
    }

    private bgu() {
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
                                mpr mprVar = l;
                                if (mprVar == null) {
                                    synchronized (bgu.class) {
                                        mprVar = l;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            l = mprVar;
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
                return new bgu();
            }
            return newMessageInfo(a, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004င\u0003\u0005ဂ\u0004\u0006᠌\u0005\u0007᠌\u0006\b᠌\u0007\tဂ\b", new Object[]{"b", "c", msd.k, "d", "e", "f", "g", "h", msd.a, "i", mru.s, "j", msd.b, "k"});
        }
        return (byte) 1;
    }
}
