package defpackage;
/* compiled from: PG */
/* renamed from: hhz  reason: default package */
/* loaded from: classes.dex */
public final class hhz extends mnz implements mpl {
    public static final hhz a;
    private static volatile mpr c;
    public mmy b = mmy.b;
    private int d;

    static {
        hhz hhzVar = new hhz();
        a = hhzVar;
        mnz.registerDefaultInstance(hhz.class, hhzVar);
    }

    private hhz() {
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
                                    synchronized (hhz.class) {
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
                return new hhz();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ည\u0000", new Object[]{"d", "b"});
        }
        return (byte) 1;
    }
}
