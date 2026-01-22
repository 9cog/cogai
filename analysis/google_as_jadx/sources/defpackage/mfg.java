package defpackage;
/* compiled from: PG */
/* renamed from: mfg  reason: default package */
/* loaded from: classes.dex */
public final class mfg extends mnz implements mpl {
    public static final mog a = new mff();
    public static final mfg b;
    private static volatile mpr f;
    public int c;
    public int d;
    public mof e = emptyIntList();
    private int g;

    static {
        mfg mfgVar = new mfg();
        b = mfgVar;
        mnz.registerDefaultInstance(mfg.class, mfgVar);
    }

    private mfg() {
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
                                mpr mprVar = f;
                                if (mprVar == null) {
                                    synchronized (mfg.class) {
                                        mprVar = f;
                                        if (mprVar == null) {
                                            mprVar = new mnt(b);
                                            f = mprVar;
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
                return new mfg();
            }
            mod modVar = mfd.e;
            return newMessageInfo(b, "\u0004\u0003\u0000\u0001\u0004\u0006\u0003\u0000\u0001\u0000\u0004᠌\u0000\u0005᠌\u0001\u0006ࠞ", new Object[]{"g", "c", mfd.c, "d", modVar, "e", modVar});
        }
        return (byte) 1;
    }
}
