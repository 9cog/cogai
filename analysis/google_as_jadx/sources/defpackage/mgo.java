package defpackage;
/* compiled from: PG */
/* renamed from: mgo  reason: default package */
/* loaded from: classes.dex */
public final class mgo extends mnz implements mpl {
    public static final mgo a;
    private static volatile mpr c;
    public int b = 0;
    private Object d;

    static {
        mgo mgoVar = new mgo();
        a = mgoVar;
        mnz.registerDefaultInstance(mgo.class, mgoVar);
    }

    private mgo() {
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
                                    synchronized (mgo.class) {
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
                return new mgo();
            }
            return newMessageInfo(a, "\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001<\u0000", new Object[]{"d", "b", mgn.class});
        }
        return (byte) 1;
    }
}
