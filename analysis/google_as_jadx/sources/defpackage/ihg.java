package defpackage;
/* compiled from: PG */
/* renamed from: ihg  reason: default package */
/* loaded from: classes.dex */
public final class ihg extends mnz implements mpl {
    public static final ihg a;
    private static volatile mpr c;
    public mpf b = mpf.a;

    static {
        ihg ihgVar = new ihg();
        a = ihgVar;
        mnz.registerDefaultInstance(ihg.class, ihgVar);
    }

    private ihg() {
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
                                    synchronized (ihg.class) {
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
                return new ihg();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"b", ihf.a});
        }
        return (byte) 1;
    }
}
