package defpackage;
/* compiled from: PG */
/* renamed from: mgj  reason: default package */
/* loaded from: classes.dex */
public final class mgj extends mnz implements mpl {
    public static final mgj a;
    private static volatile mpr c;
    public moo b = emptyProtobufList();

    static {
        mgj mgjVar = new mgj();
        a = mgjVar;
        mnz.registerDefaultInstance(mgj.class, mgjVar);
    }

    private mgj() {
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
                                    synchronized (mgj.class) {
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
                return new mgj();
            }
            return newMessageInfo(a, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"b", mgi.class});
        }
        return (byte) 1;
    }
}
