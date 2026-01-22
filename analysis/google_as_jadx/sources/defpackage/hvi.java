package defpackage;
/* compiled from: PG */
/* renamed from: hvi  reason: default package */
/* loaded from: classes.dex */
public final class hvi extends mnz implements mpl {
    public static final hvi a;
    private static volatile mpr j;
    public int b;
    public long c;
    public long d;
    public long e;
    public long f;
    public int g;
    public boolean h;
    public boolean i;

    static {
        hvi hviVar = new hvi();
        a = hviVar;
        mnz.registerDefaultInstance(hvi.class, hviVar);
    }

    private hvi() {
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
                                mpr mprVar = j;
                                if (mprVar == null) {
                                    synchronized (hvi.class) {
                                        mprVar = j;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            j = mprVar;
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
                return new hvi();
            }
            return newMessageInfo(a, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005င\u0004\u0006ဇ\u0005\u0007ဇ\u0006", new Object[]{"b", "c", "d", "e", "f", "g", "h", "i"});
        }
        return (byte) 1;
    }
}
