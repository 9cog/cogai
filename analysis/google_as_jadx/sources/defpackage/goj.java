package defpackage;
/* compiled from: PG */
/* renamed from: goj  reason: default package */
/* loaded from: classes.dex */
public final class goj extends mnz implements mpl {
    public static final goj a;
    private static volatile mpr d;
    public int b = 0;
    public Object c;

    static {
        goj gojVar = new goj();
        a = gojVar;
        mnz.registerDefaultInstance(goj.class, gojVar);
    }

    private goj() {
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
                                    synchronized (goj.class) {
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
                return new goj();
            }
            return newMessageInfo(a, "\u0004\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001;\u0000\u0002;\u0000", new Object[]{"c", "b"});
        }
        return (byte) 1;
    }
}
