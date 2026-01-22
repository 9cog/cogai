package defpackage;
/* compiled from: PG */
/* renamed from: mfq  reason: default package */
/* loaded from: classes.dex */
public final class mfq extends mnz implements mpl {
    public static final mfq a;
    private static volatile mpr c;
    public moo b = emptyProtobufList();

    static {
        mfq mfqVar = new mfq();
        a = mfqVar;
        mnz.registerDefaultInstance(mfq.class, mfqVar);
    }

    private mfq() {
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
                                    synchronized (mfq.class) {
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
                return new mfq();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"b", mfp.class});
        }
        return (byte) 1;
    }
}
