package defpackage;
/* compiled from: PG */
/* renamed from: nag  reason: default package */
/* loaded from: classes.dex */
public final class nag extends mnz implements mpl {
    public static final nag a;
    private static volatile mpr d;
    public int b;
    public int c;
    private int e;

    static {
        nag nagVar = new nag();
        a = nagVar;
        mnz.registerDefaultInstance(nag.class, nagVar);
    }

    private nag() {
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
                                    synchronized (nag.class) {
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
                return new nag();
            }
            return newMessageInfo(a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002᠌\u0001", new Object[]{"e", "b", "c", mzr.e});
        }
        return (byte) 1;
    }
}
