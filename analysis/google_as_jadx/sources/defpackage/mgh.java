package defpackage;
/* compiled from: PG */
/* renamed from: mgh  reason: default package */
/* loaded from: classes.dex */
public final class mgh extends mnz implements mpl {
    public static final mgh a;
    private static volatile mpr c;
    public int b = 0;
    private Object d;

    static {
        mgh mghVar = new mgh();
        a = mghVar;
        mnz.registerDefaultInstance(mgh.class, mghVar);
    }

    private mgh() {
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
                                    synchronized (mgh.class) {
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
                return new mgh();
            }
            return newMessageInfo(a, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"d", "b", mgf.class, mge.class, mgg.class});
        }
        return (byte) 1;
    }
}
