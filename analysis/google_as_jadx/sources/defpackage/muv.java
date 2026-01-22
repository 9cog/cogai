package defpackage;
/* compiled from: PG */
/* renamed from: muv  reason: default package */
/* loaded from: classes.dex */
public final class muv extends mnz implements mpl {
    public static final muv a;
    private static volatile mpr e;
    public Object c;
    public int b = 0;
    public String d = "";

    static {
        muv muvVar = new muv();
        a = muvVar;
        mnz.registerDefaultInstance(muv.class, muvVar);
    }

    private muv() {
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
                                mpr mprVar = e;
                                if (mprVar == null) {
                                    synchronized (muv.class) {
                                        mprVar = e;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            e = mprVar;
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
                return new muv();
            }
            return newMessageInfo(a, "\u0004\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002<\u0000", new Object[]{"c", "b", "d", muu.class});
        }
        return (byte) 1;
    }
}
