package defpackage;
/* compiled from: PG */
/* renamed from: mhj  reason: default package */
/* loaded from: classes.dex */
public final class mhj extends mnz implements mpl {
    public static final mhj a;
    private static volatile mpr f;
    public int b;
    public int c;
    public int d;
    public moo e = emptyProtobufList();

    static {
        mhj mhjVar = new mhj();
        a = mhjVar;
        mnz.registerDefaultInstance(mhj.class, mhjVar);
    }

    private mhj() {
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
                                mpr mprVar = f;
                                if (mprVar == null) {
                                    synchronized (mhj.class) {
                                        mprVar = f;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            f = mprVar;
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
                return new mhj();
            }
            return newMessageInfo(a, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001င\u0000\u0002င\u0001\u0003\u001b", new Object[]{"b", "c", "d", "e", mhi.class});
        }
        return (byte) 1;
    }
}
