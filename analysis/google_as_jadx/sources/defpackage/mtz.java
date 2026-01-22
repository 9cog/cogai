package defpackage;
/* compiled from: PG */
/* renamed from: mtz  reason: default package */
/* loaded from: classes.dex */
public final class mtz extends mnz implements mpl {
    public static final mtz a;
    private static volatile mpr d;
    public int b = 0;
    public Object c;

    static {
        mtz mtzVar = new mtz();
        a = mtzVar;
        mnz.registerDefaultInstance(mtz.class, mtzVar);
    }

    private mtz() {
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
                                    synchronized (mtz.class) {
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
                return new mtz();
            }
            return newMessageInfo(a, "\u0004\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000", new Object[]{"c", "b", mtv.class, mtt.class, mty.class, mtw.class, mtu.class, mtx.class});
        }
        return (byte) 1;
    }
}
