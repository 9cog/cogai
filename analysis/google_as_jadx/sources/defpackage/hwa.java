package defpackage;
/* compiled from: PG */
/* renamed from: hwa  reason: default package */
/* loaded from: classes.dex */
public final class hwa extends mnz implements mpl {
    public static final hwa a;
    private static volatile mpr c;
    public mpf b = mpf.a;

    static {
        hwa hwaVar = new hwa();
        a = hwaVar;
        mnz.registerDefaultInstance(hwa.class, hwaVar);
    }

    private hwa() {
    }

    public final mpf a() {
        mpf mpfVar = this.b;
        if (!mpfVar.b) {
            this.b = mpfVar.a();
        }
        return this.b;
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
                                mpr mprVar = c;
                                if (mprVar == null) {
                                    synchronized (hwa.class) {
                                        mprVar = c;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            c = mprVar;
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
                return new hwa();
            }
            return newMessageInfo(a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"b", hvz.a});
        }
        return (byte) 1;
    }
}
