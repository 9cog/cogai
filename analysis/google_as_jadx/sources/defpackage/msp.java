package defpackage;
/* compiled from: PG */
/* renamed from: msp  reason: default package */
/* loaded from: classes.dex */
public final class msp extends mnz implements mpl {
    public static final msp a;
    public static final mnx b;
    private static volatile mpr c;

    static {
        msp mspVar = new msp();
        a = mspVar;
        mnz.registerDefaultInstance(msp.class, mspVar);
        b = mnz.newSingularGeneratedExtension(bjk.a, msn.a, msn.a, null, 520870272, mqr.MESSAGE, msn.class);
    }

    private msp() {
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
                                    synchronized (msp.class) {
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
                return new msp();
            }
            return newMessageInfo(a, "\u0004\u0000", null);
        }
        return (byte) 1;
    }
}
