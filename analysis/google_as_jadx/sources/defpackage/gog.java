package defpackage;
/* compiled from: PG */
/* renamed from: gog  reason: default package */
/* loaded from: classes.dex */
public final class gog extends mnz implements mpl {
    public static final gog a;
    private static volatile mpr d;
    public String b = "";
    public goi c;
    private int e;

    static {
        gog gogVar = new gog();
        a = gogVar;
        mnz.registerDefaultInstance(gog.class, gogVar);
    }

    private gog() {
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
                                    synchronized (gog.class) {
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
                return new gog();
            }
            return newMessageInfo(a, "\u0004\u0002\u0000\u0001\u0005\u0006\u0002\u0000\u0000\u0000\u0005ဉ\u0005\u0006ဈ\u0002", new Object[]{"e", "c", "b"});
        }
        return (byte) 1;
    }
}
