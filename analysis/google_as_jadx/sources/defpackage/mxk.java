package defpackage;
/* compiled from: PG */
/* renamed from: mxk  reason: default package */
/* loaded from: classes.dex */
public final class mxk extends mnz implements mpl {
    public static final mxk a;
    private static volatile mpr d;
    public mxj b;
    public boolean c;
    private int e;

    static {
        mxk mxkVar = new mxk();
        a = mxkVar;
        mnz.registerDefaultInstance(mxk.class, mxkVar);
    }

    private mxk() {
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
                                    synchronized (mxk.class) {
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
                return new mxk();
            }
            return newMessageInfo(a, "\u0004\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0000\u0002ဉ\u0001\u0003ဇ\u0002", new Object[]{"e", "b", "c"});
        }
        return (byte) 1;
    }
}
