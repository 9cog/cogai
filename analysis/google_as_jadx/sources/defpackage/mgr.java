package defpackage;
/* compiled from: PG */
/* renamed from: mgr  reason: default package */
/* loaded from: classes.dex */
public final class mgr extends mnz implements mpl {
    public static final mgr a;
    private static volatile mpr b;

    static {
        mgr mgrVar = new mgr();
        a = mgrVar;
        mnz.registerDefaultInstance(mgr.class, mgrVar);
    }

    private mgr() {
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
                                    synchronized (mgr.class) {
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
                return new mgr();
            }
            return newMessageInfo(a, "\u0000\u0000", null);
        }
        return (byte) 1;
    }
}
