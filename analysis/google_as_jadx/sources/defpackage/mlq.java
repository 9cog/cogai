package defpackage;
/* compiled from: PG */
/* renamed from: mlq  reason: default package */
/* loaded from: classes.dex */
public final class mlq extends mnz implements mpl {
    public static final mlq a;
    private static volatile mpr d;
    public int b;
    public boolean c;

    static {
        mlq mlqVar = new mlq();
        a = mlqVar;
        mnz.registerDefaultInstance(mlq.class, mlqVar);
    }

    private mlq() {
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
                                mpr mprVar = d;
                                if (mprVar == null) {
                                    synchronized (mlq.class) {
                                        mprVar = d;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            d = mprVar;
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
                return new mlq();
            }
            return newMessageInfo(a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002ဇ\u0001", new Object[]{"b", "c"});
        }
        return (byte) 1;
    }
}
