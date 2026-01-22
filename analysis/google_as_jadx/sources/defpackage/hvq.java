package defpackage;
/* compiled from: PG */
/* renamed from: hvq  reason: default package */
/* loaded from: classes.dex */
public final class hvq extends mnz implements mpl {
    public static final hvq a;
    private static volatile mpr e;
    public mpf b = mpf.a;
    public mpf c = mpf.a;
    public moo d = emptyProtobufList();

    static {
        hvq hvqVar = new hvq();
        a = hvqVar;
        mnz.registerDefaultInstance(hvq.class, hvqVar);
    }

    private hvq() {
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
                                mpr mprVar = e;
                                if (mprVar == null) {
                                    synchronized (hvq.class) {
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
                return new hvq();
            }
            return newMessageInfo(a, "\u0001\u0003\u0000\u0000\u0001\u0003\u0003\u0002\u0001\u0000\u00012\u00022\u0003\u001b", new Object[]{"b", hvo.a, "c", hvp.a, "d", hvj.class});
        }
        return (byte) 1;
    }
}
