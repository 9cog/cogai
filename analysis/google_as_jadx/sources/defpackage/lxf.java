package defpackage;
/* compiled from: PG */
/* renamed from: lxf  reason: default package */
/* loaded from: classes.dex */
public final class lxf extends mnz implements mpl {
    public static final lxf a;
    private static volatile mpr d;
    public int b;
    public int c;

    static {
        lxf lxfVar = new lxf();
        a = lxfVar;
        mnz.registerDefaultInstance(lxf.class, lxfVar);
    }

    private lxf() {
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
                                    synchronized (lxf.class) {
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
                return new lxf();
            }
            return newMessageInfo(a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"b", "c", lxi.i});
        }
        return (byte) 1;
    }
}
