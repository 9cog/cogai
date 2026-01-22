package defpackage;
/* compiled from: PG */
/* renamed from: jpv  reason: default package */
/* loaded from: classes.dex */
public final class jpv extends mnz implements mpl {
    public static final jpv a;
    public static final moj c = new moj(mxu.l, mxu.UNKNOWN);
    private static volatile mpr d;
    public mpf b = mpf.a;

    static {
        jpv jpvVar = new jpv();
        a = jpvVar;
        mnz.registerDefaultInstance(jpv.class, jpvVar);
    }

    private jpv() {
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
                                    synchronized (jpv.class) {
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
                return new jpv();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001࠲", new Object[]{"b", jpu.a, mxt.a});
        }
        return (byte) 1;
    }
}
