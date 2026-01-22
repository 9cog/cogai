package defpackage;
/* compiled from: PG */
/* renamed from: gmg  reason: default package */
/* loaded from: classes.dex */
public final class gmg extends mnz implements mpl {
    public static final gmg a;
    private static volatile mpr i;
    public int b;
    public long c;
    public int d;
    public String e = "";
    public int f;
    public int g;
    public int h;

    static {
        gmg gmgVar = new gmg();
        a = gmgVar;
        mnz.registerDefaultInstance(gmg.class, gmgVar);
    }

    private gmg() {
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
                                mpr mprVar = i;
                                if (mprVar == null) {
                                    synchronized (gmg.class) {
                                        mprVar = i;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            i = mprVar;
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
                return new gmg();
            }
            return newMessageInfo(a, "\u0004\u0006\u0000\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0003᠌\u0002\u0004ဈ\u0003\u0005င\u0004\u0006᠌\u0005\u0007᠌\u0006", new Object[]{"b", "c", "d", mxt.a, "e", "f", "g", mye.a, "h", bgd.g});
        }
        return (byte) 1;
    }
}
