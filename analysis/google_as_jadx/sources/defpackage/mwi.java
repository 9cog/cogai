package defpackage;
/* compiled from: PG */
/* renamed from: mwi  reason: default package */
/* loaded from: classes.dex */
public final class mwi extends mnz implements mpl {
    public static final mwi a;
    private static volatile mpr f;
    public int b;
    public int c = 0;
    public Object d;
    public mnj e;

    static {
        mwi mwiVar = new mwi();
        a = mwiVar;
        mnz.registerDefaultInstance(mwi.class, mwiVar);
    }

    private mwi() {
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
                                    synchronized (mwi.class) {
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
                return new mwi();
            }
            return newMessageInfo(a, "\u0004\u0006\u0001\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000", new Object[]{"d", "c", "b", "e", mwh.class, mwf.class, mvy.class, mwe.class, mwg.class});
        }
        return (byte) 1;
    }
}
