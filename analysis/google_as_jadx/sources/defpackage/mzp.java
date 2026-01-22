package defpackage;
/* compiled from: PG */
/* renamed from: mzp  reason: default package */
/* loaded from: classes.dex */
public final class mzp extends mnz implements mpl {
    public static final mog a = new mzo();
    public static final mzp b;
    private static volatile mpr g;
    public int c;
    public mzn d;
    public nad e;
    public mof f = emptyIntList();

    static {
        mzp mzpVar = new mzp();
        b = mzpVar;
        mnz.registerDefaultInstance(mzp.class, mzpVar);
    }

    private mzp() {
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
                                mpr mprVar = g;
                                if (mprVar == null) {
                                    synchronized (mzp.class) {
                                        mprVar = g;
                                        if (mprVar == null) {
                                            mprVar = new mnt(b);
                                            g = mprVar;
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
                return new mzp();
            }
            return newMessageInfo(b, "\u0001\u0003\u0000\u0001\u0001\u0006\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0003ဉ\u0002\u0006ࠞ", new Object[]{"c", "d", "e", "f", myi.a});
        }
        return (byte) 1;
    }
}
