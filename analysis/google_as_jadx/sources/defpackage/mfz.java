package defpackage;
/* compiled from: PG */
/* renamed from: mfz  reason: default package */
/* loaded from: classes.dex */
public final class mfz extends mnz implements mpl {
    public static final mfz a;
    private static volatile mpr d;
    public int b = 0;
    public Object c;

    static {
        mfz mfzVar = new mfz();
        a = mfzVar;
        mnz.registerDefaultInstance(mfz.class, mfzVar);
    }

    private mfz() {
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
                                    synchronized (mfz.class) {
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
                return new mfz();
            }
            return newMessageInfo(a, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"c", "b", mfx.class, mfy.class, mfv.class});
        }
        return (byte) 1;
    }
}
