package defpackage;
/* compiled from: PG */
/* renamed from: hhr  reason: default package */
/* loaded from: classes.dex */
public final class hhr extends mnz implements mpl {
    public static final hhr a;
    private static volatile mpr d;
    public int b = 0;
    public Object c;

    static {
        hhr hhrVar = new hhr();
        a = hhrVar;
        mnz.registerDefaultInstance(hhr.class, hhrVar);
    }

    private hhr() {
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
                                    synchronized (hhr.class) {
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
                return new hhr();
            }
            return newMessageInfo(a, "\u0004\u0005\u0001\u0000\u0002\u0006\u0005\u0000\u0000\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000", new Object[]{"c", "b", hhq.class, hho.class, hhm.class, hhn.class, hhp.class});
        }
        return (byte) 1;
    }
}
