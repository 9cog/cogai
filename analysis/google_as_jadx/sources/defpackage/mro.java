package defpackage;
/* compiled from: PG */
/* renamed from: mro  reason: default package */
/* loaded from: classes.dex */
public final class mro extends mnz implements mpl {
    public static final mro a;
    private static volatile mpr e;
    public int b;
    public int c;
    public float d = 1.0f;

    static {
        mro mroVar = new mro();
        a = mroVar;
        mnz.registerDefaultInstance(mro.class, mroVar);
    }

    private mro() {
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
                                mpr mprVar = e;
                                if (mprVar == null) {
                                    synchronized (mro.class) {
                                        mprVar = e;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            e = mprVar;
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
                return new mro();
            }
            return newMessageInfo(a, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ခ\u0001", new Object[]{"b", "c", mrn.a, "d"});
        }
        return (byte) 1;
    }
}
