package defpackage;
/* compiled from: PG */
/* renamed from: mtw  reason: default package */
/* loaded from: classes.dex */
public final class mtw extends mnz implements mpl {
    public static final mtw a;
    private static volatile mpr g;
    public int b;
    public int c;
    public mof d = emptyIntList();
    public int e;
    public int f;

    static {
        mtw mtwVar = new mtw();
        a = mtwVar;
        mnz.registerDefaultInstance(mtw.class, mtwVar);
    }

    private mtw() {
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
                                    synchronized (mtw.class) {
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
                return new mtw();
            }
            return newMessageInfo(a, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001င\u0000\u0002,\u0003ဌ\u0001\u0004ဌ\u0002", new Object[]{"b", "c", "d", "e", "f"});
        }
        return (byte) 1;
    }
}
