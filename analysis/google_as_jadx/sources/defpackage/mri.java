package defpackage;
/* compiled from: PG */
/* renamed from: mri  reason: default package */
/* loaded from: classes.dex */
public final class mri extends mnz implements mpl {
    public static final mri a;
    private static volatile mpr d;
    public int b = 15000;
    public int c;
    private int e;

    static {
        mri mriVar = new mri();
        a = mriVar;
        mnz.registerDefaultInstance(mri.class, mriVar);
    }

    private mri() {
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
                                    synchronized (mri.class) {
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
                return new mri();
            }
            return newMessageInfo(a, "\u0001\u0002\u0000\u0001\u0004\u0005\u0002\u0000\u0000\u0000\u0004᠌\u0003\u0005᠌\u0004", new Object[]{"e", "b", mrh.a, "c", mrh.c});
        }
        return (byte) 1;
    }
}
