package defpackage;
/* compiled from: PG */
/* renamed from: gbb  reason: default package */
/* loaded from: classes.dex */
public final class gbb extends mnz implements mpl {
    public static final gbb a;
    private static volatile mpr f;
    public int b;
    public int c;
    public float d;
    public float e;

    static {
        gbb gbbVar = new gbb();
        a = gbbVar;
        mnz.registerDefaultInstance(gbb.class, gbbVar);
    }

    private gbb() {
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
                                    synchronized (gbb.class) {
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
                return new gbb();
            }
            return newMessageInfo(a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002ခ\u0001\u0003ခ\u0002", new Object[]{"b", "c", "d", "e"});
        }
        return (byte) 1;
    }
}
