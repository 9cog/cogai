package defpackage;
/* compiled from: PG */
/* renamed from: hhq  reason: default package */
/* loaded from: classes.dex */
public final class hhq extends mnz implements mpl {
    public static final hhq a;
    private static volatile mpr b;

    static {
        hhq hhqVar = new hhq();
        a = hhqVar;
        mnz.registerDefaultInstance(hhq.class, hhqVar);
    }

    private hhq() {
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
                                    synchronized (hhq.class) {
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
                return new hhq();
            }
            return newMessageInfo(a, "\u0004\u0000", null);
        }
        return (byte) 1;
    }
}
