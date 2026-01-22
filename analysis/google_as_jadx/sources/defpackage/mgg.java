package defpackage;
/* compiled from: PG */
/* renamed from: mgg  reason: default package */
/* loaded from: classes.dex */
public final class mgg extends mnz implements mpl {
    public static final mgg a;
    private static volatile mpr b;

    static {
        mgg mggVar = new mgg();
        a = mggVar;
        mnz.registerDefaultInstance(mgg.class, mggVar);
    }

    private mgg() {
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
                                    synchronized (mgg.class) {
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
                return new mgg();
            }
            return newMessageInfo(a, "\u0000\u0000", null);
        }
        return (byte) 1;
    }
}
