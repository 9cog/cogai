package defpackage;
/* compiled from: PG */
/* renamed from: fml  reason: default package */
/* loaded from: classes.dex */
public final class fml extends mnz implements mpl {
    public static final fml a;
    private static volatile mpr d;
    public int b;
    public String c = "";

    static {
        fml fmlVar = new fml();
        a = fmlVar;
        mnz.registerDefaultInstance(fml.class, fmlVar);
    }

    private fml() {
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
                                    synchronized (fml.class) {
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
                return new fml();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002ဈ\u0001", new Object[]{"b", "c"});
        }
        return (byte) 1;
    }
}
