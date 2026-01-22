package defpackage;
/* compiled from: PG */
/* renamed from: mzn  reason: default package */
/* loaded from: classes.dex */
public final class mzn extends mnz implements mpl {
    public static final mzn a;
    private static volatile mpr c;
    public String b = "";
    private int d;

    static {
        mzn mznVar = new mzn();
        a = mznVar;
        mnz.registerDefaultInstance(mzn.class, mznVar);
    }

    private mzn() {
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
                                    synchronized (mzn.class) {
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
                return new mzn();
            }
            return newMessageInfo(a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002ဈ\u0001", new Object[]{"d", "b"});
        }
        return (byte) 1;
    }
}
