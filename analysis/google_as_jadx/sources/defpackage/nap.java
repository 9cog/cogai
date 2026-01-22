package defpackage;
/* compiled from: PG */
/* renamed from: nap  reason: default package */
/* loaded from: classes.dex */
public final class nap extends mnz implements mpl {
    public static final nap a;
    private static volatile mpr d;
    public int b;
    public String c;

    static {
        nap napVar = new nap();
        a = napVar;
        mnz.registerDefaultInstance(nap.class, napVar);
    }

    private nap() {
        mmy mmyVar = mmy.b;
        this.c = "";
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
                                    synchronized (nap.class) {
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
                return new nap();
            }
            return newMessageInfo(a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002ဈ\u0001", new Object[]{"b", "c"});
        }
        return (byte) 1;
    }
}
