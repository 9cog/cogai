package defpackage;
/* compiled from: PG */
/* renamed from: mzi  reason: default package */
/* loaded from: classes.dex */
public final class mzi extends mnz implements mpl {
    public static final mzi a;
    private static volatile mpr d;
    public String b = "";
    public boolean c;
    private int e;

    static {
        mzi mziVar = new mzi();
        a = mziVar;
        mnz.registerDefaultInstance(mzi.class, mziVar);
    }

    private mzi() {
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
                                    synchronized (mzi.class) {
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
                return new mzi();
            }
            return newMessageInfo(a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001", new Object[]{"e", "b", "c"});
        }
        return (byte) 1;
    }
}
