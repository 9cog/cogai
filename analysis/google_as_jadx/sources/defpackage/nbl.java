package defpackage;
/* compiled from: PG */
/* renamed from: nbl  reason: default package */
/* loaded from: classes.dex */
public final class nbl extends mnz implements mpl {
    public static final nbl a;
    private static volatile mpr b;
    private mpf c = mpf.a;

    static {
        nbl nblVar = new nbl();
        a = nblVar;
        mnz.registerDefaultInstance(nbl.class, nblVar);
    }

    private nbl() {
    }

    public final mpf a() {
        mpf mpfVar = this.c;
        if (!mpfVar.b) {
            this.c = mpfVar.a();
        }
        return this.c;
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
                                mpr mprVar = b;
                                if (mprVar == null) {
                                    synchronized (nbl.class) {
                                        mprVar = b;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            b = mprVar;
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
                return new nbl();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"c", nbk.a});
        }
        return (byte) 1;
    }
}
