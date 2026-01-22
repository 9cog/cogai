package defpackage;
/* compiled from: PG */
/* renamed from: mwo  reason: default package */
/* loaded from: classes.dex */
public final class mwo extends mnz implements mpl {
    public static final mwo a;
    private static volatile mpr d;
    public boolean b;
    public boolean c;

    static {
        mwo mwoVar = new mwo();
        a = mwoVar;
        mnz.registerDefaultInstance(mwo.class, mwoVar);
    }

    private mwo() {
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
                                    synchronized (mwo.class) {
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
                return new mwo();
            }
            return newMessageInfo(a, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0007\u0002\u0007", new Object[]{"b", "c"});
        }
        return (byte) 1;
    }
}
