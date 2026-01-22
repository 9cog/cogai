package defpackage;
/* compiled from: PG */
/* renamed from: mwf  reason: default package */
/* loaded from: classes.dex */
public final class mwf extends mnz implements mpl {
    public static final mwf a;
    private static volatile mpr e;
    public int b;
    public mwr c;
    public mxb d;

    static {
        mwf mwfVar = new mwf();
        a = mwfVar;
        mnz.registerDefaultInstance(mwf.class, mwfVar);
    }

    private mwf() {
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
                                    synchronized (mwf.class) {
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
                return new mwf();
            }
            return newMessageInfo(a, "\u0004\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"b", "c", "d"});
        }
        return (byte) 1;
    }
}
