package defpackage;
/* compiled from: PG */
/* renamed from: kgy  reason: default package */
/* loaded from: classes.dex */
public final class kgy extends mnz implements mpl {
    public static final kgy a;
    private static volatile mpr g;
    public int b;
    public boolean c;
    public mmy d = mmy.b;
    public mmy e;
    public mmy f;

    static {
        kgy kgyVar = new kgy();
        a = kgyVar;
        mnz.registerDefaultInstance(kgy.class, kgyVar);
    }

    private kgy() {
        mmy mmyVar = mmy.b;
        this.e = mmyVar;
        this.f = mmyVar;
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
                                    synchronized (kgy.class) {
                                        mprVar = g;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            g = mprVar;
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
                return new kgy();
            }
            return newMessageInfo(a, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဇ\u0000\u0002ည\u0001\u0003ည\u0002\u0004ည\u0003", new Object[]{"b", "c", "d", "e", "f"});
        }
        return (byte) 1;
    }
}
