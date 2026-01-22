package defpackage;
/* compiled from: PG */
/* renamed from: mgu  reason: default package */
/* loaded from: classes.dex */
public final class mgu extends mnz implements mpl {
    public static final mgu a;
    private static volatile mpr d;
    public int b = 0;
    public Object c;

    static {
        mgu mguVar = new mgu();
        a = mguVar;
        mnz.registerDefaultInstance(mgu.class, mguVar);
    }

    private mgu() {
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
                                mpr mprVar = d;
                                if (mprVar == null) {
                                    synchronized (mgu.class) {
                                        mprVar = d;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            d = mprVar;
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
                return new mgu();
            }
            return newMessageInfo(a, "\u0000\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000", new Object[]{"c", "b", mgq.class, mgt.class, mgk.class, mgc.class});
        }
        return (byte) 1;
    }
}
