package defpackage;
/* compiled from: PG */
/* renamed from: mxq  reason: default package */
/* loaded from: classes.dex */
public final class mxq extends mnz implements mpl {
    public static final mxq a;
    private static volatile mpr e;
    public int b;
    public int c;
    public moo d = mnz.emptyProtobufList();
    private int f;

    static {
        mxq mxqVar = new mxq();
        a = mxqVar;
        mnz.registerDefaultInstance(mxq.class, mxqVar);
    }

    private mxq() {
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
                                mpr mprVar = e;
                                if (mprVar == null) {
                                    synchronized (mxq.class) {
                                        mprVar = e;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            e = mprVar;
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
                return new mxq();
            }
            return newMessageInfo(a, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001င\u0000\u0002င\u0001\u0003\u001a", new Object[]{"f", "b", "c", "d"});
        }
        return (byte) 1;
    }
}
