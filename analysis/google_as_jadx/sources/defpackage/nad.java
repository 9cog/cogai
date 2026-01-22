package defpackage;
/* compiled from: PG */
/* renamed from: nad  reason: default package */
/* loaded from: classes.dex */
public final class nad extends mnz implements mpl {
    public static final nad a;
    private static volatile mpr c;
    private int d;
    private mpf e = mpf.a;
    private mpf f = mpf.a;
    public String b = "";

    static {
        nad nadVar = new nad();
        a = nadVar;
        mnz.registerDefaultInstance(nad.class, nadVar);
    }

    private nad() {
        mnz.emptyProtobufList();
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
                                    synchronized (nad.class) {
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
                return new nad();
            }
            return newMessageInfo(a, "\u0001\u0003\u0000\u0001\u0002\u0007\u0003\u0002\u0000\u0000\u0002ဈ\u0001\u00062\u00072", new Object[]{"d", "b", "e", nac.a, "f", nab.a});
        }
        return (byte) 1;
    }
}
