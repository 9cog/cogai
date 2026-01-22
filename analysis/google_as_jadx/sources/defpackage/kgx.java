package defpackage;
/* compiled from: PG */
/* renamed from: kgx  reason: default package */
/* loaded from: classes.dex */
public final class kgx extends mnz implements mpl {
    public static final kgx a;
    private static volatile mpr e;
    public int b;
    public khe c;
    public boolean d;

    static {
        kgx kgxVar = new kgx();
        a = kgxVar;
        mnz.registerDefaultInstance(kgx.class, kgxVar);
    }

    private kgx() {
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
                                    synchronized (kgx.class) {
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
                return new kgx();
            }
            return newMessageInfo(a, "\u0004\u0002\u0000\u0001\u0006\u0007\u0002\u0000\u0000\u0000\u0006ဉ\u0003\u0007ဇ\u0004", new Object[]{"b", "c", "d"});
        }
        return (byte) 1;
    }
}
