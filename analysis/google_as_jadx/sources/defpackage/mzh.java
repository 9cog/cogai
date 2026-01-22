package defpackage;
/* compiled from: PG */
/* renamed from: mzh  reason: default package */
/* loaded from: classes.dex */
public final class mzh extends mnz implements mpl {
    public static final mzh a;
    private static volatile mpr c;
    public float b;
    private int d;

    static {
        mzh mzhVar = new mzh();
        a = mzhVar;
        mnz.registerDefaultInstance(mzh.class, mzhVar);
    }

    private mzh() {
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
                                    synchronized (mzh.class) {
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
                return new mzh();
            }
            return newMessageInfo(a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002ခ\u0001", new Object[]{"d", "b"});
        }
        return (byte) 1;
    }
}
