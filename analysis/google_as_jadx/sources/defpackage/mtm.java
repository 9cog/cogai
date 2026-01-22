package defpackage;
/* compiled from: PG */
/* renamed from: mtm  reason: default package */
/* loaded from: classes.dex */
public final class mtm extends mnz implements mpl {
    public static final mtm a;
    private static volatile mpr e;
    public int b = 0;
    public Object c;
    public int d;

    static {
        mtm mtmVar = new mtm();
        a = mtmVar;
        mnz.registerDefaultInstance(mtm.class, mtmVar);
    }

    private mtm() {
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
                                    synchronized (mtm.class) {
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
                return new mtm();
            }
            return newMessageInfo(a, "\u0004\u0005\u0001\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u000b\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000", new Object[]{"c", "b", "d", mtl.class, mth.class, mtj.class, mti.class});
        }
        return (byte) 1;
    }
}
