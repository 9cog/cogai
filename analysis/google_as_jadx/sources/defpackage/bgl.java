package defpackage;
/* compiled from: PG */
/* renamed from: bgl  reason: default package */
/* loaded from: classes.dex */
public final class bgl extends mnz implements mpl {
    public static final bgl a;
    private static volatile mpr f;
    public int b;
    public int c;
    public int d;
    public long e;

    static {
        bgl bglVar = new bgl();
        a = bglVar;
        mnz.registerDefaultInstance(bgl.class, bglVar);
    }

    private bgl() {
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
                                mpr mprVar = f;
                                if (mprVar == null) {
                                    synchronized (bgl.class) {
                                        mprVar = f;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            f = mprVar;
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
                return new bgl();
            }
            return newMessageInfo(a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003ဂ\u0002", new Object[]{"b", "c", bgd.h, "d", nau.a, "e"});
        }
        return (byte) 1;
    }
}
