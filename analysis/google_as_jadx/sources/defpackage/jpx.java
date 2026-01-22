package defpackage;
/* compiled from: PG */
/* renamed from: jpx  reason: default package */
/* loaded from: classes.dex */
public final class jpx extends mnz implements mpl {
    public static final jpx a;
    private static volatile mpr d;
    public int b;
    public int c;

    static {
        jpx jpxVar = new jpx();
        a = jpxVar;
        mnz.registerDefaultInstance(jpx.class, jpxVar);
    }

    private jpx() {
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
                                    synchronized (jpx.class) {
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
                return new jpx();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"b", "c", jpw.a});
        }
        return (byte) 1;
    }
}
