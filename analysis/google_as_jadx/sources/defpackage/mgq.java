package defpackage;
/* compiled from: PG */
/* renamed from: mgq  reason: default package */
/* loaded from: classes.dex */
public final class mgq extends mnz implements mpl {
    public static final mgq a;
    private static volatile mpr d;
    public int b = 0;
    public Object c;

    static {
        mgq mgqVar = new mgq();
        a = mgqVar;
        mnz.registerDefaultInstance(mgq.class, mgqVar);
    }

    private mgq() {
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
                                    synchronized (mgq.class) {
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
                return new mgq();
            }
            return newMessageInfo(a, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{"c", "b", mgp.class, mgo.class});
        }
        return (byte) 1;
    }
}
