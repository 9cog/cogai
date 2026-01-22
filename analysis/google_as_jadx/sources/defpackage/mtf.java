package defpackage;
/* compiled from: PG */
/* renamed from: mtf  reason: default package */
/* loaded from: classes.dex */
public final class mtf extends mnz implements mpl {
    public static final mtf a;
    private static volatile mpr f;
    public int b;
    public mte c;
    public int d;
    public mof e = emptyIntList();

    static {
        mtf mtfVar = new mtf();
        a = mtfVar;
        mnz.registerDefaultInstance(mtf.class, mtfVar);
    }

    private mtf() {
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
                                    synchronized (mtf.class) {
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
                return new mtf();
            }
            return newMessageInfo(a, "\u0004\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0003\f\u0004,", new Object[]{"b", "c", "d", "e"});
        }
        return (byte) 1;
    }
}
