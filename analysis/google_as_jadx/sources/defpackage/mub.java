package defpackage;
/* compiled from: PG */
/* renamed from: mub  reason: default package */
/* loaded from: classes.dex */
public final class mub extends mnz implements mpl {
    public static final mub a;
    private static volatile mpr d;
    public String b = "";
    public String c = "";

    static {
        mub mubVar = new mub();
        a = mubVar;
        mnz.registerDefaultInstance(mub.class, mubVar);
    }

    private mub() {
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
                                    synchronized (mub.class) {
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
                return new mub();
            }
            return newMessageInfo(a, "\u0004\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002Ȉ\u0003Ȉ", new Object[]{"b", "c"});
        }
        return (byte) 1;
    }
}
