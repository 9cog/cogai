package defpackage;
/* compiled from: PG */
/* renamed from: mrr  reason: default package */
/* loaded from: classes.dex */
public final class mrr extends mnz implements mpl {
    public static final mrr a;
    private static volatile mpr h;
    public int b;
    public int c;
    public boolean d;
    public float e;
    public float f;
    public float g;

    static {
        mrr mrrVar = new mrr();
        a = mrrVar;
        mnz.registerDefaultInstance(mrr.class, mrrVar);
    }

    private mrr() {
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
                                mpr mprVar = h;
                                if (mprVar == null) {
                                    synchronized (mrr.class) {
                                        mprVar = h;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            h = mprVar;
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
                return new mrr();
            }
            return newMessageInfo(a, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ခ\u0002\u0003ခ\u0003\u0004ခ\u0004\u0005ဇ\u0001", new Object[]{"b", "c", mez.c, "e", "f", "g", "d"});
        }
        return (byte) 1;
    }
}
