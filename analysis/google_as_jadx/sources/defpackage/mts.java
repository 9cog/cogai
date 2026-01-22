package defpackage;
/* compiled from: PG */
/* renamed from: mts  reason: default package */
/* loaded from: classes.dex */
public final class mts extends mnz implements mpl {
    public static final mts a;
    private static volatile mpr d;
    public boolean b;
    public String c = "";

    static {
        mts mtsVar = new mts();
        a = mtsVar;
        mnz.registerDefaultInstance(mts.class, mtsVar);
    }

    private mts() {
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
                                    synchronized (mts.class) {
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
                return new mts();
            }
            return newMessageInfo(a, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0007\u0002Ȉ", new Object[]{"b", "c"});
        }
        return (byte) 1;
    }
}
