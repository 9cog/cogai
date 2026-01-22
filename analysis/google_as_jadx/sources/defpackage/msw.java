package defpackage;
/* compiled from: PG */
/* renamed from: msw  reason: default package */
/* loaded from: classes.dex */
public final class msw extends mnz implements mpl {
    public static final msw a;
    private static volatile mpr f;
    public int b;
    public int c;
    public String d = "";
    public boolean e;

    static {
        msw mswVar = new msw();
        a = mswVar;
        mnz.registerDefaultInstance(msw.class, mswVar);
    }

    private msw() {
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
                                    synchronized (msw.class) {
                                        mprVar = f;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            f = mprVar;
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
                return new msw();
            }
            return newMessageInfo(a, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\f\u0002\u000b\u0003Ȉ\u0004\u0007", new Object[]{"b", "c", "d", "e"});
        }
        return (byte) 1;
    }
}
