package defpackage;
/* compiled from: PG */
/* renamed from: mfs  reason: default package */
/* loaded from: classes.dex */
public final class mfs extends mnz implements mpl {
    public static final mfs a;
    private static volatile mpr f;
    public int b;
    public mfl d;
    private int g;
    public moo c = emptyProtobufList();
    public moo e = emptyProtobufList();

    static {
        mfs mfsVar = new mfs();
        a = mfsVar;
        mnz.registerDefaultInstance(mfs.class, mfsVar);
    }

    private mfs() {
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
                                    synchronized (mfs.class) {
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
                return new mfs();
            }
            return newMessageInfo(a, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003ဉ\u0001\u0004\u001b", new Object[]{"g", "b", mfd.e, "c", mfn.class, "d", "e", mfh.class});
        }
        return (byte) 1;
    }
}
