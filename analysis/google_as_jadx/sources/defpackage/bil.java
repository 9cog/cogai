package defpackage;
/* compiled from: PG */
/* renamed from: bil  reason: default package */
/* loaded from: classes.dex */
public final class bil extends mnz implements mpl {
    public static final bil a;
    private static volatile mpr c;
    public moo b = emptyProtobufList();

    static {
        bil bilVar = new bil();
        a = bilVar;
        mnz.registerDefaultInstance(bil.class, bilVar);
    }

    private bil() {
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
                                    synchronized (bil.class) {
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
                return new bil();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"b", bgy.class});
        }
        return (byte) 1;
    }
}
