package defpackage;
/* compiled from: PG */
/* renamed from: mvl  reason: default package */
/* loaded from: classes.dex */
public final class mvl extends mnz implements mpl {
    public static final mvl a;
    private static volatile mpr c;
    public moo b = emptyProtobufList();

    static {
        mvl mvlVar = new mvl();
        a = mvlVar;
        mnz.registerDefaultInstance(mvl.class, mvlVar);
    }

    private mvl() {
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
                                    synchronized (mvl.class) {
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
                return new mvl();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"b", mvk.class});
        }
        return (byte) 1;
    }
}
