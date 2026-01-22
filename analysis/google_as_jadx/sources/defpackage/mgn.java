package defpackage;
/* compiled from: PG */
/* renamed from: mgn  reason: default package */
/* loaded from: classes.dex */
public final class mgn extends mnz implements mpl {
    public static final mgn a;
    private static volatile mpr b;

    static {
        mgn mgnVar = new mgn();
        a = mgnVar;
        mnz.registerDefaultInstance(mgn.class, mgnVar);
    }

    private mgn() {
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
                                    synchronized (mgn.class) {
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
                return new mgn();
            }
            return newMessageInfo(a, "\u0000\u0000", null);
        }
        return (byte) 1;
    }
}
