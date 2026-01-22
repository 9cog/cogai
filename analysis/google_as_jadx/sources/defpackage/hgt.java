package defpackage;
/* compiled from: PG */
/* renamed from: hgt  reason: default package */
/* loaded from: classes.dex */
public final class hgt extends mnz implements mpl {
    public static final hgt a;
    private static volatile mpr d;
    public long b;
    public mmy c = mmy.b;
    private int e;

    static {
        hgt hgtVar = new hgt();
        a = hgtVar;
        mnz.registerDefaultInstance(hgt.class, hgtVar);
    }

    private hgt() {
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
                                    synchronized (hgt.class) {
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
                return new hgt();
            }
            return newMessageInfo(a, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ည\u0001", new Object[]{"e", "b", "c"});
        }
        return (byte) 1;
    }
}
