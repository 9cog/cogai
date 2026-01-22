package defpackage;
/* compiled from: PG */
/* renamed from: big  reason: default package */
/* loaded from: classes.dex */
public final class big extends mnz implements mpl {
    public static final big a;
    private static volatile mpr c;
    public moo b = emptyProtobufList();

    static {
        big bigVar = new big();
        a = bigVar;
        mnz.registerDefaultInstance(big.class, bigVar);
    }

    private big() {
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
                                    synchronized (big.class) {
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
                return new big();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"b", bif.class});
        }
        return (byte) 1;
    }
}
