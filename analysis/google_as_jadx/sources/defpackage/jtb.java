package defpackage;
/* compiled from: PG */
/* renamed from: jtb  reason: default package */
/* loaded from: classes.dex */
public final class jtb extends mnz implements mpl {
    public static final mog a = new jta();
    public static final jtb b;
    private static volatile mpr d;
    public mof c = emptyIntList();

    static {
        jtb jtbVar = new jtb();
        b = jtbVar;
        mnz.registerDefaultInstance(jtb.class, jtbVar);
    }

    private jtb() {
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
                                    synchronized (jtb.class) {
                                        mprVar = d;
                                        if (mprVar == null) {
                                            mprVar = new mnt(b);
                                            d = mprVar;
                                        }
                                    }
                                }
                                return mprVar;
                            }
                            throw null;
                        }
                        return b;
                    }
                    return new mns(b);
                }
                return new jtb();
            }
            return newMessageInfo(b, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001,", new Object[]{"c"});
        }
        return (byte) 1;
    }
}
