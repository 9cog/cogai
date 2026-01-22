package defpackage;
/* compiled from: PG */
/* renamed from: bgr  reason: default package */
/* loaded from: classes.dex */
public final class bgr extends mnz implements mpl {
    public static final bgr a;
    private static volatile mpr g;
    public int b;
    public int c;
    public int d;
    public int e;
    public long f;

    static {
        bgr bgrVar = new bgr();
        a = bgrVar;
        mnz.registerDefaultInstance(bgr.class, bgrVar);
    }

    private bgr() {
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
                                    synchronized (bgr.class) {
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
                return new bgr();
            }
            return newMessageInfo(a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003င\u0002\u0004ဂ\u0003", new Object[]{"b", "c", msd.d, "d", msd.i, "e", "f"});
        }
        return (byte) 1;
    }
}
