package defpackage;
/* compiled from: PG */
/* renamed from: hvk  reason: default package */
/* loaded from: classes.dex */
public final class hvk extends mnz implements mpl {
    public static final hvk a;
    private static volatile mpr h;
    public int b;
    public int d;
    public int f;
    public hvf g;
    public String c = "";
    public String e = "";

    static {
        hvk hvkVar = new hvk();
        a = hvkVar;
        mnz.registerDefaultInstance(hvk.class, hvkVar);
    }

    private hvk() {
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
                                mpr mprVar = h;
                                if (mprVar == null) {
                                    synchronized (hvk.class) {
                                        mprVar = h;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            h = mprVar;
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
                return new hvk();
            }
            return newMessageInfo(a, "\u0001\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002င\u0001\u0003ဈ\u0002\u0005᠌\u0003\u0006ဉ\u0004", new Object[]{"b", "c", "d", "e", "f", hvg.e, "g"});
        }
        return (byte) 1;
    }
}
