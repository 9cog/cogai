package defpackage;
/* compiled from: PG */
/* renamed from: mxj  reason: default package */
/* loaded from: classes.dex */
public final class mxj extends mnz implements mpl {
    public static final mxj a;
    private static volatile mpr e;
    public moo b = mnz.emptyProtobufList();
    public moo c = mnz.emptyProtobufList();
    public mxl d;
    private int f;

    static {
        mxj mxjVar = new mxj();
        a = mxjVar;
        mnz.registerDefaultInstance(mxj.class, mxjVar);
    }

    private mxj() {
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
                                    synchronized (mxj.class) {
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
                return new mxj();
            }
            return newMessageInfo(a, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001a\u0002\u001a\u0003ဉ\u0000", new Object[]{"f", "b", "c", "d"});
        }
        return (byte) 1;
    }
}
