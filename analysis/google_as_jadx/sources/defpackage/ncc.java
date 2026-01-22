package defpackage;
/* compiled from: PG */
/* renamed from: ncc  reason: default package */
/* loaded from: classes.dex */
public final class ncc extends mnz implements mpl {
    public static final ncc a;
    private static volatile mpr c;
    public String b = "";
    private int d;

    static {
        ncc nccVar = new ncc();
        a = nccVar;
        mnz.registerDefaultInstance(ncc.class, nccVar);
    }

    private ncc() {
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
                                    synchronized (ncc.class) {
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
                return new ncc();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002ဈ\u0001", new Object[]{"d", "b"});
        }
        return (byte) 1;
    }
}
